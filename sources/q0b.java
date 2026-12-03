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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class q0b extends mz0 implements as7 {
    public TL_stars.TL_starGiftUnique A2;
    public boolean B2;
    public boolean C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public c0b G2;
    public boolean H2;
    public cza I2;
    public final int[] J2;
    public my0 K2;
    public int L2;
    public String M2;
    public wi9 N2;
    public final long O1;
    public no2 O2;
    public final dza P1;
    public boolean P2;
    public final zya Q1;
    public tya Q2;
    public final mm4 R1;
    public Float R2;
    public final View S1;
    public sza S2;
    public w05 T1;
    public ValueAnimator T2;
    public w05 U1;
    public no2 U2;
    public final bza V1;
    public boolean V2;
    public final m0b W1;
    public TL_wallet.nftItem W2;
    public final aza X1;
    public hwc X2;
    public final oa6 Y1;
    public iwc Y2;
    public final epb Z1;
    public TL_wallet.walletTransaction Z2;
    public final oa6 a2;
    public final LinearLayout a3;
    public final b61 b2;
    public final TextView b3;
    public final FrameLayout c2;
    public final TextView c3;
    public final oa6 d2;
    public View d3;
    public final FrameLayout e2;
    public bz8 e3;
    public final View f2;
    public boolean f3;
    public final FrameLayout g2;
    public Boolean g3;
    public o0b h2;
    public boolean h3;
    public boolean i2;
    public ArrayList i3;
    public final aza j2;
    public ArrayList j3;
    public final bc[] k2;
    public ArrayList k3;
    public final View l2;
    public boolean l3;
    public final LinearLayout m2;
    public TLRPC.PaymentForm m3;
    public final ei2 n2;
    public final no2[] n3;
    public final TextView o2;
    public final bxa o3;
    public final LinearLayout p2;
    public int p3;
    public final ei2 q2;
    public Boolean q3;
    public boolean r2;
    public boolean r3;
    public final aza s2;
    public gk5 s3;
    public final TextView t2;
    public View t3;
    public final aza u2;
    public boolean v2;
    public TL_stars.SavedStarGift w2;
    public u2b x2;
    public u87 y2;
    public String z2;

    public q0b(Context context, int i, long j, stb stbVar, View view) {
        super(context, null, false, false, stbVar);
        this.i2 = false;
        this.J2 = new int[2];
        this.L2 = -1;
        this.M2 = "";
        this.S2 = new sza(0, 0);
        this.V2 = true;
        this.n3 = new no2[1];
        this.o3 = new bxa(this, (byte) 15);
        this.r3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, pl.M(82.0f) / (pl.q.y + pl.m));
        this.w = true;
        this.b = new b66((byte) 26, context, this);
        dza dzaVar = new dza(this, context);
        this.P1 = dzaVar;
        zya zyaVar = new zya(this, context);
        this.Q1 = zyaVar;
        zyaVar.setAdapter(new zn0((byte) 7, context, this));
        x2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = wtb.h5;
        uub.h(i2, stbVar, view2);
        FrameLayout.LayoutParams e = sye.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(zyaVar, sye.e(-1, -1, es7.D1));
        I(i2);
        pl.D2(this.j1);
        dzaVar.addView(this.j1, sye.e(-1, -1, es7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        aza azaVar = new aza(this, context, (byte) 0);
        this.X1 = azaVar;
        azaVar.setOrientation(1);
        azaVar.setPadding(pl.M(14.0f) + this.s0, pl.M(16.0f), pl.M(14.0f) + this.s0, pl.M(68.0f));
        dzaVar.addView(azaVar, sye.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.a3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.b3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        zt2.s(textView, 1, 40.0f);
        int i4 = wtb.Fi;
        uub.X(textView, i4, stbVar);
        linearLayout.addView(textView, sye.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.c3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.z6, stbVar);
        linearLayout.addView(textView2, sye.t(-1, 20, 1, 0, 3, 0, 0));
        azaVar.addView(linearLayout, sye.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        oa6 oa6Var = new oa6(context, stbVar);
        this.Y1 = oa6Var;
        int i5 = wtb.q5;
        uub.X(oa6Var, i5, stbVar);
        oa6Var.setTextSize(1, 12.0f);
        oa6Var.setGravity(17);
        oa6Var.setLineSpacing(pl.M(2.0f), 1.0f);
        uub.G(oa6Var, wtb.Xc, stbVar);
        oa6Var.setDisablePaddingsOffsetY(true);
        azaVar.addView(oa6Var, sye.t(-2, -2, 1, 4, -2, 4, 16));
        oa6Var.setVisibility(8);
        epb epbVar = new epb(context, stbVar);
        this.Z1 = epbVar;
        azaVar.addView(epbVar, sye.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        oa6 oa6Var2 = new oa6(context, stbVar);
        this.a2 = oa6Var2;
        uub.X(oa6Var2, i5, stbVar);
        oa6Var2.setTextSize(1, 12.0f);
        oa6Var2.setGravity(17);
        oa6Var2.setLineSpacing(pl.M(2.0f), 1.0f);
        uub.G(oa6Var2, i4, stbVar);
        oa6Var2.setDisablePaddingsOffsetY(true);
        oa6Var2.setPadding(pl.M(5.0f), 0, pl.M(5.0f), 0);
        azaVar.addView(oa6Var2, sye.t(-2, -2, 1, 4, 2, 4, 8));
        oa6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.p2 = linearLayout2;
        linearLayout2.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = wtb.i6;
        fg0 Y = wtb.Y(wtb.v0(i6, stbVar), 21, 21);
        qub M = uub.M(i6);
        linearLayout2.setBackground(Y);
        uub.j(linearLayout2, Y, null, M, stbVar);
        ei2 ei2Var = new ei2(24, stbVar, context);
        this.q2 = ei2Var;
        int i7 = wtb.h7;
        int i8 = wtb.j7;
        int i9 = wtb.k7;
        ei2Var.b(i7, i8, i9);
        ei2Var.setDrawUnchecked(true);
        ei2Var.a(false, false);
        ei2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ei2Var, sye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = wtb.j5;
        uub.X(textView3, i10, stbVar);
        zt2.q(14.0f, 1, 2131750342, textView3, null);
        linearLayout2.addView(textView3, sye.t(-2, -2, 16, 9, 0, 0, 0));
        azaVar.addView(linearLayout2, sye.t(-2, -2, 1, 0, -4, 0, 4));
        d5f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new zwa(this, (byte) 21));
        linearLayout2.setVisibility(8);
        aza azaVar2 = new aza(this, context, (byte) 1);
        this.j2 = azaVar2;
        azaVar2.setOrientation(1);
        azaVar2.setPadding(pl.M(4.0f) + this.s0, pl.M(24.0f), pl.M(4.0f) + this.s0, pl.M(66.0f));
        dzaVar.addView(azaVar2, sye.e(-1, -1, 55));
        bc[] bcVarArr = {r7, r7, r7};
        this.k2 = bcVarArr;
        bc bcVar = new bc(stbVar, context, false);
        bcVar.a(R.drawable.menu_feature_unique, qf6.M0(2131749803, null), qf6.M0(2131749338, null));
        azaVar2.addView(bcVarArr[0], sye.o(-1, -2));
        bc bcVar2 = new bc(stbVar, context, false);
        bcVar2.a(R.drawable.menu_feature_tradable, qf6.M0(2131749797, null), qf6.M0(2131749336, null));
        azaVar2.addView(bcVarArr[1], sye.o(-1, -2));
        bc bcVar3 = new bc(stbVar, context, false);
        bcVar3.a(R.drawable.menu_wear, qf6.M0(2131749333, null), qf6.M0(2131749334, null));
        azaVar2.addView(bcVarArr[2], sye.o(-1, -2));
        View view3 = new View(context);
        this.l2 = view3;
        int i11 = wtb.d7;
        uub.h(i11, stbVar, view3);
        azaVar2.addView(view3, sye.n(1.0f / pl.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.m2 = linearLayout3;
        linearLayout3.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
        linearLayout3.setOrientation(0);
        fg0 Y2 = wtb.Y(wtb.v0(i6, stbVar), 6, 6);
        qub M2 = uub.M(i6);
        linearLayout3.setBackground(Y2);
        uub.j(linearLayout3, Y2, null, M2, stbVar);
        ei2 ei2Var2 = new ei2(24, stbVar, context);
        this.n2 = ei2Var2;
        ei2Var2.b(i7, i8, i9);
        ei2Var2.setDrawUnchecked(true);
        ei2Var2.a(false, false);
        ei2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(ei2Var2, sye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.o2 = textView4;
        uub.X(textView4, i10, stbVar);
        zt2.q(14.0f, 1, 2131750350, textView4, null);
        linearLayout3.addView(textView4, sye.t(-2, -2, 16, 9, 0, 0, 0));
        azaVar2.addView(linearLayout3, sye.t(-2, -2, 1, 0, 0, 0, 4));
        d5f.b(linearLayout3, 0.025f, 1.5f);
        aza azaVar3 = new aza(this, context, (byte) 2);
        this.s2 = azaVar3;
        azaVar3.setOrientation(1);
        azaVar3.setPadding(pl.M(4.0f) + this.s0, pl.M(20.0f), pl.M(4.0f) + this.s0, pl.M(66.0f));
        dzaVar.addView(azaVar3, sye.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.t2 = textView5;
        uub.X(textView5, i10, stbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(pl.o());
        azaVar3.addView(textView5, sye.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        uub.X(textView6, i10, stbVar);
        textView6.setTextSize(1, 14.0f);
        ep9.p(textView6, 17, null, 2131749772);
        azaVar3.addView(textView6, sye.t(-1, -2, 7, 20, 6, 20, 24));
        bc bcVar4 = new bc(stbVar, context, false);
        bcVar4.a(R.drawable.menu_feature_unique, qf6.M0(2131749778, null), qf6.M0(2131749779, null));
        azaVar3.addView(r6[0], sye.o(-1, -2));
        bc bcVar5 = new bc(stbVar, context, false);
        bcVar5.a(R.drawable.menu_feature_cover, qf6.M0(2131749776, null), qf6.M0(2131749777, null));
        azaVar3.addView(r6[1], sye.o(-1, -2));
        bc bcVar6 = new bc(stbVar, context, false);
        bc[] bcVarArr2 = {bcVar4, bcVar5, bcVar6};
        bcVar6.a(R.drawable.menu_verification, qf6.M0(2131749774, null), qf6.M0(2131749775, null));
        azaVar3.addView(bcVarArr2[2], sye.o(-1, -2));
        aza azaVar4 = new aza(this, context, (byte) 3);
        this.u2 = azaVar4;
        azaVar4.setOrientation(1);
        azaVar4.setPadding(pl.M(4.0f) + this.s0, pl.M(10.0f), pl.M(4.0f) + this.s0, pl.M(92.0f));
        dzaVar.addView(azaVar4, sye.e(-1, -1, 55));
        bc bcVar7 = new bc(stbVar, context, false);
        bcVar7.a(R.drawable.menu_feature_unique, qf6.M0(2131749723, null), qf6.M0(2131749724, null));
        azaVar4.addView(r7[0], sye.o(-1, -2));
        bc bcVar8 = new bc(stbVar, context, false);
        bcVar8.a(R.drawable.menu_random, qf6.M0(2131749721, null), qf6.M0(2131749722, null));
        azaVar4.addView(r7[1], sye.o(-1, -2));
        bc bcVar9 = new bc(stbVar, context, false);
        bc[] bcVarArr3 = {bcVar7, bcVar8, bcVar9};
        bcVar9.a(R.drawable.menu_feature_affect, qf6.M0(2131749719, null), qf6.M0(2131749720, null));
        azaVar4.addView(bcVarArr3[2], sye.o(-1, -2));
        azaVar.setAlpha(1.0f);
        azaVar2.setAlpha(0.0f);
        azaVar3.setAlpha(0.0f);
        azaVar4.setAlpha(0.0f);
        m0b m0bVar = new m0b(context, stbVar, new bxa(this, (byte) 16), new zwa(this, (byte) 22), new zwa(this, (byte) 23), new zwa(this, (byte) 24), new zwa(this, (byte) 25), new zwa(this, (byte) 26), new zwa(this, (byte) 27), new zwa(this, (byte) 28));
        this.W1 = m0bVar;
        m0bVar.N.c.setOnClickListener(new zwa(this, (byte) 19));
        int i12 = this.s0;
        m0bVar.setPadding(i12, 0, i12, 0);
        dzaVar.addView(m0bVar, sye.e(-1, -2, 55));
        ms msVar = this.i1;
        this.F1 = true;
        msVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        uub.h(i2, stbVar, frameLayout);
        View view4 = new View(context);
        this.f2 = view4;
        uub.h(i11, stbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, sye.a(-1.0f, 1.0f / pl.p, 55));
        b61 i13 = zzb.i(24, stbVar, context, true);
        this.b2 = i13;
        i13.i(qf6.M0(2131747545, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, es7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = pl.M(14.0f) + this.s0;
        d.rightMargin = pl.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        dzaVar.addView(frameLayout, sye.e(-1, 72, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        uub.h(i2, stbVar, frameLayout2);
        oa6 oa6Var3 = new oa6(context, null);
        this.d2 = oa6Var3;
        oa6Var3.setTextSize(1, 12.0f);
        uub.X(oa6Var3, i4, stbVar);
        uub.G(oa6Var3, i4, stbVar);
        oa6Var3.setGravity(17);
        frameLayout2.addView(oa6Var3, sye.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        dzaVar.addView(frameLayout2, sye.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new mu7(this, (byte) 27));
        linearLayout3.setOnClickListener(new zwa(this, (byte) 20));
        mm4 mm4Var = new mm4(context);
        this.R1 = mm4Var;
        dzaVar.addView(mm4Var, sye.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.g2 = frameLayout3;
        frameLayout3.setPadding(pl.M(6.0f) + this.s0, 0, pl.M(6.0f) + this.s0, 0);
        dzaVar.addView(frameLayout3, sye.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        pl.D2(this.k1);
        dzaVar.addView(this.k1, sye.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        bza bzaVar = new bza(context);
        this.V1 = bzaVar;
        dzaVar.addView(bzaVar, sye.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        pl.m2(new bn9(bzaVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, long j) {
        return j >= 0 ? ygc.h(i).e() == j : oe2.w(5, ah7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean B1(int i, long j) {
        if (j >= 0) {
            return ygc.h(i).e() == j;
        }
        TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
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
        long n = vh3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(epb epbVar, String str, String str2, stb stbVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return epbVar.g(str, str2, null, null);
        }
        float M = pl.M(14.0f);
        TextView wyaVar = new wya(epbVar.getContext(), M);
        wyaVar.setTypeface(pl.p1("fonts/rmono.ttf"));
        int i = 0;
        wyaVar.setTextSize(0, M);
        wyaVar.setLineSpacing(pl.M(2.0f), 1.0f);
        uub.X(wyaVar, wtb.G6, stbVar);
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
                spannableStringBuilder.setSpan(new br4(wtb.y6, stbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        wyaVar.setText(spannableStringBuilder);
        return epbVar.d(wyaVar, str);
    }

    public static void U0(epb epbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = qf6.M0(2131750340, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = qf6.M0(2131750333, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = qf6.M0(2131750341, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        epbVar.f(str, starGiftAttribute.name, u1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void b2(e eVar) {
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        zg0 zg0Var = new zg0();
        zg0Var.a = true;
        S.showAsSheet(eVar, zg0Var);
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
            spannableStringBuilder.setSpan(new ua2((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new no2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new no2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        pl.K2(spannableStringBuilder, spannableString, "👌");
        pl.K2(spannableStringBuilder, spannableString2, "👍");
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
        qf6 D0 = qf6.D0();
        return qf6.a0(null, null, 2131742324, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String o1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? qf6.M0(2131750143, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return x07.m(r3.num, ',', sb);
    }

    public static String u1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return qf6.M0(2131749400, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return qf6.M0(2131749401, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return qf6.M0(2131749403, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return qf6.M0(2131749402, null);
        }
        if (!(starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
            return "";
        }
        int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        return i <= 0 ? "<0.1%" : cc.J0(i);
    }

    public static boolean y1(int i, TL_stars.StarGift starGift) {
        if (!gy7.o(starGift)) {
            return false;
        }
        if (!ah7.s1(i).n4.w0.f) {
            return true;
        }
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !r2.s.f;
    }

    @Override // ly0
    public final boolean A() {
        if (this.S2.c(4) && this.W1.N.i0) {
            return false;
        }
        return this.c0;
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        my0 my0Var = new my0(this, (byte) 10);
        this.K2 = my0Var;
        return my0Var;
    }

    @Override // ly0
    public final boolean C(MotionEvent motionEvent) {
        if (this.S2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    public final boolean C1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!op8.A(tL_starGiftUnique) || !gy7.o(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.W2 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || vh3.n(peer) != ygc.h(this.a).e()) {
            return !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.D(this.a).y());
        }
        return true;
    }

    @Override // mz0
    public final int D0() {
        return pl.M(12.0f);
    }

    @Override // mz0
    public final CharSequence E0() {
        return this.M2;
    }

    public final void E1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.A2 = tL_starGiftUnique;
        j2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void F1(qd qdVar, u87 u87Var) {
        qdVar.dismiss();
        this.D2 = true;
        g2(u87Var, null);
        super.show();
    }

    public final void G1(qd qdVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            qdVar.dismiss();
            this.F2 = true;
            i2(savedStarGift, null);
            super.show();
            return;
        }
        qdVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            u31 Q = c41.b0(S).Q(R.raw.error, 36, qf6.M0(2131748295, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void H1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        b61 b61Var = this.b2;
        if (b61Var.R || v1 == null || y1(this.a, v1) || C1(v1)) {
            return;
        }
        boolean o = gy7.o(v1);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
        long j = this.O1;
        if (o) {
            if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                j = ygc.h(this.a).e();
            }
            long j2 = j;
            if (this.A2 == null || !this.B2 || j2 == ygc.h(this.a).e()) {
                Y0(v1, j2, null, true, null);
                return;
            }
            rz4 rz4Var = new rz4(getContext(), this.H0, v1, j2);
            rz4Var.A1 = new qo1((Object) this, (Object) rz4Var, (Object) v1, j2, (byte) 9);
            rz4Var.show();
            return;
        }
        if (tL_starGiftUnique == null || !this.B2 || j == 0) {
            j = ygc.h(this.a).e();
        }
        long j3 = j;
        xj xjVar = v1.resale_ton_only ? xj.b : xj.a;
        if (this.A2 == null || !this.B2 || j3 == ygc.h(this.a).e()) {
            b61Var.setLoading(true);
            c3b.u(this.a, xjVar).E(v1, j3, null, true, new hxa(this, null, xjVar, v1, j3, null, true));
        } else {
            rz4 rz4Var2 = new rz4(getContext(), this.H0, v1, j3);
            rz4Var2.A1 = new rp1(this, rz4Var2, v1, j3, xjVar, (byte) 3);
            rz4Var2.show();
        }
    }

    public final void I1() {
        tya tyaVar = this.Q2;
        if (tyaVar != null && !tyaVar.I) {
            tyaVar.dismiss();
        }
        String q1 = q1();
        tya tyaVar2 = new tya(this, getContext(), q1, q1, this.H0);
        this.Q2 = tyaVar2;
        tyaVar2.j2 = new yc9((Object) this, (byte) 11);
        tyaVar2.show();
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
        sza szaVar = this.S2;
        m0b m0bVar = this.W1;
        m0bVar.d(szaVar);
        ImageView imageView = m0bVar.R;
        if (this.S2.c(0) && (v1 = v1()) != null && !v1.crafted && B1(this.a, vh3.n(v1.owner_id))) {
            u87 u87Var = this.y2;
            if (u87Var != null) {
                TLRPC.Message message = u87Var.k;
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
            dza dzaVar = this.P1;
            float b = dzaVar.b();
            this.V1.setAlpha(this.S2.a(0) * Utilities.l(pl.z1(b - r6.getHeight(), 0.0f, pl.M(32.0f))));
            dzaVar.c();
            dzaVar.invalidate();
            frameLayout.setVisibility(this.S2.c(4) ? 8 : 0);
            w2();
        }
        int i = 8;
        imageView.setVisibility(i);
        dza dzaVar2 = this.P1;
        float b2 = dzaVar2.b();
        this.V1.setAlpha(this.S2.a(0) * Utilities.l(pl.z1(b2 - r6.getHeight(), 0.0f, pl.M(32.0f))));
        dzaVar2.c();
        dzaVar2.invalidate();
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
            c41.c0("NULL_ERROR");
            return;
        }
        byte b = 1;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new kya(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                gy7.u(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                c41.e0(tL_error);
                return;
            } else {
                zzb.x(null, 2131750639, c41.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.t0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = qf6.M0(2131749838, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(pl.M(24.0f), pl.M(2.0f), pl.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = wtb.j5;
        uub.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((qf6.a0 ? 5 : 3) | 48);
        textView.setText(pl.U2(qf6.M0(2131749842, null)));
        linearLayout.addView(textView, sye.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(qf6.a0 ? pl.M(11.0f) : 0, pl.M(9.0f), qf6.a0 ? 0 : pl.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        uub.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((qf6.a0 ? 5 : 3) | 48);
        textView2.setText(pl.U2(qf6.M0(2131749841, null)));
        if (qf6.a0) {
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
        imageView2.setPadding(qf6.a0 ? pl.M(11.0f) : 0, pl.M(9.0f), qf6.a0 ? 0 : pl.M(11.0f), 0);
        uub.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        uub.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((qf6.a0 ? 5 : 3) | 48);
        textView3.setText(pl.U2(qf6.M0(2131749840, null)));
        if (qf6.a0) {
            linearLayout3.addView(textView3, sye.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, sye.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, sye.o(-2, -2));
            linearLayout3.addView(textView3, sye.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(qf6.M0(2131749837, null), new cqa(this));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            uub.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            ep9.p(textView4, (qf6.a0 ? i : 3) | 48, null, 2131749839);
            linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(qf6.M0(2131747545, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(qdVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    public final void L1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (!gy7.z(v1)) {
            f5b.j1(getContext(), this.a, v1, new oya(this, v1, (byte) 2), this.H0);
        } else if (c1()) {
            Q1();
        } else {
            gy7.u(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v1.fixed_sale));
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
        hwc hwcVar = this.X2;
        if (hwcVar != null) {
            i = ((e) hwcVar.c).currentAccount;
            if (!ezc.G(i, hwcVar.a.slug)) {
                hwc hwcVar2 = this.X2;
                ezc ezcVar = hwcVar2.c.p0;
                if (ezcVar == null || (nftitem = hwcVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(ezcVar.Q0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    c41 j3 = j();
                    stb stbVar = this.H0;
                    TL_stars.TL_starGiftUnique v1 = v1();
                    ArrayList arrayList2 = new ArrayList(ah7.s1(i2).n4.z0.f);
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
                            c3b v = c3b.v(i2, z);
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
                            spannableString.setSpan(new vya(new boolean[1], i2, context, stbVar, j, str9, str6), 0, spannableString.length(), 33);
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
                        spannableString2.setSpan(new vya(new boolean[1], i2, context, stbVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        v1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = qf6.V(null, null, 2131742740, objArr);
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
                        V = qf6.V(null, null, 2131742741, spannableStringBuilder, a10.g(1, arrayList3));
                    }
                    u31 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    y21 y21Var = M.e;
                    if (y21Var instanceof b31) {
                        TextView textView = ((b31) y21Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            hwc hwcVar3 = this.X2;
            dismiss();
            Objects.requireNonNull(hwcVar3);
            pl.f3(new doa((Object) hwcVar3, (byte) 7), 250L);
        }
    }

    public final void N1() {
        if (ygc.h(this.a).p() && (D1(this.a, v1()) || this.P2)) {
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
        long n = vh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(qf6.a0(null, null, 2131749771, x07.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131749773, null));
        if (!ygc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            no2 no2Var = this.O2;
            if (no2Var == null) {
                no2Var = new no2(R.drawable.msg_mini_lock3, 0);
                this.O2 = no2Var;
            }
            spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        b61 b61Var = this.b2;
        b61Var.i(spannableStringBuilder, true, true);
        b61Var.g(null, true);
        b61Var.setOnClickListener(new zwa(this, (byte) 8));
        this.W1.setWearPreview(ah7.s1(this.a).b2(n));
        u2(2, true, null);
    }

    public final void O1(boolean z) {
        int i;
        u87 u87Var = this.y2;
        int i2 = 0;
        if (u87Var != null) {
            TLRPC.Message message = u87Var.k;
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
            alertDialog$Builder.a.S = qf6.M0(2131749715, null);
            alertDialog$Builder.a.U = qf6.a0(null, null, 2131749716, qf6.x(i, true));
            a10.u(null, 2131747545, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(v1.gift_address) && !ah7.s1(this.a).n4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = qf6.M0(2131749730, null);
            alertDialog$Builder2.a.U = qf6.M0(2131749731, null);
            a10.u(null, 2131747545, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.a(this.a, v1.gift_id, v1.getDocument(), v1.title);
            if (a1()) {
                pza pzaVar = this.W1.N;
                TL_stars.TL_starGiftUnique v12 = v1();
                if (v12 == null) {
                    pzaVar.getClass();
                } else {
                    while (true) {
                        nza[] nzaVarArr = pzaVar.n;
                        if (i2 >= nzaVarArr.length) {
                            break;
                        }
                        nza nzaVar = nzaVarArr[i2];
                        TL_stars.StarGift starGift = nzaVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            nzaVar.a(v12, true);
                            break;
                        }
                        i2++;
                    }
                    pzaVar.d(true);
                }
            }
        }
        this.W1.N.setOnCraft(new gxa(this, b));
        if (this.N2 == null) {
            wi9 wi9Var = new wi9(this.a, v1.gift_id);
            this.N2 = wi9Var;
            wi9Var.a();
        }
        this.W1.N.setOnAddGift(new oya(this, v1, b));
        this.W1.N.setOnClose(new mya(this, b));
        u2(4, true, null);
    }

    @Override // mz0
    public final boolean P0() {
        return false;
    }

    public final void P1(long j) {
        byte b = 0;
        if (j <= 0 || !mhc.c(ah7.s1(this.a).Y1(j))) {
            new i15(getContext(), this.a, j, null, new exa(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, pl.U2(qf6.a0(null, null, 2131743380, vh3.s(j)))).k(false);
        }
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        byte b = 0;
        if (v1 == null || !v1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = qf6.M0(2131750215, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131749604, null);
            alertDialog$Builder.j(qf6.M0(2131750385, null), new qxa(this, b));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (c1()) {
            ny7 ny7Var = new ny7(this.a, this.H0, new kxa(this, r5, v1, (byte) 1), getContext());
            ny7[] ny7VarArr = {ny7Var};
            xj xjVar = xj.b;
            long j = v1.getResellAmount(xjVar).b;
            ny7Var.q1 = true;
            ny7Var.r1 = j;
            ny7Var.n1.setText(qf6.M0(2131750215, null));
            if (j > 0) {
                String b2 = wj.j(j, xjVar).b();
                EditTextBoldCursor editTextBoldCursor = ny7Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                ny7Var.s1 = true;
                editTextBoldCursor.setText(b2);
                ny7Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            ny7Var.y0(ny7Var.o1);
            ny7VarArr[0].show();
        }
    }

    public final void R1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (c1()) {
            ny7[] ny7VarArr = new ny7[1];
            ny7VarArr[0] = new ny7(this.a, this.H0, new kxa(this, ny7VarArr, v1, (byte) 0), getContext());
            tr trVar = ah7.s1(this.a).n4;
            ny7 ny7Var = ny7VarArr[0];
            boolean z = (v1 == null || !v1.onchain_sale) ? trVar.t.f : v1.fixed_sale;
            ny7Var.t1 = z;
            if (!ny7Var.q1) {
                ny7Var.n1.setText(qf6.M0(z ? 2131749482 : 2131749469, null));
            }
            ny7Var.y0(ny7Var.o1);
            ny7VarArr[0].show();
        }
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            stb stbVar = this.H0;
            b61 b61Var = this.b2;
            Objects.requireNonNull(b61Var);
            byte b = 7;
            lm7 lm7Var = new lm7(b61Var, b);
            c41 j = j();
            bxa bxaVar = new bxa(this, b);
            HashMap hashMap = gy7.a;
            if (v1 == null || TextUtils.isEmpty(v1.slug)) {
                return;
            }
            TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
            cancelstargiftonchainsale.slug = v1.slug;
            gy7.r(context, i, cancelstargiftonchainsale, Boolean.valueOf(v1.fixed_sale), stbVar, lm7Var, j, new u85(v1, context, i, stbVar, gy7.j(v1), bxaVar));
        }
    }

    public final void T1(long j) {
        gk5 gk5Var = this.s3;
        if (gk5Var != null) {
            gk5Var.f(true);
            this.s3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S == null || mhc.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == ygc.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void U1(boolean z, k11 k11Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        jh jhVar = new jh((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.a0 = b;
        twoStepVerificationActivity.c0 = jhVar;
        twoStepVerificationActivity.b0 = n1();
        twoStepVerificationActivity.x0(new jya(this, runnable, k11Var, twoStepVerificationActivity));
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        c0b c0bVar;
        q0b q0bVar;
        TL_stars.StarGiftAttribute starGiftAttribute2;
        uu8 uu8Var;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = qf6.M0(2131750340, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = qf6.M0(2131750333, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = qf6.M0(2131750341, null);
            c = 0;
        }
        if (!this.H2 && ((c0bVar = this.G2) == null || !c0bVar.o)) {
            boolean[] zArr = new boolean[1];
            x51[] x51VarArr = new x51[1];
            Integer[] numArr = new Integer[1];
            String u1 = u1(starGiftAttribute.rarity, numArr);
            if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                q0bVar = this;
                starGiftAttribute2 = starGiftAttribute;
                uu8Var = new uu8((Object) q0bVar, (Object) zArr, (Object) starGiftAttribute2, (Object) x51VarArr, (byte) 26);
            } else {
                q0bVar = this;
                starGiftAttribute2 = starGiftAttribute;
                uu8Var = null;
            }
            x51VarArr[0] = (x51) ((bpb) q0bVar.Z1.f(M0, starGiftAttribute2.name, u1, uu8Var, numArr[0]).getChildAt(1)).getChildAt(0);
            return;
        }
        h0b h0bVar = new h0b(getContext(), this.H0, new gxa(this, b));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        epb epbVar = this.Z1;
        tableRow.addView(new dpb(epbVar, M0), layoutParams);
        tableRow.addView(new bpb(epbVar, h0bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        epbVar.addView(tableRow);
        c0b c0bVar2 = this.G2;
        if (c0bVar2 != null) {
            if (c == 0) {
                c0bVar2.d = h0bVar;
            }
            if (c == 1) {
                c0bVar2.c = h0bVar;
            }
            if (c == 2) {
                c0bVar2.b = h0bVar;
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
        gk5 gk5Var = this.s3;
        if (gk5Var != null) {
            gk5Var.f(true);
            this.s3 = null;
        }
        if (r2()) {
            return;
        }
        u87 u87Var = this.y2;
        if (u87Var != null && (message3 = u87Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    u87 u87Var2 = this.y2;
                    if (u87Var2 != null && (message2 = u87Var2.k) != null) {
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
                        j05 j05Var = new j05();
                        j05Var.a = qf6.M0(2131749852, null);
                        j05Var.c = true;
                        j05Var.d = max;
                        j05Var.e = new rg(this, currentTime, i2, max, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        l05 l05Var = new l05(context2, i4, false, ok0.a(i4).b(), null, j05Var, this.H0);
                        l05[] l05VarArr = {l05Var};
                        l05Var.show();
                        return;
                    }
                }
                u87 u87Var3 = this.y2;
                if (u87Var3 == null || (message = u87Var3.k) == null) {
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
                        j05 j05Var2 = new j05();
                        j05Var2.a = qf6.M0(2131749852, null);
                        j05Var2.c = true;
                        j05Var2.d = max;
                        j05Var2.e = new rg(this, currentTime2, i2, max, l05VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        l05 l05Var2 = new l05(context22, i42, false, ok0.a(i42).b(), null, j05Var2, this.H0);
                        l05[] l05VarArr2 = {l05Var2};
                        l05Var2.show();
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
        stb stbVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView, i3, stbVar, mode);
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
    public final void W1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, qic qicVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder U2;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(j));
            str = mhc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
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
        linearLayout.addView(new rza(getContext(), v1, chat), sye.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        uub.X(textView, wtb.j5, this.H0);
        textView.setTextSize(1, 16.0f);
        byte b = 2;
        if (spannableStringBuilder != null) {
            U2 = spannableStringBuilder;
        } else {
            U2 = pl.U2(j2 > 0 ? qf6.K("Gift2TransferPriceText", (int) j2, ',', n1(), vh3.s(j)) : qf6.a0(null, null, 2131749851, n1(), str));
        }
        textView.setText(U2);
        linearLayout.addView(textView, sye.t(-1, -2, 48, 24, 4, 24, 4));
        epb epbVar = new epb(getContext(), this.H0);
        U0(epbVar, c3b.i(v1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(epbVar, c3b.i(v1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(epbVar, c3b.i(v1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(v1.slug) && (v1.flags & 256) != 0) {
            bj0.h();
            epbVar.g(qf6.M0(2131749354, null), a10.i("~", bj0.f(v1.value_currency, bj0.h().g(v1.value_currency), v1.value_amount, true)), null, null);
        }
        linearLayout.addView(epbVar, sye.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? f5b.T0(qf6.a0(null, null, 2131749858, Integer.valueOf((int) j2))) : qf6.M0(2131749859, null), new u72(qicVar, b));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.Y0 = z;
        qdVar.show();
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            c3b.v(this.a, false).M(l1());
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
            c3b.v(this.a, false).M(l1());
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
                u2b u2bVar = this.x2;
                if (u2bVar != null) {
                    u2bVar.d();
                } else {
                    c3b.v(this.a, false).M(this.O1);
                }
                pl.e3(runnable);
                return;
            }
        }
        if (this.x2 == null) {
            c3b.v(this.a, false).M(l1());
        }
        this.H2 = true;
        this.w2 = null;
        this.v2 = false;
        u87 u87Var = new u87(this.a, message, false, false);
        u87Var.M5();
        g2(u87Var, this.x2);
        this.i3 = null;
        this.H2 = false;
        pl.e3(runnable);
    }

    public final void X1(long j, qic qicVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            u87 u87Var = this.y2;
            if (u87Var == null || (message = u87Var.k) == null) {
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
        W1(j, j2, null, true, qicVar);
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, rz4 rz4Var) {
        c41 j2;
        u2b u2bVar = this.x2;
        if (rz4Var != null) {
            cy0 cy0Var = rz4Var.c;
            pl.v1(cy0Var.findFocus());
            j2 = new c41(cy0Var, this.H0);
        } else {
            j2 = j();
        }
        byte b = 0;
        gy7.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new nxa(this, rz4Var, b), j2, new oxa(this, rz4Var, b), new pxa(u2bVar, tL_starGiftUnique, (byte) 0));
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
        gk5 gk5Var = this.s3;
        if (gk5Var != null) {
            gk5Var.f(true);
            this.s3 = null;
        }
        if (this.T2 != null || (p1 = p1()) == null) {
            return;
        }
        u87 u87Var = this.y2;
        long j4 = this.O1;
        if (u87Var != null) {
            TLRPC.MessageAction messageAction = u87Var.k.action;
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
            z4 = tL_messageActionStarGift.prepaid_upgrade ? vh3.n(tL_messageActionStarGift.from_id) != this.y2.a1() : tL_messageActionStarGift.upgrade_separate;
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
            textView.setText(qf6.M0(z3 ? 2131750351 : 2131750352, null));
        } else if (z2) {
            textView.setText(qf6.M0(2131750349, null));
        } else {
            textView.setText(qf6.M0(2131750350, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        ei2 ei2Var = this.n2;
        ei2Var.a(z5, false);
        if (this.i3 == null) {
            c3b.v(this.a, false).H(j2, new exa(this, (byte) 2));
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
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = ei2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = p1;
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ah7.s1(this.a).j1(j4);
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = vx0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new rya(this, (byte) 0));
    }

    public final boolean Z0() {
        TLRPC.Peer peer;
        if (p1() == null) {
            return false;
        }
        u87 u87Var = this.y2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (u87Var != null) {
            TLRPC.MessageAction messageAction = u87Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!u87Var.P3() || ((u87.B0(this.y2.k) > ygc.h(this.a).e() ? 1 : (u87.B0(this.y2.k) == ygc.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && B1(this.a, vh3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) ah7.s1(this.a).n4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.y2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                int g = ((int) ah7.s1(this.a).n4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
        u87 u87Var = this.y2;
        if (u87Var != null) {
            TLRPC.MessageAction messageAction = u87Var.k.action;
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
                c0b c0bVar = this.G2;
                m0b m0bVar = this.W1;
                if (c0bVar == null) {
                    c0bVar = new c0b(m0bVar);
                    this.G2 = c0bVar;
                }
                ArrayList arrayList = this.i3;
                m0b m0bVar2 = c0bVar.a;
                ArrayList arrayList2 = c0bVar.g;
                ArrayList arrayList3 = c0bVar.f;
                ArrayList arrayList4 = c0bVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((a0b) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = c3b.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    a0b a0bVar = new a0b(m0bVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (m0bVar2.isAttachedToWindow() && a0bVar.c) {
                        a0bVar.d.I();
                    }
                    arrayList4.add(a0bVar);
                }
                ArrayList j4 = c3b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new zza((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = c3b.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new b0b((TL_stars.starGiftAttributePattern) obj4));
                }
                m0bVar.setPreviewingAttributes(this.i3);
                long j6 = this.O1;
                if (z) {
                    z2 = true;
                    m0bVar.i(1, qf6.M0(2131750012, null), qf6.a0(null, null, 2131750013, vh3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    m0bVar.i(1, qf6.M0(2131749789, null), qf6.M0(2131749790, null), null);
                }
                b61 b61Var = this.b2;
                b61Var.setFilled(z2);
                b61Var.g(null, z2);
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
                        this.d2.setText(pl.G2(pl.P2("**" + qf6.M0(2131749808, null) + "**", -1, 0, new bxa(this, (byte) 4), null), false, pl.M(0.6666667f), pl.M(0.66f)));
                    }
                    w2();
                    no2[] no2VarArr = this.n3;
                    if (z) {
                        b61Var.i(f5b.U0(qf6.a0(null, null, 2131750017, Long.valueOf(j2)), 1.13f, no2VarArr), true, true);
                    } else {
                        b61Var.i(f5b.U0(qf6.a0(null, null, 2131749815, Long.valueOf(j2)), 1.13f, no2VarArr), true, true);
                    }
                } else {
                    b61Var.i(qf6.M0(2131751774, null), true, true);
                }
                b61Var.setOnClickListener(new zwa(this, (byte) 11));
                View view = this.l2;
                bc[] bcVarArr = this.k2;
                LinearLayout linearLayout = this.m2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    bc bcVar = bcVarArr[0];
                    String M03 = qf6.M0(2131749803, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = qf6.a0(null, null, 2131750016, vh3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = qf6.M0(2131749805, null);
                    }
                    bcVar.a(R.drawable.menu_feature_unique, M03, M0);
                    bc bcVar2 = bcVarArr[i];
                    String M04 = qf6.M0(2131749800, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = vh3.r(this.a, j6);
                        M02 = qf6.a0(null, null, 2131750015, objArr);
                    } else {
                        M02 = qf6.M0(2131749802, null);
                    }
                    bcVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    bcVarArr[b].a(R.drawable.menu_feature_tradable, qf6.M0(2131749797, null), z ? qf6.a0(null, null, 2131750014, vh3.r(this.a, j6)) : qf6.M0(2131749799, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    bcVarArr[0].a(R.drawable.menu_feature_unique, qf6.M0(2131749803, null), qf6.M0(2131749338, null));
                    bcVarArr[1].a(R.drawable.menu_feature_tradable, qf6.M0(2131749797, null), qf6.M0(2131749336, null));
                    bcVarArr[2].a(R.drawable.menu_wear, qf6.M0(2131749333, null), qf6.M0(2131749334, null));
                }
                pl.e3(new dxa(this, j2, b));
            }
        }
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null || v1.crafted || gy7.o(v1) || !B1(this.a, vh3.n(v1.owner_id))) {
            return false;
        }
        u87 u87Var = this.y2;
        if (u87Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                i = savedStarGift.can_craft_at;
            }
        }
        TLRPC.Message message = u87Var.k;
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
        j05 j05Var = new j05();
        j05Var.a = qf6.M0(2131749852, null);
        j05Var.b = true;
        j05Var.e = new pw9(this, r1, (byte) 10);
        Context context = getContext();
        int i = this.a;
        l05 l05Var = new l05(context, i, false, ok0.a(i).b(), null, j05Var, this.H0);
        l05[] l05VarArr = {l05Var};
        l05Var.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b1() {
        if (this.W2 == null && p1() != null) {
            u87 u87Var = this.y2;
            if (u87Var != null) {
                TLRPC.Message message = u87Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean P3 = u87Var.P3();
                            boolean z = u87.B0(this.y2.k) == ygc.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return B1(this.a, vh3.n(peer));
                            }
                            if (!P3 || z) {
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
        if (this.W2 == null && !C1(v1) && !z1(v1) && (!gy7.z(v1) || !A1(this.a, vh3.n(v1.owner_id)))) {
            return false;
        }
        tr trVar = ah7.s1(this.a).n4;
        if (trVar.w0.f) {
            return trVar.s.f || trVar.t.f || C1(v1);
        }
        return false;
    }

    public final SpannableStringBuilder c2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = vh3.q(ah7.s1(this.a).b2(vh3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return pl.P2(qf6.a0(null, null, 2131749993, a10.i("@", q)), -1, 0, new lxa(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void d1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = qf6.M0(2131750217, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131750218, null);
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            alertDialog$Builder.j(qf6.M0(2131747519, null), new nya(this, v1, (byte) 1));
        }
        op8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder d2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return c2(starGift.released_by);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.H3;
        m0b m0bVar = this.W1;
        if (i != i3) {
            if (i == es7.c4) {
                m0bVar.setInWallet(this.Z2 == null && this.W2 == null && s2(v1()));
                return;
            }
            return;
        }
        if (this.x2 == ((t2b) objArr[1])) {
            pza pzaVar = m0bVar.N;
            if (pzaVar == null || !pzaVar.i0) {
                x2();
            }
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        if (this.S2.c(4) && this.W1.N.i0) {
            return;
        }
        wi9 wi9Var = this.N2;
        if (wi9Var != null) {
            wi9Var.b();
            this.N2 = null;
        }
        c0b c0bVar = this.G2;
        if (c0bVar != null) {
            c0bVar.a();
        }
        super.dismiss();
    }

    public final void e1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, k11 k11Var, l05 l05Var) {
        TL_wallet.nftItem z2 = z2();
        TL_stars.TL_starGiftUnique v1 = v1();
        if (z2 == null || v1 == null || TextUtils.isEmpty(v1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.W2 != null;
        String n1 = n1();
        k11Var.d();
        yxa yxaVar = new yxa(this, j2, k11Var, j, v1, z2, l05Var, z, n1);
        if (stargiftdepositpayload != null) {
            yxaVar.a(stargiftdepositpayload);
            return;
        }
        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
        depositstargift.peer = ah7.s1(this.a).j1(j);
        depositstargift.slug = v1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new qc(b), new mv0((Object) this, (Object) k11Var, (Object) l05Var, (Object) yxaVar, (byte) 16));
    }

    public final void f1(long j, qic qicVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                u87 u87Var = this.y2;
                if (u87Var == null || (message = u87Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = vh3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.O1;
            }
            long j3 = n;
            if (j2 <= 0) {
                TL_stars.transferStarGift transferstargift = new TL_stars.transferStarGift();
                transferstargift.stargift = p1;
                transferstargift.to_id = ah7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new nt6(this, qicVar, j, j3, (byte) 2));
                return;
            }
            c3b v = c3b.v(this.a, false);
            if (!v.e) {
                v.o(new j69((Object) this, (Object) v, j, (Object) qicVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = p1;
            tL_inputInvoiceStarGiftTransfer.to_id = ah7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = vx0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new vd5(this, tL_inputInvoiceStarGiftTransfer, j, j3, qicVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g1() {
        TL_stars.InputSavedStarGift p1;
        long j;
        b61 b61Var = this.b2;
        if (b61Var.R || (p1 = p1()) == null) {
            return;
        }
        u87 u87Var = this.y2;
        String str = null;
        long j2 = 0;
        if (u87Var != null) {
            TLRPC.MessageAction messageAction = u87Var.k.action;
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
            b61Var.setLoading(true);
            int i = 0;
            Object[] objArr = 0;
            ei2 ei2Var = this.n2;
            if (j > 0) {
                TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                upgradestargift.keep_original_details = ei2Var.a.q;
                upgradestargift.stargift = p1;
                ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new zxa(this, p1, objArr == true ? 1 : 0));
                return;
            }
            c3b v = c3b.v(this.a, false);
            if (!v.e) {
                v.o(new kca((Object) this, (Object) v, (byte) 19));
                return;
            }
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = this.m3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = ei2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = p1;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ah7.s1(this.a).j1(this.O1);
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = this.m3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new eu0((Object) this, (Object) str, (Object) p1, j2, (byte) 5));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:320:0x037e, code lost:
    
        if (B1(r57.a, vh3.n(r6)) != false) goto L162;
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
        r4 = qf6.a0(null, null, 2131750116, r35);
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
    
        r4 = qf6.a0(null, null, 2131750094, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0405, code lost:
    
        if (r24 == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0407, code lost:
    
        r4 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x040c, code lost:
    
        r4 = qf6.K(r4, (int) r8, ',', r35);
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
    
        r4 = qf6.H(',', r4, (int) r8);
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
    /* JADX WARN: Type inference failed for: r14v5, types: [dpb[], no2[], x51[]] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g2(u87 u87Var, u2b u2bVar) {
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
        epb epbVar;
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
        c0b c0bVar;
        String str6;
        String str7;
        boolean z16;
        float f;
        String M04;
        oa6 oa6Var;
        int i5;
        int i6;
        TLObject b2;
        boolean z17;
        boolean z18;
        c0b c0bVar2;
        TL_stars.InputSavedStarGift p1;
        if (u87Var == null || u87Var.k == null) {
            return;
        }
        boolean z19 = false;
        this.v2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities5 = null;
        this.w2 = null;
        this.y2 = u87Var;
        this.x2 = u2bVar;
        this.V1.set(u87Var);
        long e = ygc.h(this.a).e();
        boolean z20 = u87.B0(u87Var.k) == e;
        TLRPC.MessageAction messageAction = u87Var.k.action;
        boolean z21 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        m0b m0bVar = this.W1;
        b61 b61Var = this.b2;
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
                        ah7 s1 = ah7.s1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        b2 = s1.b2(peer4 != null ? vh3.n(peer4) : u87Var.a1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z22 = tL_messageActionStarGiftUnique.refunded;
                    j2(tL_starGiftUnique, z22, b2, tL_messageActionStarGiftUnique.message);
                    z15 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift5 = tL_messageActionStarGiftUnique.gift;
                    boolean z23 = (tL_messageActionStarGiftUnique.upgrade ^ true) == u87Var.P3();
                    if (u87.B0(u87Var.k) == e) {
                        z23 = false;
                    }
                    if (!this.E2 && !this.F2 && this.y2 != null && (p1 = p1()) != null) {
                        this.E2 = true;
                        c3b.v(this.a, false).J(p1, new exa(this, b));
                    }
                    if (this.H2 || (c0bVar2 = this.G2) == null || !c0bVar2.o || (r5 = c0bVar2.l) == null) {
                        z17 = z23;
                        z18 = z22;
                    } else {
                        z17 = z23;
                        if (starGift5 != null) {
                            z18 = z22;
                        } else {
                            z18 = z22;
                        }
                        c0bVar2.a();
                        this.G2 = null;
                        m0bVar.b.setAlpha(1.0f);
                        m0bVar.c.setAlpha(0.0f);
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
                        b61Var.setFilled(z11);
                        b61Var.i(qf6.M0(2131749732, str4), false, z11);
                        b61Var.setOnClickListener(new zwa(this, (byte) 16));
                    }
                    if (starGift2 != null) {
                        str6 = null;
                        str7 = null;
                    } else {
                        str6 = starGift2.owner_address;
                        str7 = starGift2.gift_address;
                    }
                    z16 = starGift2 == null && starGift2.host_id != null;
                    oa6 oa6Var2 = this.Y1;
                    if (z13) {
                        f = 0.66f;
                        if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                            oa6Var2.setVisibility(0);
                            oa6Var2.setText(pl.G2(pl.P2(qf6.M0(2131750132, null), -1, 0, new lxa(this, str7, (byte) 2), null), true, pl.M(2.6666667f), pl.M(0.66f)));
                            uub.X(oa6Var2, wtb.q5, this.H0);
                        } else if (TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && z19 && !z7) {
                            oa6Var2.setVisibility(0);
                            if (z14) {
                                M04 = qf6.a0(null, null, (tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750038 : 2131750037, vh3.s(u87.B0(u87Var.k)));
                            } else {
                                M04 = qf6.M0((tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750131 : 2131750130, null);
                            }
                            oa6Var2.setText(M04);
                            uub.X(oa6Var2, wtb.q5, this.H0);
                        } else {
                            oa6Var2.setVisibility(8);
                        }
                    } else {
                        f = 0.66f;
                        oa6Var2.setVisibility(0);
                        oa6Var2.setText(qf6.M0(2131749995, null));
                        uub.X(oa6Var2, wtb.q7, this.H0);
                    }
                    oa6Var = this.a2;
                    if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                        oa6Var.setVisibility(0);
                        oa6Var.setText(pl.G2(pl.P2(qf6.M0(2131750132, null), -1, 0, new lxa(this, str7, (byte) 3), null), true, pl.M(2.6666667f), pl.M(f)));
                    } else if (z3 && !z13 && starGift2 != null && A1(this.a, l1()) && peer3 == null) {
                        oa6Var.setVisibility(0);
                        byte b3 = 12;
                        if (l1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z15) {
                                i5 = 0;
                                i6 = 2131750005;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i5 = 0;
                                spannableStringBuilder.setSpan(new no2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i6 = 2131750008;
                            }
                            spannableStringBuilder.append((CharSequence) pl.P2(qf6.M0(i6, null), -1, i5, new bxa(this, b3), null));
                            oa6Var.setText(pl.G2(spannableStringBuilder, true, pl.M(2.6666667f), pl.M(f)));
                        } else {
                            oa6Var.setText(pl.G2(pl.P2(qf6.M0(z15 ? 2131750204 : 2131750205, null), -1, 0, new bxa(this, b3), null), true, pl.M(2.6666667f), pl.M(f)));
                        }
                    } else {
                        oa6Var.setVisibility(8);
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
        if (!this.H2 && (c0bVar = this.G2) != null && c0bVar.o && c0bVar.l != null) {
            c0bVar.a();
            this.G2 = null;
            m0bVar.b.setVisibility(0);
            m0bVar.c.setVisibility(4);
        }
        boolean P3 = u87Var.P3();
        if (z20) {
            P3 = false;
        }
        TLRPC.Message message = u87Var.k;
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
        String s = vh3.s(j4);
        boolean v = mhc.v(ah7.s1(this.a).X1(Long.valueOf(j4)));
        boolean z31 = peer != null && vh3.n(peer) < 0;
        boolean D1 = D1(this.a, v1());
        q1();
        m0bVar.f(starGift, false, false, D1);
        m0bVar.setShowOptions(b1());
        if (z20) {
            if (i == 0 || starGift.title == null) {
                z7 = z20;
                z8 = P3;
                str5 = null;
                M03 = qf6.M0(2131749878, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = z20;
                sb.append(starGift.title);
                sb.append(" #");
                z8 = P3;
                M03 = x07.m(i, ',', sb);
                str5 = null;
            }
            this.M2 = M03;
            CharSequence charSequence4 = str5;
            if (!z) {
                if (z4) {
                    charSequence4 = pl.U2(qf6.M0(2131749935, str5));
                } else if (j > 0) {
                    charSequence4 = pl.U2(qf6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = pl.U2(qf6.M0(2131749942, null));
                }
            }
            m0bVar.i(0, M03, charSequence4, d2(starGift));
        } else {
            z7 = z20;
            z8 = P3;
            if (!z31 || this.v2) {
                if ((z8 || z4) && j2 > 0) {
                    String M05 = qf6.M0(z8 ? 2131749875 : 2131749879, null);
                    this.M2 = M05;
                    if (z) {
                        a0 = null;
                    } else if (z8) {
                        tL_textWithEntities2 = tL_textWithEntities;
                        a0 = qf6.a0(null, null, 2131750100, s);
                        m0bVar.i(0, M05, a0, d2(starGift));
                        tL_textWithEntities3 = tL_textWithEntities2;
                        z9 = z6;
                        starGift2 = starGift;
                    } else {
                        a0 = qf6.M0(2131750099, null);
                    }
                    tL_textWithEntities2 = tL_textWithEntities;
                    m0bVar.i(0, M05, a0, d2(starGift));
                    tL_textWithEntities3 = tL_textWithEntities2;
                    z9 = z6;
                    starGift2 = starGift;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities7 = tL_textWithEntities;
                    if (i == 0 || starGift.title == null) {
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = qf6.M0(z8 ? 2131749875 : 2131749879, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift.title);
                        sb2.append(" #");
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = x07.m(i, ',', sb2);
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
                            u87 u87Var2 = this.y2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (u87Var2 != null) {
                                TLRPC.MessageAction messageAction3 = u87Var2.k.action;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z32 = tL_messageActionStarGift2.peer != null;
                                    u87Var2.P3();
                                    u87.B0(this.y2.k);
                                    ygc.h(this.a).e();
                                    z9 = z10;
                                    int g = ((int) ah7.s1(this.a).n4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.y2.k.date);
                                    if (z32) {
                                        TLRPC.Peer peer9 = tL_messageActionStarGift2.peer;
                                        if (peer9 != null) {
                                            tL_textWithEntities3 = tL_textWithEntities7;
                                        }
                                        tL_textWithEntities3 = tL_textWithEntities7;
                                        if (z8) {
                                            str2 = null;
                                            str3 = qf6.M0(!z9 ? z31 ? 2131750124 : 2131750129 : z31 ? 2131750123 : 2131750128, null);
                                            SpannableStringBuilder U2 = pl.U2(str3);
                                            if (v) {
                                            }
                                            starGift2 = starGift3;
                                            c = 1;
                                            charSequence = "";
                                            CharSequence[] charSequenceArr = new CharSequence[3];
                                            i2 = 0;
                                            charSequenceArr[0] = U2;
                                            charSequenceArr[c] = " ";
                                            charSequenceArr[2] = charSequence;
                                            concat = TextUtils.concat(charSequenceArr);
                                        } else {
                                            String str8 = null;
                                            str3 = qf6.a0(null, null, (!z4 || j2 <= 0) ? 2131750117 : 2131750116, s);
                                            str2 = str8;
                                            SpannableStringBuilder U22 = pl.U2(str3);
                                            if (v && Z0()) {
                                                starGift2 = starGift3;
                                                c = 1;
                                                charSequence = pl.F2(pl.R2(qf6.M0(2131750061, str2).replace(' ', (char) 160), new bxa(this, (byte) 8)), true);
                                            } else {
                                                starGift2 = starGift3;
                                                c = 1;
                                                charSequence = "";
                                            }
                                            CharSequence[] charSequenceArr2 = new CharSequence[3];
                                            i2 = 0;
                                            charSequenceArr2[0] = U22;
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
                                    int g2 = ((int) ah7.s1(this.a).n4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
                    m0bVar.i(i2, M0, concat, d2(starGift2));
                }
                epbVar = this.Z1;
                epbVar.removeAllViews();
                long n = peer2 == null ? vh3.n(peer2) : z8 ? e : j4;
                if (peer == null) {
                    j4 = vh3.n(peer);
                } else if (!z8) {
                    j4 = e;
                }
                TLRPC.User X1 = ah7.s1(this.a).X1(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = vh3.n(peer3);
                    this.Z1.n(qf6.M0(2131749874, null), this.a, n2, new dxa(this, n2, (byte) 4), null, z31 ? null : new dxa(this, n2, (byte) 6));
                } else {
                    if (n != e || z5 || z31) {
                        this.Z1.n(qf6.M0(2131750144, null), this.a, n, new dxa(this, n, (byte) 7), (n == e || n == 2666000 || mhc.z(X1) || v || z31) ? null : qf6.M0(2131750235, null), z31 ? null : new dxa(this, n, (byte) 8));
                    }
                    if (j4 != e || z31) {
                        this.Z1.n(qf6.M0(2131749874, null), this.a, j4, new dxa(this, j4, (byte) 9), null, z31 ? null : new dxa(this, j4, (byte) 10));
                    }
                }
                epbVar.h(i7, qf6.M0(2131744600, null));
                byte b5 = 14;
                if (starGift2.stars > 0) {
                    String M06 = qf6.M0(2131749785, null);
                    String concat2 = "⭐️ ".concat(qf6.E(starGift2.stars + j2, ','));
                    if (!Z0() || z) {
                        r14 = 0;
                        charSequence3 = "";
                    } else {
                        r14 = 0;
                        charSequence3 = y51.b(qf6.H(',', "Gift2ButtonSell", (int) j), new bxa(this, b5), this.H0, null);
                    }
                    epbVar.g(M06, f5b.b1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r14), r14, r14);
                }
                if (starGift2.limited && !z) {
                    f5b.C0(epbVar, this.a, starGift2, this.H0);
                }
                tL_textWithEntities4 = tL_textWithEntities3;
                if (tL_textWithEntities3 != null && !TextUtils.isEmpty(tL_textWithEntities4.text) && !z) {
                    epbVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
                }
                if (z8 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    no2 no2Var = this.U2;
                    if (no2Var == null) {
                        i4 = 0;
                        no2Var = new no2(0, new n0b(b61Var, wtb.v0(wtb.Fi, this.H0)));
                        this.U2 = no2Var;
                    } else {
                        i4 = 0;
                    }
                    spannableStringBuilder2.setSpan(no2Var, i4, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M02 = qf6.M0(2131749813, null);
                    } else {
                        charSequence2 = null;
                        M02 = qf6.M0(2131749812, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M02);
                    b61Var.setFilled(true);
                    b61Var.i(spannableStringBuilder2, !this.V2, true);
                    b61Var.g(charSequence2, !this.V2);
                    b61Var.setOnClickListener(new zwa(this, (byte) 18));
                } else {
                    if (this.i2 || this.Q1 == null || this.x2 == null || r1() < 0 || this.x2.b(r1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str4 = null;
                            z11 = true;
                            b61Var.setFilled(true);
                            b61Var.i(qf6.M0(2131747545, null), !this.V2, true);
                            b61Var.g(null, !this.V2);
                            b61Var.setOnClickListener(new zwa(this, (byte) 15));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            no2 no2Var2 = this.U2;
                            if (no2Var2 == null) {
                                i3 = 0;
                                no2Var2 = new no2(0, new n0b(b61Var, wtb.v0(wtb.Fi, this.H0)));
                                this.U2 = no2Var2;
                            } else {
                                i3 = 0;
                            }
                            z11 = true;
                            spannableStringBuilder3.setSpan(no2Var2, i3, 1, 33);
                            str4 = null;
                            spannableStringBuilder3.append((CharSequence) qf6.M0(2131750142, null));
                            b61Var.setFilled(true);
                            b61Var.i(spannableStringBuilder3, !this.V2, true);
                            b61Var.g(null, !this.V2);
                            b61Var.setOnClickListener(new zwa(this, b5));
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
                        oa6 oa6Var22 = this.Y1;
                        if (z13) {
                        }
                        oa6Var = this.a2;
                        if (z16) {
                        }
                        if (z3) {
                        }
                        oa6Var.setVisibility(8);
                        if (this.V2) {
                        }
                        this.k1.setTitle(this.M2);
                        x2();
                    }
                    b61Var.setFilled(false);
                    int b6 = this.x2.b(r1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) qf6.M0(2131749793, null));
                    Object obj = this.x2.get(b6);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift4 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift4.getDocument()) == null) {
                        z12 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z12 = true;
                        spannableStringBuilder4.setSpan(new pm(document, b61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    b61Var.i(spannableStringBuilder4, this.V2 ^ z12, z12);
                    b61Var.g(null, this.V2 ^ z12);
                    b61Var.setOnClickListener(new axa(this, b6, b4));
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
                oa6 oa6Var222 = this.Y1;
                if (z13) {
                }
                oa6Var = this.a2;
                if (z16) {
                }
                if (z3) {
                }
                oa6Var.setVisibility(8);
                if (this.V2) {
                }
                this.k1.setTitle(this.M2);
                x2();
            }
            m0bVar.i(0, qf6.M0(2131749880, null), null, d2(starGift));
        }
        z9 = z6;
        starGift2 = starGift;
        tL_textWithEntities3 = tL_textWithEntities;
        epbVar = this.Z1;
        epbVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User X12 = ah7.s1(this.a).X1(Long.valueOf(n));
        if (peer3 == null) {
        }
        epbVar.h(i7, qf6.M0(2131744600, null));
        byte b52 = 14;
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            f5b.C0(epbVar, this.a, starGift2, this.H0);
        }
        tL_textWithEntities4 = tL_textWithEntities3;
        if (tL_textWithEntities3 != null) {
            epbVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
        }
        if (z8) {
        }
        if (this.i2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str4 = null;
        z11 = true;
        b61Var.setFilled(true);
        b61Var.i(qf6.M0(2131747545, null), !this.V2, true);
        b61Var.g(null, !this.V2);
        b61Var.setOnClickListener(new zwa(this, (byte) 15));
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
        oa6 oa6Var2222 = this.Y1;
        if (z13) {
        }
        oa6Var = this.a2;
        if (z16) {
        }
        if (z3) {
        }
        oa6Var.setVisibility(8);
        if (this.V2) {
        }
        this.k1.setTitle(this.M2);
        x2();
    }

    public final void h2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, u2b u2bVar) {
        float f;
        c0b c0bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.z2 = str;
        this.A2 = tL_starGiftUnique;
        this.x2 = u2bVar;
        byte b = 1;
        byte b2 = 0;
        this.B2 = (this.Z2 != null || tL_starGiftUnique.resell_amount == null || A1(this.a, vh3.n(tL_starGiftUnique.owner_id)) || y1(this.a, tL_starGiftUnique) || C1(tL_starGiftUnique)) ? false : true;
        if (!this.H2 && (c0bVar = this.G2) != null && c0bVar.o && (tL_starGiftUnique2 = c0bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            c0bVar.a();
            this.G2 = null;
            m0b m0bVar = this.W1;
            m0bVar.b.setAlpha(1.0f);
            m0bVar.c.setAlpha(0.0f);
        }
        this.V1.b(this.a, this.w2);
        j2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.Z2;
        oa6 oa6Var = this.Y1;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            oa6Var.setVisibility(8);
        } else {
            f = 0.66f;
            oa6Var.setText(pl.G2(pl.P2(qf6.M0(2131750132, null), -1, 0, new lxa(this, str3, b2), null), true, pl.M(2.6666667f), pl.M(0.66f)));
            oa6Var.setVisibility(0);
            uub.X(oa6Var, wtb.q5, this.H0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.Z2;
        oa6 oa6Var2 = this.a2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            oa6Var2.setVisibility(8);
        } else {
            oa6Var2.setText(pl.G2(pl.P2(qf6.M0(2131750132, null), -1, 0, new lxa(this, str3, b), null), true, pl.M(2.6666667f), pl.M(f)));
            oa6Var2.setVisibility(0);
        }
        y2();
        if (this.B2) {
            k2(tL_starGiftUnique);
            this.b2.setOnClickListener(new zwa(this, (byte) 12));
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
    /* JADX WARN: Type inference failed for: r12v26, types: [dpb[], no2[], x51[]] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v53, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r13v56 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, epb] */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r34v0, types: [ly0, mz0, q0b] */
    /* JADX WARN: Type inference failed for: r6v15, types: [android.view.View, b61] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i2(TL_stars.SavedStarGift savedStarGift, u2b u2bVar) {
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
        c0b c0bVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.O1;
        this.v2 = A1(i6, j2);
        this.w2 = savedStarGift;
        this.x2 = u2bVar;
        this.y2 = null;
        boolean z6 = this.H2;
        m0b m0bVar = this.W1;
        if (!z6 && (c0bVar = this.G2) != null && c0bVar.o && c0bVar.l != null) {
            c0bVar.a();
            this.G2 = null;
            m0bVar.b.setVisibility(0);
            m0bVar.c.setVisibility(4);
        }
        this.V1.b(this.a, savedStarGift);
        String s = vh3.s(j2);
        long n = vh3.n(savedStarGift.from_id);
        boolean v = mhc.v(ah7.s1(this.a).X1(Long.valueOf(n)));
        int g = ((int) ah7.s1(this.a).n4.F3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = ygc.h(this.a).e();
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
            j2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? ah7.s1(this.a).b2(vh3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.v2 && e == n && i7 >= 0;
            boolean D1 = D1(this.a, v1());
            q1();
            m0bVar.f(starGift5, false, false, D1);
            m0bVar.setShowOptions(b1());
            ?? r2 = this.Z1;
            r2.removeAllViews();
            ?? r33 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = qf6.M0(2131749878, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = x07.m(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.M2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = pl.U2(qf6.M0(2131749935, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? pl.U2(qf6.H(',', "Gift2SelfInfoConvert", (int) j3)) : pl.U2(qf6.M0(2131749942, null));
                    }
                }
                m0bVar.i(0, M03, charSequence3, d2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.v2) {
                    boolean z10 = this.v2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = qf6.M0(z10 ? 2131749879 : 2131749880, null);
                            this.M2 = M04;
                            m0bVar.i(0, M04, z8 ? null : this.v2 ? qf6.M0(2131750099, null) : null, d2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.Z1.n(qf6.M0(2131750144, null), this.a, n, new dxa(this, n, (byte) 11), (n != j || n == 2666000 || v || mhc.z(ah7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : qf6.M0(2131750235, null), new dxa(this, n, (byte) 12));
                            }
                            r2.g(qf6.M0(2131744600, null), qf6.a0(null, null, 2131742324, qf6.D0().r0().format(new Date(savedStarGift.date * 1000)), qf6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = qf6.M0(2131749785, null);
                            String concat = "⭐️ ".concat(qf6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (Z0() || z8) {
                                r12 = 0;
                                spannableString = r33;
                            } else {
                                r12 = 0;
                                spannableString = y51.b(qf6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new bxa(this, (byte) 14), this.H0, null);
                            }
                            r2.g(M05, f5b.b1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r12), r12, r12);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                f5b.C0(r2, this.a, starGift2, this.H0);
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
                                no2 no2Var = this.U2;
                                if (no2Var == null) {
                                    i5 = 0;
                                    no2Var = new no2(0, new n0b(r6, wtb.v0(wtb.Fi, this.H0)));
                                    this.U2 = no2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(no2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = qf6.M0(2131749813, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = qf6.M0(2131749812, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r6.setFilled(true);
                                r6.i(spannableStringBuilder2, !this.V2, true);
                                r6.g(charSequence2, !this.V2);
                                r6.setOnClickListener(new zwa(this, (byte) 29));
                            } else if (!this.i2 && z2 && this.Q1 != null && this.x2 != null && r1() >= 0 && this.x2.b(r1()) >= 0) {
                                r6.setFilled(false);
                                int b2 = this.x2.b(r1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) qf6.M0(2131749793, null));
                                Object obj = this.x2.get(b2);
                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new pm(document, r6.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r6.i(spannableStringBuilder3, this.V2 ^ z3, z3);
                                r6.g(null, this.V2 ^ z3);
                                r6.setOnClickListener(new axa(this, b2, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r6.setFilled(true);
                                r6.i(qf6.M0(2131747545, null), !this.V2, true);
                                r6.g(null, !this.V2);
                                r6.setOnClickListener(new sya(this, (byte) 1));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                no2 no2Var2 = this.U2;
                                if (no2Var2 == null) {
                                    i4 = 0;
                                    no2Var2 = new no2(0, new n0b(r6, wtb.v0(wtb.Fi, this.H0)));
                                    this.U2 = no2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(no2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) qf6.M0(2131750142, null));
                                r6.setFilled(true);
                                r6.i(spannableStringBuilder4, !this.V2, true);
                                r6.g(null, !this.V2);
                                r6.setOnClickListener(new sya(this, (byte) 0));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = qf6.M0(z10 ? 2131749879 : 2131749880, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = x07.m(savedStarGift.gift_num, ',', sb2);
                    }
                    this.M2 = M0;
                    if (z8 || !this.v2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && Z0()) {
                            if (this.v2) {
                                a0 = qf6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = qf6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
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
                            a0 = qf6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = qf6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750117 : 2131750116, s);
                        }
                        SpannableStringBuilder U2 = pl.U2(a0);
                        if (v || !Z0()) {
                            z = true;
                            b = 2;
                            spannableStringBuilder = r33;
                        } else {
                            b = 2;
                            z = true;
                            spannableStringBuilder = pl.F2(pl.R2(qf6.M0(2131750061, str).replace(' ', (char) 160), new mya(this, b)), true);
                        }
                        boolean z11 = z;
                        byte b3 = b;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = U2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[b3] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    m0bVar.i(i2, M0, charSequence, d2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.Z1.n(qf6.M0(2131750144, null), this.a, n, new dxa(this, n, (byte) 11), (n != j || n == 2666000 || v || mhc.z(ah7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : qf6.M0(2131750235, null), new dxa(this, n, (byte) 12));
                    r2.g(qf6.M0(2131744600, null), qf6.a0(null, null, 2131742324, qf6.D0().r0().format(new Date(savedStarGift.date * 1000)), qf6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = qf6.M0(2131749785, null);
                    String concat2 = "⭐️ ".concat(qf6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (Z0()) {
                    }
                    r12 = 0;
                    spannableString = r33;
                    r2.g(M052, f5b.b1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r12), r12, r12);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        f5b.C0(r2, this.a, starGift2, this.H0);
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
                    r6.i(qf6.M0(2131747545, null), !this.V2, true);
                    r6.g(null, !this.V2);
                    r6.setOnClickListener(new sya(this, (byte) 1));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = qf6.M0(2131749880, null);
                    this.M2 = M06;
                    m0bVar.i(0, M06, null, c2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.Z1.n(qf6.M0(2131750144, null), this.a, n, new dxa(this, n, (byte) 11), (n != j || n == 2666000 || v || mhc.z(ah7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : qf6.M0(2131750235, null), new dxa(this, n, (byte) 12));
            r2.g(qf6.M0(2131744600, null), qf6.a0(null, null, 2131742324, qf6.D0().r0().format(new Date(savedStarGift.date * 1000)), qf6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = qf6.M0(2131749785, null);
            String concat22 = "⭐️ ".concat(qf6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (Z0()) {
            }
            r12 = 0;
            spannableString = r33;
            r2.g(M0522, f5b.b1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r12), r12, r12);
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
            r6.i(qf6.M0(2131747545, null), !this.V2, true);
            r6.g(null, !this.V2);
            r6.setOnClickListener(new sya(this, (byte) 1));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b4 = 8;
        oa6 oa6Var = this.Y1;
        if (z12) {
            oa6Var.setVisibility(0);
            oa6Var.setText(qf6.M0(2131749995, null));
            f = 0.66f;
            uub.X(oa6Var, wtb.q7, this.H0);
            f2 = 2.6666667f;
        } else {
            f = 0.66f;
            if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                f2 = 2.6666667f;
                if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.v2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                    oa6Var.setVisibility(0);
                    oa6Var.setText(qf6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750131 : 2131750130, null));
                    uub.X(oa6Var, wtb.q5, this.H0);
                } else {
                    oa6Var.setVisibility(8);
                }
            } else {
                f2 = 2.6666667f;
                oa6Var.setText(pl.G2(pl.P2(qf6.M0(2131750132, null), -1, 0, new lxa(this, str3, (byte) 7), null), true, pl.M(2.6666667f), pl.M(0.66f)));
                oa6Var.setVisibility(0);
                uub.X(oa6Var, wtb.q5, this.H0);
            }
        }
        oa6 oa6Var2 = this.a2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r13 = 0;
            oa6Var2.setText(pl.G2(pl.P2(qf6.M0(2131750132, null), -1, 0, new lxa(this, str3, b4), null), true, pl.M(f2), pl.M(f)));
            oa6Var2.setVisibility(0);
        } else if (this.v2 && A1(this.a, j2)) {
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new no2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) pl.P2(qf6.M0(!savedStarGift.unsaved ? 2131750005 : 2131750008, null), -1, 0, new bxa(this, (byte) 12), null));
                oa6Var2.setText(pl.G2(spannableStringBuilder5, true, pl.M(f2), pl.M(f)));
                z5 = false;
            } else {
                z5 = false;
                oa6Var2.setText(pl.G2(pl.P2(qf6.M0(!savedStarGift.unsaved ? 2131750204 : 2131750205, null), -1, 0, new bxa(this, (byte) 12), null), true, pl.M(f2), pl.M(f)));
            }
            oa6Var2.setVisibility(z5 ? 1 : 0);
            r13 = z5;
        } else {
            r13 = 0;
            oa6Var2.setVisibility(8);
        }
        if (this.V2) {
            u2(r13, r13, null);
            this.i1.m0(1);
            this.V2 = r13;
        }
        this.k1.setTitle(this.M2);
        x2();
    }

    @Override // ly0, yg0
    public c41 j() {
        return new c41(this.g2, this.H0);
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
    /* JADX WARN: Type inference failed for: r10v8, types: [dpb[], java.lang.String, x51[]] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [dpb[], java.lang.String, x51[]] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [dpb[], java.lang.String, x51[]] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v54, types: [dpb[], java.lang.String, x51[]] */
    /* JADX WARN: Type inference failed for: r11v56, types: [dpb[], java.lang.String, x51[]] */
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
        m0b m0bVar;
        Class cls;
        Class cls2;
        Class cls3;
        c0b c0bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        c0b c0bVar2;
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
        u87 u87Var;
        byte b2;
        String str;
        final byte b3;
        int i5;
        TL_wallet.nftItem nftitem;
        String str2;
        TL_wallet.nftItem nftitem2;
        String str3;
        dzc dzcVar;
        c0b c0bVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = vh3.n(tL_starGiftUnique.owner_id);
        long n2 = vh3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.M2 = x07.m(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.H2;
        m0b m0bVar2 = this.W1;
        if (!z4 && (c0bVar3 = this.G2) != null && c0bVar3.o && (tL_starGiftUnique3 = c0bVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            c0bVar3.a();
            this.G2 = null;
            m0bVar2.b.setAlpha(1.0f);
            m0bVar2.c.setAlpha(0.0f);
        } else if (z4 && this.G2 == null) {
            this.G2 = new c0b(m0bVar2);
        }
        boolean z5 = this.Z2 == null;
        m0bVar2.setInWallet(z5 && this.W2 == null && s2(tL_starGiftUnique));
        TextPaint textPaint = m0bVar2.H;
        boolean z6 = z5 && B1(this.a, n);
        boolean z7 = z5 && B1(this.a, n2);
        boolean D1 = D1(this.a, v1());
        q1();
        m0bVar2.f(tL_starGiftUnique, z6, z7, D1);
        m0bVar2.setShowOptions(false);
        byte b4 = 5;
        byte b5 = 4;
        byte b6 = 6;
        byte b7 = 3;
        if (this.W2 != null) {
            if (this.Y2 != null) {
                m0bVar2.j(new sya(this, (byte) 3), this.X2 == null ? null : new zwa(this, b7), new zwa(this, b5), true);
                iwc iwcVar = this.Y2;
                ezc ezcVar = iwcVar.b.p0;
                m0bVar2.setWalletCard((ezcVar == null || (nftitem2 = iwcVar.a) == null || (str3 = nftitem2.address) == null || (dzcVar = (dzc) ezcVar.f.get(str3)) == null || !dzcVar.b()) ? false : true);
            } else {
                m0bVar2.j(new zwa(this, b4), this.X2 == null ? null : new zwa(this, b6), new zwa(this, (byte) 7), tL_starGiftUnique.host_id != null);
            }
            hwc hwcVar = this.X2;
            if (hwcVar != null) {
                i5 = ((e) hwcVar.c).currentAccount;
                boolean G = ezc.G(i5, hwcVar.a.slug);
                hwc hwcVar2 = this.X2;
                ezc ezcVar2 = hwcVar2.c.p0;
                boolean z8 = (ezcVar2 == null || (nftitem = hwcVar2.b) == null || (str2 = nftitem.address) == null || !str2.equals(ezcVar2.Q0)) ? false : true;
                fu fuVar = m0bVar2.K;
                fuVar.e(R.drawable.filled_card_color, qf6.M0(z8 ? 2131742736 : 2131742742, null), false);
                fuVar.setAlpha((G || z8) ? 1.0f : 0.5f);
            }
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(qf6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new al((byte) 2, es7.T2, false), length, spannableStringBuilder.length(), 33);
        TL_wallet.walletTransaction wallettransaction = this.Z2;
        if (wallettransaction == null || hy7.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.Z2;
            if (wallettransaction2 != null) {
                M0 = qf6.M0(wallettransaction2.incoming ? 2131742708 : 2131742707, null);
            } else {
                if (tLObject != null) {
                    b = 1;
                    charSequence2 = pl.U2(qf6.a0(null, null, 2131743520, vh3.t(tLObject)));
                } else {
                    b = 1;
                    if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                        charSequence = null;
                        if (tL_textWithEntities != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                            u87.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                            spannable = u87.C5(tx3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                        }
                        m0bVar2.h(0, spannableStringBuilder, charSequence, c2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.d3 = null;
                        epb epbVar = this.Z1;
                        epbVar.removeAllViews();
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
                                    T0(epbVar, qf6.M0(2131750133, null), str5, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: cxa
                                        public final /* synthetic */ q0b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b8 = b3;
                                            String str6 = str5;
                                            q0b q0bVar = this.b;
                                            switch (b8) {
                                                case 0:
                                                    pl.g(str6);
                                                    q0bVar.j().Q(R.raw.copy, 36, qf6.M0(2131742836, null)).k(false);
                                                    break;
                                                case 1:
                                                    pl.g(str6);
                                                    q0bVar.j().Q(R.raw.copy, 36, qf6.M0(2131742836, null)).k(false);
                                                    break;
                                                default:
                                                    pl.g(str6);
                                                    q0bVar.j().Q(R.raw.copy, 36, qf6.M0(2131742836, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (n2 != 0) {
                                    b2 = b3;
                                    this.d3 = ((bpb) this.Z1.p(qf6.M0(2131750134, str), this.a, n2, new dxa(this, n2, b3)).getChildAt(b)).getChildAt(b2);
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
                                    T0(epbVar, qf6.M0(2131750036, null), str6, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: cxa
                                        public final /* synthetic */ q0b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b8 = b;
                                            String str62 = str6;
                                            q0b q0bVar = this.b;
                                            switch (b8) {
                                                case 0:
                                                    pl.g(str62);
                                                    q0bVar.j().Q(R.raw.copy, 36, qf6.M0(2131742836, null)).k(false);
                                                    break;
                                                case 1:
                                                    pl.g(str62);
                                                    q0bVar.j().Q(R.raw.copy, 36, qf6.M0(2131742836, null)).k(false);
                                                    break;
                                                default:
                                                    pl.g(str62);
                                                    q0bVar.j().Q(R.raw.copy, 36, qf6.M0(2131742836, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                } else if (n != 0) {
                                    r10 = 0;
                                    r14 = 0;
                                    i = 33;
                                    byte b8 = b;
                                    this.d3 = ((bpb) this.Z1.p(qf6.M0(2131750036, null), this.a, n, new dxa(this, n, b)).getChildAt(b8 == true ? 1 : 0)).getChildAt(0);
                                    r12 = b8;
                                } else if (tL_starGiftUnique.owner_name != null) {
                                    epbVar.g(qf6.M0(2131750036, null), tL_starGiftUnique.owner_name, null, null);
                                }
                                r14 = b2;
                                r10 = str;
                                r12 = b;
                                i = 33;
                            }
                        }
                        V0(c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        V0(c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        V0(c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        if (!z) {
                            if (this.y2 == null) {
                                ?? r113 = r10;
                                epbVar.g(qf6.M0(2131750004, r113), qf6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(qf6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r113, r113);
                            } else if (this.D2) {
                                ?? r114 = r10;
                                epbVar.g(qf6.M0(2131750004, r114), qf6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(qf6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r114, r114);
                            } else {
                                TextView textView = (TextView) ((bpb) epbVar.g(qf6.M0(2131750004, r10), "", r10, r10).getChildAt(r12)).getChildAt(r14);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                ze6 ze6Var = new ze6(textView, pl.M(90.0f), r14, this.H0);
                                int i6 = wtb.G6;
                                ze6Var.a(wtb.p1(0.21f, wtb.v0(i6, this.H0)), wtb.p1(0.08f, wtb.v0(i6, this.H0)));
                                spannableStringBuilder3.setSpan(ze6Var, r14, r12, i);
                                textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                if (!this.C2 && !this.D2 && (u87Var = this.y2) != null) {
                                    this.C2 = r12;
                                    int f1 = u87Var.f1();
                                    TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                    tL_messages_getMessages.id.add(Integer.valueOf(f1));
                                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new k32(this, f1, (byte) 5));
                                }
                            }
                            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                                bj0.h();
                                this.Z1.f(qf6.M0(2131749354, null), a10.i("~", bj0.f(tL_starGiftUnique.value_currency, bj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r12)), qf6.M0(2131749353, null), new jya((Object) this, (Object) tL_starGiftUnique, (Object) bj0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency), (byte) 3), null);
                            }
                        }
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails != null) {
                            if ((stargiftattributeoriginaldetails.flags & r12) != 0) {
                                long n3 = vh3.n(stargiftattributeoriginaldetails.sender_id);
                                SpannableString spannableString = new SpannableString(vh3.k(ygc.t0, n3));
                                spannableString.setSpan(new xya(this, n3), r14, spannableString.length(), i);
                                obj = spannableString;
                            } else {
                                obj = null;
                            }
                            long n4 = vh3.n(stargiftattributeoriginaldetails.recipient_id);
                            f = 14.0f;
                            SpannableString spannableString2 = new SpannableString(vh3.k(ygc.t0, n4));
                            spannableString2.setSpan(new yya(this, n4), r14, spannableString2.length(), i);
                            if (stargiftattributeoriginaldetails.message != null) {
                                TextPaint textPaint2 = new TextPaint((int) r12);
                                textPaint2.setTextSize(pl.M(14.0f));
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                u87.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                obj2 = u87.C5(tx3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), r14, null, r14), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), r14);
                            } else {
                                obj2 = null;
                            }
                            boolean z9 = r12;
                            Object replaceAll = qf6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                            if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                if (obj == null) {
                                    i4 = r14;
                                    if (obj2 == null) {
                                        Object[] objArr = new Object[2];
                                        objArr[i4] = spannableString2;
                                        objArr[z9 ? 1 : 0] = replaceAll;
                                        V = qf6.V(null, null, 2131750337, objArr);
                                    } else {
                                        Object[] objArr2 = new Object[3];
                                        objArr2[i4] = spannableString2;
                                        objArr2[z9 ? 1 : 0] = replaceAll;
                                        objArr2[2] = obj2;
                                        V = qf6.V(null, null, 2131750336, objArr2);
                                    }
                                } else if (obj2 == null) {
                                    Object[] objArr3 = new Object[3];
                                    objArr3[r14] = obj;
                                    objArr3[z9 ? 1 : 0] = spannableString2;
                                    objArr3[2] = replaceAll;
                                    V = qf6.V(null, null, 2131750339, objArr3);
                                } else {
                                    i4 = r14;
                                    Object[] objArr4 = new Object[4];
                                    objArr4[i4] = obj;
                                    objArr4[z9 ? 1 : 0] = spannableString2;
                                    objArr4[2] = replaceAll;
                                    objArr4[3] = obj2;
                                    V = qf6.V(null, null, 2131750338, objArr4);
                                }
                                if (A1(this.a, vh3.n(tL_starGiftUnique.owner_id))) {
                                    TL_stars.SavedStarGift savedStarGift = this.w2;
                                    if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                        u87 u87Var2 = this.y2;
                                        if (u87Var2 != null && (message = u87Var2.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                            }
                                        }
                                    }
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
                                    linearLayout.setOrientation(i4);
                                    lva lvaVar = new lva(getContext());
                                    uub.X(lvaVar, wtb.G6, this.H0);
                                    uub.G(lvaVar, wtb.Xc, this.H0);
                                    lvaVar.setTextSize(z9 ? 1 : 0, 12.0f);
                                    lvaVar.setGravity(3);
                                    lvaVar.setText(V);
                                    linearLayout.addView(lvaVar, sye.p(-1, -2, 1.0f, 19));
                                    ImageView imageView = new ImageView(getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    int i7 = wtb.Fi;
                                    fg0 Y = wtb.Y(wtb.p1(0.1f, wtb.v0(i7, this.H0)), 6, 6);
                                    qub K = uub.K(0.1f, i7);
                                    stb stbVar = this.H0;
                                    imageView.setBackground(Y);
                                    uub.j(imageView, Y, null, K, stbVar);
                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                    uub.s(imageView, i7, this.H0, PorterDuff.Mode.SRC_IN);
                                    d5f.a(imageView);
                                    imageView.setOnClickListener(new w29(this, V, (byte) 20));
                                    linearLayout.addView(imageView, sye.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                    TableRow tableRow = new TableRow(getContext());
                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                    layoutParams.span = 2;
                                    tableRow.addView(new cpb(epbVar, linearLayout, true), layoutParams);
                                    epbVar.addView(tableRow);
                                }
                                cpb b9 = epbVar.b(V);
                                b9.setFilled(z9);
                                lva lvaVar2 = (lva) b9.getChildAt(0);
                                lvaVar2.setTextSize(z9 ? 1 : 0, 12.0f);
                                lvaVar2.setGravity(17);
                            } else if (obj2 == null) {
                                Object[] objArr5 = new Object[2];
                                objArr5[r14] = obj;
                                objArr5[z9 ? 1 : 0] = replaceAll;
                                V = qf6.V(null, null, 2131750335, objArr5);
                            } else {
                                Object[] objArr6 = new Object[3];
                                objArr6[r14] = obj;
                                objArr6[z9 ? 1 : 0] = replaceAll;
                                objArr6[2] = obj2;
                                V = qf6.V(null, null, 2131750334, objArr6);
                            }
                            i4 = r14;
                            if (A1(this.a, vh3.n(tL_starGiftUnique.owner_id))) {
                            }
                            cpb b92 = epbVar.b(V);
                            b92.setFilled(z9);
                            lva lvaVar22 = (lva) b92.getChildAt(0);
                            lvaVar22.setTextSize(z9 ? 1 : 0, 12.0f);
                            lvaVar22.setGravity(17);
                        } else {
                            f = 14.0f;
                        }
                        if (this.Z2 != null) {
                            this.d3 = null;
                            epbVar.removeAllViews();
                            hy7 c = hy7.c(this.Z2);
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
                                m0bVar = m0bVar2;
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
                                    epbVar.g(qf6.M0(2131749486, null), gy7.k(j3), null, null);
                                } else if (z10 && j3 > 0) {
                                    epbVar.g(qf6.M0(2131749488, null), gy7.k(j3), null, null);
                                }
                                if (z10 && j2 > 0) {
                                    CharSequence k = gy7.k(j2);
                                    if (j3 > 0) {
                                        double d = (j2 * 100.0d) / j3;
                                        SpannableString spannableString3 = new SpannableString(en4.x("(", a10.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                        spannableString3.setSpan(new br4(wtb.z6, this.H0), 0, spannableString3.length(), 33);
                                        k = TextUtils.concat(k, " ", spannableString3);
                                    }
                                    epbVar.g(qf6.M0(2131749528, null), k, null, null);
                                }
                                long j4 = this.Z2.fee;
                                if (j4 != 0) {
                                    long abs2 = Math.abs(j4);
                                    StringBuilder sb2 = new StringBuilder("⭐️ ");
                                    BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                    sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(f5b.b1(true, sb2.toString(), 0.8f, null));
                                    CharSequence q = c.D(this.a).q(abs2, true);
                                    if (!TextUtils.isEmpty(q)) {
                                        int length3 = spannableStringBuilder6.length();
                                        spannableStringBuilder6.append((CharSequence) " ~").append(q);
                                        spannableStringBuilder6.setSpan(new br4(wtb.z6, this.H0), length3, spannableStringBuilder6.length(), 33);
                                    }
                                    epbVar.g(qf6.M0(2131749491, null), spannableStringBuilder6, null, null);
                                }
                                boolean z11 = b10 == 9;
                                if ((b10 == 3 || z11) && j3 > 0) {
                                    r112 = 0;
                                    epbVar.g(qf6.M0(z11 ? 2131749490 : 2131749488, null), gy7.k(j3), null, null);
                                } else {
                                    r112 = 0;
                                }
                                if (z11 && c.i > 0) {
                                    epbVar.g(qf6.M0(2131749489, r112), gy7.l(c.i), r112, r112);
                                }
                                if (b10 == 5 && i9 > 0) {
                                    epbVar.g(qf6.M0(2131749492, r112), j1(i9), r112, r112);
                                }
                                if (b10 == 6 && c.k) {
                                    epbVar.g(qf6.M0(2131749494, r112), gy7.k(c.h), r112, r112);
                                }
                                final String str7 = c.l;
                                if (str7 != null && (i3 = c.m) != 0) {
                                    final byte b11 = 2;
                                    T0(epbVar, qf6.M0(i3, r112), str7, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: cxa
                                        public final /* synthetic */ q0b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b82 = b11;
                                            String str62 = str7;
                                            q0b q0bVar = this.b;
                                            switch (b82) {
                                                case 0:
                                                    pl.g(str62);
                                                    q0bVar.j().Q(R.raw.copy, 36, qf6.M0(2131742836, null)).k(false);
                                                    break;
                                                case 1:
                                                    pl.g(str62);
                                                    q0bVar.j().Q(R.raw.copy, 36, qf6.M0(2131742836, null)).k(false);
                                                    break;
                                                default:
                                                    pl.g(str62);
                                                    q0bVar.j().Q(R.raw.copy, 36, qf6.M0(2131742836, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (this.Z2.date != 0) {
                                    epbVar.g(qf6.M0(2131742778, null), j1(this.Z2.date), null, null);
                                }
                            } else {
                                m0bVar = m0bVar2;
                                cls = TL_stars.starGiftAttributePattern.class;
                                cls2 = TL_stars.starGiftAttributeBackdrop.class;
                                cls3 = TL_stars.starGiftAttributeModel.class;
                                long e = ygc.h(this.a).e();
                                this.Z1.o(qf6.M0(this.Z2.incoming ? 2131742629 : 2131742654, null), this.a, e, new dxa(this, e, (byte) 3));
                                long abs3 = Math.abs(this.Z2.fee);
                                if (abs3 > 0) {
                                    TextView textView2 = new TextView(getContext());
                                    textView2.setGravity(16);
                                    textView2.setIncludeFontPadding(false);
                                    textView2.setTextSize(1, f);
                                    uub.X(textView2, wtb.G6, this.H0);
                                    textView2.setText(ywc.p0(this.a, abs3, this.H0));
                                    r11 = 0;
                                    epbVar.d(textView2, qf6.M0(2131742754, null));
                                } else {
                                    r11 = 0;
                                }
                                if (this.Z2.date != 0) {
                                    epbVar.g(qf6.M0(2131742778, r11), qf6.Q(this.Z2.date), r11, r11);
                                }
                            }
                        } else {
                            m0bVar = m0bVar2;
                            cls = TL_stars.starGiftAttributePattern.class;
                            cls2 = TL_stars.starGiftAttributeBackdrop.class;
                            cls3 = TL_stars.starGiftAttributeModel.class;
                        }
                        c0bVar = this.G2;
                        b61 b61Var = this.b2;
                        if (c0bVar != null || !c0bVar.o) {
                            if (this.Z2 != null) {
                                b61Var.setFilled(true);
                                b61Var.i(qf6.M0(2131747545, null), !this.V2, true);
                                b61Var.g(null, !this.V2);
                                b61Var.setOnClickListener(new sya(this, (byte) 4));
                            } else {
                                if (!C1(tL_starGiftUnique) || !c1()) {
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    if (!A1(this.a, vh3.n(tL_starGiftUnique2.owner_id)) && tL_starGiftUnique2.resell_amount != null && !y1(this.a, tL_starGiftUnique2)) {
                                        b61Var.setFilled(true);
                                        k2(tL_starGiftUnique);
                                        b61Var.setOnClickListener(new zwa(this, (byte) 0));
                                    } else if (!this.i2 || this.Q1 == null || this.x2 == null || r1() < 0 || this.x2.b(r1()) < 0) {
                                        b61Var.setFilled(true);
                                        b61Var.i(qf6.M0(2131747545, null), !this.V2, true);
                                        b61Var.g(null, !this.V2);
                                        b61Var.setOnClickListener(new zwa(this, (byte) 1));
                                    } else {
                                        b61Var.setFilled(false);
                                        int b12 = this.x2.b(r1());
                                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                        spannableStringBuilder7.append((CharSequence) qf6.M0(2131749793, null));
                                        Object obj3 = this.x2.get(b12);
                                        if (!(obj3 instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj3).gift) == null || (document = starGift.getDocument()) == null) {
                                            z2 = true;
                                        } else {
                                            spannableStringBuilder7.append((CharSequence) " e");
                                            z2 = true;
                                            spannableStringBuilder7.setSpan(new pm(document, b61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                        }
                                        b61Var.i(spannableStringBuilder7, this.V2 ^ z2, z2);
                                        b61Var.g(null, this.V2 ^ z2);
                                        b61Var.setOnClickListener(new axa(this, b12, (byte) 0));
                                    }
                                    this.k1.setTitle(this.M2);
                                    c0bVar2 = this.G2;
                                    if (c0bVar2 == null) {
                                        boolean z12 = this.H2;
                                        bxa bxaVar = new bxa(this, (byte) 0);
                                        bxa bxaVar2 = new bxa(this, (byte) 1);
                                        ArrayList arrayList = c0bVar2.f;
                                        m0b m0bVar3 = c0bVar2.a;
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique4 = c0bVar2.l;
                                        if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                            z3 = c0bVar2.o;
                                        } else if (z12) {
                                            bf0 upgradeImageView = m0bVar3.getUpgradeImageView();
                                            f0b f0bVar = m0bVar3.c;
                                            TL_stars.starGiftAttributeModel upgradeImageViewAttribute = m0bVar3.getUpgradeImageViewAttribute();
                                            TL_stars.starGiftAttributePattern upgradePatternAttribute = m0bVar3.getUpgradePatternAttribute();
                                            TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = m0bVar3.getUpgradeBackdropAttribute();
                                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) c3b.i(tL_starGiftUnique2.attributes, cls3);
                                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) c3b.i(tL_starGiftUnique2.attributes, cls);
                                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) c3b.i(tL_starGiftUnique2.attributes, cls2);
                                            c0bVar2.o = true;
                                            c0bVar2.l = tL_starGiftUnique2;
                                            c0bVar2.r = bxaVar;
                                            c0bVar2.s = bxaVar2;
                                            c0bVar2.t = (float) Math.random();
                                            c0bVar2.m = System.currentTimeMillis();
                                            c0bVar2.n = 0.0f;
                                            c0bVar2.p = false;
                                            c0bVar2.q = false;
                                            c0bVar2.o = true;
                                            yza yzaVar = c0bVar2.h;
                                            if (yzaVar != null) {
                                                yzaVar.a();
                                            }
                                            a0b a0bVar = new a0b(f0bVar, stargiftattributemodel2);
                                            if (f0bVar.isAttachedToWindow() && a0bVar.c) {
                                                a0bVar.d.I();
                                            }
                                            c0bVar2.h = new yza(new wza(c0bVar2, (byte) 0), c0bVar2.e, new a0b(upgradeImageView, upgradeImageViewAttribute), a0bVar, 0.9f, c0bVar2.t > 0.5f ? 3 : 2);
                                            yza yzaVar2 = c0bVar2.i;
                                            if (yzaVar2 != null) {
                                                yzaVar2.a();
                                            }
                                            c0bVar2.i = new yza(new wza(c0bVar2, (byte) 0), c0bVar2.g, new b0b(upgradePatternAttribute), new b0b(stargiftattributepattern), 1.0f, c0bVar2.t > 0.5f ? 2 : 1);
                                            yza yzaVar3 = c0bVar2.j;
                                            if (yzaVar3 != null) {
                                                yzaVar3.a();
                                            }
                                            c0bVar2.j = new yza(new wza(c0bVar2, (byte) 0), arrayList, new zza(upgradeBackdropAttribute), new zza(stargiftattributebackdrop), 0.5f, c0bVar2.t > 0.5f ? 2 : 1);
                                            yza yzaVar4 = c0bVar2.k;
                                            if (yzaVar4 != null) {
                                                yzaVar4.a();
                                            }
                                            c0bVar2.k = new yza(new wza(c0bVar2, (byte) 0), arrayList, new zza(upgradeBackdropAttribute), new zza(stargiftattributebackdrop), 1.25f, c0bVar2.t > 0.5f ? 2 : 1);
                                            c0bVar2.b();
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            m0b m0bVar4 = m0bVar;
                                            m0bVar4.b.setAlpha(0.0f);
                                            m0bVar4.c.setAlpha(1.0f);
                                            b61Var.i(qf6.M0(2131749388, null), true, true);
                                            b61Var.setFilled(true);
                                            byte b13 = 2;
                                            b61Var.setOnClickListener(new zwa(this, b13));
                                            int length4 = ((q0b) this.K2.d).J2.length - 1;
                                            mc9 mc9Var = this.j1;
                                            mc9Var.z0(length4);
                                            mc9Var.post(new bxa(this, b13));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                b61Var.setFilled(true);
                                b61Var.i(qf6.M0(2131750385, null), !this.V2, true);
                                b61Var.g(null, !this.V2);
                                b61Var.setOnClickListener(new sya(this, (byte) 5));
                            }
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.k1.setTitle(this.M2);
                        c0bVar2 = this.G2;
                        if (c0bVar2 == null) {
                        }
                    } else {
                        charSequence2 = stargiftattributemodel.name;
                    }
                }
                charSequence = charSequence2;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                m0bVar2.h(0, spannableStringBuilder, charSequence, c2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.d3 = null;
                epb epbVar2 = this.Z1;
                epbVar2.removeAllViews();
                if (z) {
                }
                V0(c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                V0(c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                V0(c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
                if (!z) {
                }
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails != null) {
                }
                if (this.Z2 != null) {
                }
                c0bVar = this.G2;
                b61 b61Var2 = this.b2;
                if (c0bVar != null) {
                }
                if (this.Z2 != null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.k1.setTitle(this.M2);
                c0bVar2 = this.G2;
                if (c0bVar2 == null) {
                }
            }
        } else {
            M0 = hy7.c(this.Z2).e();
        }
        charSequence = M0;
        b = 1;
        if (tL_textWithEntities != null) {
        }
        spannable = null;
        m0bVar2.h(0, spannableStringBuilder, charSequence, c2(tL_starGiftUnique.released_by), null, tLObject, spannable);
        this.d3 = null;
        epb epbVar22 = this.Z1;
        epbVar22.removeAllViews();
        if (z) {
        }
        V0(c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
        V0(c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
        V0(c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
        if (!z) {
        }
        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
        if (stargiftattributeoriginaldetails != null) {
        }
        if (this.Z2 != null) {
        }
        c0bVar = this.G2;
        b61 b61Var22 = this.b2;
        if (c0bVar != null) {
        }
        if (this.Z2 != null) {
        }
        tL_starGiftUnique2 = tL_starGiftUnique;
        this.k1.setTitle(this.M2);
        c0bVar2 = this.G2;
        if (c0bVar2 == null) {
        }
    }

    @Override // ly0
    public final void k0() {
        gk5 gk5Var = this.s3;
        if (gk5Var != null) {
            gk5Var.f(true);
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

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0081, code lost:
    
        if (r8 == 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long e;
        wj resellAmount = tL_starGiftUnique.getResellAmount(xj.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        xj xjVar = xj.b;
        b61 b61Var = this.b2;
        if (z) {
            b61Var.i(f5b.t1(f5b.V0(qf6.a0(null, null, 2131745857, tL_starGiftUnique.getResellAmount(xjVar).d()), true), true), !this.V2, true);
            b61Var.g(gy7.o(tL_starGiftUnique) ? null : f5b.T0(qf6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.V2);
            return;
        }
        b61Var.i(f5b.T0(qf6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.V2, true);
        wj resellAmount2 = tL_starGiftUnique.getResellAmount(xjVar);
        if (resellAmount2 != null && resellAmount2.b > 0) {
            int i = this.a;
            if (this.A2 != null && this.B2) {
                e = this.O1;
            }
            e = ygc.h(i).e();
            if (gy7.g(i, tL_starGiftUnique, e)) {
                r4 = f5b.t1(f5b.V0(qf6.a0(null, null, 2131745858, resellAmount2.d()), true), true);
            }
        }
        b61Var.g(r4, !this.V2);
    }

    @Override // ly0
    public final void l0() {
        super.l0();
        try {
            I(wtb.h5);
            m0b m0bVar = this.W1;
            if (m0bVar != null) {
                m0bVar.l();
            }
            no2 no2Var = this.U2;
            if (no2Var != null) {
                Drawable drawable = no2Var.c;
                if (drawable instanceof n0b) {
                    ((n0b) drawable).d.setColor(wtb.v0(wtb.Fi, this.H0));
                    b61 b61Var = this.b2;
                    if (b61Var != null) {
                        b61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final long l1() {
        TLRPC.Peer peer;
        u87 u87Var = this.y2;
        if (u87Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? vh3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.O1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            if (tL_starGiftUnique != null) {
                return vh3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = u87Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? vh3.n(peer2) : u87Var.P3() ? u87.B0(this.y2.k) : ygc.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return vh3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return vh3.n(peer3);
        }
        return 0L;
    }

    public final void l2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = ygc.h(this.a).e();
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
        u87 u87Var = this.y2;
        if (u87Var != null) {
            TLRPC.Message message = u87Var.k;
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
            u2b u2bVar = this.x2;
            Object obj = (u2bVar == null || i < 0 || i >= u2bVar.e()) ? null : this.x2.get(i);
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
                w05 w05Var = new w05(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (obj instanceof TL_stars.SavedStarGift) {
                    w05Var.i2((TL_stars.SavedStarGift) obj, this.x2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    w05Var.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.x2);
                }
                pl.D2(w05Var.b);
                if (z) {
                    this.U1 = w05Var;
                } else {
                    this.T1 = w05Var;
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
        return x07.m(r3.num, ',', sb);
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
        long n = vh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(qf6.a0(null, null, 2131749771, x07.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131749773, null));
        if (n == ygc.h(this.a).e() && !ygc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            no2 no2Var = this.O2;
            if (no2Var == null) {
                no2Var = new no2(R.drawable.msg_mini_lock3, 0);
                this.O2 = no2Var;
            }
            spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        b61 b61Var = this.b2;
        b61Var.i(spannableStringBuilder, true, true);
        b61Var.g(null, true);
        b61Var.setOnClickListener(new zwa(this, (byte) 9));
        this.W1.setWearPreview(ah7.s1(this.a).b2(n));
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
        JSONObject u = vx0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new zu0((Object) this, (Object) charSequence, (Object) v1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 20));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.H3);
        es7.f(this.a).b(this, es7.c4);
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        m0b m0bVar;
        pza pzaVar;
        if (this.S2.c(4) && (m0bVar = this.W1) != null && (pzaVar = m0bVar.N) != null) {
            if (pzaVar.i0) {
                return;
            }
            if (pzaVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.r2 || this.S2.b <= 0 || this.b2.R || this.h3) {
            super.onBackPressed();
            return;
        }
        u87 u87Var = this.y2;
        if (u87Var != null) {
            g2(u87Var, null);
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
        es7.f(this.a).n(this, es7.H3);
        es7.f(this.a).n(this, es7.c4);
    }

    public final TL_stars.InputSavedStarGift p1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.O1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = ah7.s1(this.a).j1(j);
            u87 u87Var = this.y2;
            if (u87Var == null || (message3 = u87Var.k) == null) {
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
        u87 u87Var2 = this.y2;
        if (u87Var2 != null && (message2 = u87Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                ah7 s1 = ah7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                tL_inputSavedStarGiftChat2.peer = s1.j1(peer != null ? vh3.n(peer) : u87.B0(this.y2.k));
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (u87Var2 != null && (message = u87Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                ah7 s12 = ah7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                tL_inputSavedStarGiftChat3.peer = s12.j1(peer2 != null ? vh3.n(peer2) : u87.B0(this.y2.k));
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        u87 u87Var3 = this.y2;
        if (u87Var3 != null) {
            TLRPC.Message message4 = u87Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = u87Var3.f1();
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
        gk5 gk5Var = this.s3;
        if ((gk5Var != null && gk5Var.W && this.t3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof ura)) {
                return;
            } else {
                layout = ((ura) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            y51[] y51VarArr = (y51[]) spanned.getSpans(0, spanned.length(), y51.class);
            if (y51VarArr == null || y51VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(y51VarArr[y51VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof ura)) {
                return;
            }
            ura uraVar = (ura) view;
            primaryHorizontal = (uraVar.getRightDrawableWidth() / 2.0f) + uraVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        dza dzaVar = this.P1;
        dzaVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        gk5 gk5Var2 = this.s3;
        if (gk5Var2 != null) {
            gk5Var2.f(true);
            this.s3 = null;
        }
        gk5 gk5Var3 = new gk5(getContext(), 3);
        gk5Var3.q(!z);
        gk5Var3.u(charSequence);
        gk5Var3.p(0.0f, (iArr[0] + primaryHorizontal) - (pl.M(16.0f) + this.s0));
        gk5Var3.setTranslationY(((iArr[1] - pl.M(100.0f)) - (view.getHeight() / 2.0f)) + pl.M((z ? 18 : 0) + 4.33f));
        gk5Var3.d = 3000L;
        gk5Var3.setPadding(pl.M(16.0f) + this.s0, 0, pl.M(16.0f) + this.s0, 0);
        gk5Var3.r0 = new ch(gk5Var3, (byte) 8);
        gk5Var3.w();
        dzaVar.addView(gk5Var3, sye.c(100.0f, -1));
        this.s3 = gk5Var3;
        this.t3 = view;
    }

    public final String q1() {
        TL_stars.StarGift m1 = m1();
        if (!(m1 instanceof TL_stars.TL_starGiftUnique) || m1.slug == null) {
            return null;
        }
        return ah7.s1(this.a).P2 + "/nft/" + m1.slug;
    }

    public final void q2(int i, Context context, boolean z) {
        LinearLayout i2 = ep9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pl.M(64.0f);
        int i3 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i3, this.H0));
        qub M2 = uub.M(i3);
        stb stbVar = this.H0;
        frameLayout.setBackground(K);
        uub.j(frameLayout, K, M2, null, stbVar);
        i2.addView(frameLayout, sye.t(64, 64, 49, 0, 6, 0, 0));
        o79 o79Var = new o79(context);
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        o79Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(o79Var, sye.r(64, 64, 17));
        o79Var.d();
        TextView b = t6f.b(context, 20.0f, wtb.G6, true, null);
        b.setGravity(17);
        b.setText(qf6.M0(z ? 2131749943 : 2131749849, null));
        i2.addView(b, sye.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = t6f.b(context, 14.0f, wtb.F6, false, null);
        b2.setGravity(17);
        b2.setText(qf6.a0(null, null, z ? 2131749944 : 2131749850, qf6.c0(Math.max(10, i))));
        i2.addView(b2, sye.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
        alertDialog$Builder.o();
    }

    public final int r1() {
        int indexOf;
        u2b u2bVar = this.x2;
        if (u2bVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift != null) {
            indexOf = u2bVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = u2bVar.indexOf(tL_starGiftUnique);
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
        if (!gy7.o(v1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = qf6.M0(2131749856, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131749468, null);
        if (c1()) {
            alertDialog$Builder.j(qf6.M0(2131750385, null), new qxa(this, (byte) 2));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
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
            u2b u2bVar = this.x2;
            Object obj = (u2bVar == null || i < 0 || i >= u2bVar.e()) ? null : this.x2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final boolean s2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!op8.A(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || gy7.o(tL_starGiftUnique)) {
            return false;
        }
        c D = c.D(this.a);
        return c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address);
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        u87 u87Var;
        TLRPC.Message message;
        String str;
        if (ah7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.W2;
        if (nftitem != null && (str = this.z2) != null && this.A2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new ts8(this, nftitem, str, (byte) 17));
        }
        if (this.z2 != null && this.A2 == null) {
            qd qdVar = new qd(3, null, getContext());
            qdVar.q(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.z2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new rp7(this, qdVar, (byte) 28));
        } else if (this.w2 == null && (u87Var = this.y2) != null && (message = u87Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        qd qdVar2 = new qd(3, null, getContext());
                        qdVar2.q(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new ts8(this, tL_messageActionStarGift, qdVar2, (byte) 15));
                        return;
                    }
                    if (p1() != null) {
                        qd qdVar3 = new qd(3, null, getContext());
                        qdVar3.q(500L);
                        c3b.v(this.a, false).J(p1(), new pw9(this, qdVar3, (byte) 8));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    @Override // ly0
    public final void t0(int i) {
        super.t0(i);
        pl.q3(this, 0, false, null);
    }

    public final TL_stars.TL_starGiftUnique t1(boolean z) {
        int r1 = r1();
        if (r1 >= 0) {
            int i = (z ? 1 : -1) + r1;
            int i2 = this.L2;
            if (i2 >= 0 && (!z ? i2 < r1 : i2 > r1)) {
                i = i2;
            }
            u2b u2bVar = this.x2;
            Object obj = (u2bVar == null || i < 0 || i >= u2bVar.e()) ? null : this.x2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void t2(boolean z, qd qdVar, k11 k11Var, Runnable runnable) {
        k11Var.d();
        ygc h = ygc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            U1(z, k11Var, runnable);
        } else {
            x1(tmppassword2.tmp_password, null, z, new l85(this, z, k11Var, runnable, qdVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u2(int i, boolean z, r88 r88Var) {
        int i2;
        gk5 gk5Var;
        c0b c0bVar;
        ValueAnimator valueAnimator = this.T2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T2 = null;
        }
        m0b m0bVar = this.W1;
        if (i != 1) {
            pl.r(m0bVar.p0);
        }
        if (!this.V2) {
            this.R2 = Float.valueOf(this.P1.b());
        }
        sza szaVar = this.S2;
        this.S2 = new sza(szaVar == null ? (byte) 0 : szaVar.b, i);
        my0 my0Var = this.K2;
        int finalHeight = m0bVar.getFinalHeight();
        int k1 = k1();
        if (this.S2.d(1)) {
            FrameLayout frameLayout = this.e2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                my0Var.H(finalHeight, k1 + i2);
                if (this.S2.b == 0 && (c0bVar = this.G2) != null) {
                    c0bVar.c();
                }
                sza szaVar2 = this.S2;
                aza azaVar = this.u2;
                aza azaVar2 = this.s2;
                aza azaVar3 = this.j2;
                aza azaVar4 = this.X1;
                if (z) {
                    szaVar2.c = 1.0f;
                    J1();
                    azaVar4.setVisibility(i == 0 ? 0 : 8);
                    azaVar3.setVisibility(i == 1 ? 0 : 8);
                    azaVar2.setVisibility(i == 2 ? 0 : 8);
                    azaVar.setVisibility(i != 3 ? 8 : 0);
                    w2();
                    if (r88Var != null) {
                        r88Var.run();
                    }
                } else {
                    azaVar4.setVisibility(szaVar2.b(0) ? 0 : 8);
                    azaVar3.setVisibility(this.S2.b(1) ? 0 : 8);
                    azaVar2.setVisibility(this.S2.b(2) ? 0 : 8);
                    azaVar.setVisibility(this.S2.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.T2 = ofFloat;
                    ofFloat.addUpdateListener(new dja(this, (byte) 6));
                    this.T2.addListener(new uya(this, i, r88Var));
                    this.T2.setInterpolator(k63.h);
                    this.T2.setDuration(320L);
                    this.T2.start();
                    sza szaVar3 = this.S2;
                    bf0[] bf0VarArr = m0bVar.d;
                    byte b = szaVar3.a;
                    byte b2 = szaVar3.b;
                    if (b != b2) {
                        l79 y = bf0VarArr[b].getImageReceiver().y();
                        l79 y2 = bf0VarArr[b2].getImageReceiver().y();
                        if (y2 != null && y != null) {
                            y2.P(false, y.p());
                        }
                    }
                }
                gk5Var = this.s3;
                if (gk5Var == null) {
                    gk5Var.f(true);
                    this.s3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        my0Var.H(finalHeight, k1 + i2);
        if (this.S2.b == 0) {
            c0bVar.c();
        }
        sza szaVar22 = this.S2;
        aza azaVar5 = this.u2;
        aza azaVar22 = this.s2;
        aza azaVar32 = this.j2;
        aza azaVar42 = this.X1;
        if (z) {
        }
        gk5Var = this.s3;
        if (gk5Var == null) {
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
        ah7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean D1 = D1(this.a, v1());
        boolean z3 = !D1;
        boolean D12 = D1(this.a, v1());
        b61 b61Var = this.b2;
        if (D12) {
            ah7.s1(this.a).v5(l1(), new TLRPC.TL_emojiStatusEmpty(), null);
            z2 = z3;
        } else {
            z2 = z3;
            long l1 = l1();
            if (l1 >= 0) {
                if (!ygc.h(this.a).p()) {
                    u31 P = j().P(R.raw.star_premium_2, pl.P2(qf6.M0(2131750376, null), -1, 2, new bxa(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                ah7 s1 = ah7.s1(this.a);
                b61Var.setLoading(true);
                ah7.s1(this.a).G0().a(l1, new oac((Object) this, (Object) s1, l1, (byte) 8));
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = v1.id;
            ah7.s1(this.a).v5(l1(), tL_inputEmojiStatusCollectible, v1);
        }
        fu fuVar = this.W1.J[1];
        if (D1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750378;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750375;
        }
        fuVar.e(i, qf6.M0(i2, null), true);
        if (this.r2) {
            dismiss();
            return;
        }
        r88 r88Var = new r88((byte) 15, (Object) this, z2);
        if (this.S2.c(0)) {
            r88Var.run();
        } else {
            u2(0, true, r88Var);
        }
        b61Var.i(qf6.M0(2131747545, null), !this.V2, true);
        b61Var.g(null, !this.V2);
        b61Var.setOnClickListener(new zwa(this, (byte) 13));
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
    public final void x1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, l85 l85Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 == null) {
            if (l85Var != null) {
                l85Var.a(Boolean.FALSE);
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
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new uj1(this, l85Var, twoStepVerificationActivity, z));
    }

    public final void x2() {
        boolean w1 = w1(false);
        zya zyaVar = this.Q1;
        zyaVar.setPosition(w1 ? 1 : 0);
        zyaVar.C(false);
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

    @Override // mz0, ly0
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
                return peer != null && vh3.n(peer) == ygc.h(this.a).e();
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
