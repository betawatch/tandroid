// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class p0b extends lz0 implements zr7 {
    public TL_stars.TL_starGiftUnique A2;
    public boolean B2;
    public boolean C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public b0b G2;
    public boolean H2;
    public bza I2;
    public final int[] J2;
    public ly0 K2;
    public int L2;
    public String M2;
    public vi9 N2;
    public final long O1;
    public mo2 O2;
    public final cza P1;
    public boolean P2;
    public final yya Q1;
    public sya Q2;
    public final lm4 R1;
    public Float R2;
    public final View S1;
    public rza S2;
    public u05 T1;
    public ValueAnimator T2;
    public u05 U1;
    public mo2 U2;
    public final aza V1;
    public boolean V2;
    public final l0b W1;
    public TL_wallet.nftItem W2;
    public final zya X1;
    public gwc X2;
    public final ma6 Y1;
    public hwc Y2;
    public final dpb Z1;
    public TL_wallet.walletTransaction Z2;
    public final ma6 a2;
    public final LinearLayout a3;
    public final a61 b2;
    public final TextView b3;
    public final FrameLayout c2;
    public final TextView c3;
    public final ma6 d2;
    public View d3;
    public final FrameLayout e2;
    public zy8 e3;
    public final View f2;
    public boolean f3;
    public final FrameLayout g2;
    public Boolean g3;
    public n0b h2;
    public boolean h3;
    public boolean i2;
    public ArrayList i3;
    public final zya j2;
    public ArrayList j3;
    public final bc[] k2;
    public ArrayList k3;
    public final View l2;
    public boolean l3;
    public final LinearLayout m2;
    public TLRPC.PaymentForm m3;
    public final di2 n2;
    public final mo2[] n3;
    public final TextView o2;
    public final axa o3;
    public final LinearLayout p2;
    public int p3;
    public final di2 q2;
    public Boolean q3;
    public boolean r2;
    public boolean r3;
    public final zya s2;
    public ek5 s3;
    public final TextView t2;
    public View t3;
    public final zya u2;
    public boolean v2;
    public TL_stars.SavedStarGift w2;
    public t2b x2;
    public s87 y2;
    public String z2;

    public p0b(Context context, int i, long j, rtb rtbVar, View view) {
        super(context, null, false, false, rtbVar);
        this.i2 = false;
        this.J2 = new int[2];
        this.L2 = -1;
        this.M2 = "";
        this.S2 = new rza(0, 0);
        this.V2 = true;
        this.n3 = new mo2[1];
        this.o3 = new axa(this, (byte) 15);
        this.r3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, ol.M(82.0f) / (ol.q.y + ol.m));
        this.w = true;
        this.b = new z56((byte) 26, context, this);
        cza czaVar = new cza(this, context);
        this.P1 = czaVar;
        yya yyaVar = new yya(this, context);
        this.Q1 = yyaVar;
        yyaVar.setAdapter(new yn0((byte) 7, context, this));
        x2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = wtb.h5;
        uub.h(i2, rtbVar, view2);
        FrameLayout.LayoutParams e = sye.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(yyaVar, sye.e(-1, -1, ds7.D1));
        I(i2);
        ol.C2(this.j1);
        czaVar.addView(this.j1, sye.e(-1, -1, ds7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        zya zyaVar = new zya(this, context, (byte) 0);
        this.X1 = zyaVar;
        zyaVar.setOrientation(1);
        zyaVar.setPadding(ol.M(14.0f) + this.s0, ol.M(16.0f), ol.M(14.0f) + this.s0, ol.M(68.0f));
        czaVar.addView(zyaVar, sye.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.a3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.b3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        wt2.t(textView, 1, 40.0f);
        int i4 = wtb.Fi;
        uub.X(textView, i4, rtbVar);
        linearLayout.addView(textView, sye.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.c3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.z6, rtbVar);
        linearLayout.addView(textView2, sye.t(-1, 20, 1, 0, 3, 0, 0));
        zyaVar.addView(linearLayout, sye.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        ma6 ma6Var = new ma6(context, rtbVar);
        this.Y1 = ma6Var;
        int i5 = wtb.q5;
        uub.X(ma6Var, i5, rtbVar);
        ma6Var.setTextSize(1, 12.0f);
        ma6Var.setGravity(17);
        ma6Var.setLineSpacing(ol.M(2.0f), 1.0f);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        ma6Var.setDisablePaddingsOffsetY(true);
        zyaVar.addView(ma6Var, sye.t(-2, -2, 1, 4, -2, 4, 16));
        ma6Var.setVisibility(8);
        dpb dpbVar = new dpb(context, rtbVar);
        this.Z1 = dpbVar;
        zyaVar.addView(dpbVar, sye.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        ma6 ma6Var2 = new ma6(context, rtbVar);
        this.a2 = ma6Var2;
        uub.X(ma6Var2, i5, rtbVar);
        ma6Var2.setTextSize(1, 12.0f);
        ma6Var2.setGravity(17);
        ma6Var2.setLineSpacing(ol.M(2.0f), 1.0f);
        uub.G(ma6Var2, i4, rtbVar);
        ma6Var2.setDisablePaddingsOffsetY(true);
        ma6Var2.setPadding(ol.M(5.0f), 0, ol.M(5.0f), 0);
        zyaVar.addView(ma6Var2, sye.t(-2, -2, 1, 4, 2, 4, 8));
        ma6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.p2 = linearLayout2;
        linearLayout2.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = wtb.i6;
        eg0 Y = wtb.Y(wtb.v0(i6, rtbVar), 21, 21);
        qub M = uub.M(i6);
        linearLayout2.setBackground(Y);
        uub.j(linearLayout2, Y, null, M, rtbVar);
        di2 di2Var = new di2(24, rtbVar, context);
        this.q2 = di2Var;
        int i7 = wtb.h7;
        int i8 = wtb.j7;
        int i9 = wtb.k7;
        di2Var.b(i7, i8, i9);
        di2Var.setDrawUnchecked(true);
        di2Var.a(false, false);
        di2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(di2Var, sye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = wtb.j5;
        uub.X(textView3, i10, rtbVar);
        wt2.r(14.0f, 1, 2131750342, textView3, null);
        linearLayout2.addView(textView3, sye.t(-2, -2, 16, 9, 0, 0, 0));
        zyaVar.addView(linearLayout2, sye.t(-2, -2, 1, 0, -4, 0, 4));
        d5f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new ywa(this, (byte) 21));
        linearLayout2.setVisibility(8);
        zya zyaVar2 = new zya(this, context, (byte) 1);
        this.j2 = zyaVar2;
        zyaVar2.setOrientation(1);
        zyaVar2.setPadding(ol.M(4.0f) + this.s0, ol.M(24.0f), ol.M(4.0f) + this.s0, ol.M(66.0f));
        czaVar.addView(zyaVar2, sye.e(-1, -1, 55));
        bc[] bcVarArr = {r7, r7, r7};
        this.k2 = bcVarArr;
        bc bcVar = new bc(rtbVar, context, false);
        bcVar.a(R.drawable.menu_feature_unique, of6.M0(2131749803, null), of6.M0(2131749338, null));
        zyaVar2.addView(bcVarArr[0], sye.o(-1, -2));
        bc bcVar2 = new bc(rtbVar, context, false);
        bcVar2.a(R.drawable.menu_feature_tradable, of6.M0(2131749797, null), of6.M0(2131749336, null));
        zyaVar2.addView(bcVarArr[1], sye.o(-1, -2));
        bc bcVar3 = new bc(rtbVar, context, false);
        bcVar3.a(R.drawable.menu_wear, of6.M0(2131749333, null), of6.M0(2131749334, null));
        zyaVar2.addView(bcVarArr[2], sye.o(-1, -2));
        View view3 = new View(context);
        this.l2 = view3;
        int i11 = wtb.d7;
        uub.h(i11, rtbVar, view3);
        zyaVar2.addView(view3, sye.n(1.0f / ol.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.m2 = linearLayout3;
        linearLayout3.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(8.0f));
        linearLayout3.setOrientation(0);
        eg0 Y2 = wtb.Y(wtb.v0(i6, rtbVar), 6, 6);
        qub M2 = uub.M(i6);
        linearLayout3.setBackground(Y2);
        uub.j(linearLayout3, Y2, null, M2, rtbVar);
        di2 di2Var2 = new di2(24, rtbVar, context);
        this.n2 = di2Var2;
        di2Var2.b(i7, i8, i9);
        di2Var2.setDrawUnchecked(true);
        di2Var2.a(false, false);
        di2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(di2Var2, sye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.o2 = textView4;
        uub.X(textView4, i10, rtbVar);
        wt2.r(14.0f, 1, 2131750350, textView4, null);
        linearLayout3.addView(textView4, sye.t(-2, -2, 16, 9, 0, 0, 0));
        zyaVar2.addView(linearLayout3, sye.t(-2, -2, 1, 0, 0, 0, 4));
        d5f.b(linearLayout3, 0.025f, 1.5f);
        zya zyaVar3 = new zya(this, context, (byte) 2);
        this.s2 = zyaVar3;
        zyaVar3.setOrientation(1);
        zyaVar3.setPadding(ol.M(4.0f) + this.s0, ol.M(20.0f), ol.M(4.0f) + this.s0, ol.M(66.0f));
        czaVar.addView(zyaVar3, sye.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.t2 = textView5;
        uub.X(textView5, i10, rtbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(ol.o());
        zyaVar3.addView(textView5, sye.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        uub.X(textView6, i10, rtbVar);
        textView6.setTextSize(1, 14.0f);
        cn9.q(textView6, 17, null, 2131749772);
        zyaVar3.addView(textView6, sye.t(-1, -2, 7, 20, 6, 20, 24));
        bc bcVar4 = new bc(rtbVar, context, false);
        bcVar4.a(R.drawable.menu_feature_unique, of6.M0(2131749778, null), of6.M0(2131749779, null));
        zyaVar3.addView(r6[0], sye.o(-1, -2));
        bc bcVar5 = new bc(rtbVar, context, false);
        bcVar5.a(R.drawable.menu_feature_cover, of6.M0(2131749776, null), of6.M0(2131749777, null));
        zyaVar3.addView(r6[1], sye.o(-1, -2));
        bc bcVar6 = new bc(rtbVar, context, false);
        bc[] bcVarArr2 = {bcVar4, bcVar5, bcVar6};
        bcVar6.a(R.drawable.menu_verification, of6.M0(2131749774, null), of6.M0(2131749775, null));
        zyaVar3.addView(bcVarArr2[2], sye.o(-1, -2));
        zya zyaVar4 = new zya(this, context, (byte) 3);
        this.u2 = zyaVar4;
        zyaVar4.setOrientation(1);
        zyaVar4.setPadding(ol.M(4.0f) + this.s0, ol.M(10.0f), ol.M(4.0f) + this.s0, ol.M(92.0f));
        czaVar.addView(zyaVar4, sye.e(-1, -1, 55));
        bc bcVar7 = new bc(rtbVar, context, false);
        bcVar7.a(R.drawable.menu_feature_unique, of6.M0(2131749723, null), of6.M0(2131749724, null));
        zyaVar4.addView(r7[0], sye.o(-1, -2));
        bc bcVar8 = new bc(rtbVar, context, false);
        bcVar8.a(R.drawable.menu_random, of6.M0(2131749721, null), of6.M0(2131749722, null));
        zyaVar4.addView(r7[1], sye.o(-1, -2));
        bc bcVar9 = new bc(rtbVar, context, false);
        bc[] bcVarArr3 = {bcVar7, bcVar8, bcVar9};
        bcVar9.a(R.drawable.menu_feature_affect, of6.M0(2131749719, null), of6.M0(2131749720, null));
        zyaVar4.addView(bcVarArr3[2], sye.o(-1, -2));
        zyaVar.setAlpha(1.0f);
        zyaVar2.setAlpha(0.0f);
        zyaVar3.setAlpha(0.0f);
        zyaVar4.setAlpha(0.0f);
        l0b l0bVar = new l0b(context, rtbVar, new axa(this, (byte) 16), new ywa(this, (byte) 22), new ywa(this, (byte) 23), new ywa(this, (byte) 24), new ywa(this, (byte) 25), new ywa(this, (byte) 26), new ywa(this, (byte) 27), new ywa(this, (byte) 28));
        this.W1 = l0bVar;
        l0bVar.N.c.setOnClickListener(new ywa(this, (byte) 19));
        int i12 = this.s0;
        l0bVar.setPadding(i12, 0, i12, 0);
        czaVar.addView(l0bVar, sye.e(-1, -2, 55));
        ls lsVar = this.i1;
        this.F1 = true;
        lsVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        uub.h(i2, rtbVar, frameLayout);
        View view4 = new View(context);
        this.f2 = view4;
        uub.h(i11, rtbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, sye.a(-1.0f, 1.0f / ol.p, 55));
        a61 i13 = ttb.i(24, rtbVar, context, true);
        this.b2 = i13;
        i13.i(of6.M0(2131747545, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, ds7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = ol.M(14.0f) + this.s0;
        d.rightMargin = ol.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        czaVar.addView(frameLayout, sye.e(-1, 72, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        uub.h(i2, rtbVar, frameLayout2);
        ma6 ma6Var3 = new ma6(context, null);
        this.d2 = ma6Var3;
        ma6Var3.setTextSize(1, 12.0f);
        uub.X(ma6Var3, i4, rtbVar);
        uub.G(ma6Var3, i4, rtbVar);
        ma6Var3.setGravity(17);
        frameLayout2.addView(ma6Var3, sye.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        czaVar.addView(frameLayout2, sye.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new lu7(this, (byte) 27));
        linearLayout3.setOnClickListener(new ywa(this, (byte) 20));
        lm4 lm4Var = new lm4(context);
        this.R1 = lm4Var;
        czaVar.addView(lm4Var, sye.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.g2 = frameLayout3;
        frameLayout3.setPadding(ol.M(6.0f) + this.s0, 0, ol.M(6.0f) + this.s0, 0);
        czaVar.addView(frameLayout3, sye.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ol.C2(this.k1);
        czaVar.addView(this.k1, sye.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        aza azaVar = new aza(context);
        this.V1 = azaVar;
        czaVar.addView(azaVar, sye.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        ol.l2(new an9(azaVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, long j) {
        return j >= 0 ? xgc.h(i).e() == j : ne2.w(5, yg7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean B1(int i, long j) {
        if (j >= 0) {
            return xgc.h(i).e() == j;
        }
        TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
        return M0 != null && M0.creator;
    }

    public static boolean D1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = uh3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(dpb dpbVar, String str, String str2, rtb rtbVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return dpbVar.g(str, str2, null, null);
        }
        float M = ol.M(14.0f);
        TextView vyaVar = new vya(dpbVar.getContext(), M);
        vyaVar.setTypeface(ol.o1("fonts/rmono.ttf"));
        int i = 0;
        vyaVar.setTextSize(0, M);
        vyaVar.setLineSpacing(ol.M(2.0f), 1.0f);
        uub.X(vyaVar, wtb.G6, rtbVar);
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
                spannableStringBuilder.setSpan(new zq4(wtb.y6, rtbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        vyaVar.setText(spannableStringBuilder);
        return dpbVar.d(vyaVar, str);
    }

    public static void U0(dpb dpbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = of6.M0(2131750340, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = of6.M0(2131750333, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = of6.M0(2131750341, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        dpbVar.f(str, starGiftAttribute.name, u1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void b2(e eVar) {
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        yg0 yg0Var = new yg0();
        yg0Var.a = true;
        S.showAsSheet(eVar, yg0Var);
    }

    public static SpannableStringBuilder e2(String str) {
        int i;
        int i2;
        int indexOf = str.indexOf("**");
        int indexOf2 = str.indexOf("**", indexOf + 1);
        String replace = str.replace("**", "");
        if (indexOf < 0 || indexOf2 < 0 || (i2 = indexOf2 - indexOf) <= 2) {
            indexOf = -1;
            i = 0;
        } else {
            i = i2 - 2;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(replace);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new ta2((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new mo2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new mo2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        ol.J2(spannableStringBuilder, spannableString, "👌");
        ol.J2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean h1(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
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

    public static boolean i1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
        if (tL_starGiftUnique == tL_starGiftUnique2) {
            return true;
        }
        if (tL_starGiftUnique != null) {
            return tL_starGiftUnique.id == tL_starGiftUnique2.id || TextUtils.equals(tL_starGiftUnique.slug, tL_starGiftUnique2.slug);
        }
        return false;
    }

    public static String j1(int i) {
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        of6 D0 = of6.D0();
        return of6.a0(null, null, 2131742327, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String o1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? of6.M0(2131750143, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return my6.m(r3.num, ',', sb);
    }

    public static String u1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return of6.M0(2131749400, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return of6.M0(2131749401, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return of6.M0(2131749403, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return of6.M0(2131749402, null);
        }
        if (!(starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
            return "";
        }
        int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        return i <= 0 ? "<0.1%" : cc.J0(i);
    }

    public static boolean y1(int i, TL_stars.StarGift starGift) {
        if (!fy7.n(starGift)) {
            return false;
        }
        if (!yg7.s1(i).l4.w0.f) {
            return true;
        }
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !r2.s.f;
    }

    @Override // ky0
    public final boolean A() {
        if (this.S2.c(4) && this.W1.N.i0) {
            return false;
        }
        return this.c0;
    }

    @Override // lz0
    public final kc9 B0(lc9 lc9Var) {
        ly0 ly0Var = new ly0(this, (byte) 10);
        this.K2 = ly0Var;
        return ly0Var;
    }

    @Override // ky0
    public final boolean C(MotionEvent motionEvent) {
        if (this.S2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    public final boolean C1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!np8.A(tL_starGiftUnique) || !fy7.n(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.W2 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || uh3.n(peer) != xgc.h(this.a).e()) {
            return !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.D(this.a).y());
        }
        return true;
    }

    @Override // lz0
    public final int D0() {
        return ol.M(12.0f);
    }

    @Override // lz0
    public final CharSequence E0() {
        return this.M2;
    }

    public final void E1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.A2 = tL_starGiftUnique;
        j2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void F1(pd pdVar, s87 s87Var) {
        pdVar.dismiss();
        this.D2 = true;
        g2(s87Var, null);
        super.show();
    }

    public final void G1(pd pdVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            pdVar.dismiss();
            this.F2 = true;
            i2(savedStarGift, null);
            super.show();
            return;
        }
        pdVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            t31 Q = b41.b0(S).Q(R.raw.error, 36, of6.M0(2131748295, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void H1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        a61 a61Var = this.b2;
        if (a61Var.R || v1 == null || y1(this.a, v1) || C1(v1)) {
            return;
        }
        boolean n = fy7.n(v1);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
        long j = this.O1;
        if (n) {
            if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                j = xgc.h(this.a).e();
            }
            long j2 = j;
            if (this.A2 == null || !this.B2 || j2 == xgc.h(this.a).e()) {
                Y0(v1, j2, null, true, null);
                return;
            }
            pz4 pz4Var = new pz4(getContext(), this.H0, v1, j2);
            pz4Var.A1 = new ko1((Object) this, (Object) pz4Var, (Object) v1, j2, (byte) 9);
            pz4Var.show();
            return;
        }
        if (tL_starGiftUnique == null || !this.B2 || j == 0) {
            j = xgc.h(this.a).e();
        }
        long j3 = j;
        wj wjVar = v1.resale_ton_only ? wj.b : wj.a;
        if (this.A2 == null || !this.B2 || j3 == xgc.h(this.a).e()) {
            a61Var.setLoading(true);
            b3b.u(this.a, wjVar).E(v1, j3, null, true, new gxa(this, null, wjVar, v1, j3, null, true));
        } else {
            pz4 pz4Var2 = new pz4(getContext(), this.H0, v1, j3);
            pz4Var2.A1 = new pp1(this, pz4Var2, v1, j3, wjVar, (byte) 3);
            pz4Var2.show();
        }
    }

    public final void I1() {
        sya syaVar = this.Q2;
        if (syaVar != null && !syaVar.I) {
            syaVar.dismiss();
        }
        String q1 = q1();
        sya syaVar2 = new sya(this, getContext(), q1, q1, this.H0);
        this.Q2 = syaVar2;
        syaVar2.j2 = new xc9((Object) this, (byte) 11);
        syaVar2.show();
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
    public final void J1() {
        TL_stars.TL_starGiftUnique v1;
        this.X1.setAlpha(this.S2.a(0));
        this.j2.setAlpha(this.S2.a(1));
        this.s2.setAlpha(this.S2.a(2));
        this.u2.setAlpha(this.S2.a(3));
        float a = 1.0f - this.S2.a(4);
        FrameLayout frameLayout = this.c2;
        frameLayout.setAlpha(a);
        rza rzaVar = this.S2;
        l0b l0bVar = this.W1;
        l0bVar.d(rzaVar);
        ImageView imageView = l0bVar.R;
        if (this.S2.c(0) && (v1 = v1()) != null && !v1.crafted && B1(this.a, uh3.n(v1.owner_id))) {
            s87 s87Var = this.y2;
            if (s87Var != null) {
                TLRPC.Message message = s87Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    }
                }
            } else {
                TL_stars.SavedStarGift savedStarGift = this.w2;
                if (savedStarGift != null) {
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                    }
                }
            }
            imageView.setVisibility(r4);
            cza czaVar = this.P1;
            float b = czaVar.b();
            this.V1.setAlpha(this.S2.a(0) * Utilities.l(ol.y1(b - r6.getHeight(), 0.0f, ol.M(32.0f))));
            czaVar.c();
            czaVar.invalidate();
            frameLayout.setVisibility(this.S2.c(4) ? 8 : 0);
            w2();
        }
        int i = 8;
        imageView.setVisibility(i);
        cza czaVar2 = this.P1;
        float b2 = czaVar2.b();
        this.V1.setAlpha(this.S2.a(0) * Utilities.l(ol.y1(b2 - r6.getHeight(), 0.0f, ol.M(32.0f))));
        czaVar2.c();
        czaVar2.invalidate();
        frameLayout.setVisibility(this.S2.c(4) ? 8 : 0);
        w2();
    }

    public final void K1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        if (getContext() == null) {
            return;
        }
        if (tL_error == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
            }
            b41.c0("NULL_ERROR");
            return;
        }
        byte b = 1;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new jya(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                fy7.t(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                b41.e0(tL_error);
                return;
            } else {
                ttb.x(null, 2131750639, b41.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.t0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = of6.M0(2131749838, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(ol.M(24.0f), ol.M(2.0f), ol.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = wtb.j5;
        uub.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((of6.a0 ? 5 : 3) | 48);
        textView.setText(ol.T2(of6.M0(2131749842, null)));
        linearLayout.addView(textView, sye.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(of6.a0 ? ol.M(11.0f) : 0, ol.M(9.0f), of6.a0 ? 0 : ol.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        uub.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((of6.a0 ? 5 : 3) | 48);
        textView2.setText(ol.T2(of6.M0(2131749841, null)));
        if (of6.a0) {
            linearLayout2.addView(textView2, sye.o(-1, -2));
            linearLayout2.addView(imageView, sye.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, sye.o(-2, -2));
            linearLayout2.addView(textView2, sye.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(of6.a0 ? ol.M(11.0f) : 0, ol.M(9.0f), of6.a0 ? 0 : ol.M(11.0f), 0);
        uub.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        uub.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((of6.a0 ? 5 : 3) | 48);
        textView3.setText(ol.T2(of6.M0(2131749840, null)));
        if (of6.a0) {
            linearLayout3.addView(textView3, sye.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, sye.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, sye.o(-2, -2));
            linearLayout3.addView(textView3, sye.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(of6.M0(2131749837, null), new bqa(this));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            uub.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            cn9.q(textView4, (of6.a0 ? i : 3) | 48, null, 2131749839);
            linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(of6.M0(2131747545, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(pdVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    public final void L1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (!fy7.y(v1)) {
            e5b.j1(getContext(), this.a, v1, new nya(this, v1, (byte) 2), this.H0);
        } else if (c1()) {
            Q1();
        } else {
            fy7.t(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v1.fixed_sale));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ed A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M1() {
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
        gwc gwcVar = this.X2;
        if (gwcVar != null) {
            i = ((e) gwcVar.c).currentAccount;
            if (!dzc.G(i, gwcVar.a.slug)) {
                gwc gwcVar2 = this.X2;
                dzc dzcVar = gwcVar2.c.p0;
                if (dzcVar == null || (nftitem = gwcVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(dzcVar.Q0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    b41 j3 = j();
                    rtb rtbVar = this.H0;
                    TL_stars.TL_starGiftUnique v1 = v1();
                    ArrayList arrayList2 = new ArrayList(yg7.s1(i2).l4.z0.f);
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
                        if (v1 == null || (str4 = v1.title) == null || !lowerCase.equals(str4.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase(locale))) {
                            b3b v = b3b.v(i2, z);
                            v.U();
                            ArrayList arrayList4 = v.H;
                            int size2 = arrayList4.size();
                            ArrayList arrayList5 = arrayList4;
                            int i5 = z;
                            while (i5 < size2) {
                                Object obj = arrayList5.get(i5);
                                int i6 = i5 + 1;
                                tL_starGiftUnique = v1;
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
                                v1 = tL_starGiftUnique;
                                str7 = str2;
                                i5 = i6;
                            }
                            tL_starGiftUnique = v1;
                            j = 0;
                            str = null;
                            if (str != null) {
                                str = str6.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
                            }
                            String str9 = str;
                            SpannableString spannableString = new SpannableString(str9);
                            spannableString.setSpan(new uya(new boolean[1], i2, context, rtbVar, j, str9, str6), 0, spannableString.length(), 33);
                            arrayList3.add(spannableString);
                            z = 0;
                            i3 = i4;
                            v1 = tL_starGiftUnique;
                        } else {
                            str3 = v1.title;
                            j2 = v1.gift_id;
                            tL_starGiftUnique = v1;
                        }
                        str = str3;
                        j = j2;
                        if (str != null) {
                        }
                        String str92 = str;
                        SpannableString spannableString2 = new SpannableString(str92);
                        spannableString2.setSpan(new uya(new boolean[1], i2, context, rtbVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        v1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = of6.V(null, null, 2131742743, objArr);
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
                        V = of6.V(null, null, 2131742744, spannableStringBuilder, z00.g(1, arrayList3));
                    }
                    t31 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    x21 x21Var = M.e;
                    if (x21Var instanceof a31) {
                        TextView textView = ((a31) x21Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            gwc gwcVar3 = this.X2;
            dismiss();
            Objects.requireNonNull(gwcVar3);
            ol.e3(new eoa((Object) gwcVar3, (byte) 6), 250L);
        }
    }

    public final void N1() {
        if (xgc.h(this.a).p() && (D1(this.a, v1()) || this.P2)) {
            v2(false);
            return;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        TLRPC.Peer peer = v1.owner_id;
        if (peer == null) {
            peer = v1.host_id;
        }
        long n = uh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(of6.a0(null, null, 2131749771, my6.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131749773, null));
        if (!xgc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            mo2 mo2Var = this.O2;
            if (mo2Var == null) {
                mo2Var = new mo2(R.drawable.msg_mini_lock3, 0);
                this.O2 = mo2Var;
            }
            spannableStringBuilder.setSpan(mo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        a61 a61Var = this.b2;
        a61Var.i(spannableStringBuilder, true, true);
        a61Var.g(null, true);
        a61Var.setOnClickListener(new ywa(this, (byte) 8));
        this.W1.setWearPreview(yg7.s1(this.a).b2(n));
        u2(2, true, null);
    }

    public final void O1(boolean z) {
        int i;
        s87 s87Var = this.y2;
        int i2 = 0;
        if (s87Var != null) {
            TLRPC.Message message = s87Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
                }
            }
            i = 0;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                i = savedStarGift.can_craft_at;
            }
            i = 0;
        }
        byte b = 1;
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder.a.S = of6.M0(2131749715, null);
            alertDialog$Builder.a.U = of6.a0(null, null, 2131749716, of6.x(i, true));
            z00.u(null, 2131747545, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(v1.gift_address) && !yg7.s1(this.a).l4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = of6.M0(2131749730, null);
            alertDialog$Builder2.a.U = of6.M0(2131749731, null);
            z00.u(null, 2131747545, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.a(this.a, v1.gift_id, v1.getDocument(), v1.title);
            if (a1()) {
                oza ozaVar = this.W1.N;
                TL_stars.TL_starGiftUnique v12 = v1();
                if (v12 == null) {
                    ozaVar.getClass();
                } else {
                    while (true) {
                        mza[] mzaVarArr = ozaVar.n;
                        if (i2 >= mzaVarArr.length) {
                            break;
                        }
                        mza mzaVar = mzaVarArr[i2];
                        TL_stars.StarGift starGift = mzaVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            mzaVar.a(v12, true);
                            break;
                        }
                        i2++;
                    }
                    ozaVar.d(true);
                }
            }
        }
        this.W1.N.setOnCraft(new fxa(this, b));
        if (this.N2 == null) {
            vi9 vi9Var = new vi9(this.a, v1.gift_id);
            this.N2 = vi9Var;
            vi9Var.a();
        }
        this.W1.N.setOnAddGift(new nya(this, v1, b));
        this.W1.N.setOnClose(new lya(this, b));
        u2(4, true, null);
    }

    @Override // lz0
    public final boolean P0() {
        return false;
    }

    public final void P1(long j) {
        byte b = 0;
        if (j <= 0 || !lhc.c(yg7.s1(this.a).Y1(j))) {
            new g15(getContext(), this.a, j, null, new dxa(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, ol.T2(of6.a0(null, null, 2131743383, uh3.s(j)))).k(false);
        }
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        byte b = 0;
        if (v1 == null || !v1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = of6.M0(2131750215, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131749604, null);
            alertDialog$Builder.j(of6.M0(2131750385, null), new pxa(this, b));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (c1()) {
            my7 my7Var = new my7(this.a, this.H0, new jxa(this, r5, v1, (byte) 1), getContext());
            my7[] my7VarArr = {my7Var};
            wj wjVar = wj.b;
            long j = v1.getResellAmount(wjVar).b;
            my7Var.q1 = true;
            my7Var.r1 = j;
            my7Var.n1.setText(of6.M0(2131750215, null));
            if (j > 0) {
                String b2 = vj.j(j, wjVar).b();
                EditTextBoldCursor editTextBoldCursor = my7Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                my7Var.s1 = true;
                editTextBoldCursor.setText(b2);
                my7Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            my7Var.y0(my7Var.o1);
            my7VarArr[0].show();
        }
    }

    public final void R1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (c1()) {
            my7[] my7VarArr = new my7[1];
            my7VarArr[0] = new my7(this.a, this.H0, new jxa(this, my7VarArr, v1, (byte) 0), getContext());
            sr srVar = yg7.s1(this.a).l4;
            my7 my7Var = my7VarArr[0];
            boolean z = (v1 == null || !v1.onchain_sale) ? srVar.t.f : v1.fixed_sale;
            my7Var.t1 = z;
            if (!my7Var.q1) {
                my7Var.n1.setText(of6.M0(z ? 2131749482 : 2131749469, null));
            }
            my7Var.y0(my7Var.o1);
            my7VarArr[0].show();
        }
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            rtb rtbVar = this.H0;
            a61 a61Var = this.b2;
            Objects.requireNonNull(a61Var);
            byte b = 7;
            km7 km7Var = new km7(a61Var, b);
            b41 j = j();
            axa axaVar = new axa(this, b);
            HashMap hashMap = fy7.a;
            if (v1 == null || TextUtils.isEmpty(v1.slug)) {
                return;
            }
            TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
            cancelstargiftonchainsale.slug = v1.slug;
            fy7.q(context, i, cancelstargiftonchainsale, Boolean.valueOf(v1.fixed_sale), rtbVar, km7Var, j, new s85(v1, context, i, rtbVar, fy7.i(v1), axaVar));
        }
    }

    public final void T1(long j) {
        ek5 ek5Var = this.s3;
        if (ek5Var != null) {
            ek5Var.f(true);
            this.s3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S == null || lhc.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == xgc.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void U1(boolean z, j11 j11Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        ih ihVar = new ih((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.a0 = b;
        twoStepVerificationActivity.c0 = ihVar;
        twoStepVerificationActivity.b0 = n1();
        twoStepVerificationActivity.x0(new iya(this, runnable, j11Var, twoStepVerificationActivity));
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        b0b b0bVar;
        p0b p0bVar;
        TL_stars.StarGiftAttribute starGiftAttribute2;
        uu8 uu8Var;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = of6.M0(2131750340, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = of6.M0(2131750333, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = of6.M0(2131750341, null);
            c = 0;
        }
        if (!this.H2 && ((b0bVar = this.G2) == null || !b0bVar.o)) {
            boolean[] zArr = new boolean[1];
            w51[] w51VarArr = new w51[1];
            Integer[] numArr = new Integer[1];
            String u1 = u1(starGiftAttribute.rarity, numArr);
            if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                p0bVar = this;
                starGiftAttribute2 = starGiftAttribute;
                uu8Var = new uu8((Object) p0bVar, (Object) zArr, (Object) starGiftAttribute2, (Object) w51VarArr, (byte) 26);
            } else {
                p0bVar = this;
                starGiftAttribute2 = starGiftAttribute;
                uu8Var = null;
            }
            w51VarArr[0] = (w51) ((apb) p0bVar.Z1.f(M0, starGiftAttribute2.name, u1, uu8Var, numArr[0]).getChildAt(1)).getChildAt(0);
            return;
        }
        g0b g0bVar = new g0b(getContext(), this.H0, new fxa(this, b));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        dpb dpbVar = this.Z1;
        tableRow.addView(new cpb(dpbVar, M0), layoutParams);
        tableRow.addView(new apb(dpbVar, g0bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        dpbVar.addView(tableRow);
        b0b b0bVar2 = this.G2;
        if (b0bVar2 != null) {
            if (c == 0) {
                b0bVar2.d = g0bVar;
            }
            if (c == 1) {
                b0bVar2.c = g0bVar;
            }
            if (c == 2) {
                b0bVar2.b = g0bVar;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V1() {
        int i;
        TLRPC.Message message;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        int i2;
        int i3;
        TLRPC.Message message2;
        TLRPC.Message message3;
        ek5 ek5Var = this.s3;
        if (ek5Var != null) {
            ek5Var.f(true);
            this.s3 = null;
        }
        if (r2()) {
            return;
        }
        s87 s87Var = this.y2;
        if (s87Var != null && (message3 = s87Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    s87 s87Var2 = this.y2;
                    if (s87Var2 != null && (message2 = s87Var2.k) != null) {
                        TLRPC.MessageAction messageAction2 = message2.action;
                        if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            i3 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_transfer_at;
                            q2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    TL_stars.SavedStarGift savedStarGift = this.w2;
                    i3 = savedStarGift != null ? savedStarGift.can_transfer_at : 0;
                    q2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                    return;
                }
                TL_stars.SavedStarGift savedStarGift2 = this.w2;
                if (savedStarGift2 != null) {
                    TL_stars.StarGift starGift = savedStarGift2.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        i2 = savedStarGift2.can_export_at;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        int max = currentTime <= i2 ? 0 : Math.max(1, Math.round(Math.max(0, i2 - currentTime) / 86400.0f));
                        h05 h05Var = new h05();
                        h05Var.a = of6.M0(2131749852, null);
                        h05Var.c = true;
                        h05Var.d = max;
                        h05Var.e = new qg(this, currentTime, i2, max, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        j05 j05Var = new j05(context2, i4, false, nk0.a(i4).b(), null, h05Var, this.H0);
                        j05[] j05VarArr = {j05Var};
                        j05Var.show();
                        return;
                    }
                }
                s87 s87Var3 = this.y2;
                if (s87Var3 == null || (message = s87Var3.k) == null) {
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
                        h05 h05Var2 = new h05();
                        h05Var2.a = of6.M0(2131749852, null);
                        h05Var2.c = true;
                        h05Var2.d = max;
                        h05Var2.e = new qg(this, currentTime2, i2, max, j05VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        j05 j05Var2 = new j05(context22, i42, false, nk0.a(i42).b(), null, h05Var2, this.H0);
                        j05[] j05VarArr2 = {j05Var2};
                        j05Var2.show();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        TL_stars.SavedStarGift savedStarGift3 = this.w2;
        i = savedStarGift3 != null ? savedStarGift3.can_transfer_at : 0;
        if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
        }
    }

    public final void W0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        rtb rtbVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView, i3, rtbVar, mode);
        linearLayout.addView(imageView, sye.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = wtb.r5;
        uub.X(textView, i4, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, sye.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            uub.s(imageView2, i4, this.H0, mode);
            linearLayout.addView(imageView2, sye.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, pic picVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder T2;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j));
            str = lhc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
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
        linearLayout.addView(new qza(getContext(), v1, chat), sye.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        uub.X(textView, wtb.j5, this.H0);
        textView.setTextSize(1, 16.0f);
        byte b = 2;
        if (spannableStringBuilder != null) {
            T2 = spannableStringBuilder;
        } else {
            T2 = ol.T2(j2 > 0 ? of6.K("Gift2TransferPriceText", (int) j2, ',', n1(), uh3.s(j)) : of6.a0(null, null, 2131749851, n1(), str));
        }
        textView.setText(T2);
        linearLayout.addView(textView, sye.t(-1, -2, 48, 24, 4, 24, 4));
        dpb dpbVar = new dpb(getContext(), this.H0);
        U0(dpbVar, b3b.i(v1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(dpbVar, b3b.i(v1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(dpbVar, b3b.i(v1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(v1.slug) && (v1.flags & 256) != 0) {
            aj0.h();
            dpbVar.g(of6.M0(2131749354, null), z00.i("~", aj0.f(v1.value_currency, aj0.h().g(v1.value_currency), v1.value_amount, true)), null, null);
        }
        linearLayout.addView(dpbVar, sye.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? e5b.T0(of6.a0(null, null, 2131749858, Integer.valueOf((int) j2))) : of6.M0(2131749859, null), new t72(picVar, b));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.Y0 = z;
        pdVar.show();
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            b3b.v(this.a, false).M(l1());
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
            b3b.v(this.a, false).M(l1());
            dismiss();
            return;
        }
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift != null && (!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) ? !(!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) ? !(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftSlug) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((TL_stars.TL_inputSavedStarGiftSlug) inputSavedStarGift).slug) : savedStarGift.saved_id != ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id) : savedStarGift.msg_id == ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id)) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                this.H2 = true;
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                TL_stars.SavedStarGift savedStarGift2 = this.w2;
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
                i2(savedStarGift2, this.x2);
                this.i3 = null;
                this.H2 = false;
                t2b t2bVar = this.x2;
                if (t2bVar != null) {
                    t2bVar.d();
                } else {
                    b3b.v(this.a, false).M(this.O1);
                }
                ol.d3(runnable);
                return;
            }
        }
        if (this.x2 == null) {
            b3b.v(this.a, false).M(l1());
        }
        this.H2 = true;
        this.w2 = null;
        this.v2 = false;
        s87 s87Var = new s87(this.a, message, false, false);
        s87Var.L5();
        g2(s87Var, this.x2);
        this.i3 = null;
        this.H2 = false;
        ol.d3(runnable);
    }

    public final void X1(long j, pic picVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            s87 s87Var = this.y2;
            if (s87Var == null || (message = s87Var.k) == null) {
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
        W1(j, j2, null, true, picVar);
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, pz4 pz4Var) {
        b41 j2;
        t2b t2bVar = this.x2;
        if (pz4Var != null) {
            by0 by0Var = pz4Var.c;
            ol.u1(by0Var.findFocus());
            j2 = new b41(by0Var, this.H0);
        } else {
            j2 = j();
        }
        byte b = 0;
        fy7.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new mxa(this, pz4Var, b), j2, new nxa(this, pz4Var, b), new oxa(t2bVar, tL_starGiftUnique, (byte) 0));
    }

    public final void Y1() {
        TL_stars.InputSavedStarGift p1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        ek5 ek5Var = this.s3;
        if (ek5Var != null) {
            ek5Var.f(true);
            this.s3 = null;
        }
        if (this.T2 != null || (p1 = p1()) == null) {
            return;
        }
        s87 s87Var = this.y2;
        long j4 = this.O1;
        if (s87Var != null) {
            TLRPC.MessageAction messageAction = s87Var.k.action;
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
            z4 = tL_messageActionStarGift.prepaid_upgrade ? uh3.n(tL_messageActionStarGift.from_id) != this.y2.Z0() : tL_messageActionStarGift.upgrade_separate;
        } else {
            j = 0;
            TL_stars.SavedStarGift savedStarGift = this.w2;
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
            TL_stars.SavedStarGift savedStarGift2 = this.w2;
            str = savedStarGift2.prepaid_upgrade_hash;
            z4 = savedStarGift2.upgrade_separate;
        }
        TextView textView = this.o2;
        if (z) {
            textView.setText(of6.M0(z3 ? 2131750351 : 2131750352, null));
        } else if (z2) {
            textView.setText(of6.M0(2131750349, null));
        } else {
            textView.setText(of6.M0(2131750350, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        di2 di2Var = this.n2;
        di2Var.a(z5, false);
        if (this.i3 == null) {
            b3b.v(this.a, false).H(j2, new dxa(this, (byte) 2));
        } else if (j3 > j || this.m3 != null) {
            Z1();
            return;
        }
        if (j3 > j || this.m3 != null) {
            return;
        }
        this.l3 = true;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        if (TextUtils.isEmpty(str)) {
            TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = di2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = p1;
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = yg7.s1(this.a).j1(j4);
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = ux0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new qya(this, (byte) 0));
    }

    public final boolean Z0() {
        TLRPC.Peer peer;
        if (p1() == null) {
            return false;
        }
        s87 s87Var = this.y2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (s87Var != null) {
            TLRPC.MessageAction messageAction = s87Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!s87Var.O3() || ((s87.B0(this.y2.k) > xgc.h(this.a).e() ? 1 : (s87.B0(this.y2.k) == xgc.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && B1(this.a, uh3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) yg7.s1(this.a).l4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.y2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                int g = ((int) yg7.s1(this.a).l4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i = this.a;
                long j = this.O1;
                if (B1(i, j)) {
                    int i2 = this.w2.flags;
                    if (((j < 0 ? 2048 : 8) & i2) != 0 && (i2 & 16) != 0 && (i2 & 2) != 0 && g > 0) {
                        return true;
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
    public final void Z1() {
        long j;
        boolean z;
        boolean z2;
        byte b;
        int i;
        String M0;
        String M02;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        s87 s87Var = this.y2;
        if (s87Var != null) {
            TLRPC.MessageAction messageAction = s87Var.k.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                return;
            }
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
            j = tL_messageActionStarGift.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift == null) {
                return;
            }
            j = savedStarGift.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        }
        if (this.i3 != null) {
            if (j > 0 || this.m3 != null) {
                long j2 = 0;
                if (this.m3 != null) {
                    for (int i2 = 0; i2 < this.m3.invoice.prices.size(); i2++) {
                        j2 += this.m3.invoice.prices.get(i2).amount;
                    }
                }
                b0b b0bVar = this.G2;
                l0b l0bVar = this.W1;
                if (b0bVar == null) {
                    b0bVar = new b0b(l0bVar);
                    this.G2 = b0bVar;
                }
                ArrayList arrayList = this.i3;
                l0b l0bVar2 = b0bVar.a;
                ArrayList arrayList2 = b0bVar.g;
                ArrayList arrayList3 = b0bVar.f;
                ArrayList arrayList4 = b0bVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((zza) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = b3b.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    zza zzaVar = new zza(l0bVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (l0bVar2.isAttachedToWindow() && zzaVar.c) {
                        zzaVar.d.I();
                    }
                    arrayList4.add(zzaVar);
                }
                ArrayList j4 = b3b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new yza((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = b3b.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new a0b((TL_stars.starGiftAttributePattern) obj4));
                }
                l0bVar.setPreviewingAttributes(this.i3);
                long j6 = this.O1;
                if (z) {
                    z2 = true;
                    l0bVar.i(1, of6.M0(2131750012, null), of6.a0(null, null, 2131750013, uh3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    l0bVar.i(1, of6.M0(2131749789, null), of6.M0(2131749790, null), null);
                }
                a61 a61Var = this.b2;
                a61Var.setFilled(z2);
                a61Var.g(null, z2);
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.k3 != null) {
                        for (int i7 = 0; i7 < this.k3.size(); i7++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) this.k3.get(i7);
                            if (starGiftUpgradePrice.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    ArrayList arrayList5 = this.j3;
                    FrameLayout frameLayout = this.e2;
                    if (arrayList5 == null || starGiftUpgradePrice == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.d2.setText(ol.F2(ol.O2("**" + of6.M0(2131749808, null) + "**", -1, 0, new axa(this, (byte) 4), null), false, ol.M(0.6666667f), ol.M(0.66f)));
                    }
                    w2();
                    mo2[] mo2VarArr = this.n3;
                    if (z) {
                        a61Var.i(e5b.U0(of6.a0(null, null, 2131750017, Long.valueOf(j2)), 1.13f, mo2VarArr), true, true);
                    } else {
                        a61Var.i(e5b.U0(of6.a0(null, null, 2131749815, Long.valueOf(j2)), 1.13f, mo2VarArr), true, true);
                    }
                } else {
                    a61Var.i(of6.M0(2131751774, null), true, true);
                }
                a61Var.setOnClickListener(new ywa(this, (byte) 11));
                View view = this.l2;
                bc[] bcVarArr = this.k2;
                LinearLayout linearLayout = this.m2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    bc bcVar = bcVarArr[0];
                    String M03 = of6.M0(2131749803, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = of6.a0(null, null, 2131750016, uh3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = of6.M0(2131749805, null);
                    }
                    bcVar.a(R.drawable.menu_feature_unique, M03, M0);
                    bc bcVar2 = bcVarArr[i];
                    String M04 = of6.M0(2131749800, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = uh3.r(this.a, j6);
                        M02 = of6.a0(null, null, 2131750015, objArr);
                    } else {
                        M02 = of6.M0(2131749802, null);
                    }
                    bcVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    bcVarArr[b].a(R.drawable.menu_feature_tradable, of6.M0(2131749797, null), z ? of6.a0(null, null, 2131750014, uh3.r(this.a, j6)) : of6.M0(2131749799, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    bcVarArr[0].a(R.drawable.menu_feature_unique, of6.M0(2131749803, null), of6.M0(2131749338, null));
                    bcVarArr[1].a(R.drawable.menu_feature_tradable, of6.M0(2131749797, null), of6.M0(2131749336, null));
                    bcVarArr[2].a(R.drawable.menu_wear, of6.M0(2131749333, null), of6.M0(2131749334, null));
                }
                ol.d3(new cxa(this, j2, b));
            }
        }
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null || v1.crafted || fy7.n(v1) || !B1(this.a, uh3.n(v1.owner_id))) {
            return false;
        }
        s87 s87Var = this.y2;
        if (s87Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                i = savedStarGift.can_craft_at;
            }
        }
        TLRPC.Message message = s87Var.k;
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
        TL_stars.TL_starGiftUnique v1 = v1();
        if (r2() || z2() == null || v1 == null || TextUtils.isEmpty(v1.slug)) {
            return;
        }
        h05 h05Var = new h05();
        h05Var.a = of6.M0(2131749852, null);
        h05Var.b = true;
        h05Var.e = new ow9(this, r1, (byte) 10);
        Context context = getContext();
        int i = this.a;
        j05 j05Var = new j05(context, i, false, nk0.a(i).b(), null, h05Var, this.H0);
        j05[] j05VarArr = {j05Var};
        j05Var.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b1() {
        if (this.W2 == null && p1() != null) {
            s87 s87Var = this.y2;
            if (s87Var != null) {
                TLRPC.Message message = s87Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean O3 = s87Var.O3();
                            boolean z = s87.B0(this.y2.k) == xgc.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return B1(this.a, uh3.n(peer));
                            }
                            if (!O3 || z) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                TL_stars.SavedStarGift savedStarGift = this.w2;
                if (savedStarGift != null) {
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (!(starGift2 instanceof TL_stars.TL_starGift) || starGift2.limited || starGift2.availability_total > 0 || starGift2.auction || savedStarGift.refunded || !B1(this.a, this.O1)) {
                    }
                }
            }
        }
        return false;
    }

    public final boolean c1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null || TextUtils.isEmpty(v1.slug)) {
            return false;
        }
        if (this.W2 == null && !C1(v1) && !z1(v1) && (!fy7.y(v1) || !A1(this.a, uh3.n(v1.owner_id)))) {
            return false;
        }
        sr srVar = yg7.s1(this.a).l4;
        if (srVar.w0.f) {
            return srVar.s.f || srVar.t.f || C1(v1);
        }
        return false;
    }

    public final SpannableStringBuilder c2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = uh3.q(yg7.s1(this.a).b2(uh3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return ol.O2(of6.a0(null, null, 2131749993, z00.i("@", q)), -1, 0, new kxa(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void d1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = of6.M0(2131750217, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131750218, null);
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            alertDialog$Builder.j(of6.M0(2131747519, null), new mya(this, v1, (byte) 1));
        }
        np8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder d2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return c2(starGift.released_by);
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.H3;
        l0b l0bVar = this.W1;
        if (i != i3) {
            if (i == ds7.c4) {
                l0bVar.setInWallet(this.Z2 == null && this.W2 == null && s2(v1()));
                return;
            }
            return;
        }
        if (this.x2 == ((s2b) objArr[1])) {
            oza ozaVar = l0bVar.N;
            if (ozaVar == null || !ozaVar.i0) {
                x2();
            }
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        if (this.S2.c(4) && this.W1.N.i0) {
            return;
        }
        vi9 vi9Var = this.N2;
        if (vi9Var != null) {
            vi9Var.b();
            this.N2 = null;
        }
        b0b b0bVar = this.G2;
        if (b0bVar != null) {
            b0bVar.a();
        }
        super.dismiss();
    }

    public final void e1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, j11 j11Var, j05 j05Var) {
        TL_wallet.nftItem z2 = z2();
        TL_stars.TL_starGiftUnique v1 = v1();
        if (z2 == null || v1 == null || TextUtils.isEmpty(v1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.W2 != null;
        String n1 = n1();
        j11Var.d();
        xxa xxaVar = new xxa(this, j2, j11Var, j, v1, z2, j05Var, z, n1);
        if (stargiftdepositpayload != null) {
            xxaVar.a(stargiftdepositpayload);
            return;
        }
        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
        depositstargift.peer = yg7.s1(this.a).j1(j);
        depositstargift.slug = v1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new pc(b), new lv0((Object) this, (Object) j11Var, (Object) j05Var, (Object) xxaVar, (byte) 16));
    }

    public final void f1(long j, pic picVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                s87 s87Var = this.y2;
                if (s87Var == null || (message = s87Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = uh3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.O1;
            }
            long j3 = n;
            if (j2 <= 0) {
                TL_stars.transferStarGift transferstargift = new TL_stars.transferStarGift();
                transferstargift.stargift = p1;
                transferstargift.to_id = yg7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new lt6(this, picVar, j, j3, (byte) 2));
                return;
            }
            b3b v = b3b.v(this.a, false);
            if (!v.e) {
                v.o(new i69((Object) this, (Object) v, j, (Object) picVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = p1;
            tL_inputInvoiceStarGiftTransfer.to_id = yg7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = ux0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new td5(this, tL_inputInvoiceStarGiftTransfer, j, j3, picVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g1() {
        TL_stars.InputSavedStarGift p1;
        long j;
        a61 a61Var = this.b2;
        if (a61Var.R || (p1 = p1()) == null) {
            return;
        }
        s87 s87Var = this.y2;
        String str = null;
        long j2 = 0;
        if (s87Var != null) {
            TLRPC.MessageAction messageAction = s87Var.k.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                return;
            }
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
            j = tL_messageActionStarGift.upgrade_stars;
            if (j <= 0) {
                str = tL_messageActionStarGift.prepaid_upgrade_hash;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift == null) {
                return;
            }
            j = savedStarGift.upgrade_stars;
            if (j <= 0) {
                str = savedStarGift.prepaid_upgrade_hash;
            }
        }
        if (j > 0 || this.m3 != null) {
            a61Var.setLoading(true);
            int i = 0;
            Object[] objArr = 0;
            di2 di2Var = this.n2;
            if (j > 0) {
                TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                upgradestargift.keep_original_details = di2Var.a.q;
                upgradestargift.stargift = p1;
                ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new yxa(this, p1, objArr == true ? 1 : 0));
                return;
            }
            b3b v = b3b.v(this.a, false);
            if (!v.e) {
                v.o(new jca((Object) this, (Object) v, (byte) 19));
                return;
            }
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = this.m3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = di2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = p1;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = yg7.s1(this.a).j1(this.O1);
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = this.m3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new du0((Object) this, (Object) str, (Object) p1, j2, (byte) 5));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:320:0x037e, code lost:
    
        if (B1(r57.a, uh3.n(r6)) != false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x038d, code lost:
    
        if (r4 > 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x03d7, code lost:
    
        if (r43 == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x03d9, code lost:
    
        if (r30 == false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x03dd, code lost:
    
        if (r27 <= 0) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x03df, code lost:
    
        r7 = null;
        r4 = of6.a0(null, null, 2131750116, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x03f1, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x03f5, code lost:
    
        if (r45 == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x03f7, code lost:
    
        if (r24 != false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x03f9, code lost:
    
        r4 = of6.a0(null, null, 2131750094, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0405, code lost:
    
        if (r24 == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0407, code lost:
    
        r4 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x040c, code lost:
    
        r4 = of6.K(r4, (int) r8, ',', r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x041a, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x040a, code lost:
    
        r4 = "Gift2InfoOut";
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x041c, code lost:
    
        if (r24 == false) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x041e, code lost:
    
        if (r39 == false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0420, code lost:
    
        r4 = "Gift2InfoChannelConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x042d, code lost:
    
        r4 = of6.H(',', r4, (int) r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0423, code lost:
    
        r4 = "Gift2InfoConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0426, code lost:
    
        if (r39 == false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0428, code lost:
    
        r4 = "Gift2Info3Channel";
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x042b, code lost:
    
        r4 = "Gift2Info3";
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x03d5, code lost:
    
        if (r6 > 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00db, code lost:
    
        if (r5.id != r11.id) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x07bf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0965  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x08c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x07ec  */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [cpb[], mo2[], w51[]] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g2(s87 s87Var, t2b t2bVar) {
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
        boolean z9;
        TL_stars.StarGift starGift2;
        boolean z10;
        TL_stars.StarGift starGift3;
        String M0;
        String str2;
        String str3;
        char c;
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        dpb dpbVar;
        TLRPC.TL_textWithEntities tL_textWithEntities4;
        String str4;
        boolean z11;
        int i3;
        boolean z12;
        TL_stars.StarGift starGift4;
        TLRPC.Document document;
        boolean z13;
        boolean z14;
        boolean z15;
        int i4;
        CharSequence charSequence2;
        String M02;
        ?? r14;
        CharSequence charSequence3;
        String str5;
        String M03;
        b0b b0bVar;
        String str6;
        String str7;
        boolean z16;
        float f;
        String M04;
        ma6 ma6Var;
        int i5;
        int i6;
        TLObject b2;
        boolean z17;
        boolean z18;
        b0b b0bVar2;
        TL_stars.InputSavedStarGift p1;
        if (s87Var == null || s87Var.k == null) {
            return;
        }
        boolean z19 = false;
        this.v2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities5 = null;
        this.w2 = null;
        this.y2 = s87Var;
        this.x2 = t2bVar;
        this.V1.set(s87Var);
        long e = xgc.h(this.a).e();
        boolean z20 = s87.B0(s87Var.k) == e;
        TLRPC.MessageAction messageAction = s87Var.k.action;
        boolean z21 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        l0b l0bVar = this.W1;
        a61 a61Var = this.b2;
        if (!z21) {
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return;
            }
            if (!(((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift instanceof TL_stars.TL_starGift)) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique) {
                    if (tL_messageActionStarGiftUnique.name_hidden) {
                        b2 = null;
                    } else {
                        yg7 s1 = yg7.s1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        b2 = s1.b2(peer4 != null ? uh3.n(peer4) : s87Var.Z0());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z22 = tL_messageActionStarGiftUnique.refunded;
                    j2(tL_starGiftUnique, z22, b2, tL_messageActionStarGiftUnique.message);
                    z15 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift5 = tL_messageActionStarGiftUnique.gift;
                    boolean z23 = (tL_messageActionStarGiftUnique.upgrade ^ true) == s87Var.O3();
                    if (s87.B0(s87Var.k) == e) {
                        z23 = false;
                    }
                    if (!this.E2 && !this.F2 && this.y2 != null && (p1 = p1()) != null) {
                        this.E2 = true;
                        b3b.v(this.a, false).J(p1, new dxa(this, b));
                    }
                    if (this.H2 || (b0bVar2 = this.G2) == null || !b0bVar2.o || (r5 = b0bVar2.l) == null) {
                        z17 = z23;
                        z18 = z22;
                    } else {
                        z17 = z23;
                        if (starGift5 != null) {
                            z18 = z22;
                        } else {
                            z18 = z22;
                        }
                        b0bVar2.a();
                        this.G2 = null;
                        l0bVar.b.setAlpha(1.0f);
                        l0bVar.c.setAlpha(0.0f);
                    }
                    z3 = false;
                    peer3 = null;
                    z7 = z20;
                    starGift2 = starGift5;
                    z14 = z17;
                    z13 = z18;
                    z11 = true;
                    str4 = null;
                    if (this.f3) {
                        a61Var.setFilled(z11);
                        a61Var.i(of6.M0(2131749732, str4), false, z11);
                        a61Var.setOnClickListener(new ywa(this, (byte) 16));
                    }
                    if (starGift2 != null) {
                        str6 = null;
                        str7 = null;
                    } else {
                        str6 = starGift2.owner_address;
                        str7 = starGift2.gift_address;
                    }
                    z16 = starGift2 == null && starGift2.host_id != null;
                    ma6 ma6Var2 = this.Y1;
                    if (z13) {
                        f = 0.66f;
                        if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                            ma6Var2.setVisibility(0);
                            ma6Var2.setText(ol.F2(ol.O2(of6.M0(2131750132, null), -1, 0, new kxa(this, str7, (byte) 2), null), true, ol.M(2.6666667f), ol.M(0.66f)));
                            uub.X(ma6Var2, wtb.q5, this.H0);
                        } else if (TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && z19 && !z7) {
                            ma6Var2.setVisibility(0);
                            if (z14) {
                                M04 = of6.a0(null, null, (tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750038 : 2131750037, uh3.s(s87.B0(s87Var.k)));
                            } else {
                                M04 = of6.M0((tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750131 : 2131750130, null);
                            }
                            ma6Var2.setText(M04);
                            uub.X(ma6Var2, wtb.q5, this.H0);
                        } else {
                            ma6Var2.setVisibility(8);
                        }
                    } else {
                        f = 0.66f;
                        ma6Var2.setVisibility(0);
                        ma6Var2.setText(of6.M0(2131749995, null));
                        uub.X(ma6Var2, wtb.q7, this.H0);
                    }
                    ma6Var = this.a2;
                    if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                        ma6Var.setVisibility(0);
                        ma6Var.setText(ol.F2(ol.O2(of6.M0(2131750132, null), -1, 0, new kxa(this, str7, (byte) 3), null), true, ol.M(2.6666667f), ol.M(f)));
                    } else if (z3 && !z13 && starGift2 != null && A1(this.a, l1()) && peer3 == null) {
                        ma6Var.setVisibility(0);
                        byte b3 = 12;
                        if (l1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z15) {
                                i5 = 0;
                                i6 = 2131750005;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i5 = 0;
                                spannableStringBuilder.setSpan(new mo2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i6 = 2131750008;
                            }
                            spannableStringBuilder.append((CharSequence) ol.O2(of6.M0(i6, null), -1, i5, new axa(this, b3), null));
                            ma6Var.setText(ol.F2(spannableStringBuilder, true, ol.M(2.6666667f), ol.M(f)));
                        } else {
                            ma6Var.setText(ol.F2(ol.O2(of6.M0(z15 ? 2131750204 : 2131750205, null), -1, 0, new axa(this, b3), null), true, ol.M(2.6666667f), ol.M(f)));
                        }
                    } else {
                        ma6Var.setVisibility(8);
                    }
                    if (this.V2) {
                        u2(0, false, null);
                        this.i1.m0(1);
                        this.V2 = false;
                    }
                    this.k1.setTitle(this.M2);
                    x2();
                }
                return;
            }
        }
        byte b4 = 2;
        if (!this.H2 && (b0bVar = this.G2) != null && b0bVar.o && b0bVar.l != null) {
            b0bVar.a();
            this.G2 = null;
            l0bVar.b.setVisibility(0);
            l0bVar.c.setVisibility(4);
        }
        boolean O3 = s87Var.O3();
        if (z20) {
            O3 = false;
        }
        TLRPC.Message message = s87Var.k;
        int i7 = message.date;
        TLRPC.MessageAction messageAction2 = message.action;
        if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction2;
            boolean z24 = tL_messageActionStarGift.converted;
            boolean z25 = tL_messageActionStarGift.saved;
            boolean z26 = tL_messageActionStarGift.refunded;
            boolean z27 = tL_messageActionStarGift.name_hidden;
            TL_stars.StarGift starGift6 = tL_messageActionStarGift.gift;
            boolean z28 = tL_messageActionStarGift.can_upgrade;
            long j3 = tL_messageActionStarGift.convert_stars;
            j2 = tL_messageActionStarGift.upgrade_stars;
            TLRPC.TL_textWithEntities tL_textWithEntities6 = tL_messageActionStarGift.message;
            TLRPC.Peer peer5 = tL_messageActionStarGift.from_id;
            tL_textWithEntities = tL_textWithEntities6;
            TLRPC.Peer peer6 = tL_messageActionStarGift.peer;
            z5 = tL_messageActionStarGift.prepaid_upgrade;
            str = tL_messageActionStarGift.prepaid_upgrade_hash;
            TLRPC.Peer peer7 = tL_messageActionStarGift.auction_acquired ? tL_messageActionStarGift.to_id : null;
            peer2 = peer5;
            peer = peer6;
            z4 = z28;
            z3 = z24;
            starGift = starGift6;
            z2 = z27;
            z6 = z25;
            i = tL_messageActionStarGift.gift_num;
            peer3 = peer7;
            z = z26;
            j = j3;
        } else {
            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction2;
            boolean z29 = tL_messageActionStarGiftUnique2.saved;
            boolean z30 = tL_messageActionStarGiftUnique2.refunded;
            TL_stars.StarGift starGift7 = tL_messageActionStarGiftUnique2.gift;
            TLRPC.Peer peer8 = tL_messageActionStarGiftUnique2.from_id;
            z = z30;
            starGift = starGift7;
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
            z6 = z29;
        }
        long j4 = this.O1;
        String s = uh3.s(j4);
        boolean v = lhc.v(yg7.s1(this.a).X1(Long.valueOf(j4)));
        boolean z31 = peer != null && uh3.n(peer) < 0;
        boolean D1 = D1(this.a, v1());
        q1();
        l0bVar.f(starGift, false, false, D1);
        l0bVar.setShowOptions(b1());
        if (z20) {
            if (i == 0 || starGift.title == null) {
                z7 = z20;
                z8 = O3;
                str5 = null;
                M03 = of6.M0(2131749878, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = z20;
                sb.append(starGift.title);
                sb.append(" #");
                z8 = O3;
                M03 = my6.m(i, ',', sb);
                str5 = null;
            }
            this.M2 = M03;
            CharSequence charSequence4 = str5;
            if (!z) {
                if (z4) {
                    charSequence4 = ol.T2(of6.M0(2131749935, str5));
                } else if (j > 0) {
                    charSequence4 = ol.T2(of6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = ol.T2(of6.M0(2131749942, null));
                }
            }
            l0bVar.i(0, M03, charSequence4, d2(starGift));
        } else {
            z7 = z20;
            z8 = O3;
            if (!z31 || this.v2) {
                if ((z8 || z4) && j2 > 0) {
                    String M05 = of6.M0(z8 ? 2131749875 : 2131749879, null);
                    this.M2 = M05;
                    if (z) {
                        a0 = null;
                    } else if (z8) {
                        tL_textWithEntities2 = tL_textWithEntities;
                        a0 = of6.a0(null, null, 2131750100, s);
                        l0bVar.i(0, M05, a0, d2(starGift));
                        tL_textWithEntities3 = tL_textWithEntities2;
                        z9 = z6;
                        starGift2 = starGift;
                    } else {
                        a0 = of6.M0(2131750099, null);
                    }
                    tL_textWithEntities2 = tL_textWithEntities;
                    l0bVar.i(0, M05, a0, d2(starGift));
                    tL_textWithEntities3 = tL_textWithEntities2;
                    z9 = z6;
                    starGift2 = starGift;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities7 = tL_textWithEntities;
                    if (i == 0 || starGift.title == null) {
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = of6.M0(z8 ? 2131749875 : 2131749879, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift.title);
                        sb2.append(" #");
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = my6.m(i, ',', sb2);
                    }
                    this.M2 = M0;
                    if (z) {
                        z9 = z10;
                        tL_textWithEntities3 = tL_textWithEntities7;
                        starGift2 = starGift3;
                        concat = null;
                        i2 = 0;
                    } else {
                        if (!v && p1() != null) {
                            s87 s87Var2 = this.y2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (s87Var2 != null) {
                                TLRPC.MessageAction messageAction3 = s87Var2.k.action;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z32 = tL_messageActionStarGift2.peer != null;
                                    s87Var2.O3();
                                    s87.B0(this.y2.k);
                                    xgc.h(this.a).e();
                                    z9 = z10;
                                    int g = ((int) yg7.s1(this.a).l4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.y2.k.date);
                                    if (z32) {
                                        TLRPC.Peer peer9 = tL_messageActionStarGift2.peer;
                                        if (peer9 != null) {
                                            tL_textWithEntities3 = tL_textWithEntities7;
                                        }
                                        tL_textWithEntities3 = tL_textWithEntities7;
                                        if (z8) {
                                            str2 = null;
                                            str3 = of6.M0(!z9 ? z31 ? 2131750124 : 2131750129 : z31 ? 2131750123 : 2131750128, null);
                                            SpannableStringBuilder T2 = ol.T2(str3);
                                            if (v) {
                                            }
                                            starGift2 = starGift3;
                                            c = 1;
                                            charSequence = "";
                                            CharSequence[] charSequenceArr = new CharSequence[3];
                                            i2 = 0;
                                            charSequenceArr[0] = T2;
                                            charSequenceArr[c] = " ";
                                            charSequenceArr[2] = charSequence;
                                            concat = TextUtils.concat(charSequenceArr);
                                        } else {
                                            String str8 = null;
                                            str3 = of6.a0(null, null, (!z4 || j2 <= 0) ? 2131750117 : 2131750116, s);
                                            str2 = str8;
                                            SpannableStringBuilder T22 = ol.T2(str3);
                                            if (v && Z0()) {
                                                starGift2 = starGift3;
                                                c = 1;
                                                charSequence = ol.E2(ol.Q2(of6.M0(2131750061, str2).replace(' ', (char) 160), new axa(this, (byte) 8)), true);
                                            } else {
                                                starGift2 = starGift3;
                                                c = 1;
                                                charSequence = "";
                                            }
                                            CharSequence[] charSequenceArr2 = new CharSequence[3];
                                            i2 = 0;
                                            charSequenceArr2[0] = T22;
                                            charSequenceArr2[c] = " ";
                                            charSequenceArr2[2] = charSequence;
                                            concat = TextUtils.concat(charSequenceArr2);
                                        }
                                    } else {
                                        tL_textWithEntities3 = tL_textWithEntities7;
                                    }
                                    if (!tL_messageActionStarGift2.converted) {
                                        if (tL_messageActionStarGift2.convert_stars > 0) {
                                        }
                                    }
                                    if (z8) {
                                    }
                                }
                            } else {
                                z9 = z10;
                                tL_textWithEntities3 = tL_textWithEntities7;
                                TL_stars.SavedStarGift savedStarGift = this.w2;
                                if (savedStarGift != null) {
                                    int g2 = ((int) yg7.s1(this.a).l4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                                    if (B1(this.a, j4)) {
                                        int i8 = this.w2.flags;
                                        if (((j4 < 0 ? 2048 : 8) & i8) != 0) {
                                            if ((i8 & 16) != 0) {
                                                if ((i8 & 2) != 0) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (z8) {
                                }
                            }
                        }
                        z9 = z10;
                        tL_textWithEntities3 = tL_textWithEntities7;
                        if (z8) {
                        }
                    }
                    l0bVar.i(i2, M0, concat, d2(starGift2));
                }
                dpbVar = this.Z1;
                dpbVar.removeAllViews();
                long n = peer2 == null ? uh3.n(peer2) : z8 ? e : j4;
                if (peer == null) {
                    j4 = uh3.n(peer);
                } else if (!z8) {
                    j4 = e;
                }
                TLRPC.User X1 = yg7.s1(this.a).X1(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = uh3.n(peer3);
                    this.Z1.n(of6.M0(2131749874, null), this.a, n2, new cxa(this, n2, (byte) 4), null, z31 ? null : new cxa(this, n2, (byte) 6));
                } else {
                    if (n != e || z5 || z31) {
                        this.Z1.n(of6.M0(2131750144, null), this.a, n, new cxa(this, n, (byte) 7), (n == e || n == 2666000 || lhc.z(X1) || v || z31) ? null : of6.M0(2131750235, null), z31 ? null : new cxa(this, n, (byte) 8));
                    }
                    if (j4 != e || z31) {
                        this.Z1.n(of6.M0(2131749874, null), this.a, j4, new cxa(this, j4, (byte) 9), null, z31 ? null : new cxa(this, j4, (byte) 10));
                    }
                }
                dpbVar.h(i7, of6.M0(2131744603, null));
                byte b5 = 14;
                if (starGift2.stars > 0) {
                    String M06 = of6.M0(2131749785, null);
                    String concat2 = "⭐️ ".concat(of6.E(starGift2.stars + j2, ','));
                    if (!Z0() || z) {
                        r14 = 0;
                        charSequence3 = "";
                    } else {
                        r14 = 0;
                        charSequence3 = x51.b(of6.H(',', "Gift2ButtonSell", (int) j), new axa(this, b5), this.H0, null);
                    }
                    dpbVar.g(M06, e5b.b1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r14), r14, r14);
                }
                if (starGift2.limited && !z) {
                    e5b.C0(dpbVar, this.a, starGift2, this.H0);
                }
                tL_textWithEntities4 = tL_textWithEntities3;
                if (tL_textWithEntities3 != null && !TextUtils.isEmpty(tL_textWithEntities4.text) && !z) {
                    dpbVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
                }
                if (z8 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    mo2 mo2Var = this.U2;
                    if (mo2Var == null) {
                        i4 = 0;
                        mo2Var = new mo2(0, new m0b(a61Var, wtb.v0(wtb.Fi, this.H0)));
                        this.U2 = mo2Var;
                    } else {
                        i4 = 0;
                    }
                    spannableStringBuilder2.setSpan(mo2Var, i4, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M02 = of6.M0(2131749813, null);
                    } else {
                        charSequence2 = null;
                        M02 = of6.M0(2131749812, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M02);
                    a61Var.setFilled(true);
                    a61Var.i(spannableStringBuilder2, !this.V2, true);
                    a61Var.g(charSequence2, !this.V2);
                    a61Var.setOnClickListener(new ywa(this, (byte) 18));
                } else {
                    if (this.i2 || this.Q1 == null || this.x2 == null || r1() < 0 || this.x2.b(r1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str4 = null;
                            z11 = true;
                            a61Var.setFilled(true);
                            a61Var.i(of6.M0(2131747545, null), !this.V2, true);
                            a61Var.g(null, !this.V2);
                            a61Var.setOnClickListener(new ywa(this, (byte) 15));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            mo2 mo2Var2 = this.U2;
                            if (mo2Var2 == null) {
                                i3 = 0;
                                mo2Var2 = new mo2(0, new m0b(a61Var, wtb.v0(wtb.Fi, this.H0)));
                                this.U2 = mo2Var2;
                            } else {
                                i3 = 0;
                            }
                            z11 = true;
                            spannableStringBuilder3.setSpan(mo2Var2, i3, 1, 33);
                            str4 = null;
                            spannableStringBuilder3.append((CharSequence) of6.M0(2131750142, null));
                            a61Var.setFilled(true);
                            a61Var.i(spannableStringBuilder3, !this.V2, true);
                            a61Var.g(null, !this.V2);
                            a61Var.setOnClickListener(new ywa(this, b5));
                        }
                        tL_textWithEntities5 = tL_textWithEntities4;
                        z19 = z2;
                        z13 = z;
                        z14 = z8;
                        z15 = z9;
                        if (this.f3) {
                        }
                        if (starGift2 != null) {
                        }
                        if (starGift2 == null) {
                        }
                        ma6 ma6Var22 = this.Y1;
                        if (z13) {
                        }
                        ma6Var = this.a2;
                        if (z16) {
                        }
                        if (z3) {
                        }
                        ma6Var.setVisibility(8);
                        if (this.V2) {
                        }
                        this.k1.setTitle(this.M2);
                        x2();
                    }
                    a61Var.setFilled(false);
                    int b6 = this.x2.b(r1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) of6.M0(2131749793, null));
                    Object obj = this.x2.get(b6);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift4 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift4.getDocument()) == null) {
                        z12 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z12 = true;
                        spannableStringBuilder4.setSpan(new om(document, a61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    a61Var.i(spannableStringBuilder4, this.V2 ^ z12, z12);
                    a61Var.g(null, this.V2 ^ z12);
                    a61Var.setOnClickListener(new zwa(this, b6, b4));
                }
                str4 = null;
                z11 = true;
                tL_textWithEntities5 = tL_textWithEntities4;
                z19 = z2;
                z13 = z;
                z14 = z8;
                z15 = z9;
                if (this.f3) {
                }
                if (starGift2 != null) {
                }
                if (starGift2 == null) {
                }
                ma6 ma6Var222 = this.Y1;
                if (z13) {
                }
                ma6Var = this.a2;
                if (z16) {
                }
                if (z3) {
                }
                ma6Var.setVisibility(8);
                if (this.V2) {
                }
                this.k1.setTitle(this.M2);
                x2();
            }
            l0bVar.i(0, of6.M0(2131749880, null), null, d2(starGift));
        }
        z9 = z6;
        starGift2 = starGift;
        tL_textWithEntities3 = tL_textWithEntities;
        dpbVar = this.Z1;
        dpbVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User X12 = yg7.s1(this.a).X1(Long.valueOf(n));
        if (peer3 == null) {
        }
        dpbVar.h(i7, of6.M0(2131744603, null));
        byte b52 = 14;
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            e5b.C0(dpbVar, this.a, starGift2, this.H0);
        }
        tL_textWithEntities4 = tL_textWithEntities3;
        if (tL_textWithEntities3 != null) {
            dpbVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
        }
        if (z8) {
        }
        if (this.i2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str4 = null;
        z11 = true;
        a61Var.setFilled(true);
        a61Var.i(of6.M0(2131747545, null), !this.V2, true);
        a61Var.g(null, !this.V2);
        a61Var.setOnClickListener(new ywa(this, (byte) 15));
        tL_textWithEntities5 = tL_textWithEntities4;
        z19 = z2;
        z13 = z;
        z14 = z8;
        z15 = z9;
        if (this.f3) {
        }
        if (starGift2 != null) {
        }
        if (starGift2 == null) {
        }
        ma6 ma6Var2222 = this.Y1;
        if (z13) {
        }
        ma6Var = this.a2;
        if (z16) {
        }
        if (z3) {
        }
        ma6Var.setVisibility(8);
        if (this.V2) {
        }
        this.k1.setTitle(this.M2);
        x2();
    }

    public final void h2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, t2b t2bVar) {
        float f;
        b0b b0bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.z2 = str;
        this.A2 = tL_starGiftUnique;
        this.x2 = t2bVar;
        byte b = 1;
        byte b2 = 0;
        this.B2 = (this.Z2 != null || tL_starGiftUnique.resell_amount == null || A1(this.a, uh3.n(tL_starGiftUnique.owner_id)) || y1(this.a, tL_starGiftUnique) || C1(tL_starGiftUnique)) ? false : true;
        if (!this.H2 && (b0bVar = this.G2) != null && b0bVar.o && (tL_starGiftUnique2 = b0bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            b0bVar.a();
            this.G2 = null;
            l0b l0bVar = this.W1;
            l0bVar.b.setAlpha(1.0f);
            l0bVar.c.setAlpha(0.0f);
        }
        this.V1.b(this.a, this.w2);
        j2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.Z2;
        ma6 ma6Var = this.Y1;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            ma6Var.setVisibility(8);
        } else {
            f = 0.66f;
            ma6Var.setText(ol.F2(ol.O2(of6.M0(2131750132, null), -1, 0, new kxa(this, str3, b2), null), true, ol.M(2.6666667f), ol.M(0.66f)));
            ma6Var.setVisibility(0);
            uub.X(ma6Var, wtb.q5, this.H0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.Z2;
        ma6 ma6Var2 = this.a2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            ma6Var2.setVisibility(8);
        } else {
            ma6Var2.setText(ol.F2(ol.O2(of6.M0(2131750132, null), -1, 0, new kxa(this, str3, b), null), true, ol.M(2.6666667f), ol.M(f)));
            ma6Var2.setVisibility(0);
        }
        y2();
        if (this.B2) {
            k2(tL_starGiftUnique);
            this.b2.setOnClickListener(new ywa(this, (byte) 12));
        }
        if (this.V2) {
            u2(0, false, null);
            this.i1.m0(1);
            this.V2 = false;
        }
        x2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x047a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0314  */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26, types: [cpb[], mo2[], w51[]] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v53, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r13v56 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, dpb] */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r34v0, types: [ky0, lz0, p0b] */
    /* JADX WARN: Type inference failed for: r6v15, types: [a61, android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i2(TL_stars.SavedStarGift savedStarGift, t2b t2bVar) {
        long j;
        int i;
        String M0;
        int i2;
        CharSequence charSequence;
        String str;
        String a0;
        int i3;
        boolean z;
        byte b;
        SpannableStringBuilder spannableStringBuilder;
        TL_stars.StarGift starGift;
        ?? r12;
        SpannableString spannableString;
        TL_stars.StarGift starGift2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        boolean z2;
        ?? r6;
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
        ?? r13;
        boolean z5;
        b0b b0bVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.O1;
        this.v2 = A1(i6, j2);
        this.w2 = savedStarGift;
        this.x2 = t2bVar;
        this.y2 = null;
        boolean z6 = this.H2;
        l0b l0bVar = this.W1;
        if (!z6 && (b0bVar = this.G2) != null && b0bVar.o && b0bVar.l != null) {
            b0bVar.a();
            this.G2 = null;
            l0bVar.b.setVisibility(0);
            l0bVar.c.setVisibility(4);
        }
        this.V1.b(this.a, savedStarGift);
        String s = uh3.s(j2);
        long n = uh3.n(savedStarGift.from_id);
        boolean v = lhc.v(yg7.s1(this.a).X1(Long.valueOf(n)));
        int g = ((int) yg7.s1(this.a).l4.F3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = xgc.h(this.a).e();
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
            j2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? yg7.s1(this.a).b2(uh3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.v2 && e == n && i7 >= 0;
            boolean D1 = D1(this.a, v1());
            q1();
            l0bVar.f(starGift5, false, false, D1);
            l0bVar.setShowOptions(b1());
            ?? r2 = this.Z1;
            r2.removeAllViews();
            ?? r33 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = of6.M0(2131749878, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = my6.m(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.M2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = ol.T2(of6.M0(2131749935, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? ol.T2(of6.H(',', "Gift2SelfInfoConvert", (int) j3)) : ol.T2(of6.M0(2131749942, null));
                    }
                }
                l0bVar.i(0, M03, charSequence3, d2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.v2) {
                    boolean z10 = this.v2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = of6.M0(z10 ? 2131749879 : 2131749880, null);
                            this.M2 = M04;
                            l0bVar.i(0, M04, z8 ? null : this.v2 ? of6.M0(2131750099, null) : null, d2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.Z1.n(of6.M0(2131750144, null), this.a, n, new cxa(this, n, (byte) 11), (n != j || n == 2666000 || v || lhc.z(yg7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : of6.M0(2131750235, null), new cxa(this, n, (byte) 12));
                            }
                            r2.g(of6.M0(2131744603, null), of6.a0(null, null, 2131742327, of6.D0().r0().format(new Date(savedStarGift.date * 1000)), of6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = of6.M0(2131749785, null);
                            String concat = "⭐️ ".concat(of6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (Z0() || z8) {
                                r12 = 0;
                                spannableString = r33;
                            } else {
                                r12 = 0;
                                spannableString = x51.b(of6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new axa(this, (byte) 14), this.H0, null);
                            }
                            r2.g(M05, e5b.b1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r12), r12, r12);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                e5b.C0(r2, this.a, starGift2, this.H0);
                            }
                            tL_textWithEntities = savedStarGift.message;
                            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !z8) {
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = savedStarGift.message;
                                r2.c(tL_textWithEntities3.text, tL_textWithEntities3.entities);
                            }
                            z2 = this.v2;
                            r6 = this.b2;
                            if (!z2 && savedStarGift.can_upgrade) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                                mo2 mo2Var = this.U2;
                                if (mo2Var == null) {
                                    i5 = 0;
                                    mo2Var = new mo2(0, new m0b(r6, wtb.v0(wtb.Fi, this.H0)));
                                    this.U2 = mo2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(mo2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = of6.M0(2131749813, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = of6.M0(2131749812, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r6.setFilled(true);
                                r6.i(spannableStringBuilder2, !this.V2, true);
                                r6.g(charSequence2, !this.V2);
                                r6.setOnClickListener(new ywa(this, (byte) 29));
                            } else if (!this.i2 && z2 && this.Q1 != null && this.x2 != null && r1() >= 0 && this.x2.b(r1()) >= 0) {
                                r6.setFilled(false);
                                int b2 = this.x2.b(r1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) of6.M0(2131749793, null));
                                Object obj = this.x2.get(b2);
                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new om(document, r6.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r6.i(spannableStringBuilder3, this.V2 ^ z3, z3);
                                r6.g(null, this.V2 ^ z3);
                                r6.setOnClickListener(new zwa(this, b2, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r6.setFilled(true);
                                r6.i(of6.M0(2131747545, null), !this.V2, true);
                                r6.g(null, !this.V2);
                                r6.setOnClickListener(new rya(this, (byte) 1));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                mo2 mo2Var2 = this.U2;
                                if (mo2Var2 == null) {
                                    i4 = 0;
                                    mo2Var2 = new mo2(0, new m0b(r6, wtb.v0(wtb.Fi, this.H0)));
                                    this.U2 = mo2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(mo2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) of6.M0(2131750142, null));
                                r6.setFilled(true);
                                r6.i(spannableStringBuilder4, !this.V2, true);
                                r6.g(null, !this.V2);
                                r6.setOnClickListener(new rya(this, (byte) 0));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = of6.M0(z10 ? 2131749879 : 2131749880, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = my6.m(savedStarGift.gift_num, ',', sb2);
                    }
                    this.M2 = M0;
                    if (z8 || !this.v2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && Z0()) {
                            if (this.v2) {
                                a0 = of6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = of6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.v2) {
                            if (savedStarGift.unsaved) {
                                i3 = z7 ? 2131750124 : 2131750129;
                                str = null;
                            } else {
                                str = null;
                                i3 = z7 ? 2131750123 : 2131750128;
                            }
                            a0 = of6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = of6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750117 : 2131750116, s);
                        }
                        SpannableStringBuilder T2 = ol.T2(a0);
                        if (v || !Z0()) {
                            z = true;
                            b = 2;
                            spannableStringBuilder = r33;
                        } else {
                            b = 2;
                            z = true;
                            spannableStringBuilder = ol.E2(ol.Q2(of6.M0(2131750061, str).replace(' ', (char) 160), new lya(this, b)), true);
                        }
                        boolean z11 = z;
                        byte b3 = b;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = T2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[b3] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    l0bVar.i(i2, M0, charSequence, d2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.Z1.n(of6.M0(2131750144, null), this.a, n, new cxa(this, n, (byte) 11), (n != j || n == 2666000 || v || lhc.z(yg7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : of6.M0(2131750235, null), new cxa(this, n, (byte) 12));
                    r2.g(of6.M0(2131744603, null), of6.a0(null, null, 2131742327, of6.D0().r0().format(new Date(savedStarGift.date * 1000)), of6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = of6.M0(2131749785, null);
                    String concat2 = "⭐️ ".concat(of6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (Z0()) {
                    }
                    r12 = 0;
                    spannableString = r33;
                    r2.g(M052, e5b.b1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r12), r12, r12);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        e5b.C0(r2, this.a, starGift2, this.H0);
                    }
                    tL_textWithEntities = savedStarGift.message;
                    if (tL_textWithEntities != null) {
                        TLRPC.TL_textWithEntities tL_textWithEntities32 = savedStarGift.message;
                        r2.c(tL_textWithEntities32.text, tL_textWithEntities32.entities);
                    }
                    z2 = this.v2;
                    r6 = this.b2;
                    if (!z2) {
                    }
                    if (!this.i2) {
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGift) {
                    }
                    r6.setFilled(true);
                    r6.i(of6.M0(2131747545, null), !this.V2, true);
                    r6.g(null, !this.V2);
                    r6.setOnClickListener(new rya(this, (byte) 1));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = of6.M0(2131749880, null);
                    this.M2 = M06;
                    l0bVar.i(0, M06, null, c2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.Z1.n(of6.M0(2131750144, null), this.a, n, new cxa(this, n, (byte) 11), (n != j || n == 2666000 || v || lhc.z(yg7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : of6.M0(2131750235, null), new cxa(this, n, (byte) 12));
            r2.g(of6.M0(2131744603, null), of6.a0(null, null, 2131742327, of6.D0().r0().format(new Date(savedStarGift.date * 1000)), of6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = of6.M0(2131749785, null);
            String concat22 = "⭐️ ".concat(of6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (Z0()) {
            }
            r12 = 0;
            spannableString = r33;
            r2.g(M0522, e5b.b1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r12), r12, r12);
            starGift2 = savedStarGift.gift;
            if (starGift2.limited) {
            }
            tL_textWithEntities = savedStarGift.message;
            if (tL_textWithEntities != null) {
            }
            z2 = this.v2;
            r6 = this.b2;
            if (!z2) {
            }
            if (!this.i2) {
            }
            if (savedStarGift.gift instanceof TL_stars.TL_starGift) {
            }
            r6.setFilled(true);
            r6.i(of6.M0(2131747545, null), !this.V2, true);
            r6.g(null, !this.V2);
            r6.setOnClickListener(new rya(this, (byte) 1));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b4 = 8;
        ma6 ma6Var = this.Y1;
        if (z12) {
            ma6Var.setVisibility(0);
            ma6Var.setText(of6.M0(2131749995, null));
            f = 0.66f;
            uub.X(ma6Var, wtb.q7, this.H0);
            f2 = 2.6666667f;
        } else {
            f = 0.66f;
            if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                f2 = 2.6666667f;
                if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.v2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                    ma6Var.setVisibility(0);
                    ma6Var.setText(of6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750131 : 2131750130, null));
                    uub.X(ma6Var, wtb.q5, this.H0);
                } else {
                    ma6Var.setVisibility(8);
                }
            } else {
                f2 = 2.6666667f;
                ma6Var.setText(ol.F2(ol.O2(of6.M0(2131750132, null), -1, 0, new kxa(this, str3, (byte) 7), null), true, ol.M(2.6666667f), ol.M(0.66f)));
                ma6Var.setVisibility(0);
                uub.X(ma6Var, wtb.q5, this.H0);
            }
        }
        ma6 ma6Var2 = this.a2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r13 = 0;
            ma6Var2.setText(ol.F2(ol.O2(of6.M0(2131750132, null), -1, 0, new kxa(this, str3, b4), null), true, ol.M(f2), ol.M(f)));
            ma6Var2.setVisibility(0);
        } else if (this.v2 && A1(this.a, j2)) {
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new mo2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) ol.O2(of6.M0(!savedStarGift.unsaved ? 2131750005 : 2131750008, null), -1, 0, new axa(this, (byte) 12), null));
                ma6Var2.setText(ol.F2(spannableStringBuilder5, true, ol.M(f2), ol.M(f)));
                z5 = false;
            } else {
                z5 = false;
                ma6Var2.setText(ol.F2(ol.O2(of6.M0(!savedStarGift.unsaved ? 2131750204 : 2131750205, null), -1, 0, new axa(this, (byte) 12), null), true, ol.M(f2), ol.M(f)));
            }
            ma6Var2.setVisibility(z5 ? 1 : 0);
            r13 = z5;
        } else {
            r13 = 0;
            ma6Var2.setVisibility(8);
        }
        if (this.V2) {
            u2(r13, r13, null);
            this.i1.m0(1);
            this.V2 = r13;
        }
        this.k1.setTitle(this.M2);
        x2();
    }

    @Override // ky0, xg0
    public b41 j() {
        return new b41(this.g2, this.H0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:369:0x05c7, code lost:
    
        if (((org.telegram.tgnet.TLRPC.TL_messageActionStarGiftUnique) r4).drop_original_details_stars >= 0) goto L202;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0a24  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0b61  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0a34  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0a52  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0274  */
    /* JADX WARN: Type inference failed for: r10v68 */
    /* JADX WARN: Type inference failed for: r10v69 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v72 */
    /* JADX WARN: Type inference failed for: r10v8, types: [cpb[], java.lang.String, w51[]] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [cpb[], java.lang.String, w51[]] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [cpb[], java.lang.String, w51[]] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v54, types: [cpb[], java.lang.String, w51[]] */
    /* JADX WARN: Type inference failed for: r11v56, types: [cpb[], java.lang.String, w51[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v4, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z, TLObject tLObject, TLRPC.TL_textWithEntities tL_textWithEntities) {
        final byte b;
        CharSequence charSequence;
        CharSequence charSequence2;
        String M0;
        Spannable spannable;
        ?? r12;
        ?? r10;
        int i;
        ?? r14;
        TL_stars.starGiftAttributeOriginalDetails stargiftattributeoriginaldetails;
        float f;
        l0b l0bVar;
        Class cls;
        Class cls2;
        Class cls3;
        b0b b0bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        b0b b0bVar2;
        boolean z3;
        ?? r11;
        int i2;
        ?? r112;
        int i3;
        Object obj;
        Object obj2;
        int i4;
        CharSequence V;
        TLRPC.Message message;
        s87 s87Var;
        byte b2;
        String str;
        final byte b3;
        int i5;
        TL_wallet.nftItem nftitem;
        String str2;
        TL_wallet.nftItem nftitem2;
        String str3;
        czc czcVar;
        b0b b0bVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = uh3.n(tL_starGiftUnique.owner_id);
        long n2 = uh3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.M2 = my6.m(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.H2;
        l0b l0bVar2 = this.W1;
        if (!z4 && (b0bVar3 = this.G2) != null && b0bVar3.o && (tL_starGiftUnique3 = b0bVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            b0bVar3.a();
            this.G2 = null;
            l0bVar2.b.setAlpha(1.0f);
            l0bVar2.c.setAlpha(0.0f);
        } else if (z4 && this.G2 == null) {
            this.G2 = new b0b(l0bVar2);
        }
        boolean z5 = this.Z2 == null;
        l0bVar2.setInWallet(z5 && this.W2 == null && s2(tL_starGiftUnique));
        TextPaint textPaint = l0bVar2.H;
        boolean z6 = z5 && B1(this.a, n);
        boolean z7 = z5 && B1(this.a, n2);
        boolean D1 = D1(this.a, v1());
        q1();
        l0bVar2.f(tL_starGiftUnique, z6, z7, D1);
        l0bVar2.setShowOptions(false);
        byte b4 = 5;
        byte b5 = 4;
        byte b6 = 6;
        byte b7 = 3;
        if (this.W2 != null) {
            if (this.Y2 != null) {
                l0bVar2.j(new rya(this, (byte) 3), this.X2 == null ? null : new ywa(this, b7), new ywa(this, b5), true);
                hwc hwcVar = this.Y2;
                dzc dzcVar = hwcVar.b.p0;
                l0bVar2.setWalletCard((dzcVar == null || (nftitem2 = hwcVar.a) == null || (str3 = nftitem2.address) == null || (czcVar = (czc) dzcVar.f.get(str3)) == null || !czcVar.b()) ? false : true);
            } else {
                l0bVar2.j(new ywa(this, b4), this.X2 == null ? null : new ywa(this, b6), new ywa(this, (byte) 7), tL_starGiftUnique.host_id != null);
            }
            gwc gwcVar = this.X2;
            if (gwcVar != null) {
                i5 = ((e) gwcVar.c).currentAccount;
                boolean G = dzc.G(i5, gwcVar.a.slug);
                gwc gwcVar2 = this.X2;
                dzc dzcVar2 = gwcVar2.c.p0;
                boolean z8 = (dzcVar2 == null || (nftitem = gwcVar2.b) == null || (str2 = nftitem.address) == null || !str2.equals(dzcVar2.Q0)) ? false : true;
                eu euVar = l0bVar2.K;
                euVar.e(R.drawable.filled_card_color, of6.M0(z8 ? 2131742739 : 2131742745, null), false);
                euVar.setAlpha((G || z8) ? 1.0f : 0.5f);
            }
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(of6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new zk((byte) 2, ds7.T2, false), length, spannableStringBuilder.length(), 33);
        TL_wallet.walletTransaction wallettransaction = this.Z2;
        if (wallettransaction == null || gy7.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.Z2;
            if (wallettransaction2 != null) {
                M0 = of6.M0(wallettransaction2.incoming ? 2131742711 : 2131742710, null);
            } else {
                if (tLObject != null) {
                    b = 1;
                    charSequence2 = ol.T2(of6.a0(null, null, 2131743523, uh3.t(tLObject)));
                } else {
                    b = 1;
                    if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                        charSequence = null;
                        if (tL_textWithEntities != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                            s87.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                            spannable = s87.B5(sx3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                        }
                        l0bVar2.h(0, spannableStringBuilder, charSequence, c2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.d3 = null;
                        dpb dpbVar = this.Z1;
                        dpbVar.removeAllViews();
                        if (z) {
                            r12 = b;
                            r10 = 0;
                            i = 33;
                            r14 = 0;
                        } else {
                            TLRPC.Peer peer = tL_starGiftUnique.host_id;
                            String str4 = tL_starGiftUnique.owner_address;
                            if (peer != null) {
                                if (TextUtils.isEmpty(str4)) {
                                    str = null;
                                    b3 = 0;
                                } else {
                                    final String str5 = tL_starGiftUnique.owner_address;
                                    str = null;
                                    b3 = 0;
                                    T0(dpbVar, of6.M0(2131750133, null), str5, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: bxa
                                        public final /* synthetic */ p0b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b8 = b3;
                                            String str6 = str5;
                                            p0b p0bVar = this.b;
                                            switch (b8) {
                                                case 0:
                                                    ol.g(str6);
                                                    p0bVar.j().Q(R.raw.copy, 36, of6.M0(2131742839, null)).k(false);
                                                    break;
                                                case 1:
                                                    ol.g(str6);
                                                    p0bVar.j().Q(R.raw.copy, 36, of6.M0(2131742839, null)).k(false);
                                                    break;
                                                default:
                                                    ol.g(str6);
                                                    p0bVar.j().Q(R.raw.copy, 36, of6.M0(2131742839, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (n2 != 0) {
                                    b2 = b3;
                                    this.d3 = ((apb) this.Z1.p(of6.M0(2131750134, str), this.a, n2, new cxa(this, n2, b3)).getChildAt(b)).getChildAt(b2);
                                    r14 = b2;
                                    r10 = str;
                                    r12 = b;
                                    i = 33;
                                } else {
                                    r12 = b;
                                    r14 = b3;
                                    i = 33;
                                    r10 = str;
                                }
                            } else {
                                b2 = 0;
                                str = null;
                                if (!TextUtils.isEmpty(str4)) {
                                    final String str6 = tL_starGiftUnique.owner_address;
                                    T0(dpbVar, of6.M0(2131750036, null), str6, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: bxa
                                        public final /* synthetic */ p0b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b8 = b;
                                            String str62 = str6;
                                            p0b p0bVar = this.b;
                                            switch (b8) {
                                                case 0:
                                                    ol.g(str62);
                                                    p0bVar.j().Q(R.raw.copy, 36, of6.M0(2131742839, null)).k(false);
                                                    break;
                                                case 1:
                                                    ol.g(str62);
                                                    p0bVar.j().Q(R.raw.copy, 36, of6.M0(2131742839, null)).k(false);
                                                    break;
                                                default:
                                                    ol.g(str62);
                                                    p0bVar.j().Q(R.raw.copy, 36, of6.M0(2131742839, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                } else if (n != 0) {
                                    r10 = 0;
                                    r14 = 0;
                                    i = 33;
                                    byte b8 = b;
                                    this.d3 = ((apb) this.Z1.p(of6.M0(2131750036, null), this.a, n, new cxa(this, n, b)).getChildAt(b8 == true ? 1 : 0)).getChildAt(0);
                                    r12 = b8;
                                } else if (tL_starGiftUnique.owner_name != null) {
                                    dpbVar.g(of6.M0(2131750036, null), tL_starGiftUnique.owner_name, null, null);
                                }
                                r14 = b2;
                                r10 = str;
                                r12 = b;
                                i = 33;
                            }
                        }
                        V0(b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        V0(b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        V0(b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        if (!z) {
                            if (this.y2 == null) {
                                ?? r113 = r10;
                                dpbVar.g(of6.M0(2131750004, r113), of6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(of6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r113, r113);
                            } else if (this.D2) {
                                ?? r114 = r10;
                                dpbVar.g(of6.M0(2131750004, r114), of6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(of6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r114, r114);
                            } else {
                                TextView textView = (TextView) ((apb) dpbVar.g(of6.M0(2131750004, r10), "", r10, r10).getChildAt(r12)).getChildAt(r14);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                xe6 xe6Var = new xe6(textView, ol.M(90.0f), r14, this.H0);
                                int i6 = wtb.G6;
                                xe6Var.a(wtb.p1(0.21f, wtb.v0(i6, this.H0)), wtb.p1(0.08f, wtb.v0(i6, this.H0)));
                                spannableStringBuilder3.setSpan(xe6Var, r14, r12, i);
                                textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                if (!this.C2 && !this.D2 && (s87Var = this.y2) != null) {
                                    this.C2 = r12;
                                    int e1 = s87Var.e1();
                                    TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                    tL_messages_getMessages.id.add(Integer.valueOf(e1));
                                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new j32(this, e1, (byte) 5));
                                }
                            }
                            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                                aj0.h();
                                this.Z1.f(of6.M0(2131749354, null), z00.i("~", aj0.f(tL_starGiftUnique.value_currency, aj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r12)), of6.M0(2131749353, null), new iya((Object) this, (Object) tL_starGiftUnique, (Object) aj0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency), (byte) 3), null);
                            }
                        }
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails != null) {
                            if ((stargiftattributeoriginaldetails.flags & r12) != 0) {
                                long n3 = uh3.n(stargiftattributeoriginaldetails.sender_id);
                                SpannableString spannableString = new SpannableString(uh3.k(xgc.t0, n3));
                                spannableString.setSpan(new wya(this, n3), r14, spannableString.length(), i);
                                obj = spannableString;
                            } else {
                                obj = null;
                            }
                            long n4 = uh3.n(stargiftattributeoriginaldetails.recipient_id);
                            f = 14.0f;
                            SpannableString spannableString2 = new SpannableString(uh3.k(xgc.t0, n4));
                            spannableString2.setSpan(new xya(this, n4), r14, spannableString2.length(), i);
                            if (stargiftattributeoriginaldetails.message != null) {
                                TextPaint textPaint2 = new TextPaint((int) r12);
                                textPaint2.setTextSize(ol.M(14.0f));
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                s87.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                obj2 = s87.B5(sx3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), r14, null, r14), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), r14);
                            } else {
                                obj2 = null;
                            }
                            boolean z9 = r12;
                            Object replaceAll = of6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                            if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                if (obj == null) {
                                    i4 = r14;
                                    if (obj2 == null) {
                                        Object[] objArr = new Object[2];
                                        objArr[i4] = spannableString2;
                                        objArr[z9 ? 1 : 0] = replaceAll;
                                        V = of6.V(null, null, 2131750337, objArr);
                                    } else {
                                        Object[] objArr2 = new Object[3];
                                        objArr2[i4] = spannableString2;
                                        objArr2[z9 ? 1 : 0] = replaceAll;
                                        objArr2[2] = obj2;
                                        V = of6.V(null, null, 2131750336, objArr2);
                                    }
                                } else if (obj2 == null) {
                                    Object[] objArr3 = new Object[3];
                                    objArr3[r14] = obj;
                                    objArr3[z9 ? 1 : 0] = spannableString2;
                                    objArr3[2] = replaceAll;
                                    V = of6.V(null, null, 2131750339, objArr3);
                                } else {
                                    i4 = r14;
                                    Object[] objArr4 = new Object[4];
                                    objArr4[i4] = obj;
                                    objArr4[z9 ? 1 : 0] = spannableString2;
                                    objArr4[2] = replaceAll;
                                    objArr4[3] = obj2;
                                    V = of6.V(null, null, 2131750338, objArr4);
                                }
                                if (A1(this.a, uh3.n(tL_starGiftUnique.owner_id))) {
                                    TL_stars.SavedStarGift savedStarGift = this.w2;
                                    if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                        s87 s87Var2 = this.y2;
                                        if (s87Var2 != null && (message = s87Var2.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                            }
                                        }
                                    }
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
                                    linearLayout.setOrientation(i4);
                                    kva kvaVar = new kva(getContext());
                                    uub.X(kvaVar, wtb.G6, this.H0);
                                    uub.G(kvaVar, wtb.Xc, this.H0);
                                    kvaVar.setTextSize(z9 ? 1 : 0, 12.0f);
                                    kvaVar.setGravity(3);
                                    kvaVar.setText(V);
                                    linearLayout.addView(kvaVar, sye.p(-1, -2, 1.0f, 19));
                                    ImageView imageView = new ImageView(getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    int i7 = wtb.Fi;
                                    eg0 Y = wtb.Y(wtb.p1(0.1f, wtb.v0(i7, this.H0)), 6, 6);
                                    qub K = uub.K(0.1f, i7);
                                    rtb rtbVar = this.H0;
                                    imageView.setBackground(Y);
                                    uub.j(imageView, Y, null, K, rtbVar);
                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                    uub.s(imageView, i7, this.H0, PorterDuff.Mode.SRC_IN);
                                    d5f.a(imageView);
                                    imageView.setOnClickListener(new v29(this, V, (byte) 20));
                                    linearLayout.addView(imageView, sye.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                    TableRow tableRow = new TableRow(getContext());
                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                    layoutParams.span = 2;
                                    tableRow.addView(new bpb(dpbVar, linearLayout, true), layoutParams);
                                    dpbVar.addView(tableRow);
                                }
                                bpb b9 = dpbVar.b(V);
                                b9.setFilled(z9);
                                kva kvaVar2 = (kva) b9.getChildAt(0);
                                kvaVar2.setTextSize(z9 ? 1 : 0, 12.0f);
                                kvaVar2.setGravity(17);
                            } else if (obj2 == null) {
                                Object[] objArr5 = new Object[2];
                                objArr5[r14] = obj;
                                objArr5[z9 ? 1 : 0] = replaceAll;
                                V = of6.V(null, null, 2131750335, objArr5);
                            } else {
                                Object[] objArr6 = new Object[3];
                                objArr6[r14] = obj;
                                objArr6[z9 ? 1 : 0] = replaceAll;
                                objArr6[2] = obj2;
                                V = of6.V(null, null, 2131750334, objArr6);
                            }
                            i4 = r14;
                            if (A1(this.a, uh3.n(tL_starGiftUnique.owner_id))) {
                            }
                            bpb b92 = dpbVar.b(V);
                            b92.setFilled(z9);
                            kva kvaVar22 = (kva) b92.getChildAt(0);
                            kvaVar22.setTextSize(z9 ? 1 : 0, 12.0f);
                            kvaVar22.setGravity(17);
                        } else {
                            f = 14.0f;
                        }
                        if (this.Z2 != null) {
                            this.d3 = null;
                            dpbVar.removeAllViews();
                            gy7 c = gy7.c(this.Z2);
                            int i8 = c != null ? 0 : 8;
                            LinearLayout linearLayout2 = this.a3;
                            linearLayout2.setVisibility(i8);
                            if (c != null) {
                                long j = c.e;
                                int i9 = c.j;
                                byte b10 = c.a;
                                long j2 = c.g;
                                long j3 = c.f;
                                long abs = Math.abs(j);
                                l0bVar = l0bVar2;
                                SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                                if (abs != 0) {
                                    cls2 = TL_stars.starGiftAttributeBackdrop.class;
                                    u.insert(0, (CharSequence) (j > 0 ? "+" : "–"));
                                } else {
                                    cls2 = TL_stars.starGiftAttributeBackdrop.class;
                                }
                                cls = TL_stars.starGiftAttributePattern.class;
                                cls3 = TL_stars.starGiftAttributeModel.class;
                                u.setSpan(new ForegroundColorSpan(wtb.v0(j > 0 ? wtb.lk : wtb.G6, this.H0)), 0, u.length(), 33);
                                linearLayout2.setVisibility((abs == 0 || (b10 == 9 || b10 == 4)) ? 8 : 0);
                                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c.p("GramCapital", u, 2131749282));
                                int indexOf = TextUtils.indexOf(spannableStringBuilder5, u);
                                int length2 = u.length() + indexOf;
                                if (indexOf > 0) {
                                    i2 = 33;
                                    spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                                } else {
                                    i2 = 33;
                                }
                                if (indexOf >= 0 && length2 < spannableStringBuilder5.length()) {
                                    spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), length2, spannableStringBuilder5.length(), i2);
                                }
                                this.b3.setText(spannableStringBuilder5);
                                this.c3.setText(c.D(this.a).q(abs, false));
                                boolean z10 = b10 == 0 || b10 == 1 || b10 == 2;
                                if (b10 == 0 && j3 > 0 && j2 > 0) {
                                    dpbVar.g(of6.M0(2131749486, null), fy7.j(j3), null, null);
                                } else if (z10 && j3 > 0) {
                                    dpbVar.g(of6.M0(2131749488, null), fy7.j(j3), null, null);
                                }
                                if (z10 && j2 > 0) {
                                    CharSequence j4 = fy7.j(j2);
                                    if (j3 > 0) {
                                        double d = (j2 * 100.0d) / j3;
                                        SpannableString spannableString3 = new SpannableString(ig4.y("(", z00.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                        spannableString3.setSpan(new zq4(wtb.z6, this.H0), 0, spannableString3.length(), 33);
                                        j4 = TextUtils.concat(j4, " ", spannableString3);
                                    }
                                    dpbVar.g(of6.M0(2131749528, null), j4, null, null);
                                }
                                long j5 = this.Z2.fee;
                                if (j5 != 0) {
                                    long abs2 = Math.abs(j5);
                                    StringBuilder sb2 = new StringBuilder("⭐️ ");
                                    BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                    sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(e5b.b1(true, sb2.toString(), 0.8f, null));
                                    CharSequence q = c.D(this.a).q(abs2, true);
                                    if (!TextUtils.isEmpty(q)) {
                                        int length3 = spannableStringBuilder6.length();
                                        spannableStringBuilder6.append((CharSequence) " ~").append(q);
                                        spannableStringBuilder6.setSpan(new zq4(wtb.z6, this.H0), length3, spannableStringBuilder6.length(), 33);
                                    }
                                    dpbVar.g(of6.M0(2131749491, null), spannableStringBuilder6, null, null);
                                }
                                boolean z11 = b10 == 9;
                                if ((b10 == 3 || z11) && j3 > 0) {
                                    r112 = 0;
                                    dpbVar.g(of6.M0(z11 ? 2131749490 : 2131749488, null), fy7.j(j3), null, null);
                                } else {
                                    r112 = 0;
                                }
                                if (z11 && c.i > 0) {
                                    dpbVar.g(of6.M0(2131749489, r112), fy7.k(c.i), r112, r112);
                                }
                                if (b10 == 5 && i9 > 0) {
                                    dpbVar.g(of6.M0(2131749492, r112), j1(i9), r112, r112);
                                }
                                if (b10 == 6 && c.k) {
                                    dpbVar.g(of6.M0(2131749494, r112), fy7.j(c.h), r112, r112);
                                }
                                final String str7 = c.l;
                                if (str7 != null && (i3 = c.m) != 0) {
                                    final byte b11 = 2;
                                    T0(dpbVar, of6.M0(i3, r112), str7, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: bxa
                                        public final /* synthetic */ p0b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b82 = b11;
                                            String str62 = str7;
                                            p0b p0bVar = this.b;
                                            switch (b82) {
                                                case 0:
                                                    ol.g(str62);
                                                    p0bVar.j().Q(R.raw.copy, 36, of6.M0(2131742839, null)).k(false);
                                                    break;
                                                case 1:
                                                    ol.g(str62);
                                                    p0bVar.j().Q(R.raw.copy, 36, of6.M0(2131742839, null)).k(false);
                                                    break;
                                                default:
                                                    ol.g(str62);
                                                    p0bVar.j().Q(R.raw.copy, 36, of6.M0(2131742839, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (this.Z2.date != 0) {
                                    dpbVar.g(of6.M0(2131742781, null), j1(this.Z2.date), null, null);
                                }
                            } else {
                                l0bVar = l0bVar2;
                                cls = TL_stars.starGiftAttributePattern.class;
                                cls2 = TL_stars.starGiftAttributeBackdrop.class;
                                cls3 = TL_stars.starGiftAttributeModel.class;
                                long e = xgc.h(this.a).e();
                                this.Z1.o(of6.M0(this.Z2.incoming ? 2131742632 : 2131742657, null), this.a, e, new cxa(this, e, (byte) 3));
                                long abs3 = Math.abs(this.Z2.fee);
                                if (abs3 > 0) {
                                    TextView textView2 = new TextView(getContext());
                                    textView2.setGravity(16);
                                    textView2.setIncludeFontPadding(false);
                                    textView2.setTextSize(1, f);
                                    uub.X(textView2, wtb.G6, this.H0);
                                    textView2.setText(xwc.p0(this.a, abs3, this.H0));
                                    r11 = 0;
                                    dpbVar.d(textView2, of6.M0(2131742757, null));
                                } else {
                                    r11 = 0;
                                }
                                if (this.Z2.date != 0) {
                                    dpbVar.g(of6.M0(2131742781, r11), of6.Q(this.Z2.date), r11, r11);
                                }
                            }
                        } else {
                            l0bVar = l0bVar2;
                            cls = TL_stars.starGiftAttributePattern.class;
                            cls2 = TL_stars.starGiftAttributeBackdrop.class;
                            cls3 = TL_stars.starGiftAttributeModel.class;
                        }
                        b0bVar = this.G2;
                        a61 a61Var = this.b2;
                        if (b0bVar != null || !b0bVar.o) {
                            if (this.Z2 != null) {
                                a61Var.setFilled(true);
                                a61Var.i(of6.M0(2131747545, null), !this.V2, true);
                                a61Var.g(null, !this.V2);
                                a61Var.setOnClickListener(new rya(this, (byte) 4));
                            } else {
                                if (!C1(tL_starGiftUnique) || !c1()) {
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    if (!A1(this.a, uh3.n(tL_starGiftUnique2.owner_id)) && tL_starGiftUnique2.resell_amount != null && !y1(this.a, tL_starGiftUnique2)) {
                                        a61Var.setFilled(true);
                                        k2(tL_starGiftUnique);
                                        a61Var.setOnClickListener(new ywa(this, (byte) 0));
                                    } else if (!this.i2 || this.Q1 == null || this.x2 == null || r1() < 0 || this.x2.b(r1()) < 0) {
                                        a61Var.setFilled(true);
                                        a61Var.i(of6.M0(2131747545, null), !this.V2, true);
                                        a61Var.g(null, !this.V2);
                                        a61Var.setOnClickListener(new ywa(this, (byte) 1));
                                    } else {
                                        a61Var.setFilled(false);
                                        int b12 = this.x2.b(r1());
                                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                        spannableStringBuilder7.append((CharSequence) of6.M0(2131749793, null));
                                        Object obj3 = this.x2.get(b12);
                                        if (!(obj3 instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj3).gift) == null || (document = starGift.getDocument()) == null) {
                                            z2 = true;
                                        } else {
                                            spannableStringBuilder7.append((CharSequence) " e");
                                            z2 = true;
                                            spannableStringBuilder7.setSpan(new om(document, a61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                        }
                                        a61Var.i(spannableStringBuilder7, this.V2 ^ z2, z2);
                                        a61Var.g(null, this.V2 ^ z2);
                                        a61Var.setOnClickListener(new zwa(this, b12, (byte) 0));
                                    }
                                    this.k1.setTitle(this.M2);
                                    b0bVar2 = this.G2;
                                    if (b0bVar2 == null) {
                                        boolean z12 = this.H2;
                                        axa axaVar = new axa(this, (byte) 0);
                                        axa axaVar2 = new axa(this, (byte) 1);
                                        ArrayList arrayList = b0bVar2.f;
                                        l0b l0bVar3 = b0bVar2.a;
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique4 = b0bVar2.l;
                                        if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                            z3 = b0bVar2.o;
                                        } else if (z12) {
                                            af0 upgradeImageView = l0bVar3.getUpgradeImageView();
                                            e0b e0bVar = l0bVar3.c;
                                            TL_stars.starGiftAttributeModel upgradeImageViewAttribute = l0bVar3.getUpgradeImageViewAttribute();
                                            TL_stars.starGiftAttributePattern upgradePatternAttribute = l0bVar3.getUpgradePatternAttribute();
                                            TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = l0bVar3.getUpgradeBackdropAttribute();
                                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) b3b.i(tL_starGiftUnique2.attributes, cls3);
                                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) b3b.i(tL_starGiftUnique2.attributes, cls);
                                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) b3b.i(tL_starGiftUnique2.attributes, cls2);
                                            b0bVar2.o = true;
                                            b0bVar2.l = tL_starGiftUnique2;
                                            b0bVar2.r = axaVar;
                                            b0bVar2.s = axaVar2;
                                            b0bVar2.t = (float) Math.random();
                                            b0bVar2.m = System.currentTimeMillis();
                                            b0bVar2.n = 0.0f;
                                            b0bVar2.p = false;
                                            b0bVar2.q = false;
                                            b0bVar2.o = true;
                                            xza xzaVar = b0bVar2.h;
                                            if (xzaVar != null) {
                                                xzaVar.a();
                                            }
                                            zza zzaVar = new zza(e0bVar, stargiftattributemodel2);
                                            if (e0bVar.isAttachedToWindow() && zzaVar.c) {
                                                zzaVar.d.I();
                                            }
                                            b0bVar2.h = new xza(new vza(b0bVar2, (byte) 0), b0bVar2.e, new zza(upgradeImageView, upgradeImageViewAttribute), zzaVar, 0.9f, b0bVar2.t > 0.5f ? 3 : 2);
                                            xza xzaVar2 = b0bVar2.i;
                                            if (xzaVar2 != null) {
                                                xzaVar2.a();
                                            }
                                            b0bVar2.i = new xza(new vza(b0bVar2, (byte) 0), b0bVar2.g, new a0b(upgradePatternAttribute), new a0b(stargiftattributepattern), 1.0f, b0bVar2.t > 0.5f ? 2 : 1);
                                            xza xzaVar3 = b0bVar2.j;
                                            if (xzaVar3 != null) {
                                                xzaVar3.a();
                                            }
                                            b0bVar2.j = new xza(new vza(b0bVar2, (byte) 0), arrayList, new yza(upgradeBackdropAttribute), new yza(stargiftattributebackdrop), 0.5f, b0bVar2.t > 0.5f ? 2 : 1);
                                            xza xzaVar4 = b0bVar2.k;
                                            if (xzaVar4 != null) {
                                                xzaVar4.a();
                                            }
                                            b0bVar2.k = new xza(new vza(b0bVar2, (byte) 0), arrayList, new yza(upgradeBackdropAttribute), new yza(stargiftattributebackdrop), 1.25f, b0bVar2.t > 0.5f ? 2 : 1);
                                            b0bVar2.b();
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            l0b l0bVar4 = l0bVar;
                                            l0bVar4.b.setAlpha(0.0f);
                                            l0bVar4.c.setAlpha(1.0f);
                                            a61Var.i(of6.M0(2131749388, null), true, true);
                                            a61Var.setFilled(true);
                                            byte b13 = 2;
                                            a61Var.setOnClickListener(new ywa(this, b13));
                                            int length4 = ((p0b) this.K2.d).J2.length - 1;
                                            lc9 lc9Var = this.j1;
                                            lc9Var.z0(length4);
                                            lc9Var.post(new axa(this, b13));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                a61Var.setFilled(true);
                                a61Var.i(of6.M0(2131750385, null), !this.V2, true);
                                a61Var.g(null, !this.V2);
                                a61Var.setOnClickListener(new rya(this, (byte) 5));
                            }
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.k1.setTitle(this.M2);
                        b0bVar2 = this.G2;
                        if (b0bVar2 == null) {
                        }
                    } else {
                        charSequence2 = stargiftattributemodel.name;
                    }
                }
                charSequence = charSequence2;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                l0bVar2.h(0, spannableStringBuilder, charSequence, c2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.d3 = null;
                dpb dpbVar2 = this.Z1;
                dpbVar2.removeAllViews();
                if (z) {
                }
                V0(b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                V0(b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                V0(b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
                if (!z) {
                }
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails != null) {
                }
                if (this.Z2 != null) {
                }
                b0bVar = this.G2;
                a61 a61Var2 = this.b2;
                if (b0bVar != null) {
                }
                if (this.Z2 != null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.k1.setTitle(this.M2);
                b0bVar2 = this.G2;
                if (b0bVar2 == null) {
                }
            }
        } else {
            M0 = gy7.c(this.Z2).e();
        }
        charSequence = M0;
        b = 1;
        if (tL_textWithEntities != null) {
        }
        spannable = null;
        l0bVar2.h(0, spannableStringBuilder, charSequence, c2(tL_starGiftUnique.released_by), null, tLObject, spannable);
        this.d3 = null;
        dpb dpbVar22 = this.Z1;
        dpbVar22.removeAllViews();
        if (z) {
        }
        V0(b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
        V0(b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
        V0(b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
        if (!z) {
        }
        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
        if (stargiftattributeoriginaldetails != null) {
        }
        if (this.Z2 != null) {
        }
        b0bVar = this.G2;
        a61 a61Var22 = this.b2;
        if (b0bVar != null) {
        }
        if (this.Z2 != null) {
        }
        tL_starGiftUnique2 = tL_starGiftUnique;
        this.k1.setTitle(this.M2);
        b0bVar2 = this.G2;
        if (b0bVar2 == null) {
        }
    }

    @Override // ky0
    public final void k0() {
        ek5 ek5Var = this.s3;
        if (ek5Var != null) {
            ek5Var.f(true);
            this.s3 = null;
        }
    }

    public final int k1() {
        if (this.S2.d(1)) {
            return this.j2.getMeasuredHeight();
        }
        if (this.S2.d(2)) {
            return this.s2.getMeasuredHeight();
        }
        if (this.S2.d(3)) {
            return this.u2.getMeasuredHeight();
        }
        if (this.S2.d(4)) {
            return 0;
        }
        return this.X1.getMeasuredHeight();
    }

    public final void k2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        vj resellAmount = tL_starGiftUnique.getResellAmount(wj.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        a61 a61Var = this.b2;
        if (z) {
            a61Var.i(e5b.t1(e5b.V0(of6.a0(null, null, 2131745860, tL_starGiftUnique.getResellAmount(wj.b).d()), true), true), !this.V2, true);
            a61Var.g(fy7.n(tL_starGiftUnique) ? null : e5b.T0(of6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.V2);
        } else {
            a61Var.i(e5b.T0(of6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.V2, true);
            a61Var.g(null, !this.V2);
        }
    }

    @Override // ky0
    public final void l0() {
        super.l0();
        try {
            I(wtb.h5);
            l0b l0bVar = this.W1;
            if (l0bVar != null) {
                l0bVar.l();
            }
            mo2 mo2Var = this.U2;
            if (mo2Var != null) {
                Drawable drawable = mo2Var.c;
                if (drawable instanceof m0b) {
                    ((m0b) drawable).d.setColor(wtb.v0(wtb.Fi, this.H0));
                    a61 a61Var = this.b2;
                    if (a61Var != null) {
                        a61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final long l1() {
        TLRPC.Peer peer;
        s87 s87Var = this.y2;
        if (s87Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? uh3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.O1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            if (tL_starGiftUnique != null) {
                return uh3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = s87Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? uh3.n(peer2) : s87Var.O3() ? s87.B0(this.y2.k) : xgc.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return uh3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return uh3.n(peer3);
        }
        return 0L;
    }

    public final void l2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = xgc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= TLObject.FLAG_12;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.W1.setWalletDisplayed(z);
        y2();
    }

    public final TL_stars.StarGift m1() {
        s87 s87Var = this.y2;
        if (s87Var != null) {
            TLRPC.Message message = s87Var.k;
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
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                return savedStarGift.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void m2(boolean z) {
        int r1 = r1();
        if (r1 >= 0) {
            int i = (z ? 1 : -1) + r1;
            int i2 = this.L2;
            if (i2 >= 0 && (!z ? i2 < r1 : i2 > r1)) {
                i = i2;
            }
            t2b t2bVar = this.x2;
            Object obj = (t2bVar == null || i < 0 || i >= t2bVar.e()) ? null : this.x2.get(i);
            if (obj != null) {
                if ((z ? this.U1 : this.T1) != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (h1((z ? this.U1 : this.T1).w2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (i1((z ? this.U1 : this.T1).A2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                u05 u05Var = new u05(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (obj instanceof TL_stars.SavedStarGift) {
                    u05Var.i2((TL_stars.SavedStarGift) obj, this.x2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    u05Var.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.x2);
                }
                ol.C2(u05Var.b);
                if (z) {
                    this.U1 = u05Var;
                } else {
                    this.T1 = u05Var;
                }
            }
        }
    }

    public final String n1() {
        TL_stars.StarGift m1 = m1();
        if (!(m1 instanceof TL_stars.TL_starGiftUnique)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) m1).title);
        sb.append(" #");
        return my6.m(r3.num, ',', sb);
    }

    public final void n2() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        TLRPC.Peer peer = v1.owner_id;
        if (peer == null) {
            peer = v1.host_id;
        }
        long n = uh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(of6.a0(null, null, 2131749771, my6.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131749773, null));
        if (n == xgc.h(this.a).e() && !xgc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            mo2 mo2Var = this.O2;
            if (mo2Var == null) {
                mo2Var = new mo2(R.drawable.msg_mini_lock3, 0);
                this.O2 = mo2Var;
            }
            spannableStringBuilder.setSpan(mo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        a61 a61Var = this.b2;
        a61Var.i(spannableStringBuilder, true, true);
        a61Var.g(null, true);
        a61Var.setOnClickListener(new ywa(this, (byte) 9));
        this.W1.setWearPreview(yg7.s1(this.a).b2(n));
        u2(2, false, null);
        this.r2 = true;
    }

    public final void o2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique v1 = v1();
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 == null || v1 == null) {
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
        tL_inputInvoiceStarGiftDropOriginalDetails.stargift = p1;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
        JSONObject u = ux0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new yu0((Object) this, (Object) charSequence, (Object) v1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 20));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.a).b(this, ds7.H3);
        ds7.f(this.a).b(this, ds7.c4);
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        l0b l0bVar;
        oza ozaVar;
        if (this.S2.c(4) && (l0bVar = this.W1) != null && (ozaVar = l0bVar.N) != null) {
            if (ozaVar.i0) {
                return;
            }
            if (ozaVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.r2 || this.S2.b <= 0 || this.b2.R || this.h3) {
            super.onBackPressed();
            return;
        }
        s87 s87Var = this.y2;
        if (s87Var != null) {
            g2(s87Var, null);
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                i2(savedStarGift, this.x2);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
                if (tL_starGiftUnique != null) {
                    h2(this.z2, tL_starGiftUnique, this.x2);
                }
            }
        }
        u2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.a).n(this, ds7.H3);
        ds7.f(this.a).n(this, ds7.c4);
    }

    public final TL_stars.InputSavedStarGift p1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.O1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = yg7.s1(this.a).j1(j);
            s87 s87Var = this.y2;
            if (s87Var == null || (message3 = s87Var.k) == null) {
                TL_stars.SavedStarGift savedStarGift = this.w2;
                if (savedStarGift != null) {
                    if ((savedStarGift.flags & 2048) == 0) {
                        return null;
                    }
                    tL_inputSavedStarGiftChat.saved_id = savedStarGift.saved_id;
                    return tL_inputSavedStarGiftChat;
                }
                if (this.A2 == null || TextUtils.isEmpty(this.z2)) {
                    return tL_inputSavedStarGiftChat;
                }
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = this.z2;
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
        s87 s87Var2 = this.y2;
        if (s87Var2 != null && (message2 = s87Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                yg7 s1 = yg7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                tL_inputSavedStarGiftChat2.peer = s1.j1(peer != null ? uh3.n(peer) : s87.B0(this.y2.k));
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (s87Var2 != null && (message = s87Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                yg7 s12 = yg7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                tL_inputSavedStarGiftChat3.peer = s12.j1(peer2 != null ? uh3.n(peer2) : s87.B0(this.y2.k));
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        s87 s87Var3 = this.y2;
        if (s87Var3 != null) {
            TLRPC.Message message4 = s87Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = s87Var3.e1();
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.w2;
        if (savedStarGift2 != null) {
            tL_inputSavedStarGiftUser.msg_id = savedStarGift2.msg_id;
            return tL_inputSavedStarGiftUser;
        }
        if (this.A2 == null || TextUtils.isEmpty(this.z2)) {
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug2 = new TL_stars.TL_inputSavedStarGiftSlug();
        tL_inputSavedStarGiftSlug2.slug = this.z2;
        return tL_inputSavedStarGiftSlug2;
    }

    public final void p2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        ek5 ek5Var = this.s3;
        if ((ek5Var != null && ek5Var.W && this.t3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof tra)) {
                return;
            } else {
                layout = ((tra) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            x51[] x51VarArr = (x51[]) spanned.getSpans(0, spanned.length(), x51.class);
            if (x51VarArr == null || x51VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(x51VarArr[x51VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof tra)) {
                return;
            }
            tra traVar = (tra) view;
            primaryHorizontal = (traVar.getRightDrawableWidth() / 2.0f) + traVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        cza czaVar = this.P1;
        czaVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        ek5 ek5Var2 = this.s3;
        if (ek5Var2 != null) {
            ek5Var2.f(true);
            this.s3 = null;
        }
        ek5 ek5Var3 = new ek5(getContext(), 3);
        ek5Var3.q(!z);
        ek5Var3.u(charSequence);
        ek5Var3.p(0.0f, (iArr[0] + primaryHorizontal) - (ol.M(16.0f) + this.s0));
        ek5Var3.setTranslationY(((iArr[1] - ol.M(100.0f)) - (view.getHeight() / 2.0f)) + ol.M((z ? 18 : 0) + 4.33f));
        ek5Var3.d = 3000L;
        ek5Var3.setPadding(ol.M(16.0f) + this.s0, 0, ol.M(16.0f) + this.s0, 0);
        ek5Var3.r0 = new bh(ek5Var3, (byte) 8);
        ek5Var3.w();
        czaVar.addView(ek5Var3, sye.c(100.0f, -1));
        this.s3 = ek5Var3;
        this.t3 = view;
    }

    public final String q1() {
        TL_stars.StarGift m1 = m1();
        if (!(m1 instanceof TL_stars.TL_starGiftUnique) || m1.slug == null) {
            return null;
        }
        return yg7.s1(this.a).N2 + "/nft/" + m1.slug;
    }

    public final void q2(int i, Context context, boolean z) {
        LinearLayout j = cn9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = ol.M(64.0f);
        int i2 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i2, this.H0));
        qub M2 = uub.M(i2);
        rtb rtbVar = this.H0;
        frameLayout.setBackground(K);
        uub.j(frameLayout, K, M2, null, rtbVar);
        j.addView(frameLayout, sye.t(64, 64, 49, 0, 6, 0, 0));
        n79 n79Var = new n79(context);
        n79Var.setScaleType(ImageView.ScaleType.CENTER);
        n79Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(n79Var, sye.r(64, 64, 17));
        n79Var.d();
        TextView b = t6f.b(context, 20.0f, wtb.G6, true, null);
        b.setGravity(17);
        b.setText(of6.M0(z ? 2131749943 : 2131749849, null));
        j.addView(b, sye.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = t6f.b(context, 14.0f, wtb.F6, false, null);
        b2.setGravity(17);
        b2.setText(of6.a0(null, null, z ? 2131749944 : 2131749850, of6.c0(Math.max(10, i))));
        j.addView(b2, sye.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(of6.M0(2131747545, null), null);
        alertDialog$Builder.o();
    }

    public final int r1() {
        int indexOf;
        t2b t2bVar = this.x2;
        if (t2bVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift != null) {
            indexOf = t2bVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = t2bVar.indexOf(tL_starGiftUnique);
        }
        if (indexOf >= 0) {
            return indexOf;
        }
        TL_stars.StarGift m1 = m1();
        for (int i = 0; i < this.x2.e(); i++) {
            Object obj = this.x2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift2 = this.w2;
                if (savedStarGift2 != null) {
                    if (h1(savedStarGift2, (TL_stars.SavedStarGift) obj)) {
                        return i;
                    }
                }
                if (m1 != null) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj).gift;
                    if (m1 != starGift) {
                        if ((m1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && m1.id == starGift.id) {
                        }
                    }
                    return i;
                }
                continue;
            } else {
                if ((obj instanceof TL_stars.TL_starGiftUnique) && i1(this.A2, (TL_stars.TL_starGiftUnique) obj)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final boolean r2() {
        if (!fy7.n(v1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = of6.M0(2131749856, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131749468, null);
        if (c1()) {
            alertDialog$Builder.j(of6.M0(2131750385, null), new pxa(this, (byte) 2));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.j(of6.M0(2131747545, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    public final TL_stars.SavedStarGift s1(boolean z) {
        int r1 = r1();
        if (r1 >= 0) {
            int i = (z ? 1 : -1) + r1;
            int i2 = this.L2;
            if (i2 >= 0 && (!z ? i2 < r1 : i2 > r1)) {
                i = i2;
            }
            t2b t2bVar = this.x2;
            Object obj = (t2bVar == null || i < 0 || i >= t2bVar.e()) ? null : this.x2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final boolean s2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!np8.A(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || fy7.n(tL_starGiftUnique)) {
            return false;
        }
        c D = c.D(this.a);
        return c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address);
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        s87 s87Var;
        TLRPC.Message message;
        String str;
        if (yg7.s1(this.a).w2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.W2;
        if (nftitem != null && (str = this.z2) != null && this.A2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new ss8(this, nftitem, str, (byte) 17));
        }
        if (this.z2 != null && this.A2 == null) {
            pd pdVar = new pd(3, null, getContext());
            pdVar.q(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.z2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new qp7(this, pdVar, (byte) 28));
        } else if (this.w2 == null && (s87Var = this.y2) != null && (message = s87Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        pd pdVar2 = new pd(3, null, getContext());
                        pdVar2.q(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new ss8(this, tL_messageActionStarGift, pdVar2, (byte) 15));
                        return;
                    }
                    if (p1() != null) {
                        pd pdVar3 = new pd(3, null, getContext());
                        pdVar3.q(500L);
                        b3b.v(this.a, false).J(p1(), new ow9(this, pdVar3, (byte) 8));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    @Override // ky0
    public final void t0(int i) {
        super.t0(i);
        ol.p3(this, 0, false, null);
    }

    public final TL_stars.TL_starGiftUnique t1(boolean z) {
        int r1 = r1();
        if (r1 >= 0) {
            int i = (z ? 1 : -1) + r1;
            int i2 = this.L2;
            if (i2 >= 0 && (!z ? i2 < r1 : i2 > r1)) {
                i = i2;
            }
            t2b t2bVar = this.x2;
            Object obj = (t2bVar == null || i < 0 || i >= t2bVar.e()) ? null : this.x2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void t2(boolean z, pd pdVar, j11 j11Var, Runnable runnable) {
        j11Var.d();
        xgc h = xgc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            U1(z, j11Var, runnable);
        } else {
            x1(tmppassword2.tmp_password, null, z, new j85(this, z, j11Var, runnable, pdVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u2(int i, boolean z, q88 q88Var) {
        int i2;
        ek5 ek5Var;
        b0b b0bVar;
        ValueAnimator valueAnimator = this.T2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T2 = null;
        }
        l0b l0bVar = this.W1;
        if (i != 1) {
            ol.r(l0bVar.p0);
        }
        if (!this.V2) {
            this.R2 = Float.valueOf(this.P1.b());
        }
        rza rzaVar = this.S2;
        this.S2 = new rza(rzaVar == null ? (byte) 0 : rzaVar.b, i);
        ly0 ly0Var = this.K2;
        int finalHeight = l0bVar.getFinalHeight();
        int k1 = k1();
        if (this.S2.d(1)) {
            FrameLayout frameLayout = this.e2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                ly0Var.H(finalHeight, k1 + i2);
                if (this.S2.b == 0 && (b0bVar = this.G2) != null) {
                    b0bVar.c();
                }
                rza rzaVar2 = this.S2;
                zya zyaVar = this.u2;
                zya zyaVar2 = this.s2;
                zya zyaVar3 = this.j2;
                zya zyaVar4 = this.X1;
                if (z) {
                    rzaVar2.c = 1.0f;
                    J1();
                    zyaVar4.setVisibility(i == 0 ? 0 : 8);
                    zyaVar3.setVisibility(i == 1 ? 0 : 8);
                    zyaVar2.setVisibility(i == 2 ? 0 : 8);
                    zyaVar.setVisibility(i != 3 ? 8 : 0);
                    w2();
                    if (q88Var != null) {
                        q88Var.run();
                    }
                } else {
                    zyaVar4.setVisibility(rzaVar2.b(0) ? 0 : 8);
                    zyaVar3.setVisibility(this.S2.b(1) ? 0 : 8);
                    zyaVar2.setVisibility(this.S2.b(2) ? 0 : 8);
                    zyaVar.setVisibility(this.S2.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.T2 = ofFloat;
                    ofFloat.addUpdateListener(new cja(this, (byte) 6));
                    this.T2.addListener(new tya(this, i, q88Var));
                    this.T2.setInterpolator(j63.h);
                    this.T2.setDuration(320L);
                    this.T2.start();
                    rza rzaVar3 = this.S2;
                    af0[] af0VarArr = l0bVar.d;
                    byte b = rzaVar3.a;
                    byte b2 = rzaVar3.b;
                    if (b != b2) {
                        k79 y = af0VarArr[b].getImageReceiver().y();
                        k79 y2 = af0VarArr[b2].getImageReceiver().y();
                        if (y2 != null && y != null) {
                            y2.P(false, y.p());
                        }
                    }
                }
                ek5Var = this.s3;
                if (ek5Var == null) {
                    ek5Var.f(true);
                    this.s3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        ly0Var.H(finalHeight, k1 + i2);
        if (this.S2.b == 0) {
            b0bVar.c();
        }
        rza rzaVar22 = this.S2;
        zya zyaVar5 = this.u2;
        zya zyaVar22 = this.s2;
        zya zyaVar32 = this.j2;
        zya zyaVar42 = this.X1;
        if (z) {
        }
        ek5Var = this.s3;
        if (ek5Var == null) {
        }
    }

    public final TL_stars.TL_starGiftUnique v1() {
        TL_stars.StarGift m1 = m1();
        if (m1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) m1;
        }
        return null;
    }

    public final void v2(boolean z) {
        boolean z2;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        yg7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean D1 = D1(this.a, v1());
        boolean z3 = !D1;
        boolean D12 = D1(this.a, v1());
        a61 a61Var = this.b2;
        if (D12) {
            yg7.s1(this.a).t5(l1(), new TLRPC.TL_emojiStatusEmpty(), null);
            z2 = z3;
        } else {
            z2 = z3;
            long l1 = l1();
            if (l1 >= 0) {
                if (!xgc.h(this.a).p()) {
                    t31 P = j().P(R.raw.star_premium_2, ol.O2(of6.M0(2131750376, null), -1, 2, new axa(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                yg7 s1 = yg7.s1(this.a);
                a61Var.setLoading(true);
                yg7.s1(this.a).G0().a(l1, new nac((Object) this, (Object) s1, l1, (byte) 8));
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = v1.id;
            yg7.s1(this.a).t5(l1(), tL_inputEmojiStatusCollectible, v1);
        }
        eu euVar = this.W1.J[1];
        if (D1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750378;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750375;
        }
        euVar.e(i, of6.M0(i2, null), true);
        if (this.r2) {
            dismiss();
            return;
        }
        q88 q88Var = new q88((byte) 18, (Object) this, z2);
        if (this.S2.c(0)) {
            q88Var.run();
        } else {
            u2(0, true, q88Var);
        }
        a61Var.i(of6.M0(2131747545, null), !this.V2, true);
        a61Var.g(null, !this.V2);
        a61Var.setOnClickListener(new ywa(this, (byte) 13));
    }

    public final boolean w1(boolean z) {
        return (s1(z) == null && t1(z) == null) ? false : true;
    }

    public final void w2() {
        FrameLayout frameLayout = this.e2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.g2;
        FrameLayout frameLayout3 = this.c2;
        if (visibility != 0) {
            frameLayout3.setTranslationY(0.0f);
            frameLayout.setTranslationY(0.0f);
            frameLayout2.setTranslationY(0.0f);
        } else {
            frameLayout3.setTranslationY(this.S2.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.S2.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.S2.a(1) * (-frameLayout.getMeasuredHeight()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, j85 j85Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 == null) {
            if (j85Var != null) {
                j85Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TL_stars.withdrawStarGift withdrawstargift = new TL_stars.withdrawStarGift();
            withdrawstargift.keep_on_profile = this.r3;
            withdrawstargift.stargift = p1;
            withdrawstargift.tmp_password = bArr;
            getstargiftwithdrawalurl = withdrawstargift;
        } else {
            TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl2 = new TL_stars.getStarGiftWithdrawalUrl();
            getstargiftwithdrawalurl2.stargift = p1;
            getstargiftwithdrawalurl2.tmp_password = bArr;
            getstargiftwithdrawalurl = getstargiftwithdrawalurl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new tj1(this, j85Var, twoStepVerificationActivity, z));
    }

    public final void x2() {
        boolean w1 = w1(false);
        yya yyaVar = this.Q1;
        yyaVar.setPosition(w1 ? 1 : 0);
        yyaVar.C(false);
        if (this.x2 == null || w1(true) || this.x2.e() >= this.x2.c()) {
            return;
        }
        this.x2.a();
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique v1 = v1();
        TL_wallet.nftItem nftitem = this.W2;
        LinearLayout linearLayout = this.p2;
        if (nftitem == null || v1 == null) {
            linearLayout.setVisibility(8);
            return;
        }
        this.Y1.setVisibility(8);
        this.a2.setVisibility(8);
        linearLayout.setVisibility(0);
        this.q2.a(v1.host_id != null, linearLayout.isAttachedToWindow());
    }

    @Override // lz0, ky0
    public final boolean z() {
        if (this.S2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    public final boolean z1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c D = c.D(this.a);
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                return peer != null && uh3.n(peer) == xgc.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, y) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final TL_wallet.nftItem z2() {
        TL_wallet.nftItem nftitem = this.W2;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (!s2(v1)) {
            return null;
        }
        c D = c.D(this.a);
        if (v1 == null || TextUtils.isEmpty(v1.gift_address)) {
            return null;
        }
        ArrayList arrayList = D.B().b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) obj;
            if (c.b(nftitem2.address, v1.gift_address)) {
                return nftitem2;
            }
        }
        TL_wallet.nftItem nftitem3 = new TL_wallet.nftItem();
        nftitem3.address = v1.gift_address;
        nftitem3.owner_address = D.y();
        nftitem3.index = "";
        nftitem3.name = v1.title + " #" + v1.num;
        nftitem3.gift = v1;
        return nftitem3;
    }
}
