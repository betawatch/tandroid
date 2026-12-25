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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public class ndb extends j11 implements r28 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final vbb A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public TL_stars.SavedStarGift C2;
    public ss5 C3;
    public rfb D2;
    public View D3;
    public qh7 E2;
    public String F2;
    public TL_stars.TL_starGiftUnique G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public zcb M2;
    public boolean N2;
    public ybb O2;
    public boolean P2;
    public us9 Q2;
    public final long R1;
    public final int[] R2;
    public final zbb S1;
    public i01 S2;
    public final ubb T1;
    public int T2;
    public final ns4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public o85 W1;
    public final HashSet W2;
    public o85 X1;
    public xt9 X2;
    public final xbb Y1;
    public nr2 Y2;
    public final jdb Z1;
    public boolean Z2;
    public final vbb a2;
    public nbb a3;
    public final tj6 b2;
    public Float b3;
    public final l2c c2;
    public pcb c3;
    public final tj6 d2;
    public ValueAnimator d3;
    public final d81 e2;
    public nr2 e3;
    public final d81 f2;
    public boolean f3;
    public boolean g2;
    public TL_wallet.nftItem g3;
    public e85 h2;
    public gcd h3;
    public final FrameLayout i2;
    public hcd i3;
    public final tj6 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public ldb n2;
    public View n3;
    public boolean o2;
    public fa9 o3;
    public final vbb p2;
    public boolean p3;
    public final ec[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final dl2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final dl2 w2;
    public TLRPC.PaymentForm w3;
    public boolean x2;
    public final nr2[] x3;
    public final vbb y2;
    public final u9b y3;
    public final TextView z2;
    public int z3;

    public ndb(Context context, int i, long j, z6c z6cVar, View view) {
        super(context, (e) null, false, false, z6cVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new pcb(0, 0);
        this.f3 = true;
        this.x3 = new nr2[1];
        this.y3 = new u9b(this, (byte) 15);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, cn.M(82.0f) / (cn.q.y + cn.m));
        this.w = true;
        this.b = new ff6((byte) 26, context, this);
        zbb zbbVar = new zbb(this, context);
        this.S1 = zbbVar;
        ubb ubbVar = new ubb(this, context);
        this.T1 = ubbVar;
        ubbVar.setAdapter(new zp0((byte) 7, context, this));
        G2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = d7c.b5;
        f8c.h(i2, z6cVar, view2);
        FrameLayout.LayoutParams e = eff.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(ubbVar, eff.e(-1, -1, v28.D1));
        H(i2);
        cn.F2(this.m1);
        zbbVar.addView(this.m1, eff.e(-1, -1, v28.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        vbb vbbVar = new vbb(this, context, (byte) 0);
        this.a2 = vbbVar;
        vbbVar.setOrientation(1);
        vbbVar.setPadding(cn.M(14.0f) + this.v0, cn.M(16.0f), cn.M(14.0f) + this.v0, cn.M(68.0f));
        zbbVar.addView(vbbVar, eff.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        yw2.t(textView, 1, 40.0f);
        int i4 = d7c.xi;
        f8c.X(textView, i4, z6cVar);
        linearLayout.addView(textView, eff.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        f8c.X(textView2, d7c.t6, z6cVar);
        linearLayout.addView(textView2, eff.t(-1, 20, 1, 0, 3, 0, 0));
        vbbVar.addView(linearLayout, eff.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        tj6 tj6Var = new tj6(context, z6cVar);
        this.b2 = tj6Var;
        int i5 = d7c.k5;
        f8c.X(tj6Var, i5, z6cVar);
        tj6Var.setTextSize(1, 12.0f);
        tj6Var.setGravity(17);
        tj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        tj6Var.setDisablePaddingsOffsetY(true);
        vbbVar.addView(tj6Var, eff.t(-2, -2, 1, 4, -2, 4, 16));
        tj6Var.setVisibility(8);
        l2c l2cVar = new l2c(context, z6cVar);
        this.c2 = l2cVar;
        vbbVar.addView(l2cVar, eff.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        tj6 tj6Var2 = new tj6(context, z6cVar);
        this.d2 = tj6Var2;
        f8c.X(tj6Var2, i5, z6cVar);
        tj6Var2.setTextSize(1, 12.0f);
        tj6Var2.setGravity(17);
        tj6Var2.setLineSpacing(cn.M(2.0f), 1.0f);
        f8c.G(tj6Var2, i4, z6cVar);
        tj6Var2.setDisablePaddingsOffsetY(true);
        tj6Var2.setPadding(cn.M(5.0f), 0, cn.M(5.0f), 0);
        vbbVar.addView(tj6Var2, eff.t(-2, -2, 1, 4, 2, 4, 8));
        tj6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = d7c.c6;
        k3a W = d7c.W(d7c.u0(i6, z6cVar), 21, 21);
        b8c M = f8c.M(i6);
        linearLayout2.setBackground(W);
        f8c.j(linearLayout2, W, null, M, z6cVar);
        dl2 dl2Var = new dl2(24, z6cVar, context);
        this.w2 = dl2Var;
        int i7 = d7c.b7;
        int i8 = d7c.d7;
        int i9 = d7c.e7;
        dl2Var.b(i7, i8, i9);
        dl2Var.setDrawUnchecked(true);
        dl2Var.a(false, false);
        dl2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(dl2Var, eff.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = d7c.d5;
        f8c.X(textView3, i10, z6cVar);
        yw2.q(14.0f, 1, 2131750269, textView3, null);
        linearLayout2.addView(textView3, eff.t(-2, -2, 16, 9, 0, 0, 0));
        vbbVar.addView(linearLayout2, eff.t(-2, -2, 1, 0, -4, 0, 4));
        slf.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new r9b(this, (byte) 26));
        linearLayout2.setVisibility(8);
        vbb vbbVar2 = new vbb(this, context, (byte) 1);
        this.p2 = vbbVar2;
        vbbVar2.setOrientation(1);
        vbbVar2.setPadding(cn.M(4.0f) + this.v0, cn.M(24.0f), cn.M(4.0f) + this.v0, cn.M(66.0f));
        zbbVar.addView(vbbVar2, eff.e(-1, -1, 55));
        ec[] ecVarArr = {r8, r8, r8};
        this.q2 = ecVarArr;
        ec ecVar = new ec(z6cVar, context, false);
        ecVar.a(R.drawable.menu_feature_unique, uo6.M0(2131749731, null), uo6.M0(2131749234, null));
        vbbVar2.addView(ecVarArr[0], eff.o(-1, -2));
        ec ecVar2 = new ec(z6cVar, context, false);
        ecVar2.a(R.drawable.menu_feature_tradable, uo6.M0(2131749725, null), uo6.M0(2131749232, null));
        vbbVar2.addView(ecVarArr[1], eff.o(-1, -2));
        ec ecVar3 = new ec(z6cVar, context, false);
        ecVar3.a(R.drawable.menu_wear, uo6.M0(2131749229, null), uo6.M0(2131749230, null));
        vbbVar2.addView(ecVarArr[2], eff.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = d7c.X6;
        f8c.h(i11, z6cVar, view3);
        vbbVar2.addView(view3, eff.n(1.0f / cn.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        linearLayout3.setOrientation(0);
        k3a W2 = d7c.W(d7c.u0(i6, z6cVar), 6, 6);
        b8c M2 = f8c.M(i6);
        linearLayout3.setBackground(W2);
        f8c.j(linearLayout3, W2, null, M2, z6cVar);
        dl2 dl2Var2 = new dl2(24, z6cVar, context);
        this.t2 = dl2Var2;
        dl2Var2.b(i7, i8, i9);
        dl2Var2.setDrawUnchecked(true);
        dl2Var2.a(false, false);
        dl2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(dl2Var2, eff.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        f8c.X(textView4, i10, z6cVar);
        yw2.q(14.0f, 1, 2131750277, textView4, null);
        linearLayout3.addView(textView4, eff.t(-2, -2, 16, 9, 0, 0, 0));
        vbbVar2.addView(linearLayout3, eff.t(-2, -2, 1, 0, 0, 0, 4));
        slf.b(linearLayout3, 0.025f, 1.5f);
        vbb vbbVar3 = new vbb(this, context, (byte) 2);
        this.y2 = vbbVar3;
        vbbVar3.setOrientation(1);
        vbbVar3.setPadding(cn.M(4.0f) + this.v0, cn.M(20.0f), cn.M(4.0f) + this.v0, cn.M(66.0f));
        zbbVar.addView(vbbVar3, eff.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        f8c.X(textView5, i10, z6cVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(cn.o());
        vbbVar3.addView(textView5, eff.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        f8c.X(textView6, i10, z6cVar);
        textView6.setTextSize(1, 14.0f);
        hd9.p(textView6, 17, null, 2131749700);
        vbbVar3.addView(textView6, eff.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(z6cVar, context, false);
        ecVar4.a(R.drawable.menu_feature_unique, uo6.M0(2131749706, null), uo6.M0(2131749707, null));
        vbbVar3.addView(r6[0], eff.o(-1, -2));
        ec ecVar5 = new ec(z6cVar, context, false);
        ecVar5.a(R.drawable.menu_feature_cover, uo6.M0(2131749704, null), uo6.M0(2131749705, null));
        vbbVar3.addView(r6[1], eff.o(-1, -2));
        ec ecVar6 = new ec(z6cVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(R.drawable.menu_verification, uo6.M0(2131749702, null), uo6.M0(2131749703, null));
        vbbVar3.addView(ecVarArr2[2], eff.o(-1, -2));
        vbb vbbVar4 = new vbb(this, context, (byte) 3);
        this.A2 = vbbVar4;
        vbbVar4.setOrientation(1);
        vbbVar4.setPadding(cn.M(4.0f) + this.v0, cn.M(10.0f), cn.M(4.0f) + this.v0, cn.M(92.0f));
        zbbVar.addView(vbbVar4, eff.e(-1, -1, 55));
        ec ecVar7 = new ec(z6cVar, context, false);
        ecVar7.a(R.drawable.menu_feature_unique, uo6.M0(2131749651, null), uo6.M0(2131749652, null));
        vbbVar4.addView(r7[0], eff.o(-1, -2));
        ec ecVar8 = new ec(z6cVar, context, false);
        ecVar8.a(R.drawable.menu_random, uo6.M0(2131749649, null), uo6.M0(2131749650, null));
        vbbVar4.addView(r7[1], eff.o(-1, -2));
        ec ecVar9 = new ec(z6cVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(R.drawable.menu_feature_affect, uo6.M0(2131749647, null), uo6.M0(2131749648, null));
        vbbVar4.addView(ecVarArr3[2], eff.o(-1, -2));
        vbbVar.setAlpha(1.0f);
        vbbVar2.setAlpha(0.0f);
        vbbVar3.setAlpha(0.0f);
        vbbVar4.setAlpha(0.0f);
        jdb jdbVar = new jdb(context, z6cVar, new u9b(this, (byte) 16), new r9b(this, (byte) 27), new r9b(this, (byte) 28), new r9b(this, (byte) 29), new gbb(this, (byte) 0), new gbb(this, (byte) 1), new gbb(this, (byte) 2), new gbb(this, (byte) 3));
        this.Z1 = jdbVar;
        jdbVar.Q.c.setOnClickListener(new r9b(this, (byte) 23));
        int i12 = this.v0;
        jdbVar.setPadding(i12, 0, i12, 0);
        zbbVar.addView(jdbVar, eff.e(-1, -2, 55));
        au auVar = this.l1;
        this.I1 = true;
        auVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        f8c.h(i2, z6cVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        f8c.h(i11, z6cVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, eff.a(-1.0f, 1.0f / cn.p, 55));
        d81 g = bxb.g(24, z6cVar, context, true);
        this.e2 = g;
        g.i(uo6.M0(2131747396, null), false, true);
        g.g(null, false);
        FrameLayout.LayoutParams d = eff.d(-1, 48.0f, v28.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = cn.M(14.0f) + this.v0;
        d.rightMargin = cn.M(14.0f) + this.v0;
        frameLayout.addView(g, d);
        zbbVar.addView(frameLayout, eff.e(-1, 72, 87));
        d81 d81Var = new d81(z6cVar, context, true);
        d81Var.setRoundRadius(24);
        d81Var.e();
        this.f2 = d81Var;
        d81Var.i(uo6.M0(2131749601, null), false, true);
        d81Var.setVisibility(8);
        d81Var.setOnClickListener(new r9b(this, (byte) 24));
        FrameLayout.LayoutParams d2 = eff.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(d81Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        f8c.h(i2, z6cVar, frameLayout2);
        tj6 tj6Var3 = new tj6(context, null);
        this.j2 = tj6Var3;
        tj6Var3.setTextSize(1, 12.0f);
        f8c.X(tj6Var3, i4, z6cVar);
        f8c.G(tj6Var3, i4, z6cVar);
        tj6Var3.setGravity(17);
        frameLayout2.addView(tj6Var3, eff.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        zbbVar.addView(frameLayout2, eff.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new wbb(this, (byte) 0));
        linearLayout3.setOnClickListener(new r9b(this, (byte) 25));
        ns4 ns4Var = new ns4(context);
        this.U1 = ns4Var;
        zbbVar.addView(ns4Var, eff.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(cn.M(6.0f) + this.v0, 0, cn.M(6.0f) + this.v0, 0);
        zbbVar.addView(frameLayout3, eff.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        cn.F2(this.n1);
        zbbVar.addView(this.n1, eff.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        xbb xbbVar = new xbb(context);
        this.Y1 = xbbVar;
        zbbVar.addView(xbbVar, eff.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        cn.o2(new yw9(xbbVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean D1(int i, TL_stars.StarGift starGift) {
        if (!b98.p(starGift)) {
            return false;
        }
        ht htVar = cq7.w1(i).r4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !htVar.s.f;
    }

    public static boolean F1(int i, long j) {
        return j >= 0 ? yuc.h(i).e() == j : fh2.w(5, cq7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            return yuc.h(i).e() == j;
        }
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
        return O0 != null && O0.creator;
    }

    public static boolean I1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = im3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(n));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-n));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(l2c l2cVar, String str, String str2, float f, float f2, z6c z6cVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return l2cVar.g(str, str2, null, null);
        }
        float M = cn.M(f);
        TextView qbbVar = new qbb(l2cVar.getContext(), M);
        qbbVar.setTypeface(cn.r1("fonts/rmono.ttf"));
        int i = 0;
        qbbVar.setTextSize(0, M);
        qbbVar.setLineSpacing(cn.O(f2), 1.0f);
        f8c.X(qbbVar, d7c.A6, z6cVar);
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
                spannableStringBuilder.setSpan(new dx4(d7c.s6, z6cVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        qbbVar.setText(spannableStringBuilder);
        return l2cVar.d(qbbVar, str);
    }

    public static void W0(l2c l2cVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = uo6.M0(2131750267, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = uo6.M0(2131750260, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = uo6.M0(2131750268, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        l2cVar.f(str, starGiftAttribute.name, y1(starGiftAttribute.rarity, numArr), null, numArr[0]);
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
        spannableString.setSpan(new nr2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new nr2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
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
        uo6 D0 = uo6.D0();
        return uo6.a0(null, null, 2131742129, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String s1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? uo6.M0(2131750070, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return jz6.l(r3.num, ',', sb);
    }

    public static String y1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return uo6.M0(2131749308, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return uo6.M0(2131749309, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return uo6.M0(2131749311, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return uo6.M0(2131749310, null);
        }
        if (!(starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
            return "";
        }
        int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        return i <= 0 ? "<0.1%" : fc.R0(i);
    }

    @Override // j11, h01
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
        if (!b98.p(A1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = uo6.M0(2131749784, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131749376, null);
        if (f1()) {
            alertDialog$Builder.j(uo6.M0(2131750312, null), new mab(this, (byte) 2));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override // h01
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
        if (!k09.B(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || b98.p(tL_starGiftUnique)) {
            return false;
        }
        c F = c.F(this.a);
        return c.b(tL_starGiftUnique.owner_address, F.A()) || F.D().c(tL_starGiftUnique.gift_address);
    }

    @Override // h01
    public final boolean C(MotionEvent motionEvent) {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        i01 i01Var = new i01(this, (byte) 10);
        this.S2 = i01Var;
        return i01Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, tg5 tg5Var) {
        TLMethod_payments_getStarGiftWithdrawalUrl tLMethod_payments_getStarGiftWithdrawalUrl;
        TL_stars.InputSavedStarGift t1 = t1();
        if (t1 == null) {
            if (tg5Var != null) {
                tg5Var.a(Boolean.FALSE);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarGiftWithdrawalUrl, new xl1(this, tg5Var, twoStepVerificationActivity, z));
    }

    public final void C2(boolean z, ef efVar, j31 j31Var, Runnable runnable) {
        j31Var.d();
        yuc h = yuc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            Z1(z, j31Var, runnable);
        } else {
            C1(tmppassword2.tmp_password, null, z, new tg5(this, z, j31Var, runnable, efVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D2(int i, boolean z, mj8 mj8Var) {
        int i2;
        ss5 ss5Var;
        zcb zcbVar;
        ValueAnimator valueAnimator = this.d3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d3 = null;
        }
        jdb jdbVar = this.Z1;
        if (i != 1) {
            cn.r(jdbVar.t0);
        }
        if (!this.f3) {
            this.b3 = Float.valueOf(this.S1.b());
        }
        pcb pcbVar = this.c3;
        this.c3 = new pcb(pcbVar == null ? (byte) 0 : pcbVar.b, i);
        i01 i01Var = this.S2;
        int finalHeight = jdbVar.getFinalHeight();
        int o1 = o1();
        if (this.c3.d(1)) {
            FrameLayout frameLayout = this.k2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                i01Var.H(finalHeight, o1 + i2);
                if (this.c3.b == 0 && (zcbVar = this.M2) != null) {
                    zcbVar.c();
                }
                pcb pcbVar2 = this.c3;
                vbb vbbVar = this.A2;
                vbb vbbVar2 = this.y2;
                vbb vbbVar3 = this.p2;
                vbb vbbVar4 = this.a2;
                if (z) {
                    pcbVar2.c = 1.0f;
                    O1();
                    vbbVar4.setVisibility(i == 0 ? 0 : 8);
                    vbbVar3.setVisibility(i == 1 ? 0 : 8);
                    vbbVar2.setVisibility(i == 2 ? 0 : 8);
                    vbbVar.setVisibility(i != 3 ? 8 : 0);
                    F2();
                    if (mj8Var != null) {
                        mj8Var.run();
                    }
                } else {
                    vbbVar4.setVisibility(pcbVar2.b(0) ? 0 : 8);
                    vbbVar3.setVisibility(this.c3.b(1) ? 0 : 8);
                    vbbVar2.setVisibility(this.c3.b(2) ? 0 : 8);
                    vbbVar.setVisibility(this.c3.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.d3 = ofFloat;
                    ofFloat.addUpdateListener(new nfa(this, (byte) 16));
                    this.d3.addListener(new obb(this, i, mj8Var));
                    this.d3.setInterpolator(k93.h);
                    this.d3.setDuration(320L);
                    this.d3.start();
                    pcb pcbVar3 = this.c3;
                    yg0[] yg0VarArr = jdbVar.d;
                    byte b = pcbVar3.a;
                    byte b2 = pcbVar3.b;
                    if (b != b2) {
                        vi9 x = yg0VarArr[b].getImageReceiver().x();
                        vi9 x2 = yg0VarArr[b2].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                    }
                }
                ss5Var = this.C3;
                if (ss5Var == null) {
                    ss5Var.f(true);
                    this.C3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        i01Var.H(finalHeight, o1 + i2);
        if (this.c3.b == 0) {
            zcbVar.c();
        }
        pcb pcbVar22 = this.c3;
        vbb vbbVar5 = this.A2;
        vbb vbbVar22 = this.y2;
        vbb vbbVar32 = this.p2;
        vbb vbbVar42 = this.a2;
        if (z) {
        }
        ss5Var = this.C3;
        if (ss5Var == null) {
        }
    }

    @Override // j11
    public final int E0() {
        return cn.M(12.0f);
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                return peer != null && im3.n(peer) == yuc.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, A) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void E2(boolean z) {
        ndb ndbVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        cq7.g1().edit().putInt("statusgiftpage", 3).apply();
        boolean I1 = I1(this.a, A1());
        boolean z2 = !I1;
        boolean I12 = I1(this.a, A1());
        d81 d81Var = this.e2;
        if (I12) {
            cq7.w1(this.a).A5(p1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            ndbVar = this;
        } else {
            long p1 = p1();
            if (p1 >= 0) {
                if (!yuc.h(this.a).p()) {
                    u51 P = j().P(R.raw.star_premium_2, cn.R2(uo6.M0(2131750303, null), -1, 2, new u9b(this, (byte) 7), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                cq7 w1 = cq7.w1(this.a);
                d81Var.setLoading(true);
                cq7.w1(this.a).I0().a(p1, new moc((Object) this, (Object) w1, p1, (byte) 8));
                return;
            }
            ndbVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = A1.id;
            cq7.w1(ndbVar.a).A5(ndbVar.p1(), tL_inputEmojiStatusCollectible, A1, null);
        }
        cf9 cf9Var = ndbVar.Z1.M[1];
        if (I1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750305;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750302;
        }
        cf9Var.a(i, uo6.M0(i2, null), true);
        if (ndbVar.x2) {
            ndbVar.dismiss();
            return;
        }
        mj8 mj8Var = new mj8((byte) 14, (Object) ndbVar, z2);
        if (ndbVar.c3.c(0)) {
            mj8Var.run();
        } else {
            ndbVar.D2(0, true, mj8Var);
        }
        d81Var.i(uo6.M0(2131747396, null), !ndbVar.f3, true);
        d81Var.g(null, !ndbVar.f3);
        d81Var.setOnClickListener(new r9b(ndbVar, (byte) 15));
    }

    @Override // j11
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
        ubb ubbVar = this.T1;
        ubbVar.setPosition(B1 ? 1 : 0);
        ubbVar.D(false);
        if (this.D2 == null || B1(true) || this.D2.e() >= this.D2.c()) {
            return;
        }
        this.D2.a();
    }

    public final boolean H1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!k09.B(tL_starGiftUnique) || !b98.p(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.g3 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || im3.n(peer) != yuc.h(this.a).e()) {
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

    public final void K1(ef efVar, qh7 qh7Var) {
        efVar.dismiss();
        this.J2 = true;
        l2(qh7Var, null);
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
            u51 Q = b61.b0(T).Q(R.raw.error, 36, uo6.M0(2131748191, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void M1(long j) {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (this.e2.U || A1 == null || D1(this.a, A1) || H1(A1)) {
            return;
        }
        if (b98.p(A1) && !cq7.w1(this.a).r4.B0.f) {
            e T = LaunchActivity.T();
            dismiss();
            if (T != null) {
                T.presentFragment(new x0c());
                return;
            }
            return;
        }
        if (b98.p(A1)) {
            if (this.G2 == null || !this.H2 || j == yuc.h(this.a).e()) {
                a1(A1, j, null, true, null);
                return;
            }
            j75 j75Var = new j75(getContext(), this.K0, A1, j);
            j75Var.E1 = new tq1((Object) this, (Object) j75Var, (Object) A1, j, (byte) 9);
            j75Var.show();
            return;
        }
        kl klVar = A1.resale_ton_only ? kl.b : kl.a;
        if (this.G2 == null || !this.H2 || j == yuc.h(this.a).e()) {
            this.e2.setLoading(true);
            zfb.u(this.a, klVar).E(A1, j, null, true, new dab(this, null, klVar, A1, j, null, true));
        } else {
            j75 j75Var2 = new j75(getContext(), this.K0, A1, j);
            j75Var2.E1 = new pr1(this, j75Var2, A1, j, klVar, (byte) 3);
            j75Var2.show();
        }
    }

    public final void N1() {
        nbb nbbVar = this.a3;
        if (nbbVar != null && !nbbVar.L) {
            nbbVar.dismiss();
        }
        String u1 = u1();
        nbb nbbVar2 = new nbb(this, getContext(), u1, u1, this.K0);
        this.a3 = nbbVar2;
        nbbVar2.m2 = new dv8(this, (byte) 21);
        nbbVar2.show();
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
        xbb xbbVar = this.Y1;
        zbb zbbVar = this.S1;
        this.a2.setAlpha(this.c3.a(0));
        this.p2.setAlpha(this.c3.a(1));
        this.y2.setAlpha(this.c3.a(2));
        this.A2.setAlpha(this.c3.a(3));
        FrameLayout frameLayout = this.i2;
        frameLayout.setAlpha(1.0f - this.c3.a(4));
        jdb jdbVar = this.Z1;
        jdbVar.d(this.c3);
        ImageView imageView = jdbVar.V;
        if (this.c3.c(0) && (A1 = A1()) != null && !A1.crafted) {
            if (cq7.w1(this.a).r4.B0.f) {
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
            if (G1(this.a, im3.n(A1.owner_id))) {
                qh7 qh7Var = this.E2;
                if (qh7Var != null) {
                    TLRPC.Message message = qh7Var.k;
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
                xbbVar.setAlpha(this.c3.a(0) * Utilities.l(cn.B1(zbbVar.b() - xbbVar.getHeight(), 0.0f, cn.M(32.0f))));
                zbbVar.c();
                zbbVar.invalidate();
                frameLayout.setVisibility(this.c3.c(4) ? 8 : 0);
                F2();
            }
        }
        int i = 8;
        imageView.setVisibility(i);
        xbbVar.setAlpha(this.c3.a(0) * Utilities.l(cn.B1(zbbVar.b() - xbbVar.getHeight(), 0.0f, cn.M(32.0f))));
        zbbVar.c();
        zbbVar.invalidate();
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
            b61.c0("NULL_ERROR");
            return;
        }
        byte b = 0;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_account_getPassword(), new s9b(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                b98.v(getContext(), this.a, this.K0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                b61.e0(tL_error);
                return;
            } else {
                bxb.v(null, 2131750605, b61.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = uo6.M0(2131749766, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = d7c.d5;
        f8c.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((uo6.a0 ? 5 : 3) | 48);
        textView.setText(cn.W2(uo6.M0(2131749770, null)));
        linearLayout.addView(textView, eff.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(uo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), uo6.a0 ? 0 : cn.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        f8c.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((uo6.a0 ? 5 : 3) | 48);
        textView2.setText(cn.W2(uo6.M0(2131749769, null)));
        if (uo6.a0) {
            linearLayout2.addView(textView2, eff.o(-1, -2));
            linearLayout2.addView(imageView, eff.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, eff.o(-2, -2));
            linearLayout2.addView(textView2, eff.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(uo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), uo6.a0 ? 0 : cn.M(11.0f), 0);
        f8c.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        f8c.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((uo6.a0 ? 5 : 3) | 48);
        textView3.setText(cn.W2(uo6.M0(2131749768, null)));
        if (uo6.a0) {
            linearLayout3.addView(textView3, eff.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, eff.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, eff.o(-2, -2));
            linearLayout3.addView(textView3, eff.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(uo6.M0(2131749765, null), new wfa(this, (byte) 18));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            f8c.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            hd9.p(textView4, (uo6.a0 ? i : 3) | 48, null, 2131749767);
            linearLayout.addView(textView4, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(uo6.M0(2131747396, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(efVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // j11
    public final boolean Q0() {
        return false;
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!b98.B(A1)) {
            eib.r1(getContext(), this.a, A1, new kbb(this, A1, (byte) 2), this.K0);
        } else if (f1()) {
            V1();
        } else {
            b98.v(getContext(), this.a, this.K0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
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
        String str3;
        String str4;
        long j2;
        String str5;
        TL_wallet.nftItem nftitem;
        String str6;
        gcd gcdVar = this.h3;
        if (gcdVar != null) {
            i = ((e) gcdVar.c).currentAccount;
            boolean G = dfd.G(i, gcdVar.a.slug);
            boolean z = false;
            if (!G) {
                gcd gcdVar2 = this.h3;
                dfd dfdVar = gcdVar2.c.s0;
                if (dfdVar == null || (nftitem = gcdVar2.b) == null || (str6 = nftitem.address) == null || !str6.equals(dfdVar.T0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    b61 j3 = j();
                    z6c z6cVar = this.K0;
                    TL_stars.TL_starGiftUnique A1 = A1();
                    ArrayList arrayList = new ArrayList(cq7.w1(i2).r4.E0.f);
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        int i4 = i3 + 1;
                        String str7 = (String) arrayList.get(i3);
                        String str8 = "[^\\p{L}\\p{N}]";
                        String replaceAll = str7.replaceAll("[^\\p{L}\\p{N}]", "");
                        Locale locale = Locale.ROOT;
                        String lowerCase = replaceAll.toLowerCase(locale);
                        if (A1 == null || (str5 = A1.title) == null || !lowerCase.equals(str5.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase(locale))) {
                            zfb v = zfb.v(i2, z);
                            v.U();
                            ?? r4 = v.H;
                            int size2 = r4.size();
                            ?? r2 = z;
                            while (r2 < size2) {
                                Object obj = r4.get(r2);
                                int i5 = r2 + 1;
                                tL_starGiftUnique = A1;
                                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                                if (starGift == null || (str3 = starGift.title) == null) {
                                    str2 = str8;
                                } else {
                                    str2 = str8;
                                    if (lowerCase.equals(str3.replaceAll(str8, "").toLowerCase(Locale.ROOT))) {
                                        str4 = starGift.title;
                                        j2 = starGift.id;
                                    }
                                }
                                r2 = i5;
                                A1 = tL_starGiftUnique;
                                str8 = str2;
                            }
                            tL_starGiftUnique = A1;
                            j = 0;
                            str = null;
                            if (str != null) {
                                str = str7.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
                            }
                            String str9 = str;
                            SpannableString spannableString = new SpannableString(str9);
                            spannableString.setSpan(new pbb(new boolean[1], i2, context, z6cVar, j, str9, str7), 0, spannableString.length(), 33);
                            arrayList2.add(spannableString);
                            z = false;
                            i3 = i4;
                            A1 = tL_starGiftUnique;
                        } else {
                            str4 = A1.title;
                            j2 = A1.gift_id;
                            tL_starGiftUnique = A1;
                        }
                        str = str4;
                        j = j2;
                        if (str != null) {
                        }
                        String str92 = str;
                        SpannableString spannableString2 = new SpannableString(str92);
                        spannableString2.setSpan(new pbb(new boolean[1], i2, context, z6cVar, j, str92, str7), 0, spannableString2.length(), 33);
                        arrayList2.add(spannableString2);
                        z = false;
                        i3 = i4;
                        A1 = tL_starGiftUnique;
                    }
                    int i6 = z ? 1 : 0;
                    if (arrayList2.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i6] = arrayList2.get(i6);
                        V = uo6.V(null, null, 2131742549, objArr);
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        int i7 = 0;
                        for (int i8 = 1; i7 < arrayList2.size() - i8; i8 = 1) {
                            if (i7 > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i7));
                            i7++;
                        }
                        V = uo6.V(null, null, 2131742550, spannableStringBuilder, y50.g(1, arrayList2));
                    }
                    u51 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    y41 y41Var = M.e;
                    if (y41Var instanceof b51) {
                        TextView textView = ((b51) y41Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            gcd gcdVar3 = this.h3;
            dismiss();
            Objects.requireNonNull(gcdVar3);
            cn.h3(new gab((Object) gcdVar3, (byte) 0), 250L);
        }
    }

    public final void S1() {
        if (yuc.h(this.a).p() && (I1(this.a, A1()) || this.Z2)) {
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
        long n = im3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(uo6.a0(null, null, 2131749699, jz6.l(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131749701, null));
        if (!yuc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            nr2 nr2Var = this.Y2;
            if (nr2Var == null) {
                nr2Var = new nr2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = nr2Var;
            }
            spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        d81 d81Var = this.e2;
        d81Var.i(spannableStringBuilder, true, true);
        d81Var.g(null, true);
        d81Var.setOnClickListener(new r9b(this, (byte) 12));
        this.Z1.setWearPreview(cq7.w1(this.a).f2(n));
        D2(2, true, null);
    }

    public final void T1(boolean z) {
        int i;
        qh7 qh7Var = this.E2;
        int i2 = 0;
        if (qh7Var != null) {
            TLRPC.Message message = qh7Var.k;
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
            alertDialog$Builder.a.V = uo6.M0(2131749643, null);
            alertDialog$Builder.a.X = uo6.a0(null, null, 2131749644, uo6.x(i, true));
            y50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(A1.gift_address) && !cq7.w1(this.a).r4.z.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = uo6.M0(2131749658, null);
            alertDialog$Builder2.a.X = uo6.M0(2131749659, null);
            y50.v(null, 2131747396, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, A1.gift_id, A1.getDocument(), A1.title);
            if (c1()) {
                mcb mcbVar = this.Z1.Q;
                TL_stars.TL_starGiftUnique A12 = A1();
                if (A12 == null) {
                    mcbVar.getClass();
                } else {
                    while (true) {
                        kcb[] kcbVarArr = mcbVar.n;
                        if (i2 >= kcbVarArr.length) {
                            break;
                        }
                        kcb kcbVar = kcbVarArr[i2];
                        TL_stars.StarGift starGift = kcbVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            kcbVar.a(A12, true);
                            break;
                        }
                        i2++;
                    }
                    mcbVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new aab(this, b));
        if (this.X2 == null) {
            xt9 xt9Var = new xt9(this.a, A1.gift_id);
            this.X2 = xt9Var;
            xt9Var.a();
        }
        this.Z1.Q.setOnAddGift(new kbb(this, A1, b));
        this.Z1.Q.setOnClose(new hbb(this, b));
        this.Z1.Q.setOnPendingTap(new hbb(this, (byte) 2));
        D2(4, true, null);
    }

    public final b61 U0() {
        yz0 yz0Var = this.c;
        u51.a(yz0Var, new tbb(this, yz0Var));
        return new b61(yz0Var, this.K0);
    }

    public final void U1(long j) {
        byte b = 0;
        if (j <= 0 || !lvc.c(cq7.w1(this.a).c2(j))) {
            new b95(getContext(), this.a, j, null, new x9b(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, cn.W2(uo6.a0(null, null, 2131743191, im3.s(j)))).k(false);
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        byte b = 0;
        if (A1 == null || !A1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = uo6.M0(2131750142, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131749515, null);
            alertDialog$Builder.j(uo6.M0(2131750312, null), new mab(this, b));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (f1()) {
            h98 h98Var = new h98(this.a, this.K0, new eab(this, r5, A1, (byte) 1), getContext());
            h98[] h98VarArr = {h98Var};
            kl klVar = kl.b;
            long j = A1.getResellAmount(klVar).b;
            h98Var.t1 = true;
            h98Var.u1 = j;
            h98Var.q1.setText(uo6.M0(2131750142, null));
            if (j > 0) {
                String b2 = jl.j(j, klVar).b();
                EditTextBoldCursor editTextBoldCursor = h98Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                h98Var.v1 = true;
                editTextBoldCursor.setText(b2);
                h98Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            h98Var.z0(h98Var.r1);
            h98VarArr[0].show();
        }
    }

    public final void W1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            h98[] h98VarArr = new h98[1];
            h98VarArr[0] = new h98(this.a, this.K0, new eab(this, h98VarArr, A1, (byte) 0), getContext());
            ht htVar = cq7.w1(this.a).r4;
            h98 h98Var = h98VarArr[0];
            boolean z = (A1 == null || !A1.onchain_sale) ? htVar.t.f : A1.fixed_sale;
            h98Var.w1 = z;
            if (!h98Var.t1) {
                h98Var.q1.setText(uo6.M0(z ? 2131749390 : 2131749377, null));
            }
            h98Var.z0(h98Var.r1);
            h98VarArr[0].show();
        }
    }

    public final void X0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        zcb zcbVar;
        Runnable runnable;
        Runnable babVar;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = uo6.M0(2131750267, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = uo6.M0(2131750260, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = uo6.M0(2131750268, null);
            c = 0;
        }
        if (this.N2 || ((zcbVar = this.M2) != null && zcbVar.o)) {
            edb edbVar = new edb(getContext(), this.K0, new aab(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            l2c l2cVar = this.c2;
            tableRow.addView(new k2c(l2cVar, M0), layoutParams);
            tableRow.addView(new i2c(l2cVar, edbVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            l2cVar.addView(tableRow);
            zcb zcbVar2 = this.M2;
            if (zcbVar2 != null) {
                if (c == 0) {
                    zcbVar2.d = edbVar;
                }
                if (c == 1) {
                    zcbVar2.c = edbVar;
                }
                if (c == 2) {
                    zcbVar2.b = edbVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        z71[] z71VarArr = new z71[1];
        Integer[] numArr = new Integer[1];
        String y1 = y1(starGiftAttribute.rarity, numArr);
        boolean z = this.Q2 != null && (q1() instanceof TL_stars.TL_starGiftUnique);
        if (z) {
            babVar = new yka((Object) this, (Object) starGiftAttribute, (byte) 27);
        } else {
            if (!(starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
                runnable = null;
                TableRow f = this.c2.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
                z71VarArr[0] = (z71) ((i2c) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof i2c) {
                    i2c i2cVar = (i2c) childAt;
                    if (i2cVar.getChildCount() > 0 && (i2cVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) i2cVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (a81 a81Var : (a81[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), a81.class)) {
                                a81Var.n = cn.M(1.0f);
                                int u0 = d7c.u0(d7c.C6, this.K0);
                                Integer num = a81Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(u0);
                                    a81Var.f = num;
                                }
                                a81Var.h = num.intValue() == u0 ? 0.12f : 0.14f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new wab(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), cn.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    cb1 cb1Var = new cb1(getContext(), d7c.u0(d7c.C6, this.K0));
                    cb1Var.setContentDescription(uo6.M0(2131749611, null));
                    cb1Var.setOnClickListener(new usa(f, (byte) 8));
                    slf.b(cb1Var, 0.15f, 1.5f);
                    viewGroup.addView(cb1Var, eff.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new or3(runnable, (byte) 10));
                return;
            }
            babVar = new bab(this, zArr, starGiftAttribute, z71VarArr, (byte) 0);
        }
        runnable = babVar;
        TableRow f2 = this.c2.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
        z71VarArr[0] = (z71) ((i2c) f2.getChildAt(1)).getChildAt(0);
        if (z) {
        }
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            z6c z6cVar = this.K0;
            d81 d81Var = this.e2;
            Objects.requireNonNull(d81Var);
            byte b = 8;
            bi7 bi7Var = new bi7(d81Var, b);
            b61 j = j();
            u9b u9bVar = new u9b(this, b);
            HashMap hashMap = b98.a;
            if (A1 == null || TextUtils.isEmpty(A1.slug)) {
                return;
            }
            TLMethod_payments_cancelStarGiftOnchainSale tLMethod_payments_cancelStarGiftOnchainSale = new TLMethod_payments_cancelStarGiftOnchainSale();
            tLMethod_payments_cancelStarGiftOnchainSale.slug = A1.slug;
            b98.s(context, i, tLMethod_payments_cancelStarGiftOnchainSale, Boolean.valueOf(A1.fixed_sale), z6cVar, bi7Var, j, new ch5(A1, context, i, z6cVar, b98.j(A1), u9bVar), null);
        }
    }

    public final void Y0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        z6c z6cVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView, i3, z6cVar, mode);
        linearLayout.addView(imageView, eff.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = d7c.l5;
        f8c.X(textView, i4, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, eff.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            f8c.s(imageView2, i4, this.K0, mode);
            linearLayout.addView(imageView2, eff.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1(long j) {
        ss5 ss5Var = this.C3;
        if (ss5Var != null) {
            ss5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T == null || lvc.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == yuc.h(this.a).e()) {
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
            zfb.v(this.a, false).M(p1());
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
            zfb.v(this.a, false).M(p1());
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
                rfb rfbVar = this.D2;
                if (rfbVar != null) {
                    rfbVar.d();
                } else {
                    zfb.v(this.a, false).M(this.R1);
                }
                cn.g3(runnable);
                return;
            }
        }
        if (this.D2 == null) {
            zfb.v(this.a, false).M(p1());
        }
        this.N2 = true;
        this.C2 = null;
        this.B2 = false;
        qh7 qh7Var = new qh7(this.a, message, false, false);
        qh7Var.Z5();
        l2(qh7Var, this.D2);
        this.s3 = null;
        this.N2 = false;
        cn.g3(runnable);
    }

    public final void Z1(boolean z, j31 j31Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        wi wiVar = new wi((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = wiVar;
        twoStepVerificationActivity.d0 = r1();
        twoStepVerificationActivity.F0(new pxa(this, runnable, j31Var, twoStepVerificationActivity));
    }

    public final void a1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, j75 j75Var) {
        b61 j2;
        rfb rfbVar = this.D2;
        if (j75Var != null) {
            yz0 yz0Var = j75Var.c;
            cn.x1(yz0Var.findFocus());
            j2 = new b61(yz0Var, this.K0);
        } else {
            j2 = j();
        }
        byte b = 0;
        b98.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.K0, new jab(this, j75Var, b), j2, new kab(this, j75Var, b), new lab(rfbVar, tL_starGiftUnique, (byte) 0), null, null);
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
        ss5 ss5Var = this.C3;
        if (ss5Var != null) {
            ss5Var.f(true);
            this.C3 = null;
        }
        if (A2()) {
            return;
        }
        qh7 qh7Var = this.E2;
        if (qh7Var != null && (message3 = qh7Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    qh7 qh7Var2 = this.E2;
                    if (qh7Var2 != null && (message2 = qh7Var2.k) != null) {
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
                        int e = currentTime <= i2 ? 0 : hd9.e(Math.max(0, i2 - currentTime), 86400.0f, 1);
                        c85 c85Var = new c85();
                        c85Var.a = uo6.M0(2131749780, null);
                        c85Var.c = true;
                        c85Var.d = e;
                        c85Var.e = new ei(this, currentTime, i2, e, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        e85 e85Var = new e85(context2, i4, false, km0.a(i4).b(), null, c85Var, this.K0);
                        e85[] e85VarArr = {e85Var};
                        e85Var.show();
                        return;
                    }
                }
                qh7 qh7Var3 = this.E2;
                if (qh7Var3 == null || (message = qh7Var3.k) == null) {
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
                        c85 c85Var2 = new c85();
                        c85Var2.a = uo6.M0(2131749780, null);
                        c85Var2.c = true;
                        c85Var2.d = e;
                        c85Var2.e = new ei(this, currentTime2, i2, e, e85VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        e85 e85Var2 = new e85(context22, i42, false, km0.a(i42).b(), null, c85Var2, this.K0);
                        e85[] e85VarArr2 = {e85Var2};
                        e85Var2.show();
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
        qh7 qh7Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (qh7Var != null) {
            TLRPC.MessageAction messageAction = qh7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!qh7Var.a4() || ((qh7.E0(this.E2.k) > yuc.h(this.a).e() ? 1 : (qh7.E0(this.E2.k) == yuc.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && G1(this.a, im3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) cq7.w1(this.a).r4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                int g = ((int) cq7.w1(this.a).r4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
    public final void b2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, cxc cxcVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder W2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
            str = lvc.l(b2);
            chat = b2;
        } else {
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
                chat = O0;
            } else {
                str = O0.title;
                chat = O0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new ocb(getContext(), A1, chat), eff.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        f8c.X(textView, d7c.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            W2 = spannableStringBuilder;
        } else {
            W2 = cn.W2(j2 > 0 ? uo6.K("Gift2TransferPriceText", (int) j2, ',', r1(), im3.s(j)) : uo6.a0(null, null, 2131749779, r1(), str));
        }
        textView.setText(W2);
        linearLayout.addView(textView, eff.t(-1, -2, 48, 24, 4, 24, 4));
        l2c l2cVar = new l2c(getContext(), this.K0);
        W0(l2cVar, zfb.i(A1.attributes, TL_stars.starGiftAttributeModel.class));
        W0(l2cVar, zfb.i(A1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        W0(l2cVar, zfb.i(A1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(A1.slug) && (A1.flags & 256) != 0) {
            yk0.h();
            l2cVar.g(uo6.M0(2131749251, null), y50.i("~", yk0.f(A1.value_currency, yk0.h().g(A1.value_currency), A1.value_amount, true)), null, null);
        }
        linearLayout.addView(l2cVar, eff.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? eib.b1(uo6.a0(null, null, 2131749786, Integer.valueOf((int) j2))) : uo6.M0(2131749787, null), new x92(cxcVar, (byte) 3));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        ef efVar = alertDialog$Builder.a;
        efVar.Y0 = z;
        efVar.show();
    }

    public final boolean c1() {
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || A1.crafted || b98.p(A1)) {
            return false;
        }
        if (cq7.w1(this.a).r4.B0.f) {
            TL_wallet.nftItem I2 = I2();
            c[] cVarArr = c.U;
            if (I2 != null) {
                TL_stars.StarGift starGift = I2.gift;
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                    return true;
                }
            }
        }
        if (!G1(this.a, im3.n(A1.owner_id))) {
            return false;
        }
        qh7 qh7Var = this.E2;
        if (qh7Var != null) {
            TLRPC.Message message = qh7Var.k;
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

    public final void c2(long j, cxc cxcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            qh7 qh7Var = this.E2;
            if (qh7Var == null || (message = qh7Var.k) == null) {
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
        b2(j, j2, null, true, cxcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d1() {
        if (this.g3 == null && t1() != null) {
            qh7 qh7Var = this.E2;
            if (qh7Var != null) {
                TLRPC.Message message = qh7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean a4 = qh7Var.a4();
                            boolean z = qh7.E0(this.E2.k) == yuc.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return G1(this.a, im3.n(peer));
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
        ss5 ss5Var = this.C3;
        if (ss5Var != null) {
            ss5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 != null || (t1 = t1()) == null) {
            return;
        }
        qh7 qh7Var = this.E2;
        long j4 = this.R1;
        if (qh7Var != null) {
            TLRPC.MessageAction messageAction = qh7Var.k.action;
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
            z4 = tL_messageActionStarGift.prepaid_upgrade ? im3.n(tL_messageActionStarGift.from_id) != this.E2.d1() : tL_messageActionStarGift.upgrade_separate;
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
            textView.setText(uo6.M0(z3 ? 2131750278 : 2131750279, null));
        } else if (z2) {
            textView.setText(uo6.M0(2131750276, null));
        } else {
            textView.setText(uo6.M0(2131750277, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        dl2 dl2Var = this.t2;
        dl2Var.a(z5, false);
        if (this.s3 == null) {
            zfb.v(this.a, false).H(j2, new x9b(this, (byte) 2));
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
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = dl2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = t1;
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = cq7.w1(this.a).n1(j4);
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = rz0.u(this.K0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new mbb(this, (byte) 0));
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.M3;
        jdb jdbVar = this.Z1;
        if (i != i3) {
            if (i == v28.i4) {
                jdbVar.setInWallet(this.j3 == null && this.g3 == null && B2(A1()));
                return;
            }
            return;
        }
        if (this.D2 == ((qfb) objArr[1])) {
            mcb mcbVar = jdbVar.Q;
            if (mcbVar == null || !mcbVar.m0) {
                G2();
            }
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        xt9 xt9Var = this.X2;
        if (xt9Var != null) {
            xt9Var.b();
            this.X2 = null;
        }
        u51.h(this.c);
        zcb zcbVar = this.M2;
        if (zcbVar != null) {
            zcbVar.a();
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
            boolean z = (this.g3 == null && !E1(A1()) && ((A1 = A1()) == null || (peer = A1.host_id) == null || im3.n(peer) != yuc.h(this.a).e())) ? false : true;
            HashMap hashMap = j88.a;
            if (A12 != null && !TextUtils.isEmpty(A12.gift_address) && !TextUtils.isEmpty(A12.owner_address) && !TextUtils.isEmpty(A12.slug) && !z && A12.offer_min_amount > 0 && (((arrayList = A12.resell_amount) == null || arrayList.isEmpty()) && cq7.w1(i).r4.B0.f)) {
                long n = im3.n(A12.owner_id);
                if ((n == 0 || n != yuc.h(i).e()) && (TextUtils.isEmpty(A12.owner_address) || (A = c.F(i).A()) == null || !c.b(A12.owner_address, A))) {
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
        qh7 qh7Var = this.E2;
        if (qh7Var != null) {
            TLRPC.MessageAction messageAction = qh7Var.k.action;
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
                zcb zcbVar = this.M2;
                jdb jdbVar = this.Z1;
                if (zcbVar == null) {
                    zcbVar = new zcb(jdbVar);
                    this.M2 = zcbVar;
                }
                ArrayList arrayList = this.s3;
                jdb jdbVar2 = zcbVar.a;
                ArrayList arrayList2 = zcbVar.g;
                ArrayList arrayList3 = zcbVar.f;
                ArrayList arrayList4 = zcbVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((xcb) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = zfb.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    xcb xcbVar = new xcb(jdbVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (jdbVar2.isAttachedToWindow() && xcbVar.c) {
                        xcbVar.d.H();
                    }
                    arrayList4.add(xcbVar);
                }
                ArrayList j4 = zfb.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new wcb((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = zfb.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new ycb((TL_stars.starGiftAttributePattern) obj4));
                }
                jdbVar.setPreviewingAttributes(this.s3);
                long j6 = this.R1;
                if (z) {
                    z2 = true;
                    jdbVar.i(1, uo6.M0(2131749939, null), uo6.a0(null, null, 2131749940, im3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    jdbVar.i(1, uo6.M0(2131749717, null), uo6.M0(2131749718, null), null);
                }
                d81 d81Var = this.e2;
                d81Var.setFilled(z2);
                d81Var.g(null, z2);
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
                        this.j2.setText(cn.I2(cn.R2("**" + uo6.M0(2131749736, null) + "**", -1, 0, new u9b(this, (byte) 4), null), false, cn.M(0.6666667f), cn.M(0.66f)));
                    }
                    F2();
                    nr2[] nr2VarArr = this.x3;
                    if (z) {
                        d81Var.i(eib.c1(uo6.a0(null, null, 2131749944, Long.valueOf(j2)), 1.13f, nr2VarArr), true, true);
                    } else {
                        d81Var.i(eib.c1(uo6.a0(null, null, 2131749743, Long.valueOf(j2)), 1.13f, nr2VarArr), true, true);
                    }
                } else {
                    d81Var.i(uo6.M0(2131751740, null), true, true);
                }
                d81Var.setOnClickListener(new r9b(this, (byte) 14));
                View view = this.r2;
                ec[] ecVarArr = this.q2;
                LinearLayout linearLayout = this.s2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    ec ecVar = ecVarArr[0];
                    String M03 = uo6.M0(2131749731, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = uo6.a0(null, null, 2131749943, im3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = uo6.M0(2131749733, null);
                    }
                    ecVar.a(R.drawable.menu_feature_unique, M03, M0);
                    ec ecVar2 = ecVarArr[i];
                    String M04 = uo6.M0(2131749728, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = im3.r(this.a, j6);
                        M02 = uo6.a0(null, null, 2131749942, objArr);
                    } else {
                        M02 = uo6.M0(2131749730, null);
                    }
                    ecVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ecVarArr[b].a(R.drawable.menu_feature_tradable, uo6.M0(2131749725, null), z ? uo6.a0(null, null, 2131749941, im3.r(this.a, j6)) : uo6.M0(2131749727, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ecVarArr[0].a(R.drawable.menu_feature_unique, uo6.M0(2131749731, null), uo6.M0(2131749234, null));
                    ecVarArr[1].a(R.drawable.menu_feature_tradable, uo6.M0(2131749725, null), uo6.M0(2131749232, null));
                    ecVarArr[2].a(R.drawable.menu_wear, uo6.M0(2131749229, null), uo6.M0(2131749230, null));
                }
                cn.g3(new w9b(this, j2, b));
            }
        }
    }

    public final boolean f1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || TextUtils.isEmpty(A1.slug)) {
            return false;
        }
        if (this.g3 == null && !H1(A1) && !E1(A1) && (!b98.B(A1) || !F1(this.a, im3.n(A1.owner_id)))) {
            return false;
        }
        ht htVar = cq7.w1(this.a).r4;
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
        c85 c85Var = new c85();
        c85Var.a = uo6.M0(2131749780, null);
        c85Var.b = true;
        c85Var.e = new ibb(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        e85 e85Var = new e85(context, i, false, km0.a(i).b(), null, c85Var, this.K0);
        e85[] e85VarArr = {e85Var};
        e85Var.show();
    }

    public final boolean g1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        return (!this.g2 || !this.H2 || this.G2 == null || A1 == null || A1.resell_amount == null || z1() != yuc.h(this.a).e() || D1(this.a, A1) || H1(A1)) ? false : true;
    }

    public final void g2(ArrayList arrayList, int i, z08 z08Var) {
        if (i >= arrayList.size()) {
            return;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i);
        qt2 qt2Var = new qt2((h01) this, (Object) arrayList, i, (Object) z08Var, (byte) 8);
        z08 z08Var2 = new z08((Object) this, (Object) tL_starGiftUnique, (Object) z08Var, (byte) 13);
        int i2 = this.a;
        c F = c.F(i2);
        long e = yuc.h(i2).e();
        xab xabVar = new xab((Object) qt2Var, (Object) z08Var2, (byte) 2);
        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
        tLMethod_payments_depositStarGift.peer = cq7.w1(i2).n1(e);
        tLMethod_payments_depositStarGift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_payments_depositStarGift, new oc((byte) 0), new rg5(this, xabVar, F, i2, e, tL_starGiftUnique, qt2Var, z08Var2));
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = uo6.M0(2131750144, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131750145, null);
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            alertDialog$Builder.j(uo6.M0(2131747370, null), new jbb(this, A1, (byte) 1));
        }
        k09.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void i1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, j31 j31Var, e85 e85Var) {
        TL_wallet.nftItem I2 = I2();
        TL_stars.TL_starGiftUnique A1 = A1();
        if (I2 == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.g3 != null;
        String r1 = r1();
        j31Var.d();
        vab vabVar = new vab(this, j2, j31Var, j, A1, I2, e85Var, z, r1);
        if (stargiftdepositpayload != null) {
            vabVar.a(stargiftdepositpayload);
            return;
        }
        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
        tLMethod_payments_depositStarGift.peer = cq7.w1(this.a).n1(j);
        tLMethod_payments_depositStarGift.slug = A1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_payments_depositStarGift, new oc(b), new ix0((Object) this, (Object) j31Var, (Object) e85Var, (Object) vabVar, (byte) 16));
    }

    public final SpannableStringBuilder i2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = im3.q(cq7.w1(this.a).f2(im3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return cn.R2(uo6.a0(null, null, 2131749920, y50.i("@", q)), -1, 0, new pab(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    @Override // h01, vi0
    public b61 j() {
        return new b61(this.m2, this.K0);
    }

    public final void j1(long j, cxc cxcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift t1 = t1();
        if (t1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                qh7 qh7Var = this.E2;
                if (qh7Var == null || (message = qh7Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = im3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.R1;
            }
            long j3 = n;
            if (j2 <= 0) {
                TLMethod_payments_transferStarGift tLMethod_payments_transferStarGift = new TLMethod_payments_transferStarGift();
                tLMethod_payments_transferStarGift.stargift = t1;
                tLMethod_payments_transferStarGift.to_id = cq7.w1(this.a).n1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_transferStarGift, new n27(this, cxcVar, j, j3, (byte) 2));
                return;
            }
            zfb v = zfb.v(this.a, false);
            if (!v.e) {
                v.o(new th9((Object) this, (Object) v, j, (Object) cxcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = t1;
            tL_inputInvoiceStarGiftTransfer.to_id = cq7.w1(this.a).n1(j);
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = rz0.u(this.K0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new km5(this, tL_inputInvoiceStarGiftTransfer, j, j3, cxcVar));
        }
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return i2(starGift.released_by);
    }

    @Override // h01
    public final void k0() {
        ss5 ss5Var = this.C3;
        if (ss5Var != null) {
            ss5Var.f(true);
            this.C3 = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k1() {
        TL_stars.InputSavedStarGift t1;
        long j;
        d81 d81Var = this.e2;
        if (d81Var.U || (t1 = t1()) == null) {
            return;
        }
        qh7 qh7Var = this.E2;
        String str = null;
        long j2 = 0;
        if (qh7Var != null) {
            TLRPC.MessageAction messageAction = qh7Var.k.action;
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
            d81Var.setLoading(true);
            dl2 dl2Var = this.t2;
            if (j > 0) {
                TLMethod_payments_upgradeStarGift tLMethod_payments_upgradeStarGift = new TLMethod_payments_upgradeStarGift();
                tLMethod_payments_upgradeStarGift.keep_original_details = dl2Var.a.q;
                tLMethod_payments_upgradeStarGift.stargift = t1;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_upgradeStarGift, new g3b(this, t1, (byte) 3));
                return;
            }
            int i = 0;
            Object[] objArr = 0;
            zfb v = zfb.v(this.a, false);
            if (!v.e) {
                v.o(new xab((Object) this, (Object) v, (byte) (objArr == true ? 1 : 0)));
                return;
            }
            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
            tLMethod_payments_sendStarsForm.form_id = this.w3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = dl2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = t1;
                tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = cq7.w1(this.a).n1(this.R1);
                tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = this.w3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new aw0((Object) this, (Object) str, (Object) t1, j2, (byte) 5));
        }
    }

    @Override // h01
    public final void l0() {
        super.l0();
        try {
            H(d7c.b5);
            jdb jdbVar = this.Z1;
            if (jdbVar != null) {
                jdbVar.l();
            }
            nr2 nr2Var = this.e3;
            if (nr2Var != null) {
                Drawable drawable = nr2Var.c;
                if (drawable instanceof kdb) {
                    ((kdb) drawable).d.setColor(d7c.u0(d7c.xi, this.K0));
                    d81 d81Var = this.e2;
                    if (d81Var != null) {
                        d81Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:323:0x0360, code lost:
    
        if (G1(r53.a, im3.n(r3)) != false) goto L159;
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
        r2 = uo6.a0(null, null, 2131750043, r35);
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
    
        r2 = uo6.a0(null, null, 2131750021, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x03e4, code lost:
    
        if (r23 == false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x03e6, code lost:
    
        r2 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x03eb, code lost:
    
        r2 = uo6.K(r2, (int) r10, ',', r35);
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
    
        r2 = uo6.H(',', r2, (int) r10);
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
    /* JADX WARN: Type inference failed for: r14v5, types: [k2c[], nr2[], z71[]] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l2(qh7 qh7Var, rfb rfbVar) {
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
        l2c l2cVar;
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
        zcb zcbVar;
        boolean z14;
        String str5;
        String str6;
        boolean z15;
        float f;
        String M05;
        tj6 tj6Var;
        int i7;
        int i8;
        TLObject f2;
        boolean z16;
        boolean z17;
        zcb zcbVar2;
        TL_stars.InputSavedStarGift t1;
        if (qh7Var == null || qh7Var.k == null) {
            return;
        }
        boolean z18 = false;
        this.B2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities3 = null;
        this.C2 = null;
        this.E2 = qh7Var;
        this.D2 = rfbVar;
        this.Y1.set(qh7Var);
        long e = yuc.h(this.a).e();
        boolean z19 = qh7.E0(qh7Var.k) == e;
        TLRPC.MessageAction messageAction = qh7Var.k.action;
        boolean z20 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        jdb jdbVar = this.Z1;
        d81 d81Var = this.e2;
        if (!z20) {
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return;
            }
            if (!(((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift instanceof TL_stars.TL_starGift)) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique) {
                    if (tL_messageActionStarGiftUnique.name_hidden) {
                        f2 = null;
                    } else {
                        cq7 w1 = cq7.w1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        f2 = w1.f2(peer4 != null ? im3.n(peer4) : qh7Var.d1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z21 = tL_messageActionStarGiftUnique.refunded;
                    o2(tL_starGiftUnique, z21, f2, tL_messageActionStarGiftUnique.message);
                    z12 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift4 = tL_messageActionStarGiftUnique.gift;
                    boolean z22 = (tL_messageActionStarGiftUnique.upgrade ^ true) == qh7Var.a4();
                    if (qh7.E0(qh7Var.k) == e) {
                        z22 = false;
                    }
                    if (!this.K2 && !this.L2 && this.E2 != null && (t1 = t1()) != null) {
                        this.K2 = true;
                        zfb.v(this.a, false).J(t1, new x9b(this, b));
                    }
                    if (this.N2 || (zcbVar2 = this.M2) == null || !zcbVar2.o || (r5 = zcbVar2.l) == null) {
                        z16 = z22;
                        z17 = z21;
                    } else {
                        z16 = z22;
                        if (starGift4 != null) {
                            z17 = z21;
                        } else {
                            z17 = z21;
                        }
                        zcbVar2.a();
                        this.M2 = null;
                        jdbVar.b.setAlpha(1.0f);
                        jdbVar.c.setAlpha(0.0f);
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
                        d81Var.setFilled(z9);
                        d81Var.i(uo6.M0(2131749660, str3), false, z9);
                        d81Var.setOnClickListener(new r9b(this, (byte) 21));
                    }
                    if (starGift2 != null) {
                        str5 = null;
                        str6 = null;
                    } else {
                        str5 = starGift2.owner_address;
                        str6 = starGift2.gift_address;
                    }
                    z15 = starGift2 == null && starGift2.host_id != null;
                    tj6 tj6Var2 = this.b2;
                    if (z11) {
                        f = 0.66f;
                        if (z15 && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                            tj6Var2.setVisibility(0);
                            tj6Var2.setText(cn.I2(cn.R2(uo6.M0(2131750059, null), -1, 0, new pab(this, str6, (byte) 2), null), true, cn.M(2.6666667f), cn.M(0.66f)));
                            f8c.X(tj6Var2, d7c.k5, this.K0);
                        } else if (TextUtils.isEmpty(str5) && TextUtils.isEmpty(str6) && z18 && !z14) {
                            tj6Var2.setVisibility(0);
                            if (z13) {
                                M05 = uo6.a0(null, null, (tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) ? 2131749965 : 2131749964, im3.s(qh7.E0(qh7Var.k)));
                            } else {
                                M05 = uo6.M0((tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) ? 2131750058 : 2131750057, null);
                            }
                            tj6Var2.setText(M05);
                            f8c.X(tj6Var2, d7c.k5, this.K0);
                        } else {
                            tj6Var2.setVisibility(8);
                        }
                    } else {
                        f = 0.66f;
                        tj6Var2.setVisibility(0);
                        tj6Var2.setText(uo6.M0(2131749922, null));
                        f8c.X(tj6Var2, d7c.k7, this.K0);
                    }
                    tj6Var = this.d2;
                    if (z15 && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                        tj6Var.setVisibility(0);
                        tj6Var.setText(cn.I2(cn.R2(uo6.M0(2131750059, null), -1, 0, new pab(this, str6, (byte) 3), null), true, cn.M(2.6666667f), cn.M(f)));
                    } else if (z3 && !z11 && starGift2 != null && F1(this.a, p1()) && peer3 == null) {
                        tj6Var.setVisibility(0);
                        byte b2 = 13;
                        if (p1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z12) {
                                i7 = 0;
                                i8 = 2131749932;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i7 = 0;
                                spannableStringBuilder.setSpan(new nr2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i8 = 2131749935;
                            }
                            spannableStringBuilder.append((CharSequence) cn.R2(uo6.M0(i8, null), -1, i7, new u9b(this, b2), null));
                            tj6Var.setText(cn.I2(spannableStringBuilder, true, cn.M(2.6666667f), cn.M(f)));
                        } else {
                            tj6Var.setText(cn.I2(cn.R2(uo6.M0(z12 ? 2131750131 : 2131750132, null), -1, 0, new u9b(this, b2), null), true, cn.M(2.6666667f), cn.M(f)));
                        }
                    } else {
                        tj6Var.setVisibility(8);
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
        if (!this.N2 && (zcbVar = this.M2) != null && zcbVar.o && zcbVar.l != null) {
            zcbVar.a();
            this.M2 = null;
            jdbVar.b.setVisibility(0);
            jdbVar.c.setVisibility(4);
        }
        boolean a4 = z19 ? false : qh7Var.a4();
        TLRPC.Message message = qh7Var.k;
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
        String s = im3.s(j5);
        boolean z30 = z19;
        boolean z31 = z6;
        boolean v = lvc.v(cq7.w1(this.a).b2(Long.valueOf(j5)));
        boolean z32 = peer != null && im3.n(peer) < 0;
        boolean I1 = I1(this.a, A1());
        u1();
        jdbVar.f(starGift, false, false, I1);
        jdbVar.setShowOptions(d1());
        if (z30) {
            if (i == 0 || starGift.title == null) {
                z7 = a4;
                tL_textWithEntities2 = tL_textWithEntities;
                str4 = null;
                M04 = uo6.M0(2131749806, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = a4;
                sb.append(starGift.title);
                sb.append(" #");
                tL_textWithEntities2 = tL_textWithEntities;
                M04 = jz6.l(i, ',', sb);
                str4 = null;
            }
            this.U2 = M04;
            CharSequence charSequence4 = str4;
            if (!z) {
                if (z4) {
                    charSequence4 = cn.W2(uo6.M0(2131749863, str4));
                } else if (j > 0) {
                    charSequence4 = cn.W2(uo6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = cn.W2(uo6.M0(2131749870, null));
                }
            }
            jdbVar.i(0, M04, charSequence4, j2(starGift));
        } else {
            z7 = a4;
            tL_textWithEntities2 = tL_textWithEntities;
            if (!z32 || this.B2) {
                if ((z7 || z4) && j2 > 0) {
                    String str7 = null;
                    String M06 = uo6.M0(z7 ? 2131749803 : 2131749807, null);
                    this.U2 = M06;
                    if (z) {
                        starGift2 = starGift;
                    } else if (z7) {
                        starGift2 = starGift;
                        i2 = 0;
                        str7 = uo6.a0(null, null, 2131750027, s);
                        jdbVar.i(i2, M06, str7, j2(starGift2));
                    } else {
                        starGift2 = starGift;
                        str7 = uo6.M0(2131750026, null);
                    }
                    i2 = 0;
                    jdbVar.i(i2, M06, str7, j2(starGift2));
                } else {
                    starGift2 = starGift;
                    if (i == 0 || starGift2.title == null) {
                        M0 = uo6.M0(z7 ? 2131749803 : 2131749807, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift2.title);
                        sb2.append(" #");
                        M0 = jz6.l(i, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z) {
                        concat = null;
                        i3 = 0;
                    } else {
                        if (!v && t1() != null) {
                            qh7 qh7Var2 = this.E2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (qh7Var2 != null) {
                                TLRPC.MessageAction messageAction3 = qh7Var2.k.action;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z33 = tL_messageActionStarGift2.peer != null;
                                    qh7Var2.a4();
                                    qh7.E0(this.E2.k);
                                    yuc.h(this.a).e();
                                    boolean z34 = z33;
                                    int g = ((int) cq7.w1(this.a).r4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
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
                                    int g2 = ((int) cq7.w1(this.a).r4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
                                charSequence = cn.H2(cn.T2(uo6.M0(2131749988, str2).replace(' ', (char) 160), new u9b(this, (byte) 10)), true);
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
                            M02 = uo6.a0(null, null, (!z4 || j2 <= 0) ? 2131750044 : 2131750043, s);
                        } else {
                            str2 = null;
                            M02 = uo6.M0(!z31 ? z32 ? 2131750051 : 2131750056 : z32 ? 2131750050 : 2131750055, null);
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
                    jdbVar.i(i3, M0, concat, j2(starGift2));
                }
                l2cVar = this.c2;
                l2cVar.removeAllViews();
                long n = peer2 == null ? im3.n(peer2) : z7 ? e : j5;
                if (peer == null) {
                    j5 = im3.n(peer);
                } else if (!z7) {
                    j5 = e;
                }
                TLRPC.User b22 = cq7.w1(this.a).b2(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = im3.n(peer3);
                    this.c2.n(uo6.M0(2131749802, null), this.a, n2, new w9b(this, n2, (byte) 5), null, z32 ? null : new w9b(this, n2, (byte) 6));
                    j3 = j;
                } else {
                    if (n != e || z5 || z32) {
                        j3 = j;
                        this.c2.n(uo6.M0(2131750071, null), this.a, n, new w9b(this, n, (byte) 7), (n == e || n == 2666000 || lvc.z(b22) || v || z32) ? null : uo6.M0(2131750162, null), z32 ? null : new w9b(this, n, (byte) 8));
                    } else {
                        j3 = j;
                    }
                    if (j5 != e || z32) {
                        this.c2.n(uo6.M0(2131749802, null), this.a, j5, new w9b(this, j5, (byte) 9), null, z32 ? null : new w9b(this, j5, (byte) 10));
                    }
                }
                l2cVar.h(i9, uo6.M0(2131744413, null));
                if (starGift2.stars > 0) {
                    String M07 = uo6.M0(2131749713, null);
                    String concat2 = "⭐️ ".concat(uo6.E(starGift2.stars + j2, ','));
                    if (!b1() || z) {
                        r14 = 0;
                        charSequence3 = "";
                    } else {
                        r14 = 0;
                        charSequence3 = a81.b(uo6.H(',', "Gift2ButtonSell", (int) j3), new u9b(this, (byte) 14), this.K0, null);
                    }
                    l2cVar.g(M07, eib.j1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r14), r14, r14);
                }
                if (starGift2.limited && !z) {
                    eib.K0(l2cVar, this.a, starGift2, this.K0);
                }
                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text) && !z) {
                    l2cVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
                }
                if (z7 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    nr2 nr2Var = this.e3;
                    if (nr2Var == null) {
                        i6 = 0;
                        nr2Var = new nr2(0, new kdb(d81Var, d7c.u0(d7c.xi, this.K0)));
                        this.e3 = nr2Var;
                    } else {
                        i6 = 0;
                    }
                    spannableStringBuilder2.setSpan(nr2Var, i6, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M03 = uo6.M0(2131749741, null);
                    } else {
                        charSequence2 = null;
                        M03 = uo6.M0(2131749740, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M03);
                    d81Var.setFilled(true);
                    d81Var.i(spannableStringBuilder2, !this.f3, true);
                    d81Var.g(charSequence2, !this.f3);
                    d81Var.setOnClickListener(new r9b(this, (byte) 22));
                } else {
                    if (this.o2 || this.T1 == null || this.D2 == null || v1() < 0 || this.D2.b(v1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str3 = null;
                            z9 = true;
                            d81Var.setFilled(true);
                            d81Var.i(uo6.M0(2131747396, null), !this.f3, true);
                            d81Var.g(null, !this.f3);
                            d81Var.setOnClickListener(new r9b(this, (byte) 19));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            nr2 nr2Var2 = this.e3;
                            if (nr2Var2 == null) {
                                i5 = 0;
                                nr2Var2 = new nr2(0, new kdb(d81Var, d7c.u0(d7c.xi, this.K0)));
                                this.e3 = nr2Var2;
                            } else {
                                i5 = 0;
                            }
                            z9 = true;
                            spannableStringBuilder3.setSpan(nr2Var2, i5, 1, 33);
                            str3 = null;
                            spannableStringBuilder3.append((CharSequence) uo6.M0(2131750069, null));
                            d81Var.setFilled(true);
                            d81Var.i(spannableStringBuilder3, !this.f3, true);
                            d81Var.g(null, !this.f3);
                            d81Var.setOnClickListener(new r9b(this, (byte) 18));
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
                        tj6 tj6Var22 = this.b2;
                        if (z11) {
                        }
                        tj6Var = this.d2;
                        if (z15) {
                        }
                        if (z3) {
                        }
                        tj6Var.setVisibility(8);
                        if (this.f3) {
                        }
                        this.n1.setTitle(this.U2);
                        G2();
                    }
                    d81Var.setFilled(false);
                    int b4 = this.D2.b(v1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) uo6.M0(2131749721, null));
                    Object obj = this.D2.get(b4);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                        z10 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z10 = true;
                        spannableStringBuilder4.setSpan(new co(document, d81Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    d81Var.i(spannableStringBuilder4, this.f3 ^ z10, z10);
                    d81Var.g(null, this.f3 ^ z10);
                    d81Var.setOnClickListener(new t9b(this, b4, b3));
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
                tj6 tj6Var222 = this.b2;
                if (z11) {
                }
                tj6Var = this.d2;
                if (z15) {
                }
                if (z3) {
                }
                tj6Var.setVisibility(8);
                if (this.f3) {
                }
                this.n1.setTitle(this.U2);
                G2();
            }
            jdbVar.i(0, uo6.M0(2131749808, null), null, j2(starGift));
        }
        starGift2 = starGift;
        l2cVar = this.c2;
        l2cVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User b222 = cq7.w1(this.a).b2(Long.valueOf(n));
        if (peer3 == null) {
        }
        l2cVar.h(i9, uo6.M0(2131744413, null));
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            eib.K0(l2cVar, this.a, starGift2, this.K0);
        }
        if (tL_textWithEntities2 != null) {
            l2cVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
        }
        if (z7) {
        }
        if (this.o2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str3 = null;
        z9 = true;
        d81Var.setFilled(true);
        d81Var.i(uo6.M0(2131747396, null), !this.f3, true);
        d81Var.g(null, !this.f3);
        d81Var.setOnClickListener(new r9b(this, (byte) 19));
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
        tj6 tj6Var2222 = this.b2;
        if (z11) {
        }
        tj6Var = this.d2;
        if (z15) {
        }
        if (z3) {
        }
        tj6Var.setVisibility(8);
        if (this.f3) {
        }
        this.n1.setTitle(this.U2);
        G2();
    }

    public final void m2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, rfb rfbVar) {
        float f;
        zcb zcbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.F2 = str;
        this.G2 = tL_starGiftUnique;
        this.D2 = rfbVar;
        byte b = 1;
        byte b2 = 0;
        this.H2 = (this.j3 != null || tL_starGiftUnique.resell_amount == null || F1(this.a, im3.n(tL_starGiftUnique.owner_id)) || D1(this.a, tL_starGiftUnique) || H1(tL_starGiftUnique)) ? false : true;
        if (!this.N2 && (zcbVar = this.M2) != null && zcbVar.o && (tL_starGiftUnique2 = zcbVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            zcbVar.a();
            this.M2 = null;
            jdb jdbVar = this.Z1;
            jdbVar.b.setAlpha(1.0f);
            jdbVar.c.setAlpha(0.0f);
        }
        this.Y1.b(this.a, this.C2);
        o2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.j3;
        tj6 tj6Var = this.b2;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            tj6Var.setVisibility(8);
        } else {
            f = 0.66f;
            tj6Var.setText(cn.I2(cn.R2(uo6.M0(2131750059, null), -1, 0, new pab(this, str3, b2), null), true, cn.M(2.6666667f), cn.M(0.66f)));
            tj6Var.setVisibility(0);
            f8c.X(tj6Var, d7c.k5, this.K0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        tj6 tj6Var2 = this.d2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            tj6Var2.setVisibility(8);
        } else {
            tj6Var2.setText(cn.I2(cn.R2(uo6.M0(2131750059, null), -1, 0, new pab(this, str3, b), null), true, cn.M(2.6666667f), cn.M(f)));
            tj6Var2.setVisibility(0);
        }
        H2();
        if (this.H2) {
            p2(tL_starGiftUnique);
            this.e2.setOnClickListener(new r9b(this, (byte) 17));
        }
        boolean g1 = g1();
        d81 d81Var = this.f2;
        if ((d81Var.getVisibility() == 0) != g1) {
            d81Var.setVisibility(g1 ? 0 : 8);
            vbb vbbVar = this.a2;
            vbbVar.setPadding(vbbVar.getPaddingLeft(), vbbVar.getPaddingTop(), vbbVar.getPaddingRight(), cn.M(g1 ? 124.0f : 68.0f));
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
    /* JADX WARN: Type inference failed for: r13v28, types: [k2c[], nr2[], z71[]] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, l2c] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [h01, j11, ndb] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, d81] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n2(TL_stars.SavedStarGift savedStarGift, rfb rfbVar) {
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
        zcb zcbVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.R1;
        this.B2 = F1(i6, j2);
        this.C2 = savedStarGift;
        this.D2 = rfbVar;
        this.E2 = null;
        boolean z6 = this.N2;
        jdb jdbVar = this.Z1;
        if (!z6 && (zcbVar = this.M2) != null && zcbVar.o && zcbVar.l != null) {
            zcbVar.a();
            this.M2 = null;
            jdbVar.b.setVisibility(0);
            jdbVar.c.setVisibility(4);
        }
        this.Y1.b(this.a, savedStarGift);
        String s = im3.s(j2);
        long n = im3.n(savedStarGift.from_id);
        boolean v = lvc.v(cq7.w1(this.a).b2(Long.valueOf(n)));
        int g = ((int) cq7.w1(this.a).r4.K3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = yuc.h(this.a).e();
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
            o2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? cq7.w1(this.a).f2(im3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.B2 && e == n && i7 >= 0;
            boolean I1 = I1(this.a, A1());
            u1();
            jdbVar.f(starGift5, false, false, I1);
            jdbVar.setShowOptions(d1());
            ?? r2 = this.c2;
            r2.removeAllViews();
            ?? r34 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = uo6.M0(2131749806, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = jz6.l(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.U2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = cn.W2(uo6.M0(2131749863, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? cn.W2(uo6.H(',', "Gift2SelfInfoConvert", (int) j3)) : cn.W2(uo6.M0(2131749870, null));
                    }
                }
                jdbVar.i(0, M03, charSequence3, j2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.B2) {
                    boolean z10 = this.B2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = uo6.M0(z10 ? 2131749807 : 2131749808, null);
                            this.U2 = M04;
                            jdbVar.i(0, M04, z8 ? null : this.B2 ? uo6.M0(2131750026, null) : null, j2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.c2.n(uo6.M0(2131750071, null), this.a, n, new w9b(this, n, (byte) 11), (n != j || n == 2666000 || v || lvc.z(cq7.w1(this.a).b2(Long.valueOf(n))) || z7) ? null : uo6.M0(2131750162, null), new w9b(this, n, (byte) 12));
                            }
                            r2.g(uo6.M0(2131744413, null), uo6.a0(null, null, 2131742129, uo6.D0().r0().format(new Date(savedStarGift.date * 1000)), uo6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = uo6.M0(2131749713, null);
                            String concat = "⭐️ ".concat(uo6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (b1() || z8) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = a81.b(uo6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new u9b(this, (byte) 14), this.K0, null);
                            }
                            r2.g(M05, eib.j1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                eib.K0(r2, this.a, starGift2, this.K0);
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
                                nr2 nr2Var = this.e3;
                                if (nr2Var == null) {
                                    i5 = 0;
                                    nr2Var = new nr2(0, new kdb(r7, d7c.u0(d7c.xi, this.K0)));
                                    this.e3 = nr2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(nr2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = uo6.M0(2131749741, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = uo6.M0(2131749740, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.f3, true);
                                r7.g(charSequence2, !this.f3);
                                r7.setOnClickListener(new gbb(this, (byte) 5));
                            } else if (!this.o2 && z2 && this.T1 != null && this.D2 != null && v1() >= 0 && this.D2.b(v1()) >= 0) {
                                r7.setFilled(false);
                                int b = this.D2.b(v1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) uo6.M0(2131749721, null));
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
                                r7.setOnClickListener(new t9b(this, b, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(uo6.M0(2131747396, null), !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new gbb(this, (byte) 7));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                nr2 nr2Var2 = this.e3;
                                if (nr2Var2 == null) {
                                    i4 = 0;
                                    nr2Var2 = new nr2(0, new kdb(r7, d7c.u0(d7c.xi, this.K0)));
                                    this.e3 = nr2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(nr2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) uo6.M0(2131750069, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new gbb(this, (byte) 6));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = uo6.M0(z10 ? 2131749807 : 2131749808, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = jz6.l(savedStarGift.gift_num, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z8 || !this.B2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && b1()) {
                            if (this.B2) {
                                a0 = uo6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = uo6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.B2) {
                            if (savedStarGift.unsaved) {
                                i3 = z7 ? 2131750051 : 2131750056;
                                str = null;
                            } else {
                                str = null;
                                i3 = z7 ? 2131750050 : 2131750055;
                            }
                            a0 = uo6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = uo6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750044 : 2131750043, s);
                        }
                        SpannableStringBuilder W2 = cn.W2(a0);
                        if (v || !b1()) {
                            z = true;
                            spannableStringBuilder = r34;
                        } else {
                            z = true;
                            spannableStringBuilder = cn.H2(cn.T2(uo6.M0(2131749988, str).replace(' ', (char) 160), new hbb(this, (byte) 4)), true);
                        }
                        boolean z11 = z;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = W2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[2] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    jdbVar.i(i2, M0, charSequence, j2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.c2.n(uo6.M0(2131750071, null), this.a, n, new w9b(this, n, (byte) 11), (n != j || n == 2666000 || v || lvc.z(cq7.w1(this.a).b2(Long.valueOf(n))) || z7) ? null : uo6.M0(2131750162, null), new w9b(this, n, (byte) 12));
                    r2.g(uo6.M0(2131744413, null), uo6.a0(null, null, 2131742129, uo6.D0().r0().format(new Date(savedStarGift.date * 1000)), uo6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = uo6.M0(2131749713, null);
                    String concat2 = "⭐️ ".concat(uo6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (b1()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, eib.j1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        eib.K0(r2, this.a, starGift2, this.K0);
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
                    r7.i(uo6.M0(2131747396, null), !this.f3, true);
                    r7.g(null, !this.f3);
                    r7.setOnClickListener(new gbb(this, (byte) 7));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = uo6.M0(2131749808, null);
                    this.U2 = M06;
                    jdbVar.i(0, M06, null, i2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.c2.n(uo6.M0(2131750071, null), this.a, n, new w9b(this, n, (byte) 11), (n != j || n == 2666000 || v || lvc.z(cq7.w1(this.a).b2(Long.valueOf(n))) || z7) ? null : uo6.M0(2131750162, null), new w9b(this, n, (byte) 12));
            r2.g(uo6.M0(2131744413, null), uo6.a0(null, null, 2131742129, uo6.D0().r0().format(new Date(savedStarGift.date * 1000)), uo6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = uo6.M0(2131749713, null);
            String concat22 = "⭐️ ".concat(uo6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (b1()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, eib.j1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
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
            r7.i(uo6.M0(2131747396, null), !this.f3, true);
            r7.g(null, !this.f3);
            r7.setOnClickListener(new gbb(this, (byte) 7));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b2 = 8;
        tj6 tj6Var = this.b2;
        if (z12) {
            tj6Var.setVisibility(0);
            tj6Var.setText(uo6.M0(2131749922, null));
            f8c.X(tj6Var, d7c.k7, this.K0);
            f = 0.66f;
            f2 = 2.6666667f;
        } else if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            f2 = 2.6666667f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.B2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                tj6Var.setVisibility(0);
                tj6Var.setText(uo6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750058 : 2131750057, null));
                f8c.X(tj6Var, d7c.k5, this.K0);
            } else {
                tj6Var.setVisibility(8);
            }
        } else {
            f = 0.66f;
            f2 = 2.6666667f;
            tj6Var.setText(cn.I2(cn.R2(uo6.M0(2131750059, null), -1, 0, new pab(this, str3, (byte) 7), null), true, cn.M(2.6666667f), cn.M(0.66f)));
            tj6Var.setVisibility(0);
            f8c.X(tj6Var, d7c.k5, this.K0);
        }
        tj6 tj6Var2 = this.d2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r14 = 0;
            tj6Var2.setText(cn.I2(cn.R2(uo6.M0(2131750059, null), -1, 0, new pab(this, str3, b2), null), true, cn.M(f2), cn.M(f)));
            tj6Var2.setVisibility(0);
        } else if (this.B2 && F1(this.a, j2)) {
            byte b3 = 13;
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new nr2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) cn.R2(uo6.M0(!savedStarGift.unsaved ? 2131749932 : 2131749935, null), -1, 0, new u9b(this, b3), null));
                tj6Var2.setText(cn.I2(spannableStringBuilder5, true, cn.M(f2), cn.M(f)));
                z5 = false;
            } else {
                z5 = false;
                tj6Var2.setText(cn.I2(cn.R2(uo6.M0(!savedStarGift.unsaved ? 2131750131 : 2131750132, null), -1, 0, new u9b(this, b3), null), true, cn.M(f2), cn.M(f)));
            }
            tj6Var2.setVisibility(z5 ? 1 : 0);
            r14 = z5;
        } else {
            r14 = 0;
            tj6Var2.setVisibility(8);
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
    /* JADX WARN: Type inference failed for: r11v23, types: [java.lang.String, k2c[], z71[]] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32, types: [java.lang.String, k2c[], z71[]] */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v77 */
    /* JADX WARN: Type inference failed for: r13v79 */
    /* JADX WARN: Type inference failed for: r13v81 */
    /* JADX WARN: Type inference failed for: r13v82 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.String, k2c[], z71[]] */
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
        jdb jdbVar;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        final byte b;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        l2c l2cVar;
        byte b2;
        byte b3;
        ?? r14;
        ?? r13;
        l2c l2cVar2;
        String str;
        TL_stars.starGiftAttributeOriginalDetails stargiftattributeoriginaldetails;
        float f;
        jdb jdbVar2;
        Class cls;
        Class cls2;
        Class<TL_stars.starGiftAttributeBackdrop> cls3;
        zcb zcbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        zcb zcbVar2;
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
        qh7 qh7Var;
        l2c l2cVar3;
        l2c l2cVar4;
        final byte b4;
        int i4;
        TL_wallet.nftItem nftitem;
        String str3;
        TL_wallet.nftItem nftitem2;
        String str4;
        cfd cfdVar;
        zcb zcbVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = im3.n(tL_starGiftUnique.owner_id);
        long n2 = im3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.U2 = jz6.l(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.N2;
        jdb jdbVar3 = this.Z1;
        if (!z4 && (zcbVar3 = this.M2) != null && zcbVar3.o && (tL_starGiftUnique3 = zcbVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            zcbVar3.a();
            this.M2 = null;
            jdbVar3.b.setAlpha(1.0f);
            jdbVar3.c.setAlpha(0.0f);
        } else if (z4 && this.M2 == null) {
            this.M2 = new zcb(jdbVar3);
        }
        byte b5 = 0;
        boolean z5 = this.j3 == null;
        jdbVar3.setInWallet(z5 && this.g3 == null && B2(tL_starGiftUnique));
        TextPaint textPaint = jdbVar3.K;
        boolean z6 = z5 && G1(this.a, n);
        boolean z7 = z5 && G1(this.a, n2);
        boolean I1 = I1(this.a, A1());
        u1();
        jdbVar3.f(tL_starGiftUnique, z6, z7, I1);
        jdbVar3.setShowOptions(false);
        byte b6 = 10;
        byte b7 = 9;
        byte b8 = 8;
        byte b9 = 6;
        if (this.g3 != null) {
            if (this.i3 != null) {
                jdbVar3.j(new r9b(this, b5), this.h3 == null ? null : new r9b(this, b9), new r9b(this, b8), true);
                hcd hcdVar = this.i3;
                dfd dfdVar = hcdVar.b.s0;
                jdbVar3.setWalletCard((dfdVar == null || (nftitem2 = hcdVar.a) == null || (str4 = nftitem2.address) == null || (cfdVar = (cfd) dfdVar.f.get(str4)) == null || !cfdVar.b()) ? false : true);
            } else {
                jdbVar3.j(new r9b(this, b7), this.h3 == null ? null : new r9b(this, b6), new r9b(this, (byte) 11), tL_starGiftUnique.host_id != null);
            }
            gcd gcdVar = this.h3;
            if (gcdVar != null) {
                i4 = ((e) gcdVar.c).currentAccount;
                boolean G = dfd.G(i4, gcdVar.a.slug);
                gcd gcdVar2 = this.h3;
                dfd dfdVar2 = gcdVar2.c.s0;
                boolean z8 = (dfdVar2 == null || (nftitem = gcdVar2.b) == null || (str3 = nftitem.address) == null || !str3.equals(dfdVar2.T0)) ? false : true;
                cf9 cf9Var = jdbVar3.N;
                i = 8;
                cf9Var.a(R.drawable.filled_card_color, uo6.M0(z8 ? 2131742545 : 2131742551, null), false);
                cf9Var.setAlpha((G || z8) ? 1.0f : 0.5f);
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
                spannableStringBuilder.append((CharSequence) " ");
                length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) "#".concat(uo6.E(tL_starGiftUnique.num, ',')));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                Class<TL_stars.starGiftAttributeBackdrop> cls4 = TL_stars.starGiftAttributeBackdrop.class;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) zfb.i(tL_starGiftUnique.attributes, cls4);
                if (jdbVar3.S || stargiftattributebackdrop == null) {
                    jdbVar = jdbVar3;
                    spannableStringBuilder.setSpan(new nm((byte) 2, v28.T2, false), length, spannableStringBuilder.length(), 33);
                } else {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(stargiftattributebackdrop.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
                    jdbVar = jdbVar3;
                }
                wallettransaction = this.j3;
                if (wallettransaction != null || c98.c(wallettransaction) == null) {
                    wallettransaction2 = this.j3;
                    if (wallettransaction2 == null) {
                        charSequence = uo6.M0(wallettransaction2.incoming ? 2131742517 : 2131742516, null);
                    } else {
                        if (tLObject != null) {
                            b = 1;
                            charSequence2 = cn.W2(uo6.a0(null, null, 2131743331, im3.t(tLObject)));
                        } else {
                            b = 1;
                            if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                                charSequence = null;
                                if (tL_textWithEntities != null || textPaint == null) {
                                    spannable = null;
                                } else {
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                                    qh7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                                    spannable = qh7.O5(s24.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                                }
                                jdb jdbVar4 = jdbVar;
                                jdbVar4.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                                this.n3 = null;
                                l2c l2cVar5 = this.c2;
                                l2cVar5.removeAllViews();
                                if (z) {
                                    l2cVar = l2cVar5;
                                    b2 = b;
                                    b3 = 0;
                                } else {
                                    TLRPC.Peer peer = tL_starGiftUnique.host_id;
                                    String str5 = tL_starGiftUnique.owner_address;
                                    if (peer != null) {
                                        if (TextUtils.isEmpty(str5)) {
                                            l2cVar4 = l2cVar5;
                                            b4 = 0;
                                        } else {
                                            final String str6 = tL_starGiftUnique.owner_address;
                                            l2cVar4 = l2cVar5;
                                            b4 = 0;
                                            V0(l2cVar4, uo6.M0(2131750060, null), str6, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: v9b
                                                public final /* synthetic */ ndb b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    byte b10 = b4;
                                                    String str7 = str6;
                                                    ndb ndbVar = this.b;
                                                    switch (b10) {
                                                        case 0:
                                                            cn.g(str7);
                                                            ndbVar.j().Q(R.raw.copy, 36, uo6.M0(2131742646, null)).k(false);
                                                            break;
                                                        case 1:
                                                            cn.g(str7);
                                                            ndbVar.j().Q(R.raw.copy, 36, uo6.M0(2131742646, null)).k(false);
                                                            break;
                                                        default:
                                                            cn.g(str7);
                                                            ndbVar.j().Q(R.raw.copy, 36, uo6.M0(2131742646, null)).k(false);
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                        if (n2 != 0) {
                                            b3 = b4;
                                            this.n3 = ((i2c) this.c2.p(uo6.M0(2131750061, null), this.a, n2, new w9b(this, n2, b4)).getChildAt(b)).getChildAt(b3);
                                            r14 = 0;
                                            r13 = b;
                                            cls4 = cls4;
                                            l2cVar2 = l2cVar4;
                                        } else {
                                            b3 = b4;
                                            b2 = b;
                                            l2cVar = l2cVar4;
                                        }
                                    } else {
                                        b3 = 0;
                                        if (TextUtils.isEmpty(str5)) {
                                            l2c l2cVar6 = l2cVar5;
                                            if (n == 0) {
                                                l2cVar3 = l2cVar6;
                                                if (tL_starGiftUnique.owner_name != null) {
                                                    l2cVar6.g(uo6.M0(2131749963, null), tL_starGiftUnique.owner_name, null, null);
                                                    l2cVar3 = l2cVar6;
                                                }
                                            } else {
                                                byte b10 = b;
                                                r14 = 0;
                                                this.n3 = ((i2c) this.c2.p(uo6.M0(2131749963, null), this.a, n, new w9b(this, n, b)).getChildAt(b10 == true ? 1 : 0)).getChildAt(0);
                                                l2cVar2 = l2cVar6;
                                                r13 = b10;
                                            }
                                        } else {
                                            final String str7 = tL_starGiftUnique.owner_address;
                                            l2cVar3 = l2cVar5;
                                            V0(l2cVar5, uo6.M0(2131749963, null), str7, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: v9b
                                                public final /* synthetic */ ndb b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    byte b102 = b;
                                                    String str72 = str7;
                                                    ndb ndbVar = this.b;
                                                    switch (b102) {
                                                        case 0:
                                                            cn.g(str72);
                                                            ndbVar.j().Q(R.raw.copy, 36, uo6.M0(2131742646, null)).k(false);
                                                            break;
                                                        case 1:
                                                            cn.g(str72);
                                                            ndbVar.j().Q(R.raw.copy, 36, uo6.M0(2131742646, null)).k(false);
                                                            break;
                                                        default:
                                                            cn.g(str72);
                                                            ndbVar.j().Q(R.raw.copy, 36, uo6.M0(2131742646, null)).k(false);
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                        r14 = 0;
                                        r13 = b;
                                        l2cVar2 = l2cVar3;
                                    }
                                    X0(zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                                    X0(zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                                    X0(zfb.i(tL_starGiftUnique.attributes, cls4));
                                    String str8 = "+";
                                    if (!z) {
                                        if (this.E2 == null) {
                                            l2cVar2.g(uo6.M0(2131749931, r14), uo6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(uo6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                                        } else if (this.J2) {
                                            l2cVar2.g(uo6.M0(2131749931, r14), uo6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(uo6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                                        } else {
                                            TextView textView = (TextView) ((i2c) l2cVar2.g(uo6.M0(2131749931, r14), "", r14, r14).getChildAt(r13)).getChildAt(b3);
                                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                            do6 do6Var = new do6(textView, cn.M(90.0f), b3, this.K0);
                                            int i5 = d7c.A6;
                                            do6Var.a(d7c.q1(0.21f, d7c.u0(i5, this.K0)), d7c.q1(0.08f, d7c.u0(i5, this.K0)));
                                            spannableStringBuilder3.setSpan(do6Var, 0, r13, 33);
                                            textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                            if (!this.I2 && !this.J2 && (qh7Var = this.E2) != null) {
                                                this.I2 = r13;
                                                int i1 = qh7Var.i1();
                                                TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                                                tLMethod_messages_getMessages.id.add(cq7.l1(i1));
                                                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getMessages, new l52(this, i1, (byte) 5));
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
                                                        SpannableString spannableString2 = new SpannableString(uo6.a0(null, null, 2131749236, str8 + uo6.E(Math.abs(round), ' ') + "%"));
                                                        spannableString2.setSpan(new ForegroundColorSpan(d7c.u0(round > 0 ? d7c.dk : d7c.k7, this.K0)), 0, spannableString2.length(), 33);
                                                        str2 = spannableString2;
                                                        String M0 = uo6.M0(2131749251, null);
                                                        if (str2 == null) {
                                                            str2 = y50.i("~", f2);
                                                        }
                                                        this.c2.f(M0, str2, uo6.M0(2131749250, null), new pxa((Object) this, (Object) tL_starGiftUnique, e, (byte) 10), null);
                                                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                                        if (stargiftattributeoriginaldetails == null) {
                                                            if ((stargiftattributeoriginaldetails.flags & 1) != 0) {
                                                                long n3 = im3.n(stargiftattributeoriginaldetails.sender_id);
                                                                spannableString = new SpannableString(im3.k(yuc.w0, n3));
                                                                f = 14.0f;
                                                                spannableString.setSpan(new rbb(this, n3), 0, spannableString.length(), 33);
                                                            } else {
                                                                f = 14.0f;
                                                                spannableString = null;
                                                            }
                                                            long n4 = im3.n(stargiftattributeoriginaldetails.recipient_id);
                                                            SpannableString spannableString3 = new SpannableString(im3.k(yuc.w0, n4));
                                                            spannableString3.setSpan(new sbb(this, n4), 0, spannableString3.length(), 33);
                                                            if (stargiftattributeoriginaldetails.message != null) {
                                                                TextPaint textPaint2 = new TextPaint(1);
                                                                textPaint2.setTextSize(cn.M(f));
                                                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                                                qh7.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                                                spannable2 = qh7.O5(s24.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), false, null, 0), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), false);
                                                            } else {
                                                                spannable2 = null;
                                                            }
                                                            String replaceAll = uo6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                                                            if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                                                if (spannableString == null) {
                                                                    V = spannable2 == null ? uo6.V(null, null, 2131750264, spannableString3, replaceAll) : uo6.V(null, null, 2131750263, spannableString3, replaceAll, spannable2);
                                                                } else if (spannable2 == null) {
                                                                    V2 = uo6.V(null, null, 2131750266, spannableString, spannableString3, replaceAll);
                                                                    V = V2;
                                                                } else {
                                                                    V = uo6.V(null, null, 2131750265, spannableString, spannableString3, replaceAll, spannable2);
                                                                }
                                                                if (F1(this.a, im3.n(tL_starGiftUnique.owner_id))) {
                                                                }
                                                                j2c b11 = l2cVar2.b(V);
                                                                b11.setFilled(true);
                                                                f8b f8bVar = (f8b) b11.getChildAt(0);
                                                                f8bVar.setTextSize(1, 12.0f);
                                                                f8bVar.setGravity(17);
                                                            } else if (spannable2 == null) {
                                                                V = uo6.V(null, null, 2131750262, spannableString, replaceAll);
                                                                if (F1(this.a, im3.n(tL_starGiftUnique.owner_id))) {
                                                                    TL_stars.SavedStarGift savedStarGift = this.C2;
                                                                    if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                                                        qh7 qh7Var2 = this.E2;
                                                                        if (qh7Var2 != null && (message = qh7Var2.k) != null) {
                                                                            TLRPC.MessageAction messageAction = message.action;
                                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                            }
                                                                        }
                                                                    }
                                                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                                                    linearLayout.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
                                                                    linearLayout.setOrientation(0);
                                                                    f8b f8bVar2 = new f8b(getContext());
                                                                    f8c.X(f8bVar2, d7c.A6, this.K0);
                                                                    f8c.G(f8bVar2, d7c.Rc, this.K0);
                                                                    f8bVar2.setTextSize(1, 12.0f);
                                                                    f8bVar2.setGravity(3);
                                                                    f8bVar2.setText(V);
                                                                    linearLayout.addView(f8bVar2, eff.p(-1, -2, 1.0f, 19));
                                                                    ImageView imageView = new ImageView(getContext());
                                                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                                                    int i6 = d7c.xi;
                                                                    k3a W = d7c.W(d7c.q1(0.1f, d7c.u0(i6, this.K0)), 6, 6);
                                                                    b8c K = f8c.K(0.1f, i6);
                                                                    z6c z6cVar = this.K0;
                                                                    imageView.setBackground(W);
                                                                    f8c.j(imageView, W, null, K, z6cVar);
                                                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                                                    f8c.s(imageView, i6, this.K0, PorterDuff.Mode.SRC_IN);
                                                                    slf.a(imageView);
                                                                    imageView.setOnClickListener(new t59(this, V, (byte) 20));
                                                                    linearLayout.addView(imageView, eff.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                                                    TableRow tableRow = new TableRow(getContext());
                                                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                                                    layoutParams.span = 2;
                                                                    tableRow.addView(new j2c(l2cVar2, linearLayout, true), layoutParams);
                                                                    l2cVar2.addView(tableRow);
                                                                }
                                                                j2c b112 = l2cVar2.b(V);
                                                                b112.setFilled(true);
                                                                f8b f8bVar3 = (f8b) b112.getChildAt(0);
                                                                f8bVar3.setTextSize(1, 12.0f);
                                                                f8bVar3.setGravity(17);
                                                            } else {
                                                                V2 = uo6.V(null, null, 2131750261, spannableString, replaceAll, spannable2);
                                                                V = V2;
                                                                if (F1(this.a, im3.n(tL_starGiftUnique.owner_id))) {
                                                                }
                                                                j2c b1122 = l2cVar2.b(V);
                                                                b1122.setFilled(true);
                                                                f8b f8bVar32 = (f8b) b1122.getChildAt(0);
                                                                f8bVar32.setTextSize(1, 12.0f);
                                                                f8bVar32.setGravity(17);
                                                            }
                                                        } else {
                                                            f = 14.0f;
                                                        }
                                                        if (this.j3 == null) {
                                                            this.n3 = null;
                                                            l2c l2cVar7 = this.c2;
                                                            l2cVar7.removeAllViews();
                                                            c98 c = c98.c(this.j3);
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
                                                                    jdbVar2 = jdbVar4;
                                                                    w.insert(0, (CharSequence) str9);
                                                                } else {
                                                                    jdbVar2 = jdbVar4;
                                                                }
                                                                w.setSpan(new ForegroundColorSpan(d7c.u0(j2 > 0 ? d7c.dk : d7c.A6, this.K0)), 0, w.length(), 33);
                                                                linearLayout2.setVisibility((abs == 0 || (b12 == 9 || b12 == 4)) ? i : 0);
                                                                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c.r("GramCapital", w, 2131749178));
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
                                                                    l2cVar7.g(uo6.M0(2131749394, null), b98.l(j4), null, null);
                                                                } else if (z9 && j4 > 0) {
                                                                    l2cVar7.g(uo6.M0(2131749396, null), b98.l(j4), null, null);
                                                                }
                                                                if (z9 && j3 > 0) {
                                                                    CharSequence l = b98.l(j3);
                                                                    if (j4 > 0) {
                                                                        double d = (j3 * 100.0d) / j4;
                                                                        SpannableString spannableString4 = new SpannableString(jz6.n("(", y50.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                                                        spannableString4.setSpan(new dx4(d7c.t6, this.K0), 0, spannableString4.length(), 33);
                                                                        l = TextUtils.concat(l, " ", spannableString4);
                                                                    }
                                                                    l2cVar7.g(uo6.M0(2131749436, null), l, null, null);
                                                                }
                                                                long j5 = this.j3.fee;
                                                                if (j5 != 0) {
                                                                    long abs2 = Math.abs(j5);
                                                                    StringBuilder sb2 = new StringBuilder("⭐️ ");
                                                                    BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                                                    sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(eib.j1(true, sb2.toString(), 0.8f, null));
                                                                    CharSequence s = c.F(this.a).s(abs2, true);
                                                                    if (!TextUtils.isEmpty(s)) {
                                                                        int length3 = spannableStringBuilder6.length();
                                                                        spannableStringBuilder6.append((CharSequence) " ~").append(s);
                                                                        spannableStringBuilder6.setSpan(new dx4(d7c.t6, this.K0), length3, spannableStringBuilder6.length(), 33);
                                                                    }
                                                                    l2cVar7.g(uo6.M0(2131749399, null), spannableStringBuilder6, null, null);
                                                                }
                                                                boolean z10 = b12 == 9;
                                                                if ((b12 == 3 || z10) && j4 > 0) {
                                                                    r132 = 0;
                                                                    l2cVar7.g(uo6.M0(z10 ? 2131749398 : 2131749396, null), b98.l(j4), null, null);
                                                                } else {
                                                                    r132 = 0;
                                                                }
                                                                if (z10 && c.i > 0) {
                                                                    l2cVar7.g(uo6.M0(2131749397, r132), b98.m(c.i), r132, r132);
                                                                }
                                                                if (b12 == 5 && i8 > 0) {
                                                                    l2cVar7.g(uo6.M0(2131749400, r132), n1(i8), r132, r132);
                                                                }
                                                                if (b12 == 6 && c.k) {
                                                                    l2cVar7.g(uo6.M0(2131749402, r132), b98.l(c.h), r132, r132);
                                                                }
                                                                final String str10 = c.l;
                                                                if (str10 != null && (i3 = c.m) != 0) {
                                                                    final byte b13 = 2;
                                                                    V0(l2cVar7, uo6.M0(i3, r132), str10, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: v9b
                                                                        public final /* synthetic */ ndb b;

                                                                        {
                                                                            this.b = this;
                                                                        }

                                                                        @Override // android.view.View.OnClickListener
                                                                        public final void onClick(View view) {
                                                                            byte b102 = b13;
                                                                            String str72 = str10;
                                                                            ndb ndbVar = this.b;
                                                                            switch (b102) {
                                                                                case 0:
                                                                                    cn.g(str72);
                                                                                    ndbVar.j().Q(R.raw.copy, 36, uo6.M0(2131742646, null)).k(false);
                                                                                    break;
                                                                                case 1:
                                                                                    cn.g(str72);
                                                                                    ndbVar.j().Q(R.raw.copy, 36, uo6.M0(2131742646, null)).k(false);
                                                                                    break;
                                                                                default:
                                                                                    cn.g(str72);
                                                                                    ndbVar.j().Q(R.raw.copy, 36, uo6.M0(2131742646, null)).k(false);
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                }
                                                                if (this.j3.date != 0) {
                                                                    l2cVar7.g(uo6.M0(2131742587, null), n1(this.j3.date), null, null);
                                                                }
                                                            } else {
                                                                jdbVar2 = jdbVar4;
                                                                cls = TL_stars.starGiftAttributeModel.class;
                                                                cls2 = TL_stars.starGiftAttributePattern.class;
                                                                cls3 = cls4;
                                                                long e2 = yuc.h(this.a).e();
                                                                this.c2.o(uo6.M0(this.j3.incoming ? 2131742437 : 2131742462, null), this.a, e2, new w9b(this, e2, (byte) 3));
                                                                long abs3 = Math.abs(this.j3.fee);
                                                                if (abs3 > 0) {
                                                                    TextView textView2 = new TextView(getContext());
                                                                    textView2.setGravity(16);
                                                                    textView2.setIncludeFontPadding(false);
                                                                    textView2.setTextSize(1, f);
                                                                    f8c.X(textView2, d7c.A6, this.K0);
                                                                    textView2.setText(ycd.x0(this.a, abs3, this.K0));
                                                                    r11 = 0;
                                                                    l2cVar7.d(textView2, uo6.M0(2131742563, null));
                                                                } else {
                                                                    r11 = 0;
                                                                }
                                                                if (this.j3.date != 0) {
                                                                    l2cVar7.g(uo6.M0(2131742587, r11), uo6.Q(this.j3.date), r11, r11);
                                                                }
                                                            }
                                                        } else {
                                                            jdbVar2 = jdbVar4;
                                                            cls = TL_stars.starGiftAttributeModel.class;
                                                            cls2 = TL_stars.starGiftAttributePattern.class;
                                                            cls3 = cls4;
                                                        }
                                                        zcbVar = this.M2;
                                                        d81 d81Var = this.e2;
                                                        if (zcbVar != null || !zcbVar.o) {
                                                            if (this.j3 == null) {
                                                                d81Var.setFilled(true);
                                                                d81Var.i(uo6.M0(2131747396, null), !this.f3, true);
                                                                d81Var.g(null, !this.f3);
                                                                d81Var.setOnClickListener(new r9b(this, (byte) 1));
                                                            } else {
                                                                if (!H1(tL_starGiftUnique) || !f1()) {
                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                    if (F1(this.a, im3.n(tL_starGiftUnique2.owner_id)) || tL_starGiftUnique2.resell_amount == null || D1(this.a, tL_starGiftUnique2)) {
                                                                        if (this.P2) {
                                                                            if (!e1()) {
                                                                                HashMap hashMap = j88.a;
                                                                                if (TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                                                                    if (tL_starGiftUnique2.offer_min_stars > 0) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            d81Var.setFilled(true);
                                                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder("$ ");
                                                                            spannableStringBuilder7.setSpan(new nr2(R.drawable.settings_dollar_circle, 0), 0, 1, 33);
                                                                            spannableStringBuilder7.append((CharSequence) uo6.M0(2131749535, null));
                                                                            d81Var.i(spannableStringBuilder7, !this.f3, true);
                                                                            d81Var.g(null, !this.f3);
                                                                            d81Var.setOnClickListener(new r9b(this, (byte) 4));
                                                                        }
                                                                        if (!this.o2 || this.T1 == null || this.D2 == null || v1() < 0 || this.D2.b(v1()) < 0) {
                                                                            d81Var.setFilled(true);
                                                                            d81Var.i(uo6.M0(2131747396, null), !this.f3, true);
                                                                            d81Var.g(null, !this.f3);
                                                                            d81Var.setOnClickListener(new r9b(this, (byte) 5));
                                                                        } else {
                                                                            d81Var.setFilled(false);
                                                                            int b14 = this.D2.b(v1());
                                                                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                                            spannableStringBuilder8.append((CharSequence) uo6.M0(2131749721, null));
                                                                            Object obj = this.D2.get(b14);
                                                                            if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                                                                                z2 = true;
                                                                            } else {
                                                                                spannableStringBuilder8.append((CharSequence) " e");
                                                                                z2 = true;
                                                                                spannableStringBuilder8.setSpan(new co(document, d81Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                                            }
                                                                            d81Var.i(spannableStringBuilder8, this.f3 ^ z2, z2);
                                                                            d81Var.g(null, this.f3 ^ z2);
                                                                            d81Var.setOnClickListener(new t9b(this, b14, (byte) 0));
                                                                        }
                                                                    } else {
                                                                        d81Var.setFilled(true);
                                                                        p2(tL_starGiftUnique);
                                                                        d81Var.setOnClickListener(new r9b(this, (byte) 3));
                                                                    }
                                                                    this.n1.setTitle(this.U2);
                                                                    zcbVar2 = this.M2;
                                                                    if (zcbVar2 != null) {
                                                                        boolean z11 = this.N2;
                                                                        u9b u9bVar = new u9b(this, (byte) 0);
                                                                        u9b u9bVar2 = new u9b(this, (byte) 1);
                                                                        ArrayList arrayList = zcbVar2.f;
                                                                        jdb jdbVar5 = zcbVar2.a;
                                                                        TL_stars.TL_starGiftUnique tL_starGiftUnique4 = zcbVar2.l;
                                                                        if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                                                            z3 = zcbVar2.o;
                                                                        } else if (z11) {
                                                                            yg0 upgradeImageView = jdbVar5.getUpgradeImageView();
                                                                            cdb cdbVar = jdbVar5.c;
                                                                            TL_stars.starGiftAttributeModel upgradeImageViewAttribute = jdbVar5.getUpgradeImageViewAttribute();
                                                                            TL_stars.starGiftAttributePattern upgradePatternAttribute = jdbVar5.getUpgradePatternAttribute();
                                                                            TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = jdbVar5.getUpgradeBackdropAttribute();
                                                                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) zfb.i(tL_starGiftUnique2.attributes, cls);
                                                                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) zfb.i(tL_starGiftUnique2.attributes, cls2);
                                                                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) zfb.i(tL_starGiftUnique2.attributes, cls3);
                                                                            zcbVar2.o = true;
                                                                            zcbVar2.l = tL_starGiftUnique2;
                                                                            zcbVar2.r = u9bVar;
                                                                            zcbVar2.s = u9bVar2;
                                                                            zcbVar2.t = (float) Math.random();
                                                                            zcbVar2.m = System.currentTimeMillis();
                                                                            zcbVar2.n = 0.0f;
                                                                            zcbVar2.p = false;
                                                                            zcbVar2.q = false;
                                                                            zcbVar2.o = true;
                                                                            vcb vcbVar = zcbVar2.h;
                                                                            if (vcbVar != null) {
                                                                                vcbVar.a();
                                                                            }
                                                                            xcb xcbVar = new xcb(cdbVar, stargiftattributemodel2);
                                                                            if (cdbVar.isAttachedToWindow() && xcbVar.c) {
                                                                                xcbVar.d.H();
                                                                            }
                                                                            zcbVar2.h = new vcb(new tcb(zcbVar2, (byte) 0), zcbVar2.e, new xcb(upgradeImageView, upgradeImageViewAttribute), xcbVar, 0.9f, zcbVar2.t > 0.5f ? 3 : 2);
                                                                            vcb vcbVar2 = zcbVar2.i;
                                                                            if (vcbVar2 != null) {
                                                                                vcbVar2.a();
                                                                            }
                                                                            zcbVar2.i = new vcb(new tcb(zcbVar2, (byte) 0), zcbVar2.g, new ycb(upgradePatternAttribute), new ycb(stargiftattributepattern), 1.0f, zcbVar2.t > 0.5f ? 2 : 1);
                                                                            vcb vcbVar3 = zcbVar2.j;
                                                                            if (vcbVar3 != null) {
                                                                                vcbVar3.a();
                                                                            }
                                                                            zcbVar2.j = new vcb(new tcb(zcbVar2, (byte) 0), arrayList, new wcb(upgradeBackdropAttribute), new wcb(stargiftattributebackdrop2), 0.5f, zcbVar2.t > 0.5f ? 2 : 1);
                                                                            vcb vcbVar4 = zcbVar2.k;
                                                                            if (vcbVar4 != null) {
                                                                                vcbVar4.a();
                                                                            }
                                                                            zcbVar2.k = new vcb(new tcb(zcbVar2, (byte) 0), arrayList, new wcb(upgradeBackdropAttribute), new wcb(stargiftattributebackdrop2), 1.25f, zcbVar2.t > 0.5f ? 2 : 1);
                                                                            zcbVar2.b();
                                                                            z3 = true;
                                                                        } else {
                                                                            z3 = false;
                                                                        }
                                                                        if (z3) {
                                                                            jdb jdbVar6 = jdbVar2;
                                                                            jdbVar6.b.setAlpha(0.0f);
                                                                            jdbVar6.c.setAlpha(1.0f);
                                                                            d81Var.i(uo6.M0(2131749296, null), true, true);
                                                                            d81Var.setFilled(true);
                                                                            d81Var.setOnClickListener(new r9b(this, (byte) 7));
                                                                            int length4 = ((ndb) this.S2.d).R2.length - 1;
                                                                            un9 un9Var = this.m1;
                                                                            un9Var.B0(length4);
                                                                            un9Var.post(new u9b(this, (byte) 2));
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                d81Var.setFilled(true);
                                                                d81Var.i(uo6.M0(2131750312, null), !this.f3, true);
                                                                d81Var.g(null, !this.f3);
                                                                d81Var.setOnClickListener(new r9b(this, (byte) 2));
                                                            }
                                                        }
                                                        tL_starGiftUnique2 = tL_starGiftUnique;
                                                        this.n1.setTitle(this.U2);
                                                        zcbVar2 = this.M2;
                                                        if (zcbVar2 != null) {
                                                        }
                                                    }
                                                }
                                            }
                                            str = "+";
                                            str2 = null;
                                            String M02 = uo6.M0(2131749251, null);
                                            if (str2 == null) {
                                            }
                                            this.c2.f(M02, str2, uo6.M0(2131749250, null), new pxa((Object) this, (Object) tL_starGiftUnique, e, (byte) 10), null);
                                            stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                            if (stargiftattributeoriginaldetails == null) {
                                            }
                                            if (this.j3 == null) {
                                            }
                                            zcbVar = this.M2;
                                            d81 d81Var2 = this.e2;
                                            if (zcbVar != null) {
                                            }
                                            if (this.j3 == null) {
                                            }
                                            tL_starGiftUnique2 = tL_starGiftUnique;
                                            this.n1.setTitle(this.U2);
                                            zcbVar2 = this.M2;
                                            if (zcbVar2 != null) {
                                            }
                                        }
                                    }
                                    str = "+";
                                    stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                    if (stargiftattributeoriginaldetails == null) {
                                    }
                                    if (this.j3 == null) {
                                    }
                                    zcbVar = this.M2;
                                    d81 d81Var22 = this.e2;
                                    if (zcbVar != null) {
                                    }
                                    if (this.j3 == null) {
                                    }
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    this.n1.setTitle(this.U2);
                                    zcbVar2 = this.M2;
                                    if (zcbVar2 != null) {
                                    }
                                }
                                r14 = 0;
                                l2cVar2 = l2cVar;
                                r13 = b2;
                                X0(zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                                X0(zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                                X0(zfb.i(tL_starGiftUnique.attributes, cls4));
                                String str82 = "+";
                                if (!z) {
                                }
                                str = "+";
                                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                if (stargiftattributeoriginaldetails == null) {
                                }
                                if (this.j3 == null) {
                                }
                                zcbVar = this.M2;
                                d81 d81Var222 = this.e2;
                                if (zcbVar != null) {
                                }
                                if (this.j3 == null) {
                                }
                                tL_starGiftUnique2 = tL_starGiftUnique;
                                this.n1.setTitle(this.U2);
                                zcbVar2 = this.M2;
                                if (zcbVar2 != null) {
                                }
                            } else {
                                charSequence2 = stargiftattributemodel.name;
                            }
                        }
                        charSequence = charSequence2;
                        if (tL_textWithEntities != null) {
                        }
                        spannable = null;
                        jdb jdbVar42 = jdbVar;
                        jdbVar42.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.n3 = null;
                        l2c l2cVar52 = this.c2;
                        l2cVar52.removeAllViews();
                        if (z) {
                        }
                        r14 = 0;
                        l2cVar2 = l2cVar;
                        r13 = b2;
                        X0(zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        X0(zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        X0(zfb.i(tL_starGiftUnique.attributes, cls4));
                        String str822 = "+";
                        if (!z) {
                        }
                        str = "+";
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails == null) {
                        }
                        if (this.j3 == null) {
                        }
                        zcbVar = this.M2;
                        d81 d81Var2222 = this.e2;
                        if (zcbVar != null) {
                        }
                        if (this.j3 == null) {
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.n1.setTitle(this.U2);
                        zcbVar2 = this.M2;
                        if (zcbVar2 != null) {
                        }
                    }
                } else {
                    charSequence = c98.c(this.j3).e();
                }
                b = 1;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                jdb jdbVar422 = jdbVar;
                jdbVar422.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.n3 = null;
                l2c l2cVar522 = this.c2;
                l2cVar522.removeAllViews();
                if (z) {
                }
                r14 = 0;
                l2cVar2 = l2cVar;
                r13 = b2;
                X0(zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                X0(zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                X0(zfb.i(tL_starGiftUnique.attributes, cls4));
                String str8222 = "+";
                if (!z) {
                }
                str = "+";
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails == null) {
                }
                if (this.j3 == null) {
                }
                zcbVar = this.M2;
                d81 d81Var22222 = this.e2;
                if (zcbVar != null) {
                }
                if (this.j3 == null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.n1.setTitle(this.U2);
                zcbVar2 = this.M2;
                if (zcbVar2 != null) {
                }
            }
        }
        i = 8;
        TL_stars.starGiftAttributeModel stargiftattributemodel3 = (TL_stars.starGiftAttributeModel) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(uo6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        Class<TL_stars.starGiftAttributeBackdrop> cls42 = TL_stars.starGiftAttributeBackdrop.class;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = (TL_stars.starGiftAttributeBackdrop) zfb.i(tL_starGiftUnique.attributes, cls42);
        if (jdbVar3.S) {
        }
        jdbVar = jdbVar3;
        spannableStringBuilder.setSpan(new nm((byte) 2, v28.T2, false), length, spannableStringBuilder.length(), 33);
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
        v28.f(this.a).b(this, v28.M3);
        v28.f(this.a).b(this, v28.i4);
    }

    @Override // h01, android.app.Dialog
    public final void onBackPressed() {
        jdb jdbVar;
        mcb mcbVar;
        if (this.c3.c(4) && (jdbVar = this.Z1) != null && (mcbVar = jdbVar.Q) != null) {
            if (mcbVar.m0) {
                return;
            }
            if (mcbVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.x2 || this.c3.b <= 0 || this.e2.U || this.r3) {
            super.onBackPressed();
            return;
        }
        qh7 qh7Var = this.E2;
        if (qh7Var != null) {
            l2(qh7Var, null);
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
        v28.f(this.a).n(this, v28.M3);
        v28.f(this.a).n(this, v28.i4);
    }

    public final long p1() {
        TLRPC.Peer peer;
        qh7 qh7Var = this.E2;
        if (qh7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? im3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.R1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return im3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = qh7Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? im3.n(peer2) : qh7Var.a4() ? qh7.E0(this.E2.k) : yuc.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return im3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return im3.n(peer3);
        }
        return 0L;
    }

    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        jl resellAmount = tL_starGiftUnique.getResellAmount(kl.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        kl klVar = kl.b;
        d81 d81Var = this.e2;
        if (z) {
            d81Var.i(eib.B1(eib.d1(uo6.a0(null, null, 2131745707, tL_starGiftUnique.getResellAmount(klVar).d()), true), true), !this.f3, true);
            d81Var.g(b98.p(tL_starGiftUnique) ? null : eib.b1(uo6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.f3);
            return;
        }
        d81Var.i(eib.b1(uo6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.f3, true);
        jl resellAmount2 = tL_starGiftUnique.getResellAmount(klVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && b98.g(this.a, tL_starGiftUnique, z1())) {
            r4 = eib.B1(eib.d1(uo6.a0(null, null, 2131745708, resellAmount2.d()), true), true);
        }
        d81Var.g(r4, !this.f3);
    }

    public final TL_stars.StarGift q1() {
        qh7 qh7Var = this.E2;
        if (qh7Var != null) {
            TLRPC.Message message = qh7Var.k;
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
        jdb jdbVar = this.Z1;
        jdbVar.S = true;
        vbb vbbVar = this.a2;
        vbbVar.setPadding(vbbVar.getPaddingLeft(), cn.M(18.0f), vbbVar.getPaddingRight(), vbbVar.getPaddingBottom());
        l2c l2cVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) l2cVar.getLayoutParams();
        marginLayoutParams.bottomMargin = cn.M(9.33f);
        l2cVar.setLayoutParams(marginLayoutParams);
        jdbVar.d[0].setOnClickListener(new gbb(this, (byte) 4));
        tj6 tj6Var = jdbVar.H[0];
        if (tj6Var != null) {
            tj6Var.setTypeface(Typeface.DEFAULT);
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
        return jz6.l(r3.num, ',', sb);
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = yuc.h(this.a).e();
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
            rfb rfbVar = this.D2;
            Object obj = (rfbVar == null || i < 0 || i >= rfbVar.e()) ? null : this.D2.get(i);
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
                o85 o85Var = new o85(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    o85Var.q2();
                }
                us9 us9Var = this.Q2;
                if (us9Var != null) {
                    o85Var.Q2 = us9Var;
                }
                if (this.g2) {
                    o85Var.g2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    o85Var.n2((TL_stars.SavedStarGift) obj, this.D2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    o85Var.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.D2);
                }
                cn.F2(o85Var.b);
                if (z) {
                    this.X1 = o85Var;
                } else {
                    this.W1 = o85Var;
                }
            }
        }
    }

    @Override // h01, android.app.Dialog
    public final void show() {
        qh7 qh7Var;
        TLRPC.Message message;
        String str;
        if (cq7.w1(this.a).B2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.g3;
        if (nftitem != null && (str = this.F2) != null && this.G2 != null) {
            TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
            tLMethod_payments_getUniqueStarGift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getUniqueStarGift, new q39(this, nftitem, str, (byte) 19));
        }
        if (this.F2 != null && this.G2 == null) {
            ef efVar = new ef(3, null, getContext());
            efVar.r(500L);
            TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift2 = new TLMethod_payments_getUniqueStarGift();
            tLMethod_payments_getUniqueStarGift2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getUniqueStarGift2, new g3b(this, efVar, (byte) 1));
        } else if (this.C2 == null && (qh7Var = this.E2) != null && (message = qh7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        ef efVar2 = new ef(3, null, getContext());
                        efVar2.r(500L);
                        TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                        tLMethod_messages_getMessages.id.add(cq7.l1(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getMessages, new q39(this, tL_messageActionStarGift, efVar2, (byte) 18));
                        return;
                    }
                    if (t1() != null) {
                        ef efVar3 = new ef(3, null, getContext());
                        efVar3.r(500L);
                        zfb.v(this.a, false).J(t1(), new ut9(this, efVar3, (byte) 14));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    @Override // h01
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
            tL_inputSavedStarGiftChat.peer = cq7.w1(this.a).n1(j);
            qh7 qh7Var = this.E2;
            if (qh7Var == null || (message3 = qh7Var.k) == null) {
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
        qh7 qh7Var2 = this.E2;
        if (qh7Var2 != null && (message2 = qh7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                cq7 w1 = cq7.w1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                tL_inputSavedStarGiftChat2.peer = w1.n1(peer != null ? im3.n(peer) : qh7.E0(this.E2.k));
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (qh7Var2 != null && (message = qh7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                cq7 w12 = cq7.w1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                tL_inputSavedStarGiftChat3.peer = w12.n1(peer2 != null ? im3.n(peer2) : qh7.E0(this.E2.k));
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        qh7 qh7Var3 = this.E2;
        if (qh7Var3 != null) {
            TLRPC.Message message4 = qh7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = qh7Var3.i1();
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
        long n = im3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(uo6.a0(null, null, 2131749699, jz6.l(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131749701, null));
        if (n == yuc.h(this.a).e() && !yuc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            nr2 nr2Var = this.Y2;
            if (nr2Var == null) {
                nr2Var = new nr2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = nr2Var;
            }
            spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        d81 d81Var = this.e2;
        d81Var.i(spannableStringBuilder, true, true);
        d81Var.g(null, true);
        d81Var.setOnClickListener(new r9b(this, (byte) 13));
        this.Z1.setWearPreview(cq7.w1(this.a).f2(n));
        D2(2, false, null);
        this.x2 = true;
    }

    public final String u1() {
        TL_stars.StarGift q1 = q1();
        if (!(q1 instanceof TL_stars.TL_starGiftUnique) || q1.slug == null) {
            return null;
        }
        return cq7.w1(this.a).S2 + "/nft/" + q1.slug;
    }

    public final void u2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new ab3(), getContext());
        String M0 = uo6.M0(2131749618, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(uo6.M0(2131749620, null));
        y50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final int v1() {
        int indexOf;
        rfb rfbVar = this.D2;
        if (rfbVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift != null) {
            indexOf = rfbVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = rfbVar.indexOf(tL_starGiftUnique);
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
        JSONObject u = rz0.u(this.K0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new vw0((Object) this, (Object) charSequence, (Object) A1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 21));
    }

    public final TL_stars.SavedStarGift w1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            rfb rfbVar = this.D2;
            Object obj = (rfbVar == null || i < 0 || i >= rfbVar.e()) ? null : this.D2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final void w2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new r75(this.a, im3.n(A1.owner_id), new u9b(this, (byte) 6), this.K0, context, A1).show();
    }

    public final TL_stars.TL_starGiftUnique x1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            rfb rfbVar = this.D2;
            Object obj = (rfbVar == null || i < 0 || i >= rfbVar.e()) ? null : this.D2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void x2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        ss5 ss5Var = this.C3;
        if ((ss5Var != null && ss5Var.c0 && this.D3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof q4b)) {
                return;
            } else {
                layout = ((q4b) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            a81[] a81VarArr = (a81[]) spanned.getSpans(0, spanned.length(), a81.class);
            if (a81VarArr == null || a81VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(a81VarArr[a81VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof q4b)) {
                return;
            }
            q4b q4bVar = (q4b) view;
            primaryHorizontal = (q4bVar.getRightDrawableWidth() / 2.0f) + q4bVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        zbb zbbVar = this.S1;
        zbbVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        ss5 ss5Var2 = this.C3;
        if (ss5Var2 != null) {
            ss5Var2.f(true);
            this.C3 = null;
        }
        ss5 ss5Var3 = new ss5(getContext(), 3);
        ss5Var3.r(!z);
        ss5Var3.v(charSequence);
        ss5Var3.q(0.0f, (iArr[0] + primaryHorizontal) - (cn.M(16.0f) + this.v0));
        ss5Var3.setTranslationY(((iArr[1] - cn.M(100.0f)) - (view.getHeight() / 2.0f)) + cn.M((z ? 18 : 0) + 4.33f));
        ss5Var3.d = 3000L;
        ss5Var3.setPadding(cn.M(16.0f) + this.v0, 0, cn.M(16.0f) + this.v0, 0);
        ss5Var3.u0 = new pi(ss5Var3, (byte) 8);
        ss5Var3.y();
        zbbVar.addView(ss5Var3, eff.c(100.0f, -1));
        this.C3 = ss5Var3;
        this.D3 = view;
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new g98(this.a, im3.n(A1.owner_id), new u9b(this, (byte) 3), this.K0, context, A1).show();
    }

    public final long z1() {
        if (this.G2 != null && this.H2) {
            long j = this.R1;
            if (j != 0) {
                return j;
            }
        }
        return yuc.h(this.a).e();
    }

    public final void z2(int i, Context context, boolean z) {
        LinearLayout j = hd9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cn.M(64.0f);
        int i2 = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.u0(i2, this.K0));
        b8c M2 = f8c.M(i2);
        z6c z6cVar = this.K0;
        frameLayout.setBackground(I);
        f8c.j(frameLayout, I, M2, null, z6cVar);
        j.addView(frameLayout, eff.t(64, 64, 49, 0, 6, 0, 0));
        yi9 yi9Var = new yi9(context);
        yi9Var.setScaleType(ImageView.ScaleType.CENTER);
        yi9Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(yi9Var, eff.r(64, 64, 17));
        yi9Var.d();
        TextView b = eof.b(context, 20.0f, d7c.A6, true, null);
        b.setGravity(17);
        b.setText(uo6.M0(z ? 2131749871 : 2131749777, null));
        j.addView(b, eff.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = eof.b(context, 14.0f, d7c.z6, false, null);
        b2.setGravity(17);
        b2.setText(uo6.a0(null, null, z ? 2131749872 : 2131749778, uo6.c0(Math.max(10, i))));
        j.addView(b2, eff.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        alertDialog$Builder.o();
    }
}
