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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class p4b extends wz0 implements kv7 {
    public static final /* synthetic */ int y3 = 0;
    public s6b A2;
    public xa7 B2;
    public String C2;
    public TL_stars.TL_starGiftUnique D2;
    public boolean E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public a4b J2;
    public boolean K2;
    public z2b L2;
    public al9 M2;
    public final int[] N2;
    public final long O1;
    public wy0 O2;
    public final a3b P1;
    public int P2;
    public final w2b Q1;
    public String Q2;
    public final on4 R1;
    public cm9 R2;
    public final View S1;
    public ip2 S2;
    public b35 T1;
    public boolean T2;
    public b35 U1;
    public o2b U2;
    public final y2b V1;
    public Float V2;
    public final l4b W1;
    public q3b W2;
    public final x2b X1;
    public ValueAnimator X2;
    public final dd6 Y1;
    public ip2 Y2;
    public final ctb Z1;
    public boolean Z2;
    public final dd6 a2;
    public TL_wallet.nftItem a3;
    public final o61 b2;
    public i0d b3;
    public final o61 c2;
    public j0d c3;
    public boolean d2;
    public TL_wallet.walletTransaction d3;
    public r25 e2;
    public final LinearLayout e3;
    public final FrameLayout f2;
    public final TextView f3;
    public final dd6 g2;
    public final TextView g3;
    public final FrameLayout h2;
    public View h3;
    public final View i2;
    public s29 i3;
    public final FrameLayout j2;
    public boolean j3;
    public n4b k2;
    public Boolean k3;
    public boolean l2;
    public boolean l3;
    public final x2b m2;
    public ArrayList m3;
    public final ec[] n2;
    public ArrayList n3;
    public final View o2;
    public ArrayList o3;
    public final LinearLayout p2;
    public boolean p3;
    public final yi2 q2;
    public TLRPC.PaymentForm q3;
    public final TextView r2;
    public final ip2[] r3;
    public final LinearLayout s2;
    public final x0b s3;
    public final yi2 t2;
    public int t3;
    public boolean u2;
    public Boolean u3;
    public final x2b v2;
    public boolean v3;
    public final TextView w2;
    public sm5 w3;
    public final x2b x2;
    public View x3;
    public boolean y2;
    public TL_stars.SavedStarGift z2;

    public p4b(Context context, int i, long j, rxb rxbVar, View view) {
        super(context, null, false, false, rxbVar);
        this.l2 = false;
        this.N2 = new int[2];
        this.P2 = -1;
        this.Q2 = "";
        this.W2 = new q3b(0, 0);
        this.Z2 = true;
        this.r3 = new ip2[1];
        this.s3 = new x0b(this, (byte) 16);
        this.v3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, bm.M(82.0f) / (bm.q.y + bm.m));
        this.w = true;
        this.b = new q86((byte) 26, context, this);
        a3b a3bVar = new a3b(this, context);
        this.P1 = a3bVar;
        w2b w2bVar = new w2b(this, context);
        this.Q1 = w2bVar;
        w2bVar.setAdapter(new ko0((byte) 7, context, this));
        z2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = vxb.b5;
        xyb.h(i2, rxbVar, view2);
        FrameLayout.LayoutParams e = x2f.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(w2bVar, x2f.e(-1, -1, ov7.D1));
        I(i2);
        bm.E2(this.j1);
        a3bVar.addView(this.j1, x2f.e(-1, -1, ov7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        x2b x2bVar = new x2b(this, context, (byte) 0);
        this.X1 = x2bVar;
        x2bVar.setOrientation(1);
        x2bVar.setPadding(bm.M(14.0f) + this.s0, bm.M(16.0f), bm.M(14.0f) + this.s0, bm.M(68.0f));
        a3bVar.addView(x2bVar, x2f.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.e3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.f3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        zu2.r(textView, 1, 40.0f);
        int i4 = vxb.xi;
        xyb.X(textView, i4, rxbVar);
        linearLayout.addView(textView, x2f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.g3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        xyb.X(textView2, vxb.t6, rxbVar);
        linearLayout.addView(textView2, x2f.t(-1, 20, 1, 0, 3, 0, 0));
        x2bVar.addView(linearLayout, x2f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        dd6 dd6Var = new dd6(context, rxbVar);
        this.Y1 = dd6Var;
        int i5 = vxb.k5;
        xyb.X(dd6Var, i5, rxbVar);
        dd6Var.setTextSize(1, 12.0f);
        dd6Var.setGravity(17);
        dd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        xyb.G(dd6Var, vxb.Rc, rxbVar);
        dd6Var.setDisablePaddingsOffsetY(true);
        x2bVar.addView(dd6Var, x2f.t(-2, -2, 1, 4, -2, 4, 16));
        dd6Var.setVisibility(8);
        ctb ctbVar = new ctb(context, rxbVar);
        this.Z1 = ctbVar;
        x2bVar.addView(ctbVar, x2f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        dd6 dd6Var2 = new dd6(context, rxbVar);
        this.a2 = dd6Var2;
        xyb.X(dd6Var2, i5, rxbVar);
        dd6Var2.setTextSize(1, 12.0f);
        dd6Var2.setGravity(17);
        dd6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        xyb.G(dd6Var2, i4, rxbVar);
        dd6Var2.setDisablePaddingsOffsetY(true);
        dd6Var2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        x2bVar.addView(dd6Var2, x2f.t(-2, -2, 1, 4, 2, 4, 8));
        dd6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.s2 = linearLayout2;
        linearLayout2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = vxb.c6;
        tv9 V = vxb.V(vxb.u0(i6, rxbVar), 21, 21);
        tyb M = xyb.M(i6);
        linearLayout2.setBackground(V);
        xyb.j(linearLayout2, V, null, M, rxbVar);
        yi2 yi2Var = new yi2(24, rxbVar, context);
        this.t2 = yi2Var;
        int i7 = vxb.b7;
        int i8 = vxb.d7;
        int i9 = vxb.e7;
        yi2Var.b(i7, i8, i9);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(yi2Var, x2f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = vxb.d5;
        xyb.X(textView3, i10, rxbVar);
        zu2.p(14.0f, 1, 2131750340, textView3, null);
        linearLayout2.addView(textView3, x2f.t(-2, -2, 16, 9, 0, 0, 0));
        x2bVar.addView(linearLayout2, x2f.t(-2, -2, 1, 0, -4, 0, 4));
        h9f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new v0b(this, (byte) 25));
        linearLayout2.setVisibility(8);
        x2b x2bVar2 = new x2b(this, context, (byte) 1);
        this.m2 = x2bVar2;
        x2bVar2.setOrientation(1);
        x2bVar2.setPadding(bm.M(4.0f) + this.s0, bm.M(24.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        a3bVar.addView(x2bVar2, x2f.e(-1, -1, 55));
        ec[] ecVarArr = {r7, r7, r7};
        this.n2 = ecVarArr;
        ec ecVar = new ec(rxbVar, context, false);
        ecVar.a(R.drawable.menu_feature_unique, fi6.M0(2131749802, null), fi6.M0(2131749313, null));
        x2bVar2.addView(ecVarArr[0], x2f.o(-1, -2));
        ec ecVar2 = new ec(rxbVar, context, false);
        ecVar2.a(R.drawable.menu_feature_tradable, fi6.M0(2131749796, null), fi6.M0(2131749311, null));
        x2bVar2.addView(ecVarArr[1], x2f.o(-1, -2));
        ec ecVar3 = new ec(rxbVar, context, false);
        ecVar3.a(R.drawable.menu_wear, fi6.M0(2131749308, null), fi6.M0(2131749309, null));
        x2bVar2.addView(ecVarArr[2], x2f.o(-1, -2));
        View view3 = new View(context);
        this.o2 = view3;
        int i11 = vxb.X6;
        xyb.h(i11, rxbVar, view3);
        x2bVar2.addView(view3, x2f.n(1.0f / bm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.p2 = linearLayout3;
        linearLayout3.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout3.setOrientation(0);
        tv9 V2 = vxb.V(vxb.u0(i6, rxbVar), 6, 6);
        tyb M2 = xyb.M(i6);
        linearLayout3.setBackground(V2);
        xyb.j(linearLayout3, V2, null, M2, rxbVar);
        yi2 yi2Var2 = new yi2(24, rxbVar, context);
        this.q2 = yi2Var2;
        yi2Var2.b(i7, i8, i9);
        yi2Var2.setDrawUnchecked(true);
        yi2Var2.a(false, false);
        yi2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(yi2Var2, x2f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.r2 = textView4;
        xyb.X(textView4, i10, rxbVar);
        zu2.p(14.0f, 1, 2131750348, textView4, null);
        linearLayout3.addView(textView4, x2f.t(-2, -2, 16, 9, 0, 0, 0));
        x2bVar2.addView(linearLayout3, x2f.t(-2, -2, 1, 0, 0, 0, 4));
        h9f.b(linearLayout3, 0.025f, 1.5f);
        x2b x2bVar3 = new x2b(this, context, (byte) 2);
        this.v2 = x2bVar3;
        x2bVar3.setOrientation(1);
        x2bVar3.setPadding(bm.M(4.0f) + this.s0, bm.M(20.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        a3bVar.addView(x2bVar3, x2f.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.w2 = textView5;
        xyb.X(textView5, i10, rxbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(bm.o());
        x2bVar3.addView(textView5, x2f.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        xyb.X(textView6, i10, rxbVar);
        textView6.setTextSize(1, 14.0f);
        ms9.p(textView6, 17, null, 2131749771);
        x2bVar3.addView(textView6, x2f.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(rxbVar, context, false);
        ecVar4.a(R.drawable.menu_feature_unique, fi6.M0(2131749777, null), fi6.M0(2131749778, null));
        x2bVar3.addView(r6[0], x2f.o(-1, -2));
        ec ecVar5 = new ec(rxbVar, context, false);
        ecVar5.a(R.drawable.menu_feature_cover, fi6.M0(2131749775, null), fi6.M0(2131749776, null));
        x2bVar3.addView(r6[1], x2f.o(-1, -2));
        ec ecVar6 = new ec(rxbVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(R.drawable.menu_verification, fi6.M0(2131749773, null), fi6.M0(2131749774, null));
        x2bVar3.addView(ecVarArr2[2], x2f.o(-1, -2));
        x2b x2bVar4 = new x2b(this, context, (byte) 3);
        this.x2 = x2bVar4;
        x2bVar4.setOrientation(1);
        x2bVar4.setPadding(bm.M(4.0f) + this.s0, bm.M(10.0f), bm.M(4.0f) + this.s0, bm.M(92.0f));
        a3bVar.addView(x2bVar4, x2f.e(-1, -1, 55));
        ec ecVar7 = new ec(rxbVar, context, false);
        ecVar7.a(R.drawable.menu_feature_unique, fi6.M0(2131749722, null), fi6.M0(2131749723, null));
        x2bVar4.addView(r7[0], x2f.o(-1, -2));
        ec ecVar8 = new ec(rxbVar, context, false);
        ecVar8.a(R.drawable.menu_random, fi6.M0(2131749720, null), fi6.M0(2131749721, null));
        x2bVar4.addView(r7[1], x2f.o(-1, -2));
        ec ecVar9 = new ec(rxbVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(R.drawable.menu_feature_affect, fi6.M0(2131749718, null), fi6.M0(2131749719, null));
        x2bVar4.addView(ecVarArr3[2], x2f.o(-1, -2));
        x2bVar.setAlpha(1.0f);
        x2bVar2.setAlpha(0.0f);
        x2bVar3.setAlpha(0.0f);
        x2bVar4.setAlpha(0.0f);
        l4b l4bVar = new l4b(context, rxbVar, new x0b(this, (byte) 17), new v0b(this, (byte) 26), new v0b(this, (byte) 27), new v0b(this, (byte) 28), new v0b(this, (byte) 29), new g2b(this, (byte) 0), new g2b(this, (byte) 1), new g2b(this, (byte) 2));
        this.W1 = l4bVar;
        l4bVar.N.c.setOnClickListener(new v0b(this, (byte) 22));
        int i12 = this.s0;
        l4bVar.setPadding(i12, 0, i12, 0);
        a3bVar.addView(l4bVar, x2f.e(-1, -2, 55));
        ys ysVar = this.i1;
        this.F1 = true;
        ysVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        xyb.h(i2, rxbVar, frameLayout);
        View view4 = new View(context);
        this.i2 = view4;
        xyb.h(i11, rxbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, x2f.a(-1.0f, 1.0f / bm.p, 55));
        o61 i13 = c4c.i(24, rxbVar, context, true);
        this.b2 = i13;
        i13.i(fi6.M0(2131747473, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = x2f.d(-1, 48.0f, ov7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = bm.M(14.0f) + this.s0;
        d.rightMargin = bm.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        a3bVar.addView(frameLayout, x2f.e(-1, 72, 87));
        o61 o61Var = new o61(rxbVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        this.c2 = o61Var;
        o61Var.i(fi6.M0(2131749672, null), false, true);
        o61Var.setVisibility(8);
        o61Var.setOnClickListener(new v0b(this, (byte) 23));
        FrameLayout.LayoutParams d2 = x2f.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(o61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        xyb.h(i2, rxbVar, frameLayout2);
        dd6 dd6Var3 = new dd6(context, null);
        this.g2 = dd6Var3;
        dd6Var3.setTextSize(1, 12.0f);
        xyb.X(dd6Var3, i4, rxbVar);
        xyb.G(dd6Var3, i4, rxbVar);
        dd6Var3.setGravity(17);
        frameLayout2.addView(dd6Var3, x2f.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        a3bVar.addView(frameLayout2, x2f.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new wo7(this, (byte) 29));
        linearLayout3.setOnClickListener(new v0b(this, (byte) 24));
        on4 on4Var = new on4(context);
        this.R1 = on4Var;
        a3bVar.addView(on4Var, x2f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.j2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        a3bVar.addView(frameLayout3, x2f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        bm.E2(this.k1);
        a3bVar.addView(this.k1, x2f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        y2b y2bVar = new y2b(context);
        this.V1 = y2bVar;
        a3bVar.addView(y2bVar, x2f.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        bm.n2(new kq9(y2bVar, (byte) 9), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, TL_stars.StarGift starGift) {
        if (!s18.p(starGift)) {
            return false;
        }
        gs gsVar = ij7.s1(i).n4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !gsVar.s.f;
    }

    public static boolean C1(int i, long j) {
        return j >= 0 ? wkc.h(i).e() == j : bf2.w(5, ij7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean D1(int i, long j) {
        if (j >= 0) {
            return wkc.h(i).e() == j;
        }
        TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j));
        return M0 != null && M0.creator;
    }

    public static boolean F1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = ri3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(ctb ctbVar, String str, String str2, rxb rxbVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return ctbVar.g(str, str2, null, null);
        }
        float M = bm.M(14.0f);
        TextView s2bVar = new s2b(ctbVar.getContext(), M);
        s2bVar.setTypeface(bm.q1("fonts/rmono.ttf"));
        int i = 0;
        s2bVar.setTextSize(0, M);
        s2bVar.setLineSpacing(bm.M(2.0f), 1.0f);
        xyb.X(s2bVar, vxb.A6, rxbVar);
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
                spannableStringBuilder.setSpan(new cs4(vxb.s6, rxbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        s2bVar.setText(spannableStringBuilder);
        return ctbVar.d(s2bVar, str);
    }

    public static void U0(ctb ctbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = fi6.M0(2131750338, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = fi6.M0(2131750331, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = fi6.M0(2131750339, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        ctbVar.f(str, starGiftAttribute.name, v1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void d2(e eVar) {
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        S.showAsSheet(eVar, kh0Var);
    }

    public static SpannableStringBuilder g2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new ip2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new ip2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        bm.L2(spannableStringBuilder, spannableString, "👌");
        bm.L2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean i1(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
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

    public static boolean j1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
        if (tL_starGiftUnique == tL_starGiftUnique2) {
            return true;
        }
        if (tL_starGiftUnique != null) {
            return tL_starGiftUnique.id == tL_starGiftUnique2.id || TextUtils.equals(tL_starGiftUnique.slug, tL_starGiftUnique2.slug);
        }
        return false;
    }

    public static String k1(int i) {
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        fi6 D0 = fi6.D0();
        return fi6.a0(null, null, 2131742240, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String p1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? fi6.M0(2131750141, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return a37.m(r3.num, ',', sb);
    }

    public static String v1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return fi6.M0(2131749375, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return fi6.M0(2131749376, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return fi6.M0(2131749378, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return fi6.M0(2131749377, null);
        }
        if (!(starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
            return "";
        }
        int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        return i <= 0 ? "<0.1%" : fc.K0(i);
    }

    @Override // wz0, vy0
    public final boolean A() {
        if (this.W2.c(4)) {
            boolean z = this.W1.N.j0;
        }
        return false;
    }

    public final void A2() {
        TL_stars.TL_starGiftUnique x1 = x1();
        TL_wallet.nftItem nftitem = this.a3;
        LinearLayout linearLayout = this.s2;
        if (nftitem == null || x1 == null) {
            linearLayout.setVisibility(8);
            return;
        }
        this.Y1.setVisibility(8);
        this.a2.setVisibility(8);
        linearLayout.setVisibility(0);
        this.t2.a(x1.host_id != null, linearLayout.isAttachedToWindow());
    }

    @Override // vy0
    public final boolean B() {
        if (this.W2.c(4) && this.W1.N.j0) {
            return false;
        }
        return this.c0;
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        wy0 wy0Var = new wy0(this, (byte) 10);
        this.O2 = wy0Var;
        return wy0Var;
    }

    public final boolean B1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c D = c.D(this.a);
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                return peer != null && ri3.n(peer) == wkc.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, y) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final TL_wallet.nftItem B2() {
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (!u2(x1)) {
            return null;
        }
        c D = c.D(this.a);
        if (x1 == null || TextUtils.isEmpty(x1.gift_address)) {
            return null;
        }
        ArrayList arrayList = D.B().b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) obj;
            if (c.b(nftitem2.address, x1.gift_address)) {
                return nftitem2;
            }
        }
        TL_wallet.nftItem nftitem3 = new TL_wallet.nftItem();
        nftitem3.address = x1.gift_address;
        nftitem3.owner_address = D.y();
        nftitem3.index = "";
        nftitem3.name = x1.title + " #" + x1.num;
        nftitem3.gift = x1;
        return nftitem3;
    }

    @Override // vy0
    public final boolean D(MotionEvent motionEvent) {
        if (this.W2.c(4)) {
            boolean z = this.W1.N.j0;
        }
        return false;
    }

    @Override // wz0
    public final int D0() {
        return bm.M(12.0f);
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.Q2;
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!zs8.B(tL_starGiftUnique) || !s18.p(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.a3 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || ri3.n(peer) != wkc.h(this.a).e()) {
            return !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.D(this.a).y());
        }
        return true;
    }

    public final void G1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.D2 = tL_starGiftUnique;
        k2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void H1(de deVar, xa7 xa7Var) {
        deVar.dismiss();
        this.G2 = true;
        h2(xa7Var, null);
        super.show();
    }

    public final void I1(de deVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            deVar.dismiss();
            this.I2 = true;
            j2(savedStarGift, null);
            super.show();
            return;
        }
        deVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            e41 Q = m41.b0(S).Q(R.raw.error, 36, fi6.M0(2131748270, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void J1(long j) {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (this.b2.R || x1 == null || A1(this.a, x1) || E1(x1)) {
            return;
        }
        if (s18.p(x1) && !ij7.s1(this.a).n4.w0.f) {
            e S = LaunchActivity.S();
            dismiss();
            if (S != null) {
                S.presentFragment(new nrb());
                return;
            }
            return;
        }
        if (s18.p(x1)) {
            if (this.D2 == null || !this.E2 || j == wkc.h(this.a).e()) {
                Y0(x1, j, null, true, null);
                return;
            }
            y15 y15Var = new y15(getContext(), this.H0, x1, j);
            y15Var.A1 = new fp1((Object) this, (Object) y15Var, (Object) x1, j, (byte) 9);
            y15Var.show();
            return;
        }
        jk jkVar = x1.resale_ton_only ? jk.b : jk.a;
        if (this.D2 == null || !this.E2 || j == wkc.h(this.a).e()) {
            this.b2.setLoading(true);
            a7b.u(this.a, jkVar).E(x1, j, null, true, new e1b(this, null, jkVar, x1, j, null, true));
        } else {
            y15 y15Var2 = new y15(getContext(), this.H0, x1, j);
            y15Var2.A1 = new xp1(this, y15Var2, x1, j, jkVar, (byte) 4);
            y15Var2.show();
        }
    }

    public final void K1() {
        o2b o2bVar = this.U2;
        if (o2bVar != null && !o2bVar.I) {
            o2bVar.dismiss();
        }
        String r1 = r1();
        o2b o2bVar2 = new o2b(this, getContext(), r1, r1, this.H0);
        this.U2 = o2bVar2;
        o2bVar2.j2 = new fv8(this, (byte) 18);
        o2bVar2.show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        if (((org.telegram.tgnet.TLRPC.TL_messageActionStarGiftUnique) r4).can_craft_at > 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008d, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008b, code lost:
    
        if (r4.can_craft_at > 0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L1() {
        TL_stars.TL_starGiftUnique x1;
        this.X1.setAlpha(this.W2.a(0));
        this.m2.setAlpha(this.W2.a(1));
        this.v2.setAlpha(this.W2.a(2));
        this.x2.setAlpha(this.W2.a(3));
        float a = 1.0f - this.W2.a(4);
        FrameLayout frameLayout = this.f2;
        frameLayout.setAlpha(a);
        q3b q3bVar = this.W2;
        l4b l4bVar = this.W1;
        l4bVar.d(q3bVar);
        ImageView imageView = l4bVar.S;
        if (this.W2.c(0) && (x1 = x1()) != null && !x1.crafted && D1(this.a, ri3.n(x1.owner_id))) {
            xa7 xa7Var = this.B2;
            if (xa7Var != null) {
                TLRPC.Message message = xa7Var.k;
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
            imageView.setVisibility(r4);
            a3b a3bVar = this.P1;
            float b = a3bVar.b();
            this.V1.setAlpha(this.W2.a(0) * Utilities.l(bm.A1(b - r6.getHeight(), 0.0f, bm.M(32.0f))));
            a3bVar.c();
            a3bVar.invalidate();
            frameLayout.setVisibility(this.W2.c(4) ? 8 : 0);
            y2();
        }
        int i = 8;
        imageView.setVisibility(i);
        a3b a3bVar2 = this.P1;
        float b2 = a3bVar2.b();
        this.V1.setAlpha(this.W2.a(0) * Utilities.l(bm.A1(b2 - r6.getHeight(), 0.0f, bm.M(32.0f))));
        a3bVar2.c();
        a3bVar2.invalidate();
        frameLayout.setVisibility(this.W2.c(4) ? 8 : 0);
        y2();
    }

    public final void M1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        if (getContext() == null) {
            return;
        }
        if (tL_error == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
            }
            m41.c0("NULL_ERROR");
            return;
        }
        byte b = 1;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new e2b(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                s18.v(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                m41.e0(tL_error);
                return;
            } else {
                c4c.x(null, 2131750641, m41.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.u0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = fi6.M0(2131749837, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = vxb.d5;
        xyb.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((fi6.a0 ? 5 : 3) | 48);
        textView.setText(bm.V2(fi6.M0(2131749841, null)));
        linearLayout.addView(textView, x2f.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, x2f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(fi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), fi6.a0 ? 0 : bm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xyb.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        xyb.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((fi6.a0 ? 5 : 3) | 48);
        textView2.setText(bm.V2(fi6.M0(2131749840, null)));
        if (fi6.a0) {
            linearLayout2.addView(textView2, x2f.o(-1, -2));
            linearLayout2.addView(imageView, x2f.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, x2f.o(-2, -2));
            linearLayout2.addView(textView2, x2f.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, x2f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(fi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), fi6.a0 ? 0 : bm.M(11.0f), 0);
        xyb.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        xyb.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((fi6.a0 ? 5 : 3) | 48);
        textView3.setText(bm.V2(fi6.M0(2131749839, null)));
        if (fi6.a0) {
            linearLayout3.addView(textView3, x2f.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, x2f.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, x2f.o(-2, -2));
            linearLayout3.addView(textView3, x2f.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(fi6.M0(2131749836, null), new gja(this, (byte) 13));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            xyb.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            ms9.p(textView4, (fi6.a0 ? i : 3) | 48, null, 2131749838);
            linearLayout.addView(textView4, x2f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(fi6.M0(2131747473, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(deVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    public final void N1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        if (!s18.A(x1)) {
            g9b.k1(getContext(), this.a, x1, new k2b(this, x1, (byte) 2), this.H0);
        } else if (c1()) {
            S1();
        } else {
            s18.v(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(x1.fixed_sale));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ed A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O1() {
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
        i0d i0dVar = this.b3;
        if (i0dVar != null) {
            i = ((e) i0dVar.c).currentAccount;
            if (!e3d.G(i, i0dVar.a.slug)) {
                i0d i0dVar2 = this.b3;
                e3d e3dVar = i0dVar2.c.p0;
                if (e3dVar == null || (nftitem = i0dVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(e3dVar.Q0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    m41 j3 = j();
                    rxb rxbVar = this.H0;
                    TL_stars.TL_starGiftUnique x1 = x1();
                    ArrayList arrayList2 = new ArrayList(ij7.s1(i2).n4.z0.f);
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
                        if (x1 == null || (str4 = x1.title) == null || !lowerCase.equals(str4.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase(locale))) {
                            a7b v = a7b.v(i2, z);
                            v.U();
                            ArrayList arrayList4 = v.H;
                            int size2 = arrayList4.size();
                            ArrayList arrayList5 = arrayList4;
                            int i5 = z;
                            while (i5 < size2) {
                                Object obj = arrayList5.get(i5);
                                int i6 = i5 + 1;
                                tL_starGiftUnique = x1;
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
                                x1 = tL_starGiftUnique;
                                str7 = str2;
                                i5 = i6;
                            }
                            tL_starGiftUnique = x1;
                            j = 0;
                            str = null;
                            if (str != null) {
                                str = str6.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
                            }
                            String str9 = str;
                            SpannableString spannableString = new SpannableString(str9);
                            spannableString.setSpan(new r2b(new boolean[1], i2, context, rxbVar, j, str9, str6), 0, spannableString.length(), 33);
                            arrayList3.add(spannableString);
                            z = 0;
                            i3 = i4;
                            x1 = tL_starGiftUnique;
                        } else {
                            str3 = x1.title;
                            j2 = x1.gift_id;
                            tL_starGiftUnique = x1;
                        }
                        str = str3;
                        j = j2;
                        if (str != null) {
                        }
                        String str92 = str;
                        SpannableString spannableString2 = new SpannableString(str92);
                        spannableString2.setSpan(new r2b(new boolean[1], i2, context, rxbVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        x1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = fi6.V(null, null, 2131742659, objArr);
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
                        V = fi6.V(null, null, 2131742660, spannableStringBuilder, o40.h(1, arrayList3));
                    }
                    e41 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    i31 i31Var = M.e;
                    if (i31Var instanceof l31) {
                        TextView textView = ((l31) i31Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            i0d i0dVar3 = this.b3;
            dismiss();
            Objects.requireNonNull(i0dVar3);
            bm.g3(new wea(i0dVar3, (byte) 19), 250L);
        }
    }

    @Override // wz0
    public final boolean P0() {
        return false;
    }

    public final void P1() {
        if (wkc.h(this.a).p() && (F1(this.a, x1()) || this.T2)) {
            x2(false);
            return;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        TLRPC.Peer peer = x1.owner_id;
        if (peer == null) {
            peer = x1.host_id;
        }
        long n = ri3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(x1.title);
        sb.append(" #");
        this.w2.setText(fi6.a0(null, null, 2131749770, a37.m(x1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131749772, null));
        if (!wkc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            ip2 ip2Var = this.S2;
            if (ip2Var == null) {
                ip2Var = new ip2(R.drawable.msg_mini_lock3, 0);
                this.S2 = ip2Var;
            }
            spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        o61 o61Var = this.b2;
        o61Var.i(spannableStringBuilder, true, true);
        o61Var.g(null, true);
        o61Var.setOnClickListener(new v0b(this, (byte) 10));
        this.W1.setWearPreview(ij7.s1(this.a).b2(n));
        w2(2, true, null);
    }

    public final void Q1(boolean z) {
        int i;
        xa7 xa7Var = this.B2;
        int i2 = 0;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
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
            alertDialog$Builder.a.S = fi6.M0(2131749714, null);
            alertDialog$Builder.a.U = fi6.a0(null, null, 2131749715, fi6.x(i, true));
            o40.v(null, 2131747473, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(x1.gift_address) && !ij7.s1(this.a).n4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = fi6.M0(2131749729, null);
            alertDialog$Builder2.a.U = fi6.M0(2131749730, null);
            o40.v(null, 2131747473, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.b(this.a, x1.gift_id, x1.getDocument(), x1.title);
            if (a1()) {
                n3b n3bVar = this.W1.N;
                TL_stars.TL_starGiftUnique x12 = x1();
                if (x12 == null) {
                    n3bVar.getClass();
                } else {
                    while (true) {
                        l3b[] l3bVarArr = n3bVar.n;
                        if (i2 >= l3bVarArr.length) {
                            break;
                        }
                        l3b l3bVar = l3bVarArr[i2];
                        TL_stars.StarGift starGift = l3bVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            l3bVar.a(x12, true);
                            break;
                        }
                        i2++;
                    }
                    n3bVar.e(true);
                }
            }
        }
        this.W1.N.setOnCraft(new d1b(this, b));
        if (this.R2 == null) {
            cm9 cm9Var = new cm9(this.a, x1.gift_id);
            this.R2 = cm9Var;
            cm9Var.a();
        }
        this.W1.N.setOnAddGift(new k2b(this, x1, b));
        this.W1.N.setOnClose(new h2b(this, (byte) 2));
        this.W1.N.setOnPendingTap(new h2b(this, (byte) 3));
        w2(4, true, null);
    }

    public final void R1(long j) {
        byte b = 0;
        if (j <= 0 || !klc.c(ij7.s1(this.a).Y1(j))) {
            new n35(getContext(), this.a, j, null, new a1b(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, bm.V2(fi6.a0(null, null, 2131743300, ri3.s(j)))).k(false);
        }
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        byte b = 0;
        if (x1 == null || !x1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = fi6.M0(2131750213, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131749582, null);
            alertDialog$Builder.j(fi6.M0(2131750383, null), new n1b(this, b));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (c1()) {
            y18 y18Var = new y18(this.a, this.H0, new g1b(this, r5, x1, (byte) 1), getContext());
            y18[] y18VarArr = {y18Var};
            jk jkVar = jk.b;
            long j = x1.getResellAmount(jkVar).b;
            y18Var.q1 = true;
            y18Var.r1 = j;
            y18Var.n1.setText(fi6.M0(2131750213, null));
            if (j > 0) {
                String b2 = ik.j(j, jkVar).b();
                EditTextBoldCursor editTextBoldCursor = y18Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                y18Var.s1 = true;
                editTextBoldCursor.setText(b2);
                y18Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            y18Var.y0(y18Var.o1);
            y18VarArr[0].show();
        }
    }

    public final void T1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (c1()) {
            y18[] y18VarArr = new y18[1];
            y18VarArr[0] = new y18(this.a, this.H0, new g1b(this, y18VarArr, x1, (byte) 0), getContext());
            gs gsVar = ij7.s1(this.a).n4;
            y18 y18Var = y18VarArr[0];
            boolean z = (x1 == null || !x1.onchain_sale) ? gsVar.t.f : x1.fixed_sale;
            y18Var.t1 = z;
            if (!y18Var.q1) {
                y18Var.n1.setText(fi6.M0(z ? 2131749457 : 2131749444, null));
            }
            y18Var.y0(y18Var.o1);
            y18VarArr[0].show();
        }
    }

    public final void U1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            rxb rxbVar = this.H0;
            o61 o61Var = this.b2;
            Objects.requireNonNull(o61Var);
            lc7 lc7Var = new lc7(o61Var, (byte) 7);
            m41 j = j();
            x0b x0bVar = new x0b(this, (byte) 9);
            HashMap hashMap = s18.a;
            if (x1 == null || TextUtils.isEmpty(x1.slug)) {
                return;
            }
            TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
            cancelstargiftonchainsale.slug = x1.slug;
            s18.s(context, i, cancelstargiftonchainsale, Boolean.valueOf(x1.fixed_sale), rxbVar, lc7Var, j, new db5(x1, context, i, rxbVar, s18.j(x1), x0bVar), null);
        }
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        a4b a4bVar;
        Runnable runnable;
        Runnable cy8Var;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = fi6.M0(2131750338, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = fi6.M0(2131750331, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = fi6.M0(2131750339, null);
            c = 0;
        }
        if (this.K2 || ((a4bVar = this.J2) != null && a4bVar.o)) {
            f4b f4bVar = new f4b(getContext(), this.H0, new d1b(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            ctb ctbVar = this.Z1;
            tableRow.addView(new btb(ctbVar, M0), layoutParams);
            tableRow.addView(new zsb(ctbVar, f4bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            ctbVar.addView(tableRow);
            a4b a4bVar2 = this.J2;
            if (a4bVar2 != null) {
                if (c == 0) {
                    a4bVar2.d = f4bVar;
                }
                if (c == 1) {
                    a4bVar2.c = f4bVar;
                }
                if (c == 2) {
                    a4bVar2.b = f4bVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        k61[] k61VarArr = new k61[1];
        Integer[] numArr = new Integer[1];
        String v1 = v1(starGiftAttribute.rarity, numArr);
        boolean z = this.M2 != null && (n1() instanceof TL_stars.TL_starGiftUnique);
        if (z) {
            cy8Var = new hra((Object) this, (Object) starGiftAttribute, (byte) 7);
        } else {
            if (!(starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
                runnable = null;
                TableRow f = this.Z1.f(M0, starGiftAttribute.name, v1, runnable, numArr[0]);
                k61VarArr[0] = (k61) ((zsb) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof zsb) {
                    zsb zsbVar = (zsb) childAt;
                    if (zsbVar.getChildCount() > 0 && (zsbVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) zsbVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (l61 l61Var : (l61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), l61.class)) {
                                l61Var.n = bm.M(1.0f);
                                int u0 = vxb.u0(vxb.C6, this.H0);
                                Integer num = l61Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(u0);
                                    l61Var.f = num;
                                }
                                l61Var.h = num.intValue() == u0 ? 0.12f : 0.14f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new w1b(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), bm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    n91 n91Var = new n91(getContext(), vxb.u0(vxb.C6, this.H0));
                    n91Var.setContentDescription(fi6.M0(2131749682, null));
                    n91Var.setOnClickListener(new jra(f, (byte) 4));
                    h9f.b(n91Var, 0.15f, 1.5f);
                    viewGroup.addView(n91Var, x2f.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new xn3(runnable, (byte) 8));
                return;
            }
            cy8Var = new cy8((Object) this, (Object) zArr, (Object) starGiftAttribute, (Object) k61VarArr, (byte) 28);
        }
        runnable = cy8Var;
        TableRow f2 = this.Z1.f(M0, starGiftAttribute.name, v1, runnable, numArr[0]);
        k61VarArr[0] = (k61) ((zsb) f2.getChildAt(1)).getChildAt(0);
        if (z) {
        }
    }

    public final void V1(long j) {
        sm5 sm5Var = this.w3;
        if (sm5Var != null) {
            sm5Var.f(true);
            this.w3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S == null || klc.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == wkc.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void W0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        rxb rxbVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        xyb.s(imageView, i3, rxbVar, mode);
        linearLayout.addView(imageView, x2f.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = vxb.l5;
        xyb.X(textView, i4, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, x2f.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            xyb.s(imageView2, i4, this.H0, mode);
            linearLayout.addView(imageView2, x2f.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void W1(boolean z, u11 u11Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        vh vhVar = new vh((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.Z = b;
        twoStepVerificationActivity.b0 = vhVar;
        twoStepVerificationActivity.a0 = o1();
        twoStepVerificationActivity.y0(new gza(this, runnable, u11Var, twoStepVerificationActivity));
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            a7b.v(this.a, false).M(m1());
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
            a7b.v(this.a, false).M(m1());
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
                j2(savedStarGift2, this.A2);
                this.m3 = null;
                this.K2 = false;
                s6b s6bVar = this.A2;
                if (s6bVar != null) {
                    s6bVar.d();
                } else {
                    a7b.v(this.a, false).M(this.O1);
                }
                bm.f3(runnable);
                return;
            }
        }
        if (this.A2 == null) {
            a7b.v(this.a, false).M(m1());
        }
        this.K2 = true;
        this.z2 = null;
        this.y2 = false;
        xa7 xa7Var = new xa7(this.a, message, false, false);
        xa7Var.P5();
        h2(xa7Var, this.A2);
        this.m3 = null;
        this.K2 = false;
        bm.f3(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X1() {
        int i;
        TLRPC.Message message;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        int i2;
        int i3;
        TLRPC.Message message2;
        TLRPC.Message message3;
        sm5 sm5Var = this.w3;
        if (sm5Var != null) {
            sm5Var.f(true);
            this.w3 = null;
        }
        if (t2()) {
            return;
        }
        xa7 xa7Var = this.B2;
        if (xa7Var != null && (message3 = xa7Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    xa7 xa7Var2 = this.B2;
                    if (xa7Var2 != null && (message2 = xa7Var2.k) != null) {
                        TLRPC.MessageAction messageAction2 = message2.action;
                        if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            i3 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_transfer_at;
                            s2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    TL_stars.SavedStarGift savedStarGift = this.z2;
                    i3 = savedStarGift != null ? savedStarGift.can_transfer_at : 0;
                    s2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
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
                        p25 p25Var = new p25();
                        p25Var.a = fi6.M0(2131749851, null);
                        p25Var.c = true;
                        p25Var.d = max;
                        p25Var.e = new dh(this, currentTime, i2, max, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        r25 r25Var = new r25(context2, i4, false, zk0.a(i4).b(), null, p25Var, this.H0);
                        r25[] r25VarArr = {r25Var};
                        r25Var.show();
                        return;
                    }
                }
                xa7 xa7Var3 = this.B2;
                if (xa7Var3 == null || (message = xa7Var3.k) == null) {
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
                        p25 p25Var2 = new p25();
                        p25Var2.a = fi6.M0(2131749851, null);
                        p25Var2.c = true;
                        p25Var2.d = max;
                        p25Var2.e = new dh(this, currentTime2, i2, max, r25VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        r25 r25Var2 = new r25(context22, i42, false, zk0.a(i42).b(), null, p25Var2, this.H0);
                        r25[] r25VarArr2 = {r25Var2};
                        r25Var2.show();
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

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, y15 y15Var) {
        m41 j2;
        s6b s6bVar = this.A2;
        if (y15Var != null) {
            my0 my0Var = y15Var.c;
            bm.w1(my0Var.findFocus());
            j2 = new m41(my0Var, this.H0);
        } else {
            j2 = j();
        }
        byte b = 0;
        s18.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new k1b(this, y15Var, b), j2, new l1b(this, y15Var, b), new m1b(s6bVar, tL_starGiftUnique, (byte) 0), null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, qmc qmcVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder V2;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(j));
            str = klc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j));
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
        linearLayout.addView(new p3b(getContext(), x1, chat), x2f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        xyb.X(textView, vxb.d5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            V2 = spannableStringBuilder;
        } else {
            V2 = bm.V2(j2 > 0 ? fi6.K("Gift2TransferPriceText", (int) j2, ',', o1(), ri3.s(j)) : fi6.a0(null, null, 2131749850, o1(), str));
        }
        textView.setText(V2);
        linearLayout.addView(textView, x2f.t(-1, -2, 48, 24, 4, 24, 4));
        ctb ctbVar = new ctb(getContext(), this.H0);
        U0(ctbVar, a7b.i(x1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(ctbVar, a7b.i(x1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(ctbVar, a7b.i(x1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(x1.slug) && (x1.flags & 256) != 0) {
            mj0.h();
            ctbVar.g(fi6.M0(2131749329, null), o40.j("~", mj0.f(x1.value_currency, mj0.h().g(x1.value_currency), x1.value_amount, true)), null, null);
        }
        linearLayout.addView(ctbVar, x2f.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? g9b.U0(fi6.a0(null, null, 2131749857, Integer.valueOf((int) j2))) : fi6.M0(2131749858, null), new z72(qmcVar, (byte) 3));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.V0 = z;
        deVar.show();
    }

    public final boolean Z0() {
        TLRPC.Peer peer;
        if (q1() == null) {
            return false;
        }
        xa7 xa7Var = this.B2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (xa7Var != null) {
            TLRPC.MessageAction messageAction = xa7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!xa7Var.Q3() || ((xa7.B0(this.B2.k) > wkc.h(this.a).e() ? 1 : (xa7.B0(this.B2.k) == wkc.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && D1(this.a, ri3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) ij7.s1(this.a).n4.E3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.B2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                int g = ((int) ij7.s1(this.a).n4.E3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i = this.a;
                long j = this.O1;
                if (D1(i, j)) {
                    int i2 = this.z2.flags;
                    if (((j < 0 ? 2048 : 8) & i2) != 0 && (i2 & 16) != 0 && (i2 & 2) != 0 && g > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void Z1(long j, qmc qmcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            xa7 xa7Var = this.B2;
            if (xa7Var == null || (message = xa7Var.k) == null) {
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
        Y1(j, j2, null, true, qmcVar);
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null || x1.crafted || s18.p(x1) || !D1(this.a, ri3.n(x1.owner_id))) {
            return false;
        }
        xa7 xa7Var = this.B2;
        if (xa7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                i = savedStarGift.can_craft_at;
            }
        }
        TLRPC.Message message = xa7Var.k;
        if (message == null) {
            return false;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return false;
        }
        i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
        return i > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= i;
    }

    public final void a2() {
        TL_stars.InputSavedStarGift q1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        sm5 sm5Var = this.w3;
        if (sm5Var != null) {
            sm5Var.f(true);
            this.w3 = null;
        }
        if (this.X2 != null || (q1 = q1()) == null) {
            return;
        }
        xa7 xa7Var = this.B2;
        long j4 = this.O1;
        if (xa7Var != null) {
            TLRPC.MessageAction messageAction = xa7Var.k.action;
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
            z4 = tL_messageActionStarGift.prepaid_upgrade ? ri3.n(tL_messageActionStarGift.from_id) != this.B2.a1() : tL_messageActionStarGift.upgrade_separate;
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
            textView.setText(fi6.M0(z3 ? 2131750349 : 2131750350, null));
        } else if (z2) {
            textView.setText(fi6.M0(2131750347, null));
        } else {
            textView.setText(fi6.M0(2131750348, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        yi2 yi2Var = this.q2;
        yi2Var.a(z5, false);
        if (this.m3 == null) {
            a7b.v(this.a, false).H(j2, new a1b(this, (byte) 2));
        } else if (j3 > j || this.q3 != null) {
            b2();
            return;
        }
        if (j3 > j || this.q3 != null) {
            return;
        }
        this.p3 = true;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        if (TextUtils.isEmpty(str)) {
            TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = yi2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = q1;
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ij7.s1(this.a).j1(j4);
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = fy0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new n2b(this, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b1() {
        if (this.a3 == null && q1() != null) {
            xa7 xa7Var = this.B2;
            if (xa7Var != null) {
                TLRPC.Message message = xa7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean Q3 = xa7Var.Q3();
                            boolean z = xa7.B0(this.B2.k) == wkc.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return D1(this.a, ri3.n(peer));
                            }
                            if (!Q3 || z) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                TL_stars.SavedStarGift savedStarGift = this.z2;
                if (savedStarGift != null) {
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (!(starGift2 instanceof TL_stars.TL_starGift) || starGift2.limited || starGift2.availability_total > 0 || starGift2.auction || savedStarGift.refunded || !D1(this.a, this.O1)) {
                    }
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
    public final void b2() {
        long j;
        boolean z;
        boolean z2;
        byte b;
        int i;
        String M0;
        String M02;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        xa7 xa7Var = this.B2;
        if (xa7Var != null) {
            TLRPC.MessageAction messageAction = xa7Var.k.action;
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
        if (this.m3 != null) {
            if (j > 0 || this.q3 != null) {
                long j2 = 0;
                if (this.q3 != null) {
                    for (int i2 = 0; i2 < this.q3.invoice.prices.size(); i2++) {
                        j2 += this.q3.invoice.prices.get(i2).amount;
                    }
                }
                a4b a4bVar = this.J2;
                l4b l4bVar = this.W1;
                if (a4bVar == null) {
                    a4bVar = new a4b(l4bVar);
                    this.J2 = a4bVar;
                }
                ArrayList arrayList = this.m3;
                l4b l4bVar2 = a4bVar.a;
                ArrayList arrayList2 = a4bVar.g;
                ArrayList arrayList3 = a4bVar.f;
                ArrayList arrayList4 = a4bVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((y3b) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = a7b.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    y3b y3bVar = new y3b(l4bVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (l4bVar2.isAttachedToWindow() && y3bVar.c) {
                        y3bVar.d.I();
                    }
                    arrayList4.add(y3bVar);
                }
                ArrayList j4 = a7b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new x3b((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = a7b.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new z3b((TL_stars.starGiftAttributePattern) obj4));
                }
                l4bVar.setPreviewingAttributes(this.m3);
                long j6 = this.O1;
                if (z) {
                    z2 = true;
                    l4bVar.i(1, fi6.M0(2131750010, null), fi6.a0(null, null, 2131750011, ri3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    l4bVar.i(1, fi6.M0(2131749788, null), fi6.M0(2131749789, null), null);
                }
                o61 o61Var = this.b2;
                o61Var.setFilled(z2);
                o61Var.g(null, z2);
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.o3 != null) {
                        for (int i7 = 0; i7 < this.o3.size(); i7++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) this.o3.get(i7);
                            if (starGiftUpgradePrice.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    ArrayList arrayList5 = this.n3;
                    FrameLayout frameLayout = this.h2;
                    if (arrayList5 == null || starGiftUpgradePrice == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.g2.setText(bm.H2(bm.Q2("**" + fi6.M0(2131749807, null) + "**", -1, 0, new x0b(this, (byte) 4), null), false, bm.M(0.6666667f), bm.M(0.66f)));
                    }
                    y2();
                    ip2[] ip2VarArr = this.r3;
                    if (z) {
                        o61Var.i(g9b.V0(fi6.a0(null, null, 2131750015, Long.valueOf(j2)), 1.13f, ip2VarArr), true, true);
                    } else {
                        o61Var.i(g9b.V0(fi6.a0(null, null, 2131749814, Long.valueOf(j2)), 1.13f, ip2VarArr), true, true);
                    }
                } else {
                    o61Var.i(fi6.M0(2131751776, null), true, true);
                }
                o61Var.setOnClickListener(new v0b(this, (byte) 12));
                View view = this.o2;
                ec[] ecVarArr = this.n2;
                LinearLayout linearLayout = this.p2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    ec ecVar = ecVarArr[0];
                    String M03 = fi6.M0(2131749802, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = fi6.a0(null, null, 2131750014, ri3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = fi6.M0(2131749804, null);
                    }
                    ecVar.a(R.drawable.menu_feature_unique, M03, M0);
                    ec ecVar2 = ecVarArr[i];
                    String M04 = fi6.M0(2131749799, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = ri3.r(this.a, j6);
                        M02 = fi6.a0(null, null, 2131750013, objArr);
                    } else {
                        M02 = fi6.M0(2131749801, null);
                    }
                    ecVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ecVarArr[b].a(R.drawable.menu_feature_tradable, fi6.M0(2131749796, null), z ? fi6.a0(null, null, 2131750012, ri3.r(this.a, j6)) : fi6.M0(2131749798, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ecVarArr[0].a(R.drawable.menu_feature_unique, fi6.M0(2131749802, null), fi6.M0(2131749313, null));
                    ecVarArr[1].a(R.drawable.menu_feature_tradable, fi6.M0(2131749796, null), fi6.M0(2131749311, null));
                    ecVarArr[2].a(R.drawable.menu_wear, fi6.M0(2131749308, null), fi6.M0(2131749309, null));
                }
                bm.f3(new z0b(this, j2, b));
            }
        }
    }

    public final boolean c1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null || TextUtils.isEmpty(x1.slug)) {
            return false;
        }
        if (this.a3 == null && !E1(x1) && !B1(x1) && (!s18.A(x1) || !C1(this.a, ri3.n(x1.owner_id)))) {
            return false;
        }
        gs gsVar = ij7.s1(this.a).n4;
        if (gsVar.w0.f) {
            return gsVar.s.f || gsVar.t.f || E1(x1);
        }
        return false;
    }

    public final void c2() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (t2() || B2() == null || x1 == null || TextUtils.isEmpty(x1.slug)) {
            return;
        }
        p25 p25Var = new p25();
        p25Var.a = fi6.M0(2131749851, null);
        p25Var.b = true;
        p25Var.e = new i2b(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        r25 r25Var = new r25(context, i, false, zk0.a(i).b(), null, p25Var, this.H0);
        r25[] r25VarArr = {r25Var};
        r25Var.show();
    }

    public final boolean d1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        return (!this.d2 || !this.E2 || this.D2 == null || x1 == null || x1.resell_amount == null || w1() != wkc.h(this.a).e() || A1(this.a, x1) || E1(x1)) ? false : true;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.J3;
        l4b l4bVar = this.W1;
        if (i != i3) {
            if (i == ov7.e4) {
                l4bVar.setInWallet(this.d3 == null && this.a3 == null && u2(x1()));
                return;
            }
            return;
        }
        if (this.A2 == ((r6b) objArr[1])) {
            n3b n3bVar = l4bVar.N;
            if (n3bVar == null || !n3bVar.j0) {
                z2();
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        if (this.W2.c(4) && this.W1.N.j0) {
            return;
        }
        cm9 cm9Var = this.R2;
        if (cm9Var != null) {
            cm9Var.b();
            this.R2 = null;
        }
        e41.h(this.c);
        a4b a4bVar = this.J2;
        if (a4bVar != null) {
            a4bVar.a();
        }
        super.dismiss();
    }

    public final void e1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = fi6.M0(2131750215, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131750216, null);
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 != null && !TextUtils.isEmpty(x1.slug)) {
            alertDialog$Builder.j(fi6.M0(2131747447, null), new j2b(this, x1, (byte) 1));
        }
        zs8.z(null, 2131752564, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder e2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = ri3.q(ij7.s1(this.a).b2(ri3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return bm.Q2(fi6.a0(null, null, 2131749991, o40.j("@", q)), -1, 0, new h1b(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void f1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, u11 u11Var, r25 r25Var) {
        TL_wallet.nftItem B2 = B2();
        TL_stars.TL_starGiftUnique x1 = x1();
        if (B2 == null || x1 == null || TextUtils.isEmpty(x1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.a3 != null;
        String o1 = o1();
        u11Var.d();
        v1b v1bVar = new v1b(this, j2, u11Var, j, x1, B2, r25Var, z, o1);
        if (stargiftdepositpayload != null) {
            v1bVar.a(stargiftdepositpayload);
            return;
        }
        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
        depositstargift.peer = ij7.s1(this.a).j1(j);
        depositstargift.slug = x1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new tc(b), new wv0((Object) this, (Object) u11Var, (Object) r25Var, (Object) v1bVar, (byte) 16));
    }

    public final SpannableStringBuilder f2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return e2(starGift.released_by);
    }

    public final void g1(long j, qmc qmcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift q1 = q1();
        if (q1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                xa7 xa7Var = this.B2;
                if (xa7Var == null || (message = xa7Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = ri3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.O1;
            }
            long j3 = n;
            if (j2 <= 0) {
                TL_stars.transferStarGift transferstargift = new TL_stars.transferStarGift();
                transferstargift.stargift = q1;
                transferstargift.to_id = ij7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new rv6(this, qmcVar, j, j3, (byte) 2));
                return;
            }
            a7b v = a7b.v(this.a, false);
            if (!v.e) {
                v.o(new y99((Object) this, (Object) v, j, (Object) qmcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = q1;
            tL_inputInvoiceStarGiftTransfer.to_id = ij7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = fy0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new ig5(this, tL_inputInvoiceStarGiftTransfer, j, j3, qmcVar));
        }
    }

    public final void h1() {
        TL_stars.InputSavedStarGift q1;
        long j;
        o61 o61Var = this.b2;
        if (o61Var.R || (q1 = q1()) == null) {
            return;
        }
        xa7 xa7Var = this.B2;
        String str = null;
        long j2 = 0;
        if (xa7Var != null) {
            TLRPC.MessageAction messageAction = xa7Var.k.action;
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
        if (j > 0 || this.q3 != null) {
            o61Var.setLoading(true);
            yi2 yi2Var = this.q2;
            if (j > 0) {
                TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                upgradestargift.keep_original_details = yi2Var.a.q;
                upgradestargift.stargift = q1;
                ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new zr7(this, q1, (byte) 29));
                return;
            }
            int i = 0;
            a7b v = a7b.v(this.a, false);
            if (!v.e) {
                v.o(new hra((Object) this, (Object) v, (byte) 11));
                return;
            }
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = this.q3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = yi2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = q1;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ij7.s1(this.a).j1(this.O1);
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = this.q3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new ou0((Object) this, (Object) str, (Object) q1, j2, (byte) 5));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:321:0x0377, code lost:
    
        if (D1(r58.a, ri3.n(r7)) != false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0387, code lost:
    
        if (r46 > 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x03d2, code lost:
    
        if (r44 == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x03d4, code lost:
    
        if (r31 == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x03d8, code lost:
    
        if (r28 <= 0) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x03da, code lost:
    
        r6 = null;
        r4 = fi6.a0(null, null, 2131750114, r36);
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x03eb, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x03ef, code lost:
    
        if (r10 == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x03f1, code lost:
    
        if (r25 != false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x03f3, code lost:
    
        r4 = fi6.a0(null, null, 2131750092, r36);
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0400, code lost:
    
        if (r25 == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0402, code lost:
    
        r4 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0407, code lost:
    
        r4 = fi6.K(r4, (int) r8, ',', r36);
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0415, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0405, code lost:
    
        r4 = "Gift2InfoOut";
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0418, code lost:
    
        if (r25 == false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x041a, code lost:
    
        if (r40 == false) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x041c, code lost:
    
        r4 = "Gift2InfoChannelConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0429, code lost:
    
        r4 = fi6.H(',', r4, (int) r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x041f, code lost:
    
        r4 = "Gift2InfoConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0422, code lost:
    
        if (r40 == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0424, code lost:
    
        r4 = "Gift2Info3Channel";
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0427, code lost:
    
        r4 = "Gift2Info3";
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x03d0, code lost:
    
        if (r5 > 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00db, code lost:
    
        if (r5.id != r11.id) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0965  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x08c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x07ee  */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17, types: [btb[], ip2[], k61[]] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h2(xa7 xa7Var, s6b s6bVar) {
        boolean z;
        TL_stars.StarGift starGift;
        TLRPC.Peer peer;
        TLRPC.Peer peer2;
        long j;
        long j2;
        int i;
        boolean z2;
        boolean z3;
        TLRPC.Peer peer3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        boolean z4;
        boolean z5;
        String str;
        boolean z6;
        boolean z7;
        boolean z8;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String a0;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i2;
        TLRPC.TL_textWithEntities tL_textWithEntities4;
        String M0;
        String str2;
        String str3;
        String str4;
        char c;
        CharSequence charSequence;
        int i3;
        CharSequence concat;
        int i4;
        ctb ctbVar;
        TL_stars.StarGift starGift2;
        TLRPC.TL_textWithEntities tL_textWithEntities5;
        String str5;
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
        String M02;
        ?? r13;
        CharSequence charSequence3;
        String str6;
        String M03;
        a4b a4bVar;
        String str7;
        String str8;
        boolean z14;
        String M04;
        dd6 dd6Var;
        int i7;
        int i8;
        TLObject b2;
        boolean z15;
        boolean z16;
        a4b a4bVar2;
        TL_stars.InputSavedStarGift q1;
        if (xa7Var == null || xa7Var.k == null) {
            return;
        }
        boolean z17 = false;
        this.y2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities6 = null;
        this.z2 = null;
        this.B2 = xa7Var;
        this.A2 = s6bVar;
        this.V1.set(xa7Var);
        long e = wkc.h(this.a).e();
        boolean z18 = xa7.B0(xa7Var.k) == e;
        TLRPC.MessageAction messageAction = xa7Var.k.action;
        boolean z19 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        l4b l4bVar = this.W1;
        o61 o61Var = this.b2;
        if (!z19) {
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return;
            }
            if (!(((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift instanceof TL_stars.TL_starGift)) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique) {
                    if (tL_messageActionStarGiftUnique.name_hidden) {
                        b2 = null;
                    } else {
                        ij7 s1 = ij7.s1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        b2 = s1.b2(peer4 != null ? ri3.n(peer4) : xa7Var.a1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z20 = tL_messageActionStarGiftUnique.refunded;
                    k2(tL_starGiftUnique, z20, b2, tL_messageActionStarGiftUnique.message);
                    z11 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift4 = tL_messageActionStarGiftUnique.gift;
                    boolean z21 = (tL_messageActionStarGiftUnique.upgrade ^ true) == xa7Var.Q3();
                    if (xa7.B0(xa7Var.k) == e) {
                        z21 = false;
                    }
                    if (!this.H2 && !this.I2 && this.B2 != null && (q1 = q1()) != null) {
                        this.H2 = true;
                        a7b.v(this.a, false).J(q1, new a1b(this, b));
                    }
                    if (this.K2 || (a4bVar2 = this.J2) == null || !a4bVar2.o || (r5 = a4bVar2.l) == null) {
                        z15 = z21;
                        z16 = z20;
                    } else {
                        z15 = z21;
                        if (starGift4 != null) {
                            z16 = z20;
                        } else {
                            z16 = z20;
                        }
                        a4bVar2.a();
                        this.J2 = null;
                        l4bVar.b.setAlpha(1.0f);
                        l4bVar.c.setAlpha(0.0f);
                    }
                    z3 = false;
                    peer3 = null;
                    z7 = z18;
                    starGift2 = starGift4;
                    z13 = z15;
                    z12 = z16;
                    z9 = true;
                    str5 = null;
                    if (this.j3) {
                        o61Var.setFilled(z9);
                        o61Var.i(fi6.M0(2131749731, str5), false, z9);
                        o61Var.setOnClickListener(new v0b(this, (byte) 19));
                    }
                    if (starGift2 != null) {
                        str7 = null;
                        str8 = null;
                    } else {
                        str7 = starGift2.owner_address;
                        str8 = starGift2.gift_address;
                    }
                    z14 = starGift2 == null && starGift2.host_id != null;
                    dd6 dd6Var2 = this.Y1;
                    if (!z12) {
                        dd6Var2.setVisibility(0);
                        dd6Var2.setText(fi6.M0(2131749993, null));
                        xyb.X(dd6Var2, vxb.k7, this.H0);
                    } else if (z14 && !TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                        dd6Var2.setVisibility(0);
                        dd6Var2.setText(bm.H2(bm.Q2(fi6.M0(2131750130, null), -1, 0, new h1b(this, str8, (byte) 2), null), true, bm.M(2.6666667f), bm.M(0.66f)));
                        xyb.X(dd6Var2, vxb.k5, this.H0);
                    } else if (TextUtils.isEmpty(str7) && TextUtils.isEmpty(str8) && z17 && !z7) {
                        dd6Var2.setVisibility(0);
                        if (z13) {
                            M04 = fi6.a0(null, null, (tL_textWithEntities6 == null || TextUtils.isEmpty(tL_textWithEntities6.text)) ? 2131750036 : 2131750035, ri3.s(xa7.B0(xa7Var.k)));
                        } else {
                            M04 = fi6.M0((tL_textWithEntities6 == null || TextUtils.isEmpty(tL_textWithEntities6.text)) ? 2131750129 : 2131750128, null);
                        }
                        dd6Var2.setText(M04);
                        xyb.X(dd6Var2, vxb.k5, this.H0);
                    } else {
                        dd6Var2.setVisibility(8);
                    }
                    dd6Var = this.a2;
                    if (z14 && !TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                        dd6Var.setVisibility(0);
                        dd6Var.setText(bm.H2(bm.Q2(fi6.M0(2131750130, null), -1, 0, new h1b(this, str8, (byte) 3), null), true, bm.M(2.6666667f), bm.M(0.66f)));
                    } else if (z3 && !z12 && starGift2 != null && C1(this.a, m1()) && peer3 == null) {
                        dd6Var.setVisibility(0);
                        byte b3 = 12;
                        if (m1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z11) {
                                i7 = 0;
                                i8 = 2131750003;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i7 = 0;
                                spannableStringBuilder.setSpan(new ip2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i8 = 2131750006;
                            }
                            spannableStringBuilder.append((CharSequence) bm.Q2(fi6.M0(i8, null), -1, i7, new x0b(this, b3), null));
                            dd6Var.setText(bm.H2(spannableStringBuilder, true, bm.M(2.6666667f), bm.M(0.66f)));
                        } else {
                            dd6Var.setText(bm.H2(bm.Q2(fi6.M0(z11 ? 2131750202 : 2131750203, null), -1, 0, new x0b(this, b3), null), true, bm.M(2.6666667f), bm.M(0.66f)));
                        }
                    } else {
                        dd6Var.setVisibility(8);
                    }
                    if (this.Z2) {
                        w2(0, false, null);
                        this.i1.m0(1);
                        this.Z2 = false;
                    }
                    this.k1.setTitle(this.Q2);
                    z2();
                }
                return;
            }
        }
        byte b4 = 2;
        if (!this.K2 && (a4bVar = this.J2) != null && a4bVar.o && a4bVar.l != null) {
            a4bVar.a();
            this.J2 = null;
            l4bVar.b.setVisibility(0);
            l4bVar.c.setVisibility(4);
        }
        boolean Q3 = xa7Var.Q3();
        if (z18) {
            Q3 = false;
        }
        TLRPC.Message message = xa7Var.k;
        int i9 = message.date;
        TLRPC.MessageAction messageAction2 = message.action;
        if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction2;
            boolean z22 = tL_messageActionStarGift.converted;
            boolean z23 = tL_messageActionStarGift.saved;
            boolean z24 = tL_messageActionStarGift.refunded;
            boolean z25 = tL_messageActionStarGift.name_hidden;
            TL_stars.StarGift starGift5 = tL_messageActionStarGift.gift;
            boolean z26 = tL_messageActionStarGift.can_upgrade;
            long j3 = tL_messageActionStarGift.convert_stars;
            j2 = tL_messageActionStarGift.upgrade_stars;
            TLRPC.TL_textWithEntities tL_textWithEntities7 = tL_messageActionStarGift.message;
            TLRPC.Peer peer5 = tL_messageActionStarGift.from_id;
            tL_textWithEntities = tL_textWithEntities7;
            TLRPC.Peer peer6 = tL_messageActionStarGift.peer;
            z5 = tL_messageActionStarGift.prepaid_upgrade;
            str = tL_messageActionStarGift.prepaid_upgrade_hash;
            TLRPC.Peer peer7 = tL_messageActionStarGift.auction_acquired ? tL_messageActionStarGift.to_id : null;
            peer2 = peer5;
            peer = peer6;
            z4 = z26;
            z3 = z22;
            starGift = starGift5;
            z2 = z25;
            z6 = z23;
            i = tL_messageActionStarGift.gift_num;
            peer3 = peer7;
            z = z24;
            j = j3;
        } else {
            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction2;
            boolean z27 = tL_messageActionStarGiftUnique2.saved;
            boolean z28 = tL_messageActionStarGiftUnique2.refunded;
            TL_stars.StarGift starGift6 = tL_messageActionStarGiftUnique2.gift;
            TLRPC.Peer peer8 = tL_messageActionStarGiftUnique2.from_id;
            z = z28;
            starGift = starGift6;
            peer = tL_messageActionStarGiftUnique2.peer;
            peer2 = peer8;
            j = 0;
            j2 = 0;
            i = 0;
            z2 = false;
            z3 = false;
            peer3 = null;
            tL_textWithEntities = null;
            z4 = false;
            z5 = false;
            str = null;
            z6 = z27;
        }
        long j4 = this.O1;
        String s = ri3.s(j4);
        boolean v = klc.v(ij7.s1(this.a).X1(Long.valueOf(j4)));
        boolean z29 = peer != null && ri3.n(peer) < 0;
        boolean F1 = F1(this.a, x1());
        r1();
        l4bVar.f(starGift, false, false, F1);
        l4bVar.setShowOptions(b1());
        if (z18) {
            if (i == 0 || starGift.title == null) {
                z7 = z18;
                z8 = Q3;
                str6 = null;
                M03 = fi6.M0(2131749877, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = z18;
                sb.append(starGift.title);
                sb.append(" #");
                z8 = Q3;
                M03 = a37.m(i, ',', sb);
                str6 = null;
            }
            this.Q2 = M03;
            CharSequence charSequence4 = str6;
            if (!z) {
                if (z4) {
                    charSequence4 = bm.V2(fi6.M0(2131749934, str6));
                } else if (j > 0) {
                    charSequence4 = bm.V2(fi6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = bm.V2(fi6.M0(2131749941, null));
                }
            }
            l4bVar.i(0, M03, charSequence4, f2(starGift));
        } else {
            z7 = z18;
            z8 = Q3;
            if (!z29 || this.y2) {
                if ((z8 || z4) && j2 > 0) {
                    String M05 = fi6.M0(z8 ? 2131749874 : 2131749878, null);
                    this.Q2 = M05;
                    if (z) {
                        a0 = null;
                    } else if (z8) {
                        tL_textWithEntities2 = tL_textWithEntities;
                        a0 = fi6.a0(null, null, 2131750098, s);
                        l4bVar.i(0, M05, a0, f2(starGift));
                        tL_textWithEntities3 = tL_textWithEntities2;
                        i2 = i9;
                    } else {
                        a0 = fi6.M0(2131750097, null);
                    }
                    tL_textWithEntities2 = tL_textWithEntities;
                    l4bVar.i(0, M05, a0, f2(starGift));
                    tL_textWithEntities3 = tL_textWithEntities2;
                    i2 = i9;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities8 = tL_textWithEntities;
                    if (i == 0 || starGift.title == null) {
                        tL_textWithEntities4 = tL_textWithEntities8;
                        M0 = fi6.M0(z8 ? 2131749874 : 2131749878, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift.title);
                        sb2.append(" #");
                        tL_textWithEntities4 = tL_textWithEntities8;
                        M0 = a37.m(i, ',', sb2);
                    }
                    this.Q2 = M0;
                    if (z) {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i2 = i9;
                        concat = null;
                        i3 = 0;
                        str2 = M0;
                    } else {
                        if (v || q1() == null) {
                            tL_textWithEntities3 = tL_textWithEntities4;
                        } else {
                            xa7 xa7Var2 = this.B2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (xa7Var2 != null) {
                                TLRPC.MessageAction messageAction3 = xa7Var2.k.action;
                                tL_textWithEntities3 = tL_textWithEntities4;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z30 = tL_messageActionStarGift2.peer != null;
                                    xa7Var2.Q3();
                                    xa7.B0(this.B2.k);
                                    wkc.h(this.a).e();
                                    boolean z31 = z30;
                                    i2 = i9;
                                    int g = ((int) ij7.s1(this.a).n4.E3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.B2.k.date);
                                    if (z31) {
                                        TLRPC.Peer peer9 = tL_messageActionStarGift2.peer;
                                        if (peer9 != null) {
                                            i4 = g;
                                            str2 = M0;
                                        }
                                        str2 = M0;
                                        if (z8) {
                                            str3 = null;
                                            str4 = fi6.M0(!z6 ? z29 ? 2131750122 : 2131750127 : z29 ? 2131750121 : 2131750126, null);
                                        } else {
                                            str4 = fi6.a0(null, null, (!z4 || j2 <= 0) ? 2131750115 : 2131750114, s);
                                            str3 = null;
                                        }
                                    } else {
                                        i4 = g;
                                        str2 = M0;
                                    }
                                    if (!tL_messageActionStarGift2.converted) {
                                        if (tL_messageActionStarGift2.convert_stars > 0) {
                                        }
                                    }
                                    if (z8) {
                                    }
                                }
                            } else {
                                tL_textWithEntities3 = tL_textWithEntities4;
                                i2 = i9;
                                str2 = M0;
                                TL_stars.SavedStarGift savedStarGift = this.z2;
                                if (savedStarGift != null) {
                                    int g2 = ((int) ij7.s1(this.a).n4.E3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                                    if (D1(this.a, j4)) {
                                        int i10 = this.z2.flags;
                                        if (((j4 < 0 ? 2048 : 8) & i10) != 0) {
                                            if ((i10 & 16) != 0) {
                                                if ((i10 & 2) != 0) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (z8) {
                                }
                            }
                            SpannableStringBuilder V2 = bm.V2(str4);
                            if (v && Z0()) {
                                c = 1;
                                charSequence = bm.G2(bm.S2(fi6.M0(2131750059, str3).replace(' ', (char) 160), new x0b(this, (byte) 7)), true);
                            } else {
                                c = 1;
                                charSequence = "";
                            }
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            i3 = 0;
                            charSequenceArr[0] = V2;
                            charSequenceArr[c] = " ";
                            charSequenceArr[2] = charSequence;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        i2 = i9;
                        str2 = M0;
                        if (z8) {
                        }
                        SpannableStringBuilder V22 = bm.V2(str4);
                        if (v) {
                        }
                        c = 1;
                        charSequence = "";
                        CharSequence[] charSequenceArr2 = new CharSequence[3];
                        i3 = 0;
                        charSequenceArr2[0] = V22;
                        charSequenceArr2[c] = " ";
                        charSequenceArr2[2] = charSequence;
                        concat = TextUtils.concat(charSequenceArr2);
                    }
                    l4bVar.i(i3, str2, concat, f2(starGift));
                }
                ctbVar = this.Z1;
                ctbVar.removeAllViews();
                long n = peer2 == null ? ri3.n(peer2) : z8 ? e : j4;
                if (peer == null) {
                    j4 = ri3.n(peer);
                } else if (!z8) {
                    j4 = e;
                }
                TLRPC.User X1 = ij7.s1(this.a).X1(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = ri3.n(peer3);
                    this.Z1.n(fi6.M0(2131749873, null), this.a, n2, new z0b(this, n2, (byte) 4), null, z29 ? null : new z0b(this, n2, (byte) 5));
                    starGift2 = starGift;
                } else {
                    if (n != e || z5 || z29) {
                        starGift2 = starGift;
                        this.Z1.n(fi6.M0(2131750142, null), this.a, n, new z0b(this, n, (byte) 7), (n == e || n == 2666000 || klc.z(X1) || v || z29) ? null : fi6.M0(2131750233, null), z29 ? null : new z0b(this, n, (byte) 8));
                    } else {
                        starGift2 = starGift;
                    }
                    if (j4 != e || z29) {
                        this.Z1.n(fi6.M0(2131749873, null), this.a, j4, new z0b(this, j4, (byte) 9), null, z29 ? null : new z0b(this, j4, (byte) 10));
                    }
                }
                ctbVar.h(i2, fi6.M0(2131744520, null));
                if (starGift2.stars > 0) {
                    String M06 = fi6.M0(2131749784, null);
                    String concat2 = "⭐️ ".concat(fi6.E(starGift2.stars + j2, ','));
                    if (!Z0() || z) {
                        r13 = 0;
                        charSequence3 = "";
                    } else {
                        r13 = 0;
                        charSequence3 = l61.b(fi6.H(',', "Gift2ButtonSell", (int) j), new x0b(this, (byte) 14), this.H0, null);
                    }
                    ctbVar.g(M06, g9b.c1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r13), r13, r13);
                }
                if (starGift2.limited && !z) {
                    g9b.D0(ctbVar, this.a, starGift2, this.H0);
                }
                tL_textWithEntities5 = tL_textWithEntities3;
                if (tL_textWithEntities3 != null && !TextUtils.isEmpty(tL_textWithEntities5.text) && !z) {
                    ctbVar.c(tL_textWithEntities5.text, tL_textWithEntities5.entities);
                }
                if (z8 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    ip2 ip2Var = this.Y2;
                    if (ip2Var == null) {
                        i6 = 0;
                        ip2Var = new ip2(0, new m4b(o61Var, vxb.u0(vxb.xi, this.H0)));
                        this.Y2 = ip2Var;
                    } else {
                        i6 = 0;
                    }
                    spannableStringBuilder2.setSpan(ip2Var, i6, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M02 = fi6.M0(2131749812, null);
                    } else {
                        charSequence2 = null;
                        M02 = fi6.M0(2131749811, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M02);
                    o61Var.setFilled(true);
                    o61Var.i(spannableStringBuilder2, !this.Z2, true);
                    o61Var.g(charSequence2, !this.Z2);
                    o61Var.setOnClickListener(new v0b(this, (byte) 21));
                } else {
                    if (this.l2 || this.Q1 == null || this.A2 == null || s1() < 0 || this.A2.b(s1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str5 = null;
                            z9 = true;
                            o61Var.setFilled(true);
                            o61Var.i(fi6.M0(2131747473, null), !this.Z2, true);
                            o61Var.g(null, !this.Z2);
                            o61Var.setOnClickListener(new v0b(this, (byte) 18));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            ip2 ip2Var2 = this.Y2;
                            if (ip2Var2 == null) {
                                i5 = 0;
                                ip2Var2 = new ip2(0, new m4b(o61Var, vxb.u0(vxb.xi, this.H0)));
                                this.Y2 = ip2Var2;
                            } else {
                                i5 = 0;
                            }
                            z9 = true;
                            spannableStringBuilder3.setSpan(ip2Var2, i5, 1, 33);
                            str5 = null;
                            spannableStringBuilder3.append((CharSequence) fi6.M0(2131750140, null));
                            o61Var.setFilled(true);
                            o61Var.i(spannableStringBuilder3, !this.Z2, true);
                            o61Var.g(null, !this.Z2);
                            o61Var.setOnClickListener(new v0b(this, (byte) 17));
                        }
                        tL_textWithEntities6 = tL_textWithEntities5;
                        z11 = z6;
                        z17 = z2;
                        z12 = z;
                        z13 = z8;
                        if (this.j3) {
                        }
                        if (starGift2 != null) {
                        }
                        if (starGift2 == null) {
                        }
                        dd6 dd6Var22 = this.Y1;
                        if (!z12) {
                        }
                        dd6Var = this.a2;
                        if (z14) {
                        }
                        if (z3) {
                        }
                        dd6Var.setVisibility(8);
                        if (this.Z2) {
                        }
                        this.k1.setTitle(this.Q2);
                        z2();
                    }
                    o61Var.setFilled(false);
                    int b5 = this.A2.b(s1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) fi6.M0(2131749792, null));
                    Object obj = this.A2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                        z10 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z10 = true;
                        spannableStringBuilder4.setSpan(new bn(document, o61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    o61Var.i(spannableStringBuilder4, this.Z2 ^ z10, z10);
                    o61Var.g(null, this.Z2 ^ z10);
                    o61Var.setOnClickListener(new w0b(this, b5, b4));
                }
                str5 = null;
                z9 = true;
                tL_textWithEntities6 = tL_textWithEntities5;
                z11 = z6;
                z17 = z2;
                z12 = z;
                z13 = z8;
                if (this.j3) {
                }
                if (starGift2 != null) {
                }
                if (starGift2 == null) {
                }
                dd6 dd6Var222 = this.Y1;
                if (!z12) {
                }
                dd6Var = this.a2;
                if (z14) {
                }
                if (z3) {
                }
                dd6Var.setVisibility(8);
                if (this.Z2) {
                }
                this.k1.setTitle(this.Q2);
                z2();
            }
            l4bVar.i(0, fi6.M0(2131749879, null), null, f2(starGift));
        }
        i2 = i9;
        tL_textWithEntities3 = tL_textWithEntities;
        ctbVar = this.Z1;
        ctbVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User X12 = ij7.s1(this.a).X1(Long.valueOf(n));
        if (peer3 == null) {
        }
        ctbVar.h(i2, fi6.M0(2131744520, null));
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            g9b.D0(ctbVar, this.a, starGift2, this.H0);
        }
        tL_textWithEntities5 = tL_textWithEntities3;
        if (tL_textWithEntities3 != null) {
            ctbVar.c(tL_textWithEntities5.text, tL_textWithEntities5.entities);
        }
        if (z8) {
        }
        if (this.l2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str5 = null;
        z9 = true;
        o61Var.setFilled(true);
        o61Var.i(fi6.M0(2131747473, null), !this.Z2, true);
        o61Var.g(null, !this.Z2);
        o61Var.setOnClickListener(new v0b(this, (byte) 18));
        tL_textWithEntities6 = tL_textWithEntities5;
        z11 = z6;
        z17 = z2;
        z12 = z;
        z13 = z8;
        if (this.j3) {
        }
        if (starGift2 != null) {
        }
        if (starGift2 == null) {
        }
        dd6 dd6Var2222 = this.Y1;
        if (!z12) {
        }
        dd6Var = this.a2;
        if (z14) {
        }
        if (z3) {
        }
        dd6Var.setVisibility(8);
        if (this.Z2) {
        }
        this.k1.setTitle(this.Q2);
        z2();
    }

    public final void i2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, s6b s6bVar) {
        float f;
        a4b a4bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.C2 = str;
        this.D2 = tL_starGiftUnique;
        this.A2 = s6bVar;
        byte b = 1;
        byte b2 = 0;
        this.E2 = (this.d3 != null || tL_starGiftUnique.resell_amount == null || C1(this.a, ri3.n(tL_starGiftUnique.owner_id)) || A1(this.a, tL_starGiftUnique) || E1(tL_starGiftUnique)) ? false : true;
        if (!this.K2 && (a4bVar = this.J2) != null && a4bVar.o && (tL_starGiftUnique2 = a4bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            a4bVar.a();
            this.J2 = null;
            l4b l4bVar = this.W1;
            l4bVar.b.setAlpha(1.0f);
            l4bVar.c.setAlpha(0.0f);
        }
        this.V1.b(this.a, this.z2);
        k2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.d3;
        dd6 dd6Var = this.Y1;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            dd6Var.setVisibility(8);
        } else {
            f = 0.66f;
            dd6Var.setText(bm.H2(bm.Q2(fi6.M0(2131750130, null), -1, 0, new h1b(this, str3, b2), null), true, bm.M(2.6666667f), bm.M(0.66f)));
            dd6Var.setVisibility(0);
            xyb.X(dd6Var, vxb.k5, this.H0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.d3;
        dd6 dd6Var2 = this.a2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            dd6Var2.setVisibility(8);
        } else {
            dd6Var2.setText(bm.H2(bm.Q2(fi6.M0(2131750130, null), -1, 0, new h1b(this, str3, b), null), true, bm.M(2.6666667f), bm.M(f)));
            dd6Var2.setVisibility(0);
        }
        A2();
        if (this.E2) {
            l2(tL_starGiftUnique);
            this.b2.setOnClickListener(new v0b(this, (byte) 15));
        }
        boolean d1 = d1();
        o61 o61Var = this.c2;
        if ((o61Var.getVisibility() == 0) != d1) {
            o61Var.setVisibility(d1 ? 0 : 8);
            x2b x2bVar = this.X1;
            x2bVar.setPadding(x2bVar.getPaddingLeft(), x2bVar.getPaddingTop(), x2bVar.getPaddingRight(), bm.M(d1 ? 124.0f : 68.0f));
        }
        if (this.Z2) {
            w2(0, false, null);
            this.i1.m0(1);
            this.Z2 = false;
        }
        z2();
    }

    @Override // vy0, jh0
    public m41 j() {
        return new m41(this.j2, this.H0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03ae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0479 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0312  */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28, types: [btb[], ip2[], k61[]] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, ctb] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [p4b, vy0, wz0] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, o61] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j2(TL_stars.SavedStarGift savedStarGift, s6b s6bVar) {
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
        a4b a4bVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.O1;
        this.y2 = C1(i6, j2);
        this.z2 = savedStarGift;
        this.A2 = s6bVar;
        this.B2 = null;
        boolean z6 = this.K2;
        l4b l4bVar = this.W1;
        if (!z6 && (a4bVar = this.J2) != null && a4bVar.o && a4bVar.l != null) {
            a4bVar.a();
            this.J2 = null;
            l4bVar.b.setVisibility(0);
            l4bVar.c.setVisibility(4);
        }
        this.V1.b(this.a, savedStarGift);
        String s = ri3.s(j2);
        long n = ri3.n(savedStarGift.from_id);
        boolean v = klc.v(ij7.s1(this.a).X1(Long.valueOf(n)));
        int g = ((int) ij7.s1(this.a).n4.E3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = wkc.h(this.a).e();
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
            k2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? ij7.s1(this.a).b2(ri3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.y2 && e == n && i7 >= 0;
            boolean F1 = F1(this.a, x1());
            r1();
            l4bVar.f(starGift5, false, false, F1);
            l4bVar.setShowOptions(b1());
            ?? r2 = this.Z1;
            r2.removeAllViews();
            ?? r34 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = fi6.M0(2131749877, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = a37.m(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.Q2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = bm.V2(fi6.M0(2131749934, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? bm.V2(fi6.H(',', "Gift2SelfInfoConvert", (int) j3)) : bm.V2(fi6.M0(2131749941, null));
                    }
                }
                l4bVar.i(0, M03, charSequence3, f2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.y2) {
                    boolean z10 = this.y2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = fi6.M0(z10 ? 2131749878 : 2131749879, null);
                            this.Q2 = M04;
                            l4bVar.i(0, M04, z8 ? null : this.y2 ? fi6.M0(2131750097, null) : null, f2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.Z1.n(fi6.M0(2131750142, null), this.a, n, new z0b(this, n, (byte) 11), (n != j || n == 2666000 || v || klc.z(ij7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : fi6.M0(2131750233, null), new z0b(this, n, (byte) 12));
                            }
                            r2.g(fi6.M0(2131744520, null), fi6.a0(null, null, 2131742240, fi6.D0().r0().format(new Date(savedStarGift.date * 1000)), fi6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = fi6.M0(2131749784, null);
                            String concat = "⭐️ ".concat(fi6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (Z0() || z8) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = l61.b(fi6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new x0b(this, (byte) 14), this.H0, null);
                            }
                            r2.g(M05, g9b.c1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                g9b.D0(r2, this.a, starGift2, this.H0);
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
                                ip2 ip2Var = this.Y2;
                                if (ip2Var == null) {
                                    i5 = 0;
                                    ip2Var = new ip2(0, new m4b(r7, vxb.u0(vxb.xi, this.H0)));
                                    this.Y2 = ip2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(ip2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = fi6.M0(2131749812, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = fi6.M0(2131749811, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.Z2, true);
                                r7.g(charSequence2, !this.Z2);
                                r7.setOnClickListener(new g2b(this, (byte) 3));
                            } else if (!this.l2 && z2 && this.Q1 != null && this.A2 != null && s1() >= 0 && this.A2.b(s1()) >= 0) {
                                r7.setFilled(false);
                                int b = this.A2.b(s1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) fi6.M0(2131749792, null));
                                Object obj = this.A2.get(b);
                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new bn(document, r7.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r7.i(spannableStringBuilder3, this.Z2 ^ z3, z3);
                                r7.g(null, this.Z2 ^ z3);
                                r7.setOnClickListener(new w0b(this, b, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(fi6.M0(2131747473, null), !this.Z2, true);
                                r7.g(null, !this.Z2);
                                r7.setOnClickListener(new g2b(this, (byte) 5));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                ip2 ip2Var2 = this.Y2;
                                if (ip2Var2 == null) {
                                    i4 = 0;
                                    ip2Var2 = new ip2(0, new m4b(r7, vxb.u0(vxb.xi, this.H0)));
                                    this.Y2 = ip2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(ip2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) fi6.M0(2131750140, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.Z2, true);
                                r7.g(null, !this.Z2);
                                r7.setOnClickListener(new g2b(this, (byte) 4));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = fi6.M0(z10 ? 2131749878 : 2131749879, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = a37.m(savedStarGift.gift_num, ',', sb2);
                    }
                    this.Q2 = M0;
                    if (z8 || !this.y2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && Z0()) {
                            if (this.y2) {
                                a0 = fi6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = fi6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.y2) {
                            if (savedStarGift.unsaved) {
                                i3 = z7 ? 2131750122 : 2131750127;
                                str = null;
                            } else {
                                str = null;
                                i3 = z7 ? 2131750121 : 2131750126;
                            }
                            a0 = fi6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = fi6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750115 : 2131750114, s);
                        }
                        SpannableStringBuilder V2 = bm.V2(a0);
                        if (v || !Z0()) {
                            z = true;
                            spannableStringBuilder = r34;
                        } else {
                            z = true;
                            spannableStringBuilder = bm.G2(bm.S2(fi6.M0(2131750059, str).replace(' ', (char) 160), new h2b(this, (byte) 4)), true);
                        }
                        boolean z11 = z;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = V2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[2] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    l4bVar.i(i2, M0, charSequence, f2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.Z1.n(fi6.M0(2131750142, null), this.a, n, new z0b(this, n, (byte) 11), (n != j || n == 2666000 || v || klc.z(ij7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : fi6.M0(2131750233, null), new z0b(this, n, (byte) 12));
                    r2.g(fi6.M0(2131744520, null), fi6.a0(null, null, 2131742240, fi6.D0().r0().format(new Date(savedStarGift.date * 1000)), fi6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = fi6.M0(2131749784, null);
                    String concat2 = "⭐️ ".concat(fi6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (Z0()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, g9b.c1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        g9b.D0(r2, this.a, starGift2, this.H0);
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
                    r7.i(fi6.M0(2131747473, null), !this.Z2, true);
                    r7.g(null, !this.Z2);
                    r7.setOnClickListener(new g2b(this, (byte) 5));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = fi6.M0(2131749879, null);
                    this.Q2 = M06;
                    l4bVar.i(0, M06, null, e2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.Z1.n(fi6.M0(2131750142, null), this.a, n, new z0b(this, n, (byte) 11), (n != j || n == 2666000 || v || klc.z(ij7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : fi6.M0(2131750233, null), new z0b(this, n, (byte) 12));
            r2.g(fi6.M0(2131744520, null), fi6.a0(null, null, 2131742240, fi6.D0().r0().format(new Date(savedStarGift.date * 1000)), fi6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = fi6.M0(2131749784, null);
            String concat22 = "⭐️ ".concat(fi6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (Z0()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, g9b.c1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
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
            r7.i(fi6.M0(2131747473, null), !this.Z2, true);
            r7.g(null, !this.Z2);
            r7.setOnClickListener(new g2b(this, (byte) 5));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b2 = 8;
        dd6 dd6Var = this.Y1;
        if (z12) {
            dd6Var.setVisibility(0);
            dd6Var.setText(fi6.M0(2131749993, null));
            xyb.X(dd6Var, vxb.k7, this.H0);
            f = 0.66f;
            f2 = 2.6666667f;
        } else if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            f2 = 2.6666667f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.y2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                dd6Var.setVisibility(0);
                dd6Var.setText(fi6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750129 : 2131750128, null));
                xyb.X(dd6Var, vxb.k5, this.H0);
            } else {
                dd6Var.setVisibility(8);
            }
        } else {
            f = 0.66f;
            f2 = 2.6666667f;
            dd6Var.setText(bm.H2(bm.Q2(fi6.M0(2131750130, null), -1, 0, new h1b(this, str3, (byte) 7), null), true, bm.M(2.6666667f), bm.M(0.66f)));
            dd6Var.setVisibility(0);
            xyb.X(dd6Var, vxb.k5, this.H0);
        }
        dd6 dd6Var2 = this.a2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r14 = 0;
            dd6Var2.setText(bm.H2(bm.Q2(fi6.M0(2131750130, null), -1, 0, new h1b(this, str3, b2), null), true, bm.M(f2), bm.M(f)));
            dd6Var2.setVisibility(0);
        } else if (this.y2 && C1(this.a, j2)) {
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new ip2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) bm.Q2(fi6.M0(!savedStarGift.unsaved ? 2131750003 : 2131750006, null), -1, 0, new x0b(this, (byte) 12), null));
                dd6Var2.setText(bm.H2(spannableStringBuilder5, true, bm.M(f2), bm.M(f)));
                z5 = false;
            } else {
                z5 = false;
                dd6Var2.setText(bm.H2(bm.Q2(fi6.M0(!savedStarGift.unsaved ? 2131750202 : 2131750203, null), -1, 0, new x0b(this, (byte) 12), null), true, bm.M(f2), bm.M(f)));
            }
            dd6Var2.setVisibility(z5 ? 1 : 0);
            r14 = z5;
        } else {
            r14 = 0;
            dd6Var2.setVisibility(8);
        }
        if (this.Z2) {
            w2(r14, r14, null);
            this.i1.m0(1);
            this.Z2 = r14;
        }
        this.k1.setTitle(this.Q2);
        z2();
    }

    @Override // vy0
    public final void k0() {
        sm5 sm5Var = this.w3;
        if (sm5Var != null) {
            sm5Var.f(true);
            this.w3 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:370:0x0601, code lost:
    
        if (((org.telegram.tgnet.TLRPC.TL_messageActionStarGiftUnique) r7).drop_original_details_stars >= 0) goto L208;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0b94  */
    /* JADX WARN: Removed duplicated region for block: B:295:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0a67  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0a49  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x024c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a2  */
    /* JADX WARN: Type inference failed for: r10v45, types: [int] */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v61 */
    /* JADX WARN: Type inference failed for: r10v62 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [btb[], java.lang.String, k61[]] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28, types: [btb[], java.lang.String, k61[]] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v30, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v4, types: [btb[], java.lang.String, k61[]] */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r3v27, types: [android.view.ViewGroup, ctb] */
    /* JADX WARN: Type inference failed for: r4v65, types: [android.view.ViewGroup, android.widget.TableRow] */
    /* JADX WARN: Type inference failed for: r4v67, types: [android.view.ViewGroup, zsb] */
    /* JADX WARN: Type inference failed for: r4v69, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r7v28, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r7v46, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r7v64, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v17, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v26, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v34, types: [android.view.View, android.widget.TextView, hza] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z, TLObject tLObject, TLRPC.TL_textWithEntities tL_textWithEntities) {
        l4b l4bVar;
        int i;
        int i2;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        Class cls;
        ?? r12;
        ?? r14;
        ?? r10;
        TL_stars.starGiftAttributeOriginalDetails stargiftattributeoriginaldetails;
        float f;
        l4b l4bVar2;
        Class cls2;
        Class cls3;
        Class cls4;
        a4b a4bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        a4b a4bVar2;
        boolean z3;
        ?? r11;
        int i3;
        ?? r112;
        int i4;
        Object obj;
        Spannable spannable2;
        int i5;
        CharSequence V;
        CharSequence V2;
        boolean z4;
        CharSequence V3;
        boolean z5;
        TLRPC.Message message;
        xa7 xa7Var;
        final byte b;
        String str;
        int i6;
        TL_wallet.nftItem nftitem;
        String str2;
        TL_wallet.nftItem nftitem2;
        String str3;
        d3d d3dVar;
        a4b a4bVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = ri3.n(tL_starGiftUnique.owner_id);
        long n2 = ri3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.Q2 = a37.m(tL_starGiftUnique.num, ',', sb);
        boolean z6 = this.K2;
        l4b l4bVar3 = this.W1;
        if (!z6 && (a4bVar3 = this.J2) != null && a4bVar3.o && (tL_starGiftUnique3 = a4bVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            a4bVar3.a();
            this.J2 = null;
            l4bVar3.b.setAlpha(1.0f);
            l4bVar3.c.setAlpha(0.0f);
        } else if (z6 && this.J2 == null) {
            this.J2 = new a4b(l4bVar3);
        }
        boolean z7 = this.d3 == null;
        l4bVar3.setInWallet(z7 && this.a3 == null && u2(tL_starGiftUnique));
        TextPaint textPaint = l4bVar3.H;
        boolean z8 = z7 && D1(this.a, n);
        boolean z9 = z7 && D1(this.a, n2);
        boolean F1 = F1(this.a, x1());
        r1();
        l4bVar3.f(tL_starGiftUnique, z8, z9, F1);
        l4bVar3.setShowOptions(false);
        byte b2 = 9;
        byte b3 = 8;
        byte b4 = 5;
        byte b5 = 6;
        if (this.a3 != null) {
            byte b6 = 7;
            if (this.c3 != null) {
                l4bVar3.j(new g2b(this, b6), this.b3 == null ? null : new v0b(this, b4), new v0b(this, b5), true);
                j0d j0dVar = this.c3;
                e3d e3dVar = j0dVar.b.p0;
                l4bVar3.setWalletCard((e3dVar == null || (nftitem2 = j0dVar.a) == null || (str3 = nftitem2.address) == null || (d3dVar = (d3d) e3dVar.f.get(str3)) == null || !d3dVar.b()) ? false : true);
            } else {
                l4bVar3.j(new v0b(this, b6), this.b3 == null ? null : new v0b(this, b3), new v0b(this, b2), tL_starGiftUnique.host_id != null);
            }
            i0d i0dVar = this.b3;
            if (i0dVar != null) {
                i6 = ((e) i0dVar.c).currentAccount;
                boolean G = e3d.G(i6, i0dVar.a.slug);
                i0d i0dVar2 = this.b3;
                e3d e3dVar2 = i0dVar2.c.p0;
                boolean z10 = (e3dVar2 == null || (nftitem = i0dVar2.b) == null || (str2 = nftitem.address) == null || !str2.equals(e3dVar2.Q0)) ? false : true;
                k4b k4bVar = l4bVar3.K;
                k4bVar.a(R.drawable.filled_card_color, fi6.M0(z10 ? 2131742655 : 2131742661, null), false);
                k4bVar.setAlpha((G || z10) ? 1.0f : 0.5f);
            }
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(fi6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        if (!l4bVar3.P || stargiftattributebackdrop == null) {
            l4bVar = l4bVar3;
            i = 33;
            spannableStringBuilder.setSpan(new ml((byte) 2, ov7.T2, false), length, spannableStringBuilder.length(), 33);
        } else {
            i = 33;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(stargiftattributebackdrop.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
            l4bVar = l4bVar3;
        }
        TL_wallet.walletTransaction wallettransaction = this.d3;
        if (wallettransaction == null || t18.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.d3;
            if (wallettransaction2 != null) {
                charSequence = fi6.M0(wallettransaction2.incoming ? 2131742627 : 2131742626, null);
            } else {
                if (tLObject != null) {
                    i2 = 1;
                    charSequence2 = bm.V2(fi6.a0(null, null, 2131743440, ri3.t(tLObject)));
                } else {
                    i2 = 1;
                    if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                        charSequence = null;
                        if (tL_textWithEntities != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                            xa7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                            spannable = xa7.E5(oy3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                        }
                        l4b l4bVar4 = l4bVar;
                        l4bVar4.h(0, spannableStringBuilder, charSequence, e2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.h3 = null;
                        ?? r3 = this.Z1;
                        r3.removeAllViews();
                        if (z) {
                            cls = TL_stars.starGiftAttributeBackdrop.class;
                            r12 = 0;
                            r14 = 0;
                            r10 = i2;
                        } else {
                            TLRPC.Peer peer = tL_starGiftUnique.host_id;
                            String str4 = tL_starGiftUnique.owner_address;
                            if (peer != null) {
                                if (TextUtils.isEmpty(str4)) {
                                    b = 0;
                                    str = null;
                                } else {
                                    final String str5 = tL_starGiftUnique.owner_address;
                                    str = null;
                                    b = 0;
                                    T0(r3, fi6.M0(2131750131, null), str5, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: y0b
                                        public final /* synthetic */ p4b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b7 = b;
                                            String str6 = str5;
                                            p4b p4bVar = this.b;
                                            switch (b7) {
                                                case 0:
                                                    bm.g(str6);
                                                    p4bVar.j().Q(R.raw.copy, 36, fi6.M0(2131742755, null)).k(false);
                                                    break;
                                                case 1:
                                                    bm.g(str6);
                                                    p4bVar.j().Q(R.raw.copy, 36, fi6.M0(2131742755, null)).k(false);
                                                    break;
                                                default:
                                                    bm.g(str6);
                                                    p4bVar.j().Q(R.raw.copy, 36, fi6.M0(2131742755, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (n2 != 0) {
                                    byte b7 = b;
                                    int i7 = i2;
                                    this.h3 = ((zsb) this.Z1.p(fi6.M0(2131750132, str), this.a, n2, new z0b(this, n2, b)).getChildAt(i7)).getChildAt(b7);
                                    r12 = b7;
                                    r14 = str;
                                    r10 = i7;
                                    cls = TL_stars.starGiftAttributeBackdrop.class;
                                } else {
                                    r12 = b;
                                    r14 = str;
                                    cls = TL_stars.starGiftAttributeBackdrop.class;
                                    r10 = i2;
                                }
                            } else {
                                cls = TL_stars.starGiftAttributeBackdrop.class;
                                int i8 = i2;
                                if (!TextUtils.isEmpty(str4)) {
                                    final String str6 = tL_starGiftUnique.owner_address;
                                    TableRow T0 = T0(r3, fi6.M0(2131750034, null), str6, this.H0);
                                    final byte b8 = i8 == true ? (byte) 1 : (byte) 0;
                                    T0.setOnClickListener(new View.OnClickListener(this) { // from class: y0b
                                        public final /* synthetic */ p4b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b72 = b8;
                                            String str62 = str6;
                                            p4b p4bVar = this.b;
                                            switch (b72) {
                                                case 0:
                                                    bm.g(str62);
                                                    p4bVar.j().Q(R.raw.copy, 36, fi6.M0(2131742755, null)).k(false);
                                                    break;
                                                case 1:
                                                    bm.g(str62);
                                                    p4bVar.j().Q(R.raw.copy, 36, fi6.M0(2131742755, null)).k(false);
                                                    break;
                                                default:
                                                    bm.g(str62);
                                                    p4bVar.j().Q(R.raw.copy, 36, fi6.M0(2131742755, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                } else if (n != 0) {
                                    r14 = 0;
                                    r12 = 0;
                                    this.h3 = ((zsb) this.Z1.p(fi6.M0(2131750034, null), this.a, n, new z0b(this, n, i8 == true ? (byte) 1 : (byte) 0)).getChildAt(i8 == true ? 1 : 0)).getChildAt(0);
                                    r10 = i8;
                                } else if (tL_starGiftUnique.owner_name != null) {
                                    r3.g(fi6.M0(2131750034, null), tL_starGiftUnique.owner_name, null, null);
                                }
                                r12 = 0;
                                r14 = 0;
                                r10 = i8;
                            }
                        }
                        V0(a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        V0(a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        V0(a7b.i(tL_starGiftUnique.attributes, cls));
                        if (!z) {
                            if (this.B2 == null) {
                                r3.g(fi6.M0(2131750002, r14), fi6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(fi6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                            } else if (this.G2) {
                                r3.g(fi6.M0(2131750002, r14), fi6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(fi6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                            } else {
                                ?? r4 = (TextView) ((zsb) r3.g(fi6.M0(2131750002, r14), "", r14, r14).getChildAt(r10)).getChildAt(r12);
                                ?? spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                oh6 oh6Var = new oh6(r4, bm.M(90.0f), r12, this.H0);
                                int i9 = vxb.A6;
                                oh6Var.a(vxb.p1(0.21f, vxb.u0(i9, this.H0)), vxb.p1(0.08f, vxb.u0(i9, this.H0)));
                                spannableStringBuilder3.setSpan(oh6Var, r12, r10, i);
                                r4.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                if (!this.F2 && !this.G2 && (xa7Var = this.B2) != null) {
                                    this.F2 = r10;
                                    int f1 = xa7Var.f1();
                                    TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                    tL_messages_getMessages.id.add(Integer.valueOf(f1));
                                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new o32(this, f1, (byte) 5));
                                }
                            }
                            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                                mj0.h();
                                this.Z1.f(fi6.M0(2131749329, null), o40.j("~", mj0.f(tL_starGiftUnique.value_currency, mj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r10)), fi6.M0(2131749328, null), new gza((Object) this, (Object) tL_starGiftUnique, (Object) mj0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency), (byte) 8), null);
                            }
                        }
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails != null) {
                            if ((stargiftattributeoriginaldetails.flags & r10) != 0) {
                                long n3 = ri3.n(stargiftattributeoriginaldetails.sender_id);
                                f = 14.0f;
                                ?? spannableString = new SpannableString(ri3.k(wkc.t0, n3));
                                spannableString.setSpan(new t2b(this, n3), r12, spannableString.length(), i);
                                obj = spannableString;
                            } else {
                                f = 14.0f;
                                obj = null;
                            }
                            long n4 = ri3.n(stargiftattributeoriginaldetails.recipient_id);
                            ?? spannableString2 = new SpannableString(ri3.k(wkc.t0, n4));
                            spannableString2.setSpan(new u2b(this, n4), r12, spannableString2.length(), i);
                            if (stargiftattributeoriginaldetails.message != null) {
                                TextPaint textPaint2 = new TextPaint((int) r10);
                                textPaint2.setTextSize(bm.M(f));
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                xa7.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                spannable2 = xa7.E5(oy3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), r12, null, r12), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), r12);
                            } else {
                                spannable2 = null;
                            }
                            String replaceAll = fi6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                            if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                if (obj == null) {
                                    ?? r27 = r10;
                                    i5 = r12;
                                    if (spannable2 == null) {
                                        ?? r8 = new Object[2];
                                        r8[i5] = spannableString2;
                                        r8[r27] = replaceAll;
                                        V2 = fi6.V(null, null, 2131750335, r8);
                                        z4 = r27;
                                    } else {
                                        ?? r82 = new Object[3];
                                        r82[i5] = spannableString2;
                                        r82[r27] = replaceAll;
                                        r82[2] = spannable2;
                                        V = fi6.V(null, null, 2131750334, r82);
                                        z5 = r27;
                                        if (C1(this.a, ri3.n(tL_starGiftUnique.owner_id))) {
                                        }
                                        boolean z11 = z5;
                                        atb b9 = r3.b(V);
                                        b9.setFilled(z11);
                                        hza hzaVar = (hza) b9.getChildAt(0);
                                        hzaVar.setTextSize(z11 ? 1 : 0, 12.0f);
                                        hzaVar.setGravity(17);
                                    }
                                } else if (spannable2 == null) {
                                    ?? r9 = new Object[3];
                                    r9[r12] = obj;
                                    r9[r10] = spannableString2;
                                    r9[2] = replaceAll;
                                    V3 = fi6.V(null, null, 2131750337, r9);
                                } else {
                                    ?? r272 = r10;
                                    i5 = r12;
                                    ?? r122 = new Object[4];
                                    r122[i5] = obj;
                                    r122[r272] = spannableString2;
                                    r122[2] = replaceAll;
                                    r122[3] = spannable2;
                                    V2 = fi6.V(null, null, 2131750336, r122);
                                    z4 = r272;
                                }
                                V = V2;
                                z5 = z4;
                                if (C1(this.a, ri3.n(tL_starGiftUnique.owner_id))) {
                                }
                                boolean z112 = z5;
                                atb b92 = r3.b(V);
                                b92.setFilled(z112);
                                hza hzaVar2 = (hza) b92.getChildAt(0);
                                hzaVar2.setTextSize(z112 ? 1 : 0, 12.0f);
                                hzaVar2.setGravity(17);
                            } else if (spannable2 == null) {
                                Object[] objArr = new Object[2];
                                objArr[r12] = obj;
                                objArr[r10] = replaceAll;
                                V = fi6.V(null, null, 2131750333, objArr);
                                z5 = r10;
                                i5 = r12;
                                if (C1(this.a, ri3.n(tL_starGiftUnique.owner_id))) {
                                    TL_stars.SavedStarGift savedStarGift = this.z2;
                                    if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                        xa7 xa7Var2 = this.B2;
                                        if (xa7Var2 != null && (message = xa7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                            }
                                        }
                                    }
                                    ?? linearLayout = new LinearLayout(getContext());
                                    linearLayout.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                                    linearLayout.setOrientation(i5);
                                    ?? hzaVar3 = new hza(getContext());
                                    xyb.X(hzaVar3, vxb.A6, this.H0);
                                    xyb.G(hzaVar3, vxb.Rc, this.H0);
                                    hzaVar3.setTextSize(z5, 12.0f);
                                    hzaVar3.setGravity(3);
                                    hzaVar3.setText(V);
                                    linearLayout.addView(hzaVar3, x2f.p(-1, -2, 1.0f, 19));
                                    ImageView imageView = new ImageView(getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    int i10 = vxb.xi;
                                    tv9 V4 = vxb.V(vxb.p1(0.1f, vxb.u0(i10, this.H0)), 6, 6);
                                    tyb K = xyb.K(0.1f, i10);
                                    rxb rxbVar = this.H0;
                                    imageView.setBackground(V4);
                                    xyb.j(imageView, V4, null, K, rxbVar);
                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                    xyb.s(imageView, i10, this.H0, PorterDuff.Mode.SRC_IN);
                                    h9f.a(imageView);
                                    imageView.setOnClickListener(new gy8(this, V, (byte) 20));
                                    linearLayout.addView(imageView, x2f.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                    TableRow tableRow = new TableRow(getContext());
                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                    layoutParams.span = 2;
                                    tableRow.addView(new atb(r3, linearLayout, true), layoutParams);
                                    r3.addView(tableRow);
                                }
                                boolean z1122 = z5;
                                atb b922 = r3.b(V);
                                b922.setFilled(z1122);
                                hza hzaVar22 = (hza) b922.getChildAt(0);
                                hzaVar22.setTextSize(z1122 ? 1 : 0, 12.0f);
                                hzaVar22.setGravity(17);
                            } else {
                                Object[] objArr2 = new Object[3];
                                objArr2[r12] = obj;
                                objArr2[r10] = replaceAll;
                                objArr2[2] = spannable2;
                                V3 = fi6.V(null, null, 2131750332, objArr2);
                            }
                            V = V3;
                            z5 = r10;
                            i5 = r12;
                            if (C1(this.a, ri3.n(tL_starGiftUnique.owner_id))) {
                            }
                            boolean z11222 = z5;
                            atb b9222 = r3.b(V);
                            b9222.setFilled(z11222);
                            hza hzaVar222 = (hza) b9222.getChildAt(0);
                            hzaVar222.setTextSize(z11222 ? 1 : 0, 12.0f);
                            hzaVar222.setGravity(17);
                        } else {
                            f = 14.0f;
                        }
                        if (this.d3 != null) {
                            this.h3 = null;
                            r3.removeAllViews();
                            t18 c = t18.c(this.d3);
                            int i11 = c != null ? 0 : 8;
                            LinearLayout linearLayout2 = this.e3;
                            linearLayout2.setVisibility(i11);
                            if (c != null) {
                                long j = c.e;
                                int i12 = c.j;
                                byte b10 = c.a;
                                long j2 = c.g;
                                long j3 = c.f;
                                cls4 = cls;
                                long abs = Math.abs(j);
                                l4bVar2 = l4bVar4;
                                SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                                if (abs != 0) {
                                    cls3 = TL_stars.starGiftAttributePattern.class;
                                    u.insert(0, (CharSequence) (j > 0 ? "+" : "–"));
                                } else {
                                    cls3 = TL_stars.starGiftAttributePattern.class;
                                }
                                cls2 = TL_stars.starGiftAttributeModel.class;
                                u.setSpan(new ForegroundColorSpan(vxb.u0(j > 0 ? vxb.dk : vxb.A6, this.H0)), 0, u.length(), 33);
                                linearLayout2.setVisibility((abs == 0 || (b10 == 9 || b10 == 4)) ? 8 : 0);
                                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c.p("GramCapital", u, 2131749257));
                                int indexOf = TextUtils.indexOf(spannableStringBuilder5, u);
                                int length2 = u.length() + indexOf;
                                if (indexOf > 0) {
                                    i3 = 33;
                                    spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                                } else {
                                    i3 = 33;
                                }
                                if (indexOf >= 0 && length2 < spannableStringBuilder5.length()) {
                                    spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), length2, spannableStringBuilder5.length(), i3);
                                }
                                this.f3.setText(spannableStringBuilder5);
                                this.g3.setText(c.D(this.a).q(abs, false));
                                boolean z12 = b10 == 0 || b10 == 1 || b10 == 2;
                                if (b10 == 0 && j3 > 0 && j2 > 0) {
                                    r3.g(fi6.M0(2131749461, null), s18.l(j3), null, null);
                                } else if (z12 && j3 > 0) {
                                    r3.g(fi6.M0(2131749463, null), s18.l(j3), null, null);
                                }
                                if (z12 && j2 > 0) {
                                    CharSequence l = s18.l(j2);
                                    if (j3 > 0) {
                                        double d = (j2 * 100.0d) / j3;
                                        SpannableString spannableString3 = new SpannableString(go4.x("(", o40.l(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                        spannableString3.setSpan(new cs4(vxb.t6, this.H0), 0, spannableString3.length(), 33);
                                        l = TextUtils.concat(l, " ", spannableString3);
                                    }
                                    r3.g(fi6.M0(2131749503, null), l, null, null);
                                }
                                long j4 = this.d3.fee;
                                if (j4 != 0) {
                                    long abs2 = Math.abs(j4);
                                    StringBuilder sb2 = new StringBuilder("⭐️ ");
                                    BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                    sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(g9b.c1(true, sb2.toString(), 0.8f, null));
                                    CharSequence q = c.D(this.a).q(abs2, true);
                                    if (!TextUtils.isEmpty(q)) {
                                        int length3 = spannableStringBuilder6.length();
                                        spannableStringBuilder6.append((CharSequence) " ~").append(q);
                                        spannableStringBuilder6.setSpan(new cs4(vxb.t6, this.H0), length3, spannableStringBuilder6.length(), 33);
                                    }
                                    r3.g(fi6.M0(2131749466, null), spannableStringBuilder6, null, null);
                                }
                                boolean z13 = b10 == 9;
                                if ((b10 == 3 || z13) && j3 > 0) {
                                    r112 = 0;
                                    r3.g(fi6.M0(z13 ? 2131749465 : 2131749463, null), s18.l(j3), null, null);
                                } else {
                                    r112 = 0;
                                }
                                if (z13 && c.i > 0) {
                                    r3.g(fi6.M0(2131749464, r112), s18.m(c.i), r112, r112);
                                }
                                if (b10 == 5 && i12 > 0) {
                                    r3.g(fi6.M0(2131749467, r112), k1(i12), r112, r112);
                                }
                                if (b10 == 6 && c.k) {
                                    r3.g(fi6.M0(2131749469, r112), s18.l(c.h), r112, r112);
                                }
                                final String str7 = c.l;
                                if (str7 != null && (i4 = c.m) != 0) {
                                    final byte b11 = 2;
                                    T0(r3, fi6.M0(i4, r112), str7, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: y0b
                                        public final /* synthetic */ p4b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b72 = b11;
                                            String str62 = str7;
                                            p4b p4bVar = this.b;
                                            switch (b72) {
                                                case 0:
                                                    bm.g(str62);
                                                    p4bVar.j().Q(R.raw.copy, 36, fi6.M0(2131742755, null)).k(false);
                                                    break;
                                                case 1:
                                                    bm.g(str62);
                                                    p4bVar.j().Q(R.raw.copy, 36, fi6.M0(2131742755, null)).k(false);
                                                    break;
                                                default:
                                                    bm.g(str62);
                                                    p4bVar.j().Q(R.raw.copy, 36, fi6.M0(2131742755, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (this.d3.date != 0) {
                                    r3.g(fi6.M0(2131742697, null), k1(this.d3.date), null, null);
                                }
                            } else {
                                l4bVar2 = l4bVar4;
                                cls2 = TL_stars.starGiftAttributeModel.class;
                                cls3 = TL_stars.starGiftAttributePattern.class;
                                cls4 = cls;
                                long e = wkc.h(this.a).e();
                                this.Z1.o(fi6.M0(this.d3.incoming ? 2131742548 : 2131742573, null), this.a, e, new z0b(this, e, (byte) 3));
                                long abs3 = Math.abs(this.d3.fee);
                                if (abs3 > 0) {
                                    TextView textView = new TextView(getContext());
                                    textView.setGravity(16);
                                    textView.setIncludeFontPadding(false);
                                    textView.setTextSize(1, f);
                                    xyb.X(textView, vxb.A6, this.H0);
                                    textView.setText(z0d.q0(this.a, abs3, this.H0));
                                    r11 = 0;
                                    r3.d(textView, fi6.M0(2131742673, null));
                                } else {
                                    r11 = 0;
                                }
                                if (this.d3.date != 0) {
                                    r3.g(fi6.M0(2131742697, r11), fi6.Q(this.d3.date), r11, r11);
                                }
                            }
                        } else {
                            l4bVar2 = l4bVar4;
                            cls2 = TL_stars.starGiftAttributeModel.class;
                            cls3 = TL_stars.starGiftAttributePattern.class;
                            cls4 = cls;
                        }
                        a4bVar = this.J2;
                        o61 o61Var = this.b2;
                        if (a4bVar != null || !a4bVar.o) {
                            byte b12 = 1;
                            if (this.d3 != null) {
                                o61Var.setFilled(true);
                                o61Var.i(fi6.M0(2131747473, null), !this.Z2, true);
                                o61Var.g(null, !this.Z2);
                                o61Var.setOnClickListener(new v0b(this, (byte) 0));
                            } else {
                                if (!E1(tL_starGiftUnique) || !c1()) {
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    if (!C1(this.a, ri3.n(tL_starGiftUnique2.owner_id)) && tL_starGiftUnique2.resell_amount != null && !A1(this.a, tL_starGiftUnique2)) {
                                        o61Var.setFilled(true);
                                        l2(tL_starGiftUnique);
                                        o61Var.setOnClickListener(new v0b(this, (byte) 2));
                                    } else if (!this.l2 || this.Q1 == null || this.A2 == null || s1() < 0 || this.A2.b(s1()) < 0) {
                                        o61Var.setFilled(true);
                                        o61Var.i(fi6.M0(2131747473, null), !this.Z2, true);
                                        o61Var.g(null, !this.Z2);
                                        o61Var.setOnClickListener(new v0b(this, (byte) 3));
                                    } else {
                                        o61Var.setFilled(false);
                                        int b13 = this.A2.b(s1());
                                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                        spannableStringBuilder7.append((CharSequence) fi6.M0(2131749792, null));
                                        Object obj2 = this.A2.get(b13);
                                        if (!(obj2 instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj2).gift) == null || (document = starGift.getDocument()) == null) {
                                            z2 = true;
                                        } else {
                                            spannableStringBuilder7.append((CharSequence) " e");
                                            z2 = true;
                                            spannableStringBuilder7.setSpan(new bn(document, o61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                        }
                                        o61Var.i(spannableStringBuilder7, this.Z2 ^ z2, z2);
                                        o61Var.g(null, this.Z2 ^ z2);
                                        o61Var.setOnClickListener(new w0b(this, b13, (byte) 0));
                                    }
                                    this.k1.setTitle(this.Q2);
                                    a4bVar2 = this.J2;
                                    if (a4bVar2 == null) {
                                        boolean z14 = this.K2;
                                        x0b x0bVar = new x0b(this, (byte) 0);
                                        x0b x0bVar2 = new x0b(this, (byte) 1);
                                        ArrayList arrayList = a4bVar2.f;
                                        l4b l4bVar5 = a4bVar2.a;
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique4 = a4bVar2.l;
                                        if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                            z3 = a4bVar2.o;
                                        } else if (z14) {
                                            mf0 upgradeImageView = l4bVar5.getUpgradeImageView();
                                            d4b d4bVar = l4bVar5.c;
                                            TL_stars.starGiftAttributeModel upgradeImageViewAttribute = l4bVar5.getUpgradeImageViewAttribute();
                                            TL_stars.starGiftAttributePattern upgradePatternAttribute = l4bVar5.getUpgradePatternAttribute();
                                            TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = l4bVar5.getUpgradeBackdropAttribute();
                                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) a7b.i(tL_starGiftUnique2.attributes, cls2);
                                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) a7b.i(tL_starGiftUnique2.attributes, cls3);
                                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) a7b.i(tL_starGiftUnique2.attributes, cls4);
                                            a4bVar2.o = true;
                                            a4bVar2.l = tL_starGiftUnique2;
                                            a4bVar2.r = x0bVar;
                                            a4bVar2.s = x0bVar2;
                                            a4bVar2.t = (float) Math.random();
                                            a4bVar2.m = System.currentTimeMillis();
                                            a4bVar2.n = 0.0f;
                                            a4bVar2.p = false;
                                            a4bVar2.q = false;
                                            a4bVar2.o = true;
                                            w3b w3bVar = a4bVar2.h;
                                            if (w3bVar != null) {
                                                w3bVar.a();
                                            }
                                            y3b y3bVar = new y3b(d4bVar, stargiftattributemodel2);
                                            if (d4bVar.isAttachedToWindow() && y3bVar.c) {
                                                y3bVar.d.I();
                                            }
                                            a4bVar2.h = new w3b(new u3b(a4bVar2, (byte) 0), a4bVar2.e, new y3b(upgradeImageView, upgradeImageViewAttribute), y3bVar, 0.9f, a4bVar2.t > 0.5f ? 3 : 2);
                                            w3b w3bVar2 = a4bVar2.i;
                                            if (w3bVar2 != null) {
                                                w3bVar2.a();
                                            }
                                            a4bVar2.i = new w3b(new u3b(a4bVar2, (byte) 0), a4bVar2.g, new z3b(upgradePatternAttribute), new z3b(stargiftattributepattern), 1.0f, a4bVar2.t > 0.5f ? 2 : 1);
                                            w3b w3bVar3 = a4bVar2.j;
                                            if (w3bVar3 != null) {
                                                w3bVar3.a();
                                            }
                                            a4bVar2.j = new w3b(new u3b(a4bVar2, (byte) 0), arrayList, new x3b(upgradeBackdropAttribute), new x3b(stargiftattributebackdrop2), 0.5f, a4bVar2.t > 0.5f ? 2 : 1);
                                            w3b w3bVar4 = a4bVar2.k;
                                            if (w3bVar4 != null) {
                                                w3bVar4.a();
                                            }
                                            a4bVar2.k = new w3b(new u3b(a4bVar2, (byte) 0), arrayList, new x3b(upgradeBackdropAttribute), new x3b(stargiftattributebackdrop2), 1.25f, a4bVar2.t > 0.5f ? 2 : 1);
                                            a4bVar2.b();
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            l4b l4bVar6 = l4bVar2;
                                            l4bVar6.b.setAlpha(0.0f);
                                            l4bVar6.c.setAlpha(1.0f);
                                            o61Var.i(fi6.M0(2131749363, null), true, true);
                                            o61Var.setFilled(true);
                                            o61Var.setOnClickListener(new v0b(this, (byte) 4));
                                            int length4 = ((p4b) this.O2.d).N2.length - 1;
                                            ag9 ag9Var = this.j1;
                                            ag9Var.A0(length4);
                                            ag9Var.post(new x0b(this, (byte) 2));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                o61Var.setFilled(true);
                                o61Var.i(fi6.M0(2131750383, null), !this.Z2, true);
                                o61Var.g(null, !this.Z2);
                                o61Var.setOnClickListener(new v0b(this, b12));
                            }
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.k1.setTitle(this.Q2);
                        a4bVar2 = this.J2;
                        if (a4bVar2 == null) {
                        }
                    } else {
                        charSequence2 = stargiftattributemodel.name;
                    }
                }
                charSequence = charSequence2;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                l4b l4bVar42 = l4bVar;
                l4bVar42.h(0, spannableStringBuilder, charSequence, e2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.h3 = null;
                ?? r32 = this.Z1;
                r32.removeAllViews();
                if (z) {
                }
                V0(a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                V0(a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                V0(a7b.i(tL_starGiftUnique.attributes, cls));
                if (!z) {
                }
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails != null) {
                }
                if (this.d3 != null) {
                }
                a4bVar = this.J2;
                o61 o61Var2 = this.b2;
                if (a4bVar != null) {
                }
                byte b122 = 1;
                if (this.d3 != null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.k1.setTitle(this.Q2);
                a4bVar2 = this.J2;
                if (a4bVar2 == null) {
                }
            }
        } else {
            charSequence = t18.c(this.d3).e();
        }
        i2 = 1;
        if (tL_textWithEntities != null) {
        }
        spannable = null;
        l4b l4bVar422 = l4bVar;
        l4bVar422.h(0, spannableStringBuilder, charSequence, e2(tL_starGiftUnique.released_by), null, tLObject, spannable);
        this.h3 = null;
        ?? r322 = this.Z1;
        r322.removeAllViews();
        if (z) {
        }
        V0(a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
        V0(a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
        V0(a7b.i(tL_starGiftUnique.attributes, cls));
        if (!z) {
        }
        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
        if (stargiftattributeoriginaldetails != null) {
        }
        if (this.d3 != null) {
        }
        a4bVar = this.J2;
        o61 o61Var22 = this.b2;
        if (a4bVar != null) {
        }
        byte b1222 = 1;
        if (this.d3 != null) {
        }
        tL_starGiftUnique2 = tL_starGiftUnique;
        this.k1.setTitle(this.Q2);
        a4bVar2 = this.J2;
        if (a4bVar2 == null) {
        }
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            I(vxb.b5);
            l4b l4bVar = this.W1;
            if (l4bVar != null) {
                l4bVar.l();
            }
            ip2 ip2Var = this.Y2;
            if (ip2Var != null) {
                Drawable drawable = ip2Var.c;
                if (drawable instanceof m4b) {
                    ((m4b) drawable).d.setColor(vxb.u0(vxb.xi, this.H0));
                    o61 o61Var = this.b2;
                    if (o61Var != null) {
                        o61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final int l1() {
        if (this.W2.d(1)) {
            return this.m2.getMeasuredHeight();
        }
        if (this.W2.d(2)) {
            return this.v2.getMeasuredHeight();
        }
        if (this.W2.d(3)) {
            return this.x2.getMeasuredHeight();
        }
        if (this.W2.d(4)) {
            return 0;
        }
        return this.X1.getMeasuredHeight();
    }

    public final void l2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        jk jkVar = jk.b;
        o61 o61Var = this.b2;
        if (z) {
            o61Var.i(g9b.u1(g9b.W0(fi6.a0(null, null, 2131745785, tL_starGiftUnique.getResellAmount(jkVar).d()), true), true), !this.Z2, true);
            o61Var.g(s18.p(tL_starGiftUnique) ? null : g9b.U0(fi6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.Z2);
            return;
        }
        o61Var.i(g9b.U0(fi6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.Z2, true);
        ik resellAmount2 = tL_starGiftUnique.getResellAmount(jkVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && s18.g(this.a, tL_starGiftUnique, w1())) {
            r4 = g9b.u1(g9b.W0(fi6.a0(null, null, 2131745786, resellAmount2.d()), true), true);
        }
        o61Var.g(r4, !this.Z2);
    }

    public final long m1() {
        TLRPC.Peer peer;
        xa7 xa7Var = this.B2;
        if (xa7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? ri3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.O1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
            if (tL_starGiftUnique != null) {
                return ri3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = xa7Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? ri3.n(peer2) : xa7Var.Q3() ? xa7.B0(this.B2.k) : wkc.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return ri3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return ri3.n(peer3);
        }
        return 0L;
    }

    public final void m2() {
        l4b l4bVar = this.W1;
        l4bVar.P = true;
        x2b x2bVar = this.X1;
        x2bVar.setPadding(x2bVar.getPaddingLeft(), bm.M(18.0f), x2bVar.getPaddingRight(), x2bVar.getPaddingBottom());
        ctb ctbVar = this.Z1;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ctbVar.getLayoutParams();
        marginLayoutParams.bottomMargin = bm.M(9.33f);
        ctbVar.setLayoutParams(marginLayoutParams);
        l4bVar.d[0].setOnClickListener(new v0b(this, (byte) 14));
        dd6 dd6Var = l4bVar.E[0];
        if (dd6Var != null) {
            dd6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final TL_stars.StarGift n1() {
        xa7 xa7Var = this.B2;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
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

    public final void n2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = wkc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= TLObject.FLAG_12;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.W1.setWalletDisplayed(z);
        A2();
    }

    public final String o1() {
        TL_stars.StarGift n1 = n1();
        if (!(n1 instanceof TL_stars.TL_starGiftUnique)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) n1).title);
        sb.append(" #");
        return a37.m(r3.num, ',', sb);
    }

    public final void o2(boolean z) {
        int s1 = s1();
        if (s1 >= 0) {
            int i = (z ? 1 : -1) + s1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < s1 : i2 > s1)) {
                i = i2;
            }
            s6b s6bVar = this.A2;
            Object obj = (s6bVar == null || i < 0 || i >= s6bVar.e()) ? null : this.A2.get(i);
            if (obj != null) {
                if ((z ? this.U1 : this.T1) != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (i1((z ? this.U1 : this.T1).z2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (j1((z ? this.U1 : this.T1).D2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                b35 b35Var = new b35(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (this.W1.P) {
                    b35Var.m2();
                }
                al9 al9Var = this.M2;
                if (al9Var != null) {
                    b35Var.M2 = al9Var;
                }
                if (this.d2) {
                    b35Var.d2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    b35Var.j2((TL_stars.SavedStarGift) obj, this.A2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    b35Var.i2(tL_starGiftUnique.slug, tL_starGiftUnique, this.A2);
                }
                bm.E2(b35Var.b);
                if (z) {
                    this.U1 = b35Var;
                } else {
                    this.T1 = b35Var;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(this.a).b(this, ov7.J3);
        ov7.f(this.a).b(this, ov7.e4);
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        l4b l4bVar;
        n3b n3bVar;
        if (this.W2.c(4) && (l4bVar = this.W1) != null && (n3bVar = l4bVar.N) != null) {
            if (n3bVar.j0) {
                return;
            }
            if (n3bVar.k0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.u2 || this.W2.b <= 0 || this.b2.R || this.l3) {
            super.onBackPressed();
            return;
        }
        xa7 xa7Var = this.B2;
        if (xa7Var != null) {
            h2(xa7Var, null);
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                j2(savedStarGift, this.A2);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
                if (tL_starGiftUnique != null) {
                    i2(this.C2, tL_starGiftUnique, this.A2);
                }
            }
        }
        w2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.a).n(this, ov7.J3);
        ov7.f(this.a).n(this, ov7.e4);
    }

    public final void p2() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        TLRPC.Peer peer = x1.owner_id;
        if (peer == null) {
            peer = x1.host_id;
        }
        long n = ri3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(x1.title);
        sb.append(" #");
        this.w2.setText(fi6.a0(null, null, 2131749770, a37.m(x1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131749772, null));
        if (n == wkc.h(this.a).e() && !wkc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            ip2 ip2Var = this.S2;
            if (ip2Var == null) {
                ip2Var = new ip2(R.drawable.msg_mini_lock3, 0);
                this.S2 = ip2Var;
            }
            spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        o61 o61Var = this.b2;
        o61Var.i(spannableStringBuilder, true, true);
        o61Var.g(null, true);
        o61Var.setOnClickListener(new v0b(this, (byte) 11));
        this.W1.setWearPreview(ij7.s1(this.a).b2(n));
        w2(2, false, null);
        this.u2 = true;
    }

    public final TL_stars.InputSavedStarGift q1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.O1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = ij7.s1(this.a).j1(j);
            xa7 xa7Var = this.B2;
            if (xa7Var == null || (message3 = xa7Var.k) == null) {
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
        xa7 xa7Var2 = this.B2;
        if (xa7Var2 != null && (message2 = xa7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                ij7 s1 = ij7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                tL_inputSavedStarGiftChat2.peer = s1.j1(peer != null ? ri3.n(peer) : xa7.B0(this.B2.k));
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (xa7Var2 != null && (message = xa7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                ij7 s12 = ij7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                tL_inputSavedStarGiftChat3.peer = s12.j1(peer2 != null ? ri3.n(peer2) : xa7.B0(this.B2.k));
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        xa7 xa7Var3 = this.B2;
        if (xa7Var3 != null) {
            TLRPC.Message message4 = xa7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = xa7Var3.f1();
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

    public final void q2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique x1 = x1();
        TL_stars.InputSavedStarGift q1 = q1();
        if (q1 == null || x1 == null) {
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
        tL_inputInvoiceStarGiftDropOriginalDetails.stargift = q1;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
        JSONObject u = fy0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new jv0((Object) this, (Object) charSequence, (Object) x1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 22));
    }

    public final String r1() {
        TL_stars.StarGift n1 = n1();
        if (!(n1 instanceof TL_stars.TL_starGiftUnique) || n1.slug == null) {
            return null;
        }
        return ij7.s1(this.a).P2 + "/nft/" + n1.slug;
    }

    public final void r2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        sm5 sm5Var = this.w3;
        if ((sm5Var != null && sm5Var.W && this.x3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof sva)) {
                return;
            } else {
                layout = ((sva) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            l61[] l61VarArr = (l61[]) spanned.getSpans(0, spanned.length(), l61.class);
            if (l61VarArr == null || l61VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(l61VarArr[l61VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof sva)) {
                return;
            }
            sva svaVar = (sva) view;
            primaryHorizontal = (svaVar.getRightDrawableWidth() / 2.0f) + svaVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        a3b a3bVar = this.P1;
        a3bVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        sm5 sm5Var2 = this.w3;
        if (sm5Var2 != null) {
            sm5Var2.f(true);
            this.w3 = null;
        }
        sm5 sm5Var3 = new sm5(getContext(), 3);
        sm5Var3.q(!z);
        sm5Var3.u(charSequence);
        sm5Var3.p(0.0f, (iArr[0] + primaryHorizontal) - (bm.M(16.0f) + this.s0));
        sm5Var3.setTranslationY(((iArr[1] - bm.M(100.0f)) - (view.getHeight() / 2.0f)) + bm.M((z ? 18 : 0) + 4.33f));
        sm5Var3.d = 3000L;
        sm5Var3.setPadding(bm.M(16.0f) + this.s0, 0, bm.M(16.0f) + this.s0, 0);
        sm5Var3.r0 = new oh(sm5Var3, (byte) 8);
        sm5Var3.w();
        a3bVar.addView(sm5Var3, x2f.c(100.0f, -1));
        this.w3 = sm5Var3;
        this.x3 = view;
    }

    public final int s1() {
        int indexOf;
        s6b s6bVar = this.A2;
        if (s6bVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift != null) {
            indexOf = s6bVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = s6bVar.indexOf(tL_starGiftUnique);
        }
        if (indexOf >= 0) {
            return indexOf;
        }
        TL_stars.StarGift n1 = n1();
        for (int i = 0; i < this.A2.e(); i++) {
            Object obj = this.A2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift2 = this.z2;
                if (savedStarGift2 != null) {
                    if (i1(savedStarGift2, (TL_stars.SavedStarGift) obj)) {
                        return i;
                    }
                }
                if (n1 != null) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj).gift;
                    if (n1 != starGift) {
                        if ((n1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && n1.id == starGift.id) {
                        }
                    }
                    return i;
                }
                continue;
            } else {
                if ((obj instanceof TL_stars.TL_starGiftUnique) && j1(this.D2, (TL_stars.TL_starGiftUnique) obj)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final void s2(int i, Context context, boolean z) {
        LinearLayout i2 = ms9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(64.0f);
        int i3 = vxb.xi;
        ShapeDrawable H = vxb.H(M, vxb.u0(i3, this.H0));
        tyb M2 = xyb.M(i3);
        rxb rxbVar = this.H0;
        frameLayout.setBackground(H);
        xyb.j(frameLayout, H, M2, null, rxbVar);
        i2.addView(frameLayout, x2f.t(64, 64, 49, 0, 6, 0, 0));
        db9 db9Var = new db9(context);
        db9Var.setScaleType(ImageView.ScaleType.CENTER);
        db9Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(db9Var, x2f.r(64, 64, 17));
        db9Var.d();
        TextView b = abf.b(context, 20.0f, vxb.A6, true, null);
        b.setGravity(17);
        b.setText(fi6.M0(z ? 2131749942 : 2131749848, null));
        i2.addView(b, x2f.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = abf.b(context, 14.0f, vxb.z6, false, null);
        b2.setGravity(17);
        b2.setText(fi6.a0(null, null, z ? 2131749943 : 2131749849, fi6.c0(Math.max(10, i))));
        i2.addView(b2, x2f.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(fi6.M0(2131747473, null), null);
        alertDialog$Builder.o();
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        xa7 xa7Var;
        TLRPC.Message message;
        String str;
        if (ij7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null && (str = this.C2) != null && this.D2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new ew8(this, nftitem, str, (byte) 19));
        }
        if (this.C2 != null && this.D2 == null) {
            de deVar = new de(3, null, getContext());
            deVar.r(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.C2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new zr7(this, deVar, (byte) 27));
        } else if (this.z2 == null && (xa7Var = this.B2) != null && (message = xa7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        de deVar2 = new de(3, null, getContext());
                        deVar2.r(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new ew8(this, tL_messageActionStarGift, deVar2, (byte) 17));
                        return;
                    }
                    if (q1() != null) {
                        de deVar3 = new de(3, null, getContext());
                        deVar3.r(500L);
                        a7b.v(this.a, false).J(q1(), new qo9(this, deVar3, (byte) 11));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    @Override // vy0
    public final void t0(int i) {
        super.t0(i);
        bm.r3(this, 0, false, null);
    }

    public final TL_stars.SavedStarGift t1(boolean z) {
        int s1 = s1();
        if (s1 >= 0) {
            int i = (z ? 1 : -1) + s1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < s1 : i2 > s1)) {
                i = i2;
            }
            s6b s6bVar = this.A2;
            Object obj = (s6bVar == null || i < 0 || i >= s6bVar.e()) ? null : this.A2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final boolean t2() {
        if (!s18.p(x1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = fi6.M0(2131749855, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131749443, null);
        if (c1()) {
            alertDialog$Builder.j(fi6.M0(2131750383, null), new n1b(this, (byte) 2));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.j(fi6.M0(2131747473, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    public final TL_stars.TL_starGiftUnique u1(boolean z) {
        int s1 = s1();
        if (s1 >= 0) {
            int i = (z ? 1 : -1) + s1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < s1 : i2 > s1)) {
                i = i2;
            }
            s6b s6bVar = this.A2;
            Object obj = (s6bVar == null || i < 0 || i >= s6bVar.e()) ? null : this.A2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final boolean u2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!zs8.B(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || s18.p(tL_starGiftUnique)) {
            return false;
        }
        c D = c.D(this.a);
        return c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address);
    }

    public final void v2(boolean z, de deVar, u11 u11Var, Runnable runnable) {
        u11Var.d();
        wkc h = wkc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            W1(z, u11Var, runnable);
        } else {
            z1(tmppassword2.tmp_password, null, z, new ua5(this, z, u11Var, runnable, deVar));
        }
    }

    public final long w1() {
        if (this.D2 != null && this.E2) {
            long j = this.O1;
            if (j != 0) {
                return j;
            }
        }
        return wkc.h(this.a).e();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w2(int i, boolean z, ec8 ec8Var) {
        int i2;
        sm5 sm5Var;
        a4b a4bVar;
        ValueAnimator valueAnimator = this.X2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.X2 = null;
        }
        l4b l4bVar = this.W1;
        if (i != 1) {
            bm.r(l4bVar.q0);
        }
        if (!this.Z2) {
            this.V2 = Float.valueOf(this.P1.b());
        }
        q3b q3bVar = this.W2;
        this.W2 = new q3b(q3bVar == null ? (byte) 0 : q3bVar.b, i);
        wy0 wy0Var = this.O2;
        int finalHeight = l4bVar.getFinalHeight();
        int l1 = l1();
        if (this.W2.d(1)) {
            FrameLayout frameLayout = this.h2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                wy0Var.H(finalHeight, l1 + i2);
                if (this.W2.b == 0 && (a4bVar = this.J2) != null) {
                    a4bVar.c();
                }
                q3b q3bVar2 = this.W2;
                x2b x2bVar = this.x2;
                x2b x2bVar2 = this.v2;
                x2b x2bVar3 = this.m2;
                x2b x2bVar4 = this.X1;
                if (z) {
                    q3bVar2.c = 1.0f;
                    L1();
                    x2bVar4.setVisibility(i == 0 ? 0 : 8);
                    x2bVar3.setVisibility(i == 1 ? 0 : 8);
                    x2bVar2.setVisibility(i == 2 ? 0 : 8);
                    x2bVar.setVisibility(i != 3 ? 8 : 0);
                    y2();
                    if (ec8Var != null) {
                        ec8Var.run();
                    }
                } else {
                    x2bVar4.setVisibility(q3bVar2.b(0) ? 0 : 8);
                    x2bVar3.setVisibility(this.W2.b(1) ? 0 : 8);
                    x2bVar2.setVisibility(this.W2.b(2) ? 0 : 8);
                    x2bVar.setVisibility(this.W2.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.X2 = ofFloat;
                    ofFloat.addUpdateListener(new aaa(this, (byte) 13));
                    this.X2.addListener(new p2b(this, i, ec8Var));
                    this.X2.setInterpolator(f73.h);
                    this.X2.setDuration(320L);
                    this.X2.start();
                    q3b q3bVar3 = this.W2;
                    mf0[] mf0VarArr = l4bVar.d;
                    byte b = q3bVar3.a;
                    byte b2 = q3bVar3.b;
                    if (b != b2) {
                        ab9 y = mf0VarArr[b].getImageReceiver().y();
                        ab9 y2 = mf0VarArr[b2].getImageReceiver().y();
                        if (y2 != null && y != null) {
                            y2.P(false, y.p());
                        }
                    }
                }
                sm5Var = this.w3;
                if (sm5Var == null) {
                    sm5Var.f(true);
                    this.w3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        wy0Var.H(finalHeight, l1 + i2);
        if (this.W2.b == 0) {
            a4bVar.c();
        }
        q3b q3bVar22 = this.W2;
        x2b x2bVar5 = this.x2;
        x2b x2bVar22 = this.v2;
        x2b x2bVar32 = this.m2;
        x2b x2bVar42 = this.X1;
        if (z) {
        }
        sm5Var = this.w3;
        if (sm5Var == null) {
        }
    }

    public final TL_stars.TL_starGiftUnique x1() {
        TL_stars.StarGift n1 = n1();
        if (n1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) n1;
        }
        return null;
    }

    public final void x2(boolean z) {
        p4b p4bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        ij7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean F1 = F1(this.a, x1());
        boolean z2 = !F1;
        boolean F12 = F1(this.a, x1());
        o61 o61Var = this.b2;
        if (F12) {
            ij7.s1(this.a).v5(m1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            p4bVar = this;
        } else {
            long m1 = m1();
            if (m1 >= 0) {
                if (!wkc.h(this.a).p()) {
                    e41 P = j().P(R.raw.star_premium_2, bm.Q2(fi6.M0(2131750374, null), -1, 2, new x0b(this, (byte) 8), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                ij7 s1 = ij7.s1(this.a);
                o61Var.setLoading(true);
                ij7.s1(this.a).G0().a(m1, new oec((Object) this, (Object) s1, m1, (byte) 8));
                return;
            }
            p4bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = x1.id;
            ij7.s1(p4bVar.a).v5(p4bVar.m1(), tL_inputEmojiStatusCollectible, x1, null);
        }
        k4b k4bVar = p4bVar.W1.J[1];
        if (F1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750376;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750373;
        }
        k4bVar.a(i, fi6.M0(i2, null), true);
        if (p4bVar.u2) {
            p4bVar.dismiss();
            return;
        }
        ec8 ec8Var = new ec8((byte) 15, (Object) p4bVar, z2);
        if (p4bVar.W2.c(0)) {
            ec8Var.run();
        } else {
            p4bVar.w2(0, true, ec8Var);
        }
        o61Var.i(fi6.M0(2131747473, null), !p4bVar.Z2, true);
        o61Var.g(null, !p4bVar.Z2);
        o61Var.setOnClickListener(new v0b(p4bVar, (byte) 16));
    }

    public final boolean y1(boolean z) {
        return (t1(z) == null && u1(z) == null) ? false : true;
    }

    public final void y2() {
        FrameLayout frameLayout = this.h2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.j2;
        FrameLayout frameLayout3 = this.f2;
        if (visibility != 0) {
            frameLayout3.setTranslationY(0.0f);
            frameLayout.setTranslationY(0.0f);
            frameLayout2.setTranslationY(0.0f);
        } else {
            frameLayout3.setTranslationY(this.W2.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.W2.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.W2.a(1) * (-frameLayout.getMeasuredHeight()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, ua5 ua5Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift q1 = q1();
        if (q1 == null) {
            if (ua5Var != null) {
                ua5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TL_stars.withdrawStarGift withdrawstargift = new TL_stars.withdrawStarGift();
            withdrawstargift.keep_on_profile = this.v3;
            withdrawstargift.stargift = q1;
            withdrawstargift.tmp_password = bArr;
            getstargiftwithdrawalurl = withdrawstargift;
        } else {
            TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl2 = new TL_stars.getStarGiftWithdrawalUrl();
            getstargiftwithdrawalurl2.stargift = q1;
            getstargiftwithdrawalurl2.tmp_password = bArr;
            getstargiftwithdrawalurl = getstargiftwithdrawalurl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new ek1(this, ua5Var, twoStepVerificationActivity, z));
    }

    public final void z2() {
        boolean y1 = y1(false);
        w2b w2bVar = this.Q1;
        w2bVar.setPosition(y1 ? 1 : 0);
        w2bVar.D(false);
        if (this.A2 == null || y1(true) || this.A2.e() >= this.A2.c()) {
            return;
        }
        this.A2.a();
    }
}
