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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class h3b extends wz0 implements zu7 {
    public TL_stars.TL_starGiftUnique A2;
    public boolean B2;
    public boolean C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public t2b G2;
    public boolean H2;
    public t1b I2;
    public ik9 J2;
    public final int[] K2;
    public wy0 L2;
    public int M2;
    public String N2;
    public final long O1;
    public hl9 O2;
    public final u1b P1;
    public wo2 P2;
    public final q1b Q1;
    public boolean Q2;
    public final bn4 R1;
    public k1b R2;
    public final View S1;
    public Float S2;
    public o25 T1;
    public j2b T2;
    public o25 U1;
    public ValueAnimator U2;
    public final s1b V1;
    public wo2 V2;
    public final d3b W1;
    public boolean W2;
    public final r1b X1;
    public TL_wallet.nftItem X2;
    public final ic6 Y1;
    public xyc Y2;
    public final urb Z1;
    public yyc Z2;
    public final ic6 a2;
    public TL_wallet.walletTransaction a3;
    public final l61 b2;
    public final LinearLayout b3;
    public final FrameLayout c2;
    public final TextView c3;
    public final ic6 d2;
    public final TextView d3;
    public final FrameLayout e2;
    public View e3;
    public final View f2;
    public a29 f3;
    public final FrameLayout g2;
    public boolean g3;
    public f3b h2;
    public Boolean h3;
    public boolean i2;
    public boolean i3;
    public final r1b j2;
    public ArrayList j3;
    public final ec[] k2;
    public ArrayList k3;
    public final View l2;
    public ArrayList l3;
    public final LinearLayout m2;
    public boolean m3;
    public final mi2 n2;
    public TLRPC.PaymentForm n3;
    public final TextView o2;
    public final wo2[] o3;
    public final LinearLayout p2;
    public final tza p3;
    public final mi2 q2;
    public int q3;
    public boolean r2;
    public Boolean r3;
    public final r1b s2;
    public boolean s3;
    public final TextView t2;
    public yl5 t3;
    public final r1b u2;
    public View u3;
    public boolean v2;
    public TL_stars.SavedStarGift w2;
    public k5b x2;
    public pa7 y2;
    public String z2;

    public h3b(Context context, int i, long j, iwb iwbVar, View view) {
        super(context, null, false, false, iwbVar);
        this.i2 = false;
        this.K2 = new int[2];
        this.M2 = -1;
        this.N2 = "";
        this.T2 = new j2b(0, 0);
        this.W2 = true;
        this.o3 = new wo2[1];
        this.p3 = new tza(this, (byte) 14);
        this.s3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, bm.M(82.0f) / (bm.q.y + bm.m));
        this.w = true;
        this.b = new i46((byte) 27, context, this);
        u1b u1bVar = new u1b(this, context);
        this.P1 = u1bVar;
        q1b q1bVar = new q1b(this, context);
        this.Q1 = q1bVar;
        q1bVar.setAdapter(new jo0((byte) 7, context, this));
        y2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = nwb.h5;
        lxb.h(i2, iwbVar, view2);
        FrameLayout.LayoutParams e = k1f.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(q1bVar, k1f.e(-1, -1, dv7.D1));
        I(i2);
        bm.E2(this.j1);
        u1bVar.addView(this.j1, k1f.e(-1, -1, dv7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        r1b r1bVar = new r1b(this, context, (byte) 0);
        this.X1 = r1bVar;
        r1bVar.setOrientation(1);
        r1bVar.setPadding(bm.M(14.0f) + this.s0, bm.M(16.0f), bm.M(14.0f) + this.s0, bm.M(68.0f));
        u1bVar.addView(r1bVar, k1f.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.c3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        lu2.s(textView, 1, 40.0f);
        int i4 = nwb.Di;
        lxb.X(textView, i4, iwbVar);
        linearLayout.addView(textView, k1f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.d3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        lxb.X(textView2, nwb.z6, iwbVar);
        linearLayout.addView(textView2, k1f.t(-1, 20, 1, 0, 3, 0, 0));
        r1bVar.addView(linearLayout, k1f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        ic6 ic6Var = new ic6(context, iwbVar);
        this.Y1 = ic6Var;
        int i5 = nwb.q5;
        lxb.X(ic6Var, i5, iwbVar);
        ic6Var.setTextSize(1, 12.0f);
        ic6Var.setGravity(17);
        ic6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        ic6Var.setDisablePaddingsOffsetY(true);
        r1bVar.addView(ic6Var, k1f.t(-2, -2, 1, 4, -2, 4, 16));
        ic6Var.setVisibility(8);
        urb urbVar = new urb(context, iwbVar);
        this.Z1 = urbVar;
        r1bVar.addView(urbVar, k1f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        ic6 ic6Var2 = new ic6(context, iwbVar);
        this.a2 = ic6Var2;
        lxb.X(ic6Var2, i5, iwbVar);
        ic6Var2.setTextSize(1, 12.0f);
        ic6Var2.setGravity(17);
        ic6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        lxb.G(ic6Var2, i4, iwbVar);
        ic6Var2.setDisablePaddingsOffsetY(true);
        ic6Var2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        r1bVar.addView(ic6Var2, k1f.t(-2, -2, 1, 4, 2, 4, 8));
        ic6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.p2 = linearLayout2;
        linearLayout2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = nwb.i6;
        pg0 Y = nwb.Y(nwb.w0(i6, iwbVar), 21, 21);
        hxb M = lxb.M(i6);
        linearLayout2.setBackground(Y);
        lxb.j(linearLayout2, Y, null, M, iwbVar);
        mi2 mi2Var = new mi2(24, iwbVar, context);
        this.q2 = mi2Var;
        int i7 = nwb.h7;
        int i8 = nwb.j7;
        int i9 = nwb.k7;
        mi2Var.b(i7, i8, i9);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(mi2Var, k1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = nwb.j5;
        lxb.X(textView3, i10, iwbVar);
        lu2.q(14.0f, 1, 2131750343, textView3, null);
        linearLayout2.addView(textView3, k1f.t(-2, -2, 16, 9, 0, 0, 0));
        r1bVar.addView(linearLayout2, k1f.t(-2, -2, 1, 0, -4, 0, 4));
        w7f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new rza(this, (byte) 22));
        linearLayout2.setVisibility(8);
        r1b r1bVar2 = new r1b(this, context, (byte) 1);
        this.j2 = r1bVar2;
        r1bVar2.setOrientation(1);
        r1bVar2.setPadding(bm.M(4.0f) + this.s0, bm.M(24.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        u1bVar.addView(r1bVar2, k1f.e(-1, -1, 55));
        ec[] ecVarArr = {r7, r7, r7};
        this.k2 = ecVarArr;
        ec ecVar = new ec(iwbVar, context, false);
        ecVar.a(R.drawable.menu_feature_unique, kh6.M0(2131749805, null), kh6.M0(2131749330, null));
        r1bVar2.addView(ecVarArr[0], k1f.o(-1, -2));
        ec ecVar2 = new ec(iwbVar, context, false);
        ecVar2.a(R.drawable.menu_feature_tradable, kh6.M0(2131749799, null), kh6.M0(2131749328, null));
        r1bVar2.addView(ecVarArr[1], k1f.o(-1, -2));
        ec ecVar3 = new ec(iwbVar, context, false);
        ecVar3.a(R.drawable.menu_wear, kh6.M0(2131749325, null), kh6.M0(2131749326, null));
        r1bVar2.addView(ecVarArr[2], k1f.o(-1, -2));
        View view3 = new View(context);
        this.l2 = view3;
        int i11 = nwb.d7;
        lxb.h(i11, iwbVar, view3);
        r1bVar2.addView(view3, k1f.n(1.0f / bm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.m2 = linearLayout3;
        linearLayout3.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout3.setOrientation(0);
        pg0 Y2 = nwb.Y(nwb.w0(i6, iwbVar), 6, 6);
        hxb M2 = lxb.M(i6);
        linearLayout3.setBackground(Y2);
        lxb.j(linearLayout3, Y2, null, M2, iwbVar);
        mi2 mi2Var2 = new mi2(24, iwbVar, context);
        this.n2 = mi2Var2;
        mi2Var2.b(i7, i8, i9);
        mi2Var2.setDrawUnchecked(true);
        mi2Var2.a(false, false);
        mi2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(mi2Var2, k1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.o2 = textView4;
        lxb.X(textView4, i10, iwbVar);
        lu2.q(14.0f, 1, 2131750351, textView4, null);
        linearLayout3.addView(textView4, k1f.t(-2, -2, 16, 9, 0, 0, 0));
        r1bVar2.addView(linearLayout3, k1f.t(-2, -2, 1, 0, 0, 0, 4));
        w7f.b(linearLayout3, 0.025f, 1.5f);
        r1b r1bVar3 = new r1b(this, context, (byte) 2);
        this.s2 = r1bVar3;
        r1bVar3.setOrientation(1);
        r1bVar3.setPadding(bm.M(4.0f) + this.s0, bm.M(20.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        u1bVar.addView(r1bVar3, k1f.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.t2 = textView5;
        lxb.X(textView5, i10, iwbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(bm.o());
        r1bVar3.addView(textView5, k1f.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        lxb.X(textView6, i10, iwbVar);
        textView6.setTextSize(1, 14.0f);
        op9.q(textView6, 17, null, 2131749774);
        r1bVar3.addView(textView6, k1f.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(iwbVar, context, false);
        ecVar4.a(R.drawable.menu_feature_unique, kh6.M0(2131749780, null), kh6.M0(2131749781, null));
        r1bVar3.addView(r6[0], k1f.o(-1, -2));
        ec ecVar5 = new ec(iwbVar, context, false);
        ecVar5.a(R.drawable.menu_feature_cover, kh6.M0(2131749778, null), kh6.M0(2131749779, null));
        r1bVar3.addView(r6[1], k1f.o(-1, -2));
        ec ecVar6 = new ec(iwbVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(R.drawable.menu_verification, kh6.M0(2131749776, null), kh6.M0(2131749777, null));
        r1bVar3.addView(ecVarArr2[2], k1f.o(-1, -2));
        r1b r1bVar4 = new r1b(this, context, (byte) 3);
        this.u2 = r1bVar4;
        r1bVar4.setOrientation(1);
        r1bVar4.setPadding(bm.M(4.0f) + this.s0, bm.M(10.0f), bm.M(4.0f) + this.s0, bm.M(92.0f));
        u1bVar.addView(r1bVar4, k1f.e(-1, -1, 55));
        ec ecVar7 = new ec(iwbVar, context, false);
        ecVar7.a(R.drawable.menu_feature_unique, kh6.M0(2131749725, null), kh6.M0(2131749726, null));
        r1bVar4.addView(r7[0], k1f.o(-1, -2));
        ec ecVar8 = new ec(iwbVar, context, false);
        ecVar8.a(R.drawable.menu_random, kh6.M0(2131749723, null), kh6.M0(2131749724, null));
        r1bVar4.addView(r7[1], k1f.o(-1, -2));
        ec ecVar9 = new ec(iwbVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(R.drawable.menu_feature_affect, kh6.M0(2131749721, null), kh6.M0(2131749722, null));
        r1bVar4.addView(ecVarArr3[2], k1f.o(-1, -2));
        r1bVar.setAlpha(1.0f);
        r1bVar2.setAlpha(0.0f);
        r1bVar3.setAlpha(0.0f);
        r1bVar4.setAlpha(0.0f);
        d3b d3bVar = new d3b(context, iwbVar, new tza(this, (byte) 15), new rza(this, (byte) 23), new rza(this, (byte) 24), new rza(this, (byte) 25), new rza(this, (byte) 26), new rza(this, (byte) 27), new rza(this, (byte) 28), new rza(this, (byte) 29));
        this.W1 = d3bVar;
        d3bVar.N.c.setOnClickListener(new rza(this, (byte) 20));
        int i12 = this.s0;
        d3bVar.setPadding(i12, 0, i12, 0);
        u1bVar.addView(d3bVar, k1f.e(-1, -2, 55));
        xs xsVar = this.i1;
        this.F1 = true;
        xsVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        lxb.h(i2, iwbVar, frameLayout);
        View view4 = new View(context);
        this.f2 = view4;
        lxb.h(i11, iwbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, k1f.a(-1.0f, 1.0f / bm.p, 55));
        l61 i13 = kwb.i(24, iwbVar, context, true);
        this.b2 = i13;
        i13.i(kh6.M0(2131747497, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = k1f.d(-1, 48.0f, dv7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = bm.M(14.0f) + this.s0;
        d.rightMargin = bm.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        u1bVar.addView(frameLayout, k1f.e(-1, 72, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        lxb.h(i2, iwbVar, frameLayout2);
        ic6 ic6Var3 = new ic6(context, null);
        this.d2 = ic6Var3;
        ic6Var3.setTextSize(1, 12.0f);
        lxb.X(ic6Var3, i4, iwbVar);
        lxb.G(ic6Var3, i4, iwbVar);
        ic6Var3.setGravity(17);
        frameLayout2.addView(ic6Var3, k1f.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        u1bVar.addView(frameLayout2, k1f.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new no7(this, (byte) 29));
        linearLayout3.setOnClickListener(new rza(this, (byte) 21));
        bn4 bn4Var = new bn4(context);
        this.R1 = bn4Var;
        u1bVar.addView(bn4Var, k1f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.g2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        u1bVar.addView(frameLayout3, k1f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        bm.E2(this.k1);
        u1bVar.addView(this.k1, k1f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        s1b s1bVar = new s1b(context);
        this.V1 = s1bVar;
        u1bVar.addView(s1bVar, k1f.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        bm.n2(new xx9(s1bVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, long j) {
        return j >= 0 ? njc.h(i).e() == j : we2.w(5, xi7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean B1(int i, long j) {
        if (j >= 0) {
            return njc.h(i).e() == j;
        }
        TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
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
        long n = gi3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(urb urbVar, String str, String str2, iwb iwbVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return urbVar.g(str, str2, null, null);
        }
        float M = bm.M(14.0f);
        TextView n1bVar = new n1b(urbVar.getContext(), M);
        n1bVar.setTypeface(bm.q1("fonts/rmono.ttf"));
        int i = 0;
        n1bVar.setTextSize(0, M);
        n1bVar.setLineSpacing(bm.M(2.0f), 1.0f);
        lxb.X(n1bVar, nwb.G6, iwbVar);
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
                spannableStringBuilder.setSpan(new rr4(nwb.y6, iwbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        n1bVar.setText(spannableStringBuilder);
        return urbVar.d(n1bVar, str);
    }

    public static void U0(urb urbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = kh6.M0(2131750341, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = kh6.M0(2131750334, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = kh6.M0(2131750342, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        urbVar.f(str, starGiftAttribute.name, u1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void b2(e eVar) {
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        jh0 jh0Var = new jh0();
        jh0Var.a = true;
        S.showAsSheet(eVar, jh0Var);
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
            spannableStringBuilder.setSpan(new db2((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new wo2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new wo2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        bm.L2(spannableStringBuilder, spannableString, "👌");
        bm.L2(spannableStringBuilder, spannableString2, "👍");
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
        kh6 D0 = kh6.D0();
        return kh6.a0(null, null, 2131742274, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String o1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? kh6.M0(2131750144, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return j07.m(r3.num, ',', sb);
    }

    public static String u1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return kh6.M0(2131749392, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return kh6.M0(2131749393, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return kh6.M0(2131749395, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return kh6.M0(2131749394, null);
        }
        if (!(starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
            return "";
        }
        int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        return i <= 0 ? "<0.1%" : fc.J0(i);
    }

    public static boolean y1(int i, TL_stars.StarGift starGift) {
        if (!b18.o(starGift)) {
            return false;
        }
        if (!xi7.s1(i).n4.x0.f) {
            return true;
        }
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !r2.s.f;
    }

    @Override // wz0, vy0
    public final boolean A() {
        if (this.T2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    public final TL_wallet.nftItem A2() {
        TL_wallet.nftItem nftitem = this.X2;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (!t2(v1)) {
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

    @Override // vy0
    public final boolean B() {
        if (this.T2.c(4) && this.W1.N.i0) {
            return false;
        }
        return this.c0;
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        wy0 wy0Var = new wy0(this, (byte) 11);
        this.L2 = wy0Var;
        return wy0Var;
    }

    public final boolean C1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!js8.A(tL_starGiftUnique) || !b18.o(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.X2 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || gi3.n(peer) != njc.h(this.a).e()) {
            return !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.D(this.a).y());
        }
        return true;
    }

    @Override // wz0
    public final int D0() {
        return bm.M(12.0f);
    }

    @Override // vy0
    public final boolean E(MotionEvent motionEvent) {
        if (this.T2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.N2;
    }

    public final void E1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.A2 = tL_starGiftUnique;
        j2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void F1(de deVar, pa7 pa7Var) {
        deVar.dismiss();
        this.D2 = true;
        g2(pa7Var, null);
        super.show();
    }

    public final void G1(de deVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            deVar.dismiss();
            this.F2 = true;
            i2(savedStarGift, null);
            super.show();
            return;
        }
        deVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            e41 Q = m41.b0(S).Q(R.raw.error, 36, kh6.M0(2131748287, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void H1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        l61 l61Var = this.b2;
        if (l61Var.R || v1 == null || y1(this.a, v1) || C1(v1)) {
            return;
        }
        boolean o = b18.o(v1);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
        long j = this.O1;
        if (o) {
            if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                j = njc.h(this.a).e();
            }
            long j2 = j;
            if (this.A2 == null || !this.B2 || j2 == njc.h(this.a).e()) {
                Y0(v1, j2, null, true, null);
                return;
            }
            j15 j15Var = new j15(getContext(), this.H0, v1, j2);
            j15Var.A1 = new kp1((Object) this, (Object) j15Var, (Object) v1, j2, (byte) 9);
            j15Var.show();
            return;
        }
        if (tL_starGiftUnique == null || !this.B2 || j == 0) {
            j = njc.h(this.a).e();
        }
        long j3 = j;
        jk jkVar = v1.resale_ton_only ? jk.b : jk.a;
        if (this.A2 == null || !this.B2 || j3 == njc.h(this.a).e()) {
            l61Var.setLoading(true);
            s5b.u(this.a, jkVar).E(v1, j3, null, true, new b0b(this, null, jkVar, v1, j3, null, true));
        } else {
            j15 j15Var2 = new j15(getContext(), this.H0, v1, j3);
            j15Var2.A1 = new aq1(this, j15Var2, v1, j3, jkVar, (byte) 4);
            j15Var2.show();
        }
    }

    public final void I1() {
        k1b k1bVar = this.R2;
        if (k1bVar != null && !k1bVar.I) {
            k1bVar.dismiss();
        }
        String q1 = q1();
        k1b k1bVar2 = new k1b(this, getContext(), q1, q1, this.H0);
        this.R2 = k1bVar2;
        k1bVar2.j2 = new dk9((Object) this, (byte) 10);
        k1bVar2.show();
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
        this.X1.setAlpha(this.T2.a(0));
        this.j2.setAlpha(this.T2.a(1));
        this.s2.setAlpha(this.T2.a(2));
        this.u2.setAlpha(this.T2.a(3));
        float a = 1.0f - this.T2.a(4);
        FrameLayout frameLayout = this.c2;
        frameLayout.setAlpha(a);
        j2b j2bVar = this.T2;
        d3b d3bVar = this.W1;
        d3bVar.d(j2bVar);
        ImageView imageView = d3bVar.S;
        if (this.T2.c(0) && (v1 = v1()) != null && !v1.crafted && B1(this.a, gi3.n(v1.owner_id))) {
            pa7 pa7Var = this.y2;
            if (pa7Var != null) {
                TLRPC.Message message = pa7Var.k;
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
            u1b u1bVar = this.P1;
            float b = u1bVar.b();
            this.V1.setAlpha(this.T2.a(0) * Utilities.l(bm.A1(b - r6.getHeight(), 0.0f, bm.M(32.0f))));
            u1bVar.c();
            u1bVar.invalidate();
            frameLayout.setVisibility(this.T2.c(4) ? 8 : 0);
            x2();
        }
        int i = 8;
        imageView.setVisibility(i);
        u1b u1bVar2 = this.P1;
        float b2 = u1bVar2.b();
        this.V1.setAlpha(this.T2.a(0) * Utilities.l(bm.A1(b2 - r6.getHeight(), 0.0f, bm.M(32.0f))));
        u1bVar2.c();
        u1bVar2.invalidate();
        frameLayout.setVisibility(this.T2.c(4) ? 8 : 0);
        x2();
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
            m41.c0("NULL_ERROR");
            return;
        }
        byte b = 1;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new c1b(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                b18.u(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                m41.e0(tL_error);
                return;
            } else {
                kwb.x(null, 2131750640, m41.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.t0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = kh6.M0(2131749840, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = nwb.j5;
        lxb.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((kh6.a0 ? 5 : 3) | 48);
        textView.setText(bm.V2(kh6.M0(2131749844, null)));
        linearLayout.addView(textView, k1f.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(kh6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), kh6.a0 ? 0 : bm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        lxb.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((kh6.a0 ? 5 : 3) | 48);
        textView2.setText(bm.V2(kh6.M0(2131749843, null)));
        if (kh6.a0) {
            linearLayout2.addView(textView2, k1f.o(-1, -2));
            linearLayout2.addView(imageView, k1f.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, k1f.o(-2, -2));
            linearLayout2.addView(textView2, k1f.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(kh6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), kh6.a0 ? 0 : bm.M(11.0f), 0);
        lxb.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        lxb.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((kh6.a0 ? 5 : 3) | 48);
        textView3.setText(bm.V2(kh6.M0(2131749842, null)));
        if (kh6.a0) {
            linearLayout3.addView(textView3, k1f.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, k1f.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, k1f.o(-2, -2));
            linearLayout3.addView(textView3, k1f.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(kh6.M0(2131749839, null), new zma(this));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            lxb.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            op9.q(textView4, (kh6.a0 ? i : 3) | 48, null, 2131749841);
            linearLayout.addView(textView4, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(kh6.M0(2131747497, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(deVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    public final void L1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (!b18.z(v1)) {
            y7b.j1(getContext(), this.a, v1, new f1b(this, v1, (byte) 2), this.H0);
        } else if (c1()) {
            Q1();
        } else {
            b18.u(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v1.fixed_sale));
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
        xyc xycVar = this.Y2;
        if (xycVar != null) {
            i = ((e) xycVar.c).currentAccount;
            if (!t1d.G(i, xycVar.a.slug)) {
                xyc xycVar2 = this.Y2;
                t1d t1dVar = xycVar2.c.p0;
                if (t1dVar == null || (nftitem = xycVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(t1dVar.Q0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    m41 j3 = j();
                    iwb iwbVar = this.H0;
                    TL_stars.TL_starGiftUnique v1 = v1();
                    ArrayList arrayList2 = new ArrayList(xi7.s1(i2).n4.A0.f);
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
                            s5b v = s5b.v(i2, z);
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
                            spannableString.setSpan(new m1b(new boolean[1], i2, context, iwbVar, j, str9, str6), 0, spannableString.length(), 33);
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
                        spannableString2.setSpan(new m1b(new boolean[1], i2, context, iwbVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        v1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = kh6.V(null, null, 2131742690, objArr);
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
                        V = kh6.V(null, null, 2131742691, spannableStringBuilder, k10.g(1, arrayList3));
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
            xyc xycVar3 = this.Y2;
            dismiss();
            Objects.requireNonNull(xycVar3);
            bm.g3(new jea(xycVar3, (byte) 18), 250L);
        }
    }

    public final void N1() {
        if (njc.h(this.a).p() && (D1(this.a, v1()) || this.Q2)) {
            w2(false);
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
        long n = gi3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(kh6.a0(null, null, 2131749773, j07.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131749775, null));
        if (!njc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            wo2 wo2Var = this.P2;
            if (wo2Var == null) {
                wo2Var = new wo2(R.drawable.msg_mini_lock3, 0);
                this.P2 = wo2Var;
            }
            spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        l61 l61Var = this.b2;
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new rza(this, (byte) 8));
        this.W1.setWearPreview(xi7.s1(this.a).b2(n));
        v2(2, true, null);
    }

    public final void O1(boolean z) {
        int i;
        pa7 pa7Var = this.y2;
        int i2 = 0;
        if (pa7Var != null) {
            TLRPC.Message message = pa7Var.k;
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
            alertDialog$Builder.a.S = kh6.M0(2131749717, null);
            alertDialog$Builder.a.U = kh6.a0(null, null, 2131749718, kh6.x(i, true));
            k10.u(null, 2131747497, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(v1.gift_address) && !xi7.s1(this.a).n4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = kh6.M0(2131749732, null);
            alertDialog$Builder2.a.U = kh6.M0(2131749733, null);
            k10.u(null, 2131747497, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.a(this.a, v1.gift_id, v1.getDocument(), v1.title);
            if (a1()) {
                g2b g2bVar = this.W1.N;
                TL_stars.TL_starGiftUnique v12 = v1();
                if (v12 == null) {
                    g2bVar.getClass();
                } else {
                    while (true) {
                        e2b[] e2bVarArr = g2bVar.n;
                        if (i2 >= e2bVarArr.length) {
                            break;
                        }
                        e2b e2bVar = e2bVarArr[i2];
                        TL_stars.StarGift starGift = e2bVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            e2bVar.a(v12, true);
                            break;
                        }
                        i2++;
                    }
                    g2bVar.d(true);
                }
            }
        }
        this.W1.N.setOnCraft(new a0b(this, b));
        if (this.O2 == null) {
            hl9 hl9Var = new hl9(this.a, v1.gift_id);
            this.O2 = hl9Var;
            hl9Var.a();
        }
        this.W1.N.setOnAddGift(new f1b(this, v1, b));
        this.W1.N.setOnClose(new h1b(this, b));
        v2(4, true, null);
    }

    @Override // wz0
    public final boolean P0() {
        return false;
    }

    public final void P1(long j) {
        byte b = 0;
        if (j <= 0 || !bkc.c(xi7.s1(this.a).Y1(j))) {
            new a35(getContext(), this.a, j, null, new wza(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, bm.V2(kh6.a0(null, null, 2131743330, gi3.s(j)))).k(false);
        }
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        byte b = 0;
        if (v1 == null || !v1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = kh6.M0(2131750216, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131749596, null);
            alertDialog$Builder.j(kh6.M0(2131750386, null), new j0b(this, b));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (c1()) {
            h18 h18Var = new h18(this.a, this.H0, new d0b(this, r5, v1, (byte) 1), getContext());
            h18[] h18VarArr = {h18Var};
            jk jkVar = jk.b;
            long j = v1.getResellAmount(jkVar).b;
            h18Var.q1 = true;
            h18Var.r1 = j;
            h18Var.n1.setText(kh6.M0(2131750216, null));
            if (j > 0) {
                String b2 = ik.j(j, jkVar).b();
                EditTextBoldCursor editTextBoldCursor = h18Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                h18Var.s1 = true;
                editTextBoldCursor.setText(b2);
                h18Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            h18Var.y0(h18Var.o1);
            h18VarArr[0].show();
        }
    }

    public final void R1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (c1()) {
            h18[] h18VarArr = new h18[1];
            h18VarArr[0] = new h18(this.a, this.H0, new d0b(this, h18VarArr, v1, (byte) 0), getContext());
            fs fsVar = xi7.s1(this.a).n4;
            h18 h18Var = h18VarArr[0];
            boolean z = (v1 == null || !v1.onchain_sale) ? fsVar.t.f : v1.fixed_sale;
            h18Var.t1 = z;
            if (!h18Var.q1) {
                h18Var.n1.setText(kh6.M0(z ? 2131749474 : 2131749461, null));
            }
            h18Var.y0(h18Var.o1);
            h18VarArr[0].show();
        }
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            iwb iwbVar = this.H0;
            l61 l61Var = this.b2;
            Objects.requireNonNull(l61Var);
            io7 io7Var = new io7(l61Var, (byte) 6);
            m41 j = j();
            tza tzaVar = new tza(this, (byte) 7);
            HashMap hashMap = b18.a;
            if (v1 == null || TextUtils.isEmpty(v1.slug)) {
                return;
            }
            TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
            cancelstargiftonchainsale.slug = v1.slug;
            b18.r(context, i, cancelstargiftonchainsale, Boolean.valueOf(v1.fixed_sale), iwbVar, io7Var, j, new na5(v1, context, i, iwbVar, b18.j(v1), tzaVar));
        }
    }

    public final void T1(long j) {
        yl5 yl5Var = this.t3;
        if (yl5Var != null) {
            yl5Var.f(true);
            this.t3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S == null || bkc.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == njc.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void U1(boolean z, u11 u11Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        vh vhVar = new vh((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.a0 = b;
        twoStepVerificationActivity.c0 = vhVar;
        twoStepVerificationActivity.b0 = n1();
        twoStepVerificationActivity.x0(new n0b(this, runnable, u11Var, twoStepVerificationActivity));
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        t2b t2bVar;
        Runnable runnable;
        Runnable nx8Var;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = kh6.M0(2131750341, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = kh6.M0(2131750334, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = kh6.M0(2131750342, null);
            c = 0;
        }
        if (this.H2 || ((t2bVar = this.G2) != null && t2bVar.o)) {
            y2b y2bVar = new y2b(getContext(), this.H0, new a0b(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            urb urbVar = this.Z1;
            tableRow.addView(new trb(urbVar, M0), layoutParams);
            tableRow.addView(new rrb(urbVar, y2bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            urbVar.addView(tableRow);
            t2b t2bVar2 = this.G2;
            if (t2bVar2 != null) {
                if (c == 0) {
                    t2bVar2.d = y2bVar;
                }
                if (c == 1) {
                    t2bVar2.c = y2bVar;
                }
                if (c == 2) {
                    t2bVar2.b = y2bVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        h61[] h61VarArr = new h61[1];
        Integer[] numArr = new Integer[1];
        String u1 = u1(starGiftAttribute.rarity, numArr);
        boolean z = this.J2 != null && (m1() instanceof TL_stars.TL_starGiftUnique);
        if (z) {
            nx8Var = new fqa((Object) this, (Object) starGiftAttribute, (byte) 6);
        } else {
            if (!(starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
                runnable = null;
                TableRow f = this.Z1.f(M0, starGiftAttribute.name, u1, runnable, numArr[0]);
                h61VarArr[0] = (h61) ((rrb) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof rrb) {
                    rrb rrbVar = (rrb) childAt;
                    if (rrbVar.getChildCount() > 0 && (rrbVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) rrbVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (i61 i61Var : (i61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), i61.class)) {
                                i61Var.n = bm.M(1.0f);
                                int w0 = nwb.w0(nwb.I6, this.H0);
                                Integer num = i61Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(w0);
                                    i61Var.f = num;
                                }
                                i61Var.h = num.intValue() == w0 ? 0.12f : 0.14f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new s0b(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), bm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    k91 k91Var = new k91(getContext(), nwb.w0(nwb.I6, this.H0));
                    k91Var.setContentDescription(kh6.M0(2131749689, null));
                    k91Var.setOnClickListener(new lra(f, (byte) 3));
                    w7f.b(k91Var, 0.15f, 1.5f);
                    viewGroup.addView(k91Var, k1f.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new ln3(runnable, (byte) 8));
                return;
            }
            nx8Var = new nx8((Object) this, (Object) zArr, (Object) starGiftAttribute, (Object) h61VarArr, (byte) 26);
        }
        runnable = nx8Var;
        TableRow f2 = this.Z1.f(M0, starGiftAttribute.name, u1, runnable, numArr[0]);
        h61VarArr[0] = (h61) ((rrb) f2.getChildAt(1)).getChildAt(0);
        if (z) {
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
        yl5 yl5Var = this.t3;
        if (yl5Var != null) {
            yl5Var.f(true);
            this.t3 = null;
        }
        if (s2()) {
            return;
        }
        pa7 pa7Var = this.y2;
        if (pa7Var != null && (message3 = pa7Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    pa7 pa7Var2 = this.y2;
                    if (pa7Var2 != null && (message2 = pa7Var2.k) != null) {
                        TLRPC.MessageAction messageAction2 = message2.action;
                        if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            i3 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_transfer_at;
                            r2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    TL_stars.SavedStarGift savedStarGift = this.w2;
                    i3 = savedStarGift != null ? savedStarGift.can_transfer_at : 0;
                    r2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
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
                        b25 b25Var = new b25();
                        b25Var.a = kh6.M0(2131749854, null);
                        b25Var.c = true;
                        b25Var.d = max;
                        b25Var.e = new dh(this, currentTime, i2, max, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        d25 d25Var = new d25(context2, i4, false, yk0.a(i4).b(), null, b25Var, this.H0);
                        d25[] d25VarArr = {d25Var};
                        d25Var.show();
                        return;
                    }
                }
                pa7 pa7Var3 = this.y2;
                if (pa7Var3 == null || (message = pa7Var3.k) == null) {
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
                        b25 b25Var2 = new b25();
                        b25Var2.a = kh6.M0(2131749854, null);
                        b25Var2.c = true;
                        b25Var2.d = max;
                        b25Var2.e = new dh(this, currentTime2, i2, max, d25VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        d25 d25Var2 = new d25(context22, i42, false, yk0.a(i42).b(), null, b25Var2, this.H0);
                        d25[] d25VarArr2 = {d25Var2};
                        d25Var2.show();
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
        iwb iwbVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lxb.s(imageView, i3, iwbVar, mode);
        linearLayout.addView(imageView, k1f.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = nwb.r5;
        lxb.X(textView, i4, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, k1f.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            lxb.s(imageView2, i4, this.H0, mode);
            linearLayout.addView(imageView2, k1f.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, glc glcVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder V2;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
            str = bkc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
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
        linearLayout.addView(new i2b(getContext(), v1, chat), k1f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        lxb.X(textView, nwb.j5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            V2 = spannableStringBuilder;
        } else {
            V2 = bm.V2(j2 > 0 ? kh6.K("Gift2TransferPriceText", (int) j2, ',', n1(), gi3.s(j)) : kh6.a0(null, null, 2131749853, n1(), str));
        }
        textView.setText(V2);
        linearLayout.addView(textView, k1f.t(-1, -2, 48, 24, 4, 24, 4));
        urb urbVar = new urb(getContext(), this.H0);
        U0(urbVar, s5b.i(v1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(urbVar, s5b.i(v1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(urbVar, s5b.i(v1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(v1.slug) && (v1.flags & 256) != 0) {
            lj0.h();
            urbVar.g(kh6.M0(2131749346, null), k10.i("~", lj0.f(v1.value_currency, lj0.h().g(v1.value_currency), v1.value_amount, true)), null, null);
        }
        linearLayout.addView(urbVar, k1f.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? y7b.T0(kh6.a0(null, null, 2131749860, Integer.valueOf((int) j2))) : kh6.M0(2131749861, null), new c82(glcVar, (byte) 3));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.V0 = z;
        deVar.show();
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            s5b.v(this.a, false).M(l1());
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
            s5b.v(this.a, false).M(l1());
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
                this.j3 = null;
                this.H2 = false;
                k5b k5bVar = this.x2;
                if (k5bVar != null) {
                    k5bVar.d();
                } else {
                    s5b.v(this.a, false).M(this.O1);
                }
                bm.f3(runnable);
                return;
            }
        }
        if (this.x2 == null) {
            s5b.v(this.a, false).M(l1());
        }
        this.H2 = true;
        this.w2 = null;
        this.v2 = false;
        pa7 pa7Var = new pa7(this.a, message, false, false);
        pa7Var.M5();
        g2(pa7Var, this.x2);
        this.j3 = null;
        this.H2 = false;
        bm.f3(runnable);
    }

    public final void X1(long j, glc glcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            pa7 pa7Var = this.y2;
            if (pa7Var == null || (message = pa7Var.k) == null) {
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
        W1(j, j2, null, true, glcVar);
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, j15 j15Var) {
        m41 j2;
        k5b k5bVar = this.x2;
        if (j15Var != null) {
            my0 my0Var = j15Var.c;
            bm.w1(my0Var.findFocus());
            j2 = new m41(my0Var, this.H0);
        } else {
            j2 = j();
        }
        byte b = 0;
        b18.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new g0b(this, j15Var, b), j2, new h0b(this, j15Var, b), new i0b(k5bVar, tL_starGiftUnique, (byte) 0));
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
        yl5 yl5Var = this.t3;
        if (yl5Var != null) {
            yl5Var.f(true);
            this.t3 = null;
        }
        if (this.U2 != null || (p1 = p1()) == null) {
            return;
        }
        pa7 pa7Var = this.y2;
        long j4 = this.O1;
        if (pa7Var != null) {
            TLRPC.MessageAction messageAction = pa7Var.k.action;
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
            z4 = tL_messageActionStarGift.prepaid_upgrade ? gi3.n(tL_messageActionStarGift.from_id) != this.y2.a1() : tL_messageActionStarGift.upgrade_separate;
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
            textView.setText(kh6.M0(z3 ? 2131750352 : 2131750353, null));
        } else if (z2) {
            textView.setText(kh6.M0(2131750350, null));
        } else {
            textView.setText(kh6.M0(2131750351, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        mi2 mi2Var = this.n2;
        mi2Var.a(z5, false);
        if (this.j3 == null) {
            s5b.v(this.a, false).H(j2, new wza(this, (byte) 2));
        } else if (j3 > j || this.n3 != null) {
            Z1();
            return;
        }
        if (j3 > j || this.n3 != null) {
            return;
        }
        this.m3 = true;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        if (TextUtils.isEmpty(str)) {
            TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = mi2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = p1;
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = xi7.s1(this.a).j1(j4);
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = fy0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new i1b(this, (byte) 0));
    }

    public final boolean Z0() {
        TLRPC.Peer peer;
        if (p1() == null) {
            return false;
        }
        pa7 pa7Var = this.y2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (pa7Var != null) {
            TLRPC.MessageAction messageAction = pa7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!pa7Var.P3() || ((pa7.B0(this.y2.k) > njc.h(this.a).e() ? 1 : (pa7.B0(this.y2.k) == njc.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && B1(this.a, gi3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) xi7.s1(this.a).n4.G3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.y2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                int g = ((int) xi7.s1(this.a).n4.G3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
        pa7 pa7Var = this.y2;
        if (pa7Var != null) {
            TLRPC.MessageAction messageAction = pa7Var.k.action;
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
        if (this.j3 != null) {
            if (j > 0 || this.n3 != null) {
                long j2 = 0;
                if (this.n3 != null) {
                    for (int i2 = 0; i2 < this.n3.invoice.prices.size(); i2++) {
                        j2 += this.n3.invoice.prices.get(i2).amount;
                    }
                }
                t2b t2bVar = this.G2;
                d3b d3bVar = this.W1;
                if (t2bVar == null) {
                    t2bVar = new t2b(d3bVar);
                    this.G2 = t2bVar;
                }
                ArrayList arrayList = this.j3;
                d3b d3bVar2 = t2bVar.a;
                ArrayList arrayList2 = t2bVar.g;
                ArrayList arrayList3 = t2bVar.f;
                ArrayList arrayList4 = t2bVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((r2b) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = s5b.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    r2b r2bVar = new r2b(d3bVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (d3bVar2.isAttachedToWindow() && r2bVar.c) {
                        r2bVar.d.I();
                    }
                    arrayList4.add(r2bVar);
                }
                ArrayList j4 = s5b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new q2b((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = s5b.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new s2b((TL_stars.starGiftAttributePattern) obj4));
                }
                d3bVar.setPreviewingAttributes(this.j3);
                long j6 = this.O1;
                if (z) {
                    z2 = true;
                    d3bVar.i(1, kh6.M0(2131750013, null), kh6.a0(null, null, 2131750014, gi3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    d3bVar.i(1, kh6.M0(2131749791, null), kh6.M0(2131749792, null), null);
                }
                l61 l61Var = this.b2;
                l61Var.setFilled(z2);
                l61Var.g(null, z2);
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.l3 != null) {
                        for (int i7 = 0; i7 < this.l3.size(); i7++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) this.l3.get(i7);
                            if (starGiftUpgradePrice.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    ArrayList arrayList5 = this.k3;
                    FrameLayout frameLayout = this.e2;
                    if (arrayList5 == null || starGiftUpgradePrice == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.d2.setText(bm.H2(bm.Q2("**" + kh6.M0(2131749810, null) + "**", -1, 0, new tza(this, (byte) 4), null), false, bm.M(0.6666667f), bm.M(0.66f)));
                    }
                    x2();
                    wo2[] wo2VarArr = this.o3;
                    if (z) {
                        l61Var.i(y7b.U0(kh6.a0(null, null, 2131750018, Long.valueOf(j2)), 1.13f, wo2VarArr), true, true);
                    } else {
                        l61Var.i(y7b.U0(kh6.a0(null, null, 2131749817, Long.valueOf(j2)), 1.13f, wo2VarArr), true, true);
                    }
                } else {
                    l61Var.i(kh6.M0(2131751775, null), true, true);
                }
                l61Var.setOnClickListener(new rza(this, (byte) 10));
                View view = this.l2;
                ec[] ecVarArr = this.k2;
                LinearLayout linearLayout = this.m2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    ec ecVar = ecVarArr[0];
                    String M03 = kh6.M0(2131749805, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = kh6.a0(null, null, 2131750017, gi3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = kh6.M0(2131749807, null);
                    }
                    ecVar.a(R.drawable.menu_feature_unique, M03, M0);
                    ec ecVar2 = ecVarArr[i];
                    String M04 = kh6.M0(2131749802, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = gi3.r(this.a, j6);
                        M02 = kh6.a0(null, null, 2131750016, objArr);
                    } else {
                        M02 = kh6.M0(2131749804, null);
                    }
                    ecVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ecVarArr[b].a(R.drawable.menu_feature_tradable, kh6.M0(2131749799, null), z ? kh6.a0(null, null, 2131750015, gi3.r(this.a, j6)) : kh6.M0(2131749801, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ecVarArr[0].a(R.drawable.menu_feature_unique, kh6.M0(2131749805, null), kh6.M0(2131749330, null));
                    ecVarArr[1].a(R.drawable.menu_feature_tradable, kh6.M0(2131749799, null), kh6.M0(2131749328, null));
                    ecVarArr[2].a(R.drawable.menu_wear, kh6.M0(2131749325, null), kh6.M0(2131749326, null));
                }
                bm.f3(new vza(this, j2, b));
            }
        }
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null || v1.crafted || b18.o(v1) || !B1(this.a, gi3.n(v1.owner_id))) {
            return false;
        }
        pa7 pa7Var = this.y2;
        if (pa7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                i = savedStarGift.can_craft_at;
            }
        }
        TLRPC.Message message = pa7Var.k;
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
        if (s2() || A2() == null || v1 == null || TextUtils.isEmpty(v1.slug)) {
            return;
        }
        b25 b25Var = new b25();
        b25Var.a = kh6.M0(2131749854, null);
        b25Var.b = true;
        b25Var.e = new jp9(this, r1, (byte) 11);
        Context context = getContext();
        int i = this.a;
        d25 d25Var = new d25(context, i, false, yk0.a(i).b(), null, b25Var, this.H0);
        d25[] d25VarArr = {d25Var};
        d25Var.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b1() {
        if (this.X2 == null && p1() != null) {
            pa7 pa7Var = this.y2;
            if (pa7Var != null) {
                TLRPC.Message message = pa7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean P3 = pa7Var.P3();
                            boolean z = pa7.B0(this.y2.k) == njc.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return B1(this.a, gi3.n(peer));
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
        if (this.X2 == null && !C1(v1) && !z1(v1) && (!b18.z(v1) || !A1(this.a, gi3.n(v1.owner_id)))) {
            return false;
        }
        fs fsVar = xi7.s1(this.a).n4;
        if (fsVar.x0.f) {
            return fsVar.s.f || fsVar.t.f || C1(v1);
        }
        return false;
    }

    public final SpannableStringBuilder c2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = gi3.q(xi7.s1(this.a).b2(gi3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return bm.Q2(kh6.a0(null, null, 2131749994, k10.i("@", q)), -1, 0, new c0b(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void d1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = kh6.M0(2131750218, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131750219, null);
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            alertDialog$Builder.j(kh6.M0(2131747471, null), new e1b(this, v1, (byte) 1));
        }
        js8.y(null, 2131752563, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder d2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return c2(starGift.released_by);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.J3;
        d3b d3bVar = this.W1;
        if (i != i3) {
            if (i == dv7.e4) {
                d3bVar.setInWallet(this.a3 == null && this.X2 == null && t2(v1()));
                return;
            }
            return;
        }
        if (this.x2 == ((j5b) objArr[1])) {
            g2b g2bVar = d3bVar.N;
            if (g2bVar == null || !g2bVar.i0) {
                y2();
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        if (this.T2.c(4) && this.W1.N.i0) {
            return;
        }
        hl9 hl9Var = this.O2;
        if (hl9Var != null) {
            hl9Var.b();
            this.O2 = null;
        }
        t2b t2bVar = this.G2;
        if (t2bVar != null) {
            t2bVar.a();
        }
        super.dismiss();
    }

    public final void e1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, u11 u11Var, d25 d25Var) {
        TL_wallet.nftItem A2 = A2();
        TL_stars.TL_starGiftUnique v1 = v1();
        if (A2 == null || v1 == null || TextUtils.isEmpty(v1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.X2 != null;
        String n1 = n1();
        u11Var.d();
        r0b r0bVar = new r0b(this, j2, u11Var, j, v1, A2, d25Var, z, n1);
        if (stargiftdepositpayload != null) {
            r0bVar.a(stargiftdepositpayload);
            return;
        }
        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
        depositstargift.peer = xi7.s1(this.a).j1(j);
        depositstargift.slug = v1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new tc(b), new wv0((Object) this, (Object) u11Var, (Object) d25Var, (Object) r0bVar, (byte) 16));
    }

    public final void f1(long j, glc glcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                pa7 pa7Var = this.y2;
                if (pa7Var == null || (message = pa7Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = gi3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.O1;
            }
            long j3 = n;
            if (j2 <= 0) {
                TL_stars.transferStarGift transferstargift = new TL_stars.transferStarGift();
                transferstargift.stargift = p1;
                transferstargift.to_id = xi7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new iv6(this, glcVar, j, j3, (byte) 2));
                return;
            }
            s5b v = s5b.v(this.a, false);
            if (!v.e) {
                v.o(new g99((Object) this, (Object) v, j, (Object) glcVar, (byte) 4));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = p1;
            tL_inputInvoiceStarGiftTransfer.to_id = xi7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = fy0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new nf5(this, tL_inputInvoiceStarGiftTransfer, j, j3, glcVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g1() {
        TL_stars.InputSavedStarGift p1;
        long j;
        l61 l61Var = this.b2;
        if (l61Var.R || (p1 = p1()) == null) {
            return;
        }
        pa7 pa7Var = this.y2;
        String str = null;
        long j2 = 0;
        if (pa7Var != null) {
            TLRPC.MessageAction messageAction = pa7Var.k.action;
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
        if (j > 0 || this.n3 != null) {
            l61Var.setLoading(true);
            int i = 0;
            Object[] objArr = 0;
            mi2 mi2Var = this.n2;
            if (j > 0) {
                TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                upgradestargift.keep_original_details = mi2Var.a.q;
                upgradestargift.stargift = p1;
                ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new u0b(this, p1, objArr == true ? 1 : 0));
                return;
            }
            s5b v = s5b.v(this.a, false);
            if (!v.e) {
                v.o(new fqa((Object) this, (Object) v, (byte) 9));
                return;
            }
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = this.n3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = mi2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = p1;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = xi7.s1(this.a).j1(this.O1);
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = this.n3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new ou0((Object) this, (Object) str, (Object) p1, j2, (byte) 5));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:320:0x037e, code lost:
    
        if (B1(r57.a, gi3.n(r6)) != false) goto L162;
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
        r4 = kh6.a0(null, null, 2131750117, r35);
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
    
        r4 = kh6.a0(null, null, 2131750095, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0405, code lost:
    
        if (r24 == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0407, code lost:
    
        r4 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x040c, code lost:
    
        r4 = kh6.K(r4, (int) r8, ',', r35);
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
    
        r4 = kh6.H(',', r4, (int) r8);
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
    /* JADX WARN: Removed duplicated region for block: B:123:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x07d3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0895  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0967  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x08ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x07ee  */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [h61[], trb[], wo2[]] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g2(pa7 pa7Var, k5b k5bVar) {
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
        urb urbVar;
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
        t2b t2bVar;
        String str6;
        String str7;
        boolean z16;
        float f;
        String M04;
        ic6 ic6Var;
        int i5;
        int i6;
        TLObject b2;
        boolean z17;
        boolean z18;
        t2b t2bVar2;
        TL_stars.InputSavedStarGift p1;
        if (pa7Var == null || pa7Var.k == null) {
            return;
        }
        boolean z19 = false;
        this.v2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities5 = null;
        this.w2 = null;
        this.y2 = pa7Var;
        this.x2 = k5bVar;
        this.V1.set(pa7Var);
        long e = njc.h(this.a).e();
        boolean z20 = pa7.B0(pa7Var.k) == e;
        TLRPC.MessageAction messageAction = pa7Var.k.action;
        boolean z21 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        d3b d3bVar = this.W1;
        l61 l61Var = this.b2;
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
                        xi7 s1 = xi7.s1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        b2 = s1.b2(peer4 != null ? gi3.n(peer4) : pa7Var.a1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z22 = tL_messageActionStarGiftUnique.refunded;
                    j2(tL_starGiftUnique, z22, b2, tL_messageActionStarGiftUnique.message);
                    z15 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift5 = tL_messageActionStarGiftUnique.gift;
                    boolean z23 = (tL_messageActionStarGiftUnique.upgrade ^ true) == pa7Var.P3();
                    if (pa7.B0(pa7Var.k) == e) {
                        z23 = false;
                    }
                    if (!this.E2 && !this.F2 && this.y2 != null && (p1 = p1()) != null) {
                        this.E2 = true;
                        s5b.v(this.a, false).J(p1, new wza(this, b));
                    }
                    if (this.H2 || (t2bVar2 = this.G2) == null || !t2bVar2.o || (r5 = t2bVar2.l) == null) {
                        z17 = z23;
                        z18 = z22;
                    } else {
                        z17 = z23;
                        if (starGift5 != null) {
                            z18 = z22;
                        } else {
                            z18 = z22;
                        }
                        t2bVar2.a();
                        this.G2 = null;
                        d3bVar.b.setAlpha(1.0f);
                        d3bVar.c.setAlpha(0.0f);
                    }
                    z3 = false;
                    peer3 = null;
                    z7 = z20;
                    starGift2 = starGift5;
                    z14 = z17;
                    z13 = z18;
                    z11 = true;
                    str4 = null;
                    if (this.g3) {
                        l61Var.setFilled(z11);
                        l61Var.i(kh6.M0(2131749734, str4), false, z11);
                        l61Var.setOnClickListener(new rza(this, (byte) 17));
                    }
                    if (starGift2 != null) {
                        str6 = null;
                        str7 = null;
                    } else {
                        str6 = starGift2.owner_address;
                        str7 = starGift2.gift_address;
                    }
                    z16 = starGift2 == null && starGift2.host_id != null;
                    ic6 ic6Var2 = this.Y1;
                    if (z13) {
                        f = 0.66f;
                        if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                            ic6Var2.setVisibility(0);
                            ic6Var2.setText(bm.H2(bm.Q2(kh6.M0(2131750133, null), -1, 0, new c0b(this, str7, (byte) 2), null), true, bm.M(2.6666667f), bm.M(0.66f)));
                            lxb.X(ic6Var2, nwb.q5, this.H0);
                        } else if (TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && z19 && !z7) {
                            ic6Var2.setVisibility(0);
                            if (z14) {
                                M04 = kh6.a0(null, null, (tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750039 : 2131750038, gi3.s(pa7.B0(pa7Var.k)));
                            } else {
                                M04 = kh6.M0((tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750132 : 2131750131, null);
                            }
                            ic6Var2.setText(M04);
                            lxb.X(ic6Var2, nwb.q5, this.H0);
                        } else {
                            ic6Var2.setVisibility(8);
                        }
                    } else {
                        f = 0.66f;
                        ic6Var2.setVisibility(0);
                        ic6Var2.setText(kh6.M0(2131749996, null));
                        lxb.X(ic6Var2, nwb.q7, this.H0);
                    }
                    ic6Var = this.a2;
                    if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                        ic6Var.setVisibility(0);
                        ic6Var.setText(bm.H2(bm.Q2(kh6.M0(2131750133, null), -1, 0, new c0b(this, str7, (byte) 3), null), true, bm.M(2.6666667f), bm.M(f)));
                    } else if (z3 && !z13 && starGift2 != null && A1(this.a, l1()) && peer3 == null) {
                        ic6Var.setVisibility(0);
                        byte b3 = 11;
                        if (l1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z15) {
                                i5 = 0;
                                i6 = 2131750006;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i5 = 0;
                                spannableStringBuilder.setSpan(new wo2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i6 = 2131750009;
                            }
                            spannableStringBuilder.append((CharSequence) bm.Q2(kh6.M0(i6, null), -1, i5, new tza(this, b3), null));
                            ic6Var.setText(bm.H2(spannableStringBuilder, true, bm.M(2.6666667f), bm.M(f)));
                        } else {
                            ic6Var.setText(bm.H2(bm.Q2(kh6.M0(z15 ? 2131750205 : 2131750206, null), -1, 0, new tza(this, b3), null), true, bm.M(2.6666667f), bm.M(f)));
                        }
                    } else {
                        ic6Var.setVisibility(8);
                    }
                    if (this.W2) {
                        v2(0, false, null);
                        this.i1.m0(1);
                        this.W2 = false;
                    }
                    this.k1.setTitle(this.N2);
                    y2();
                }
                return;
            }
        }
        byte b4 = 2;
        if (!this.H2 && (t2bVar = this.G2) != null && t2bVar.o && t2bVar.l != null) {
            t2bVar.a();
            this.G2 = null;
            d3bVar.b.setVisibility(0);
            d3bVar.c.setVisibility(4);
        }
        boolean P3 = pa7Var.P3();
        if (z20) {
            P3 = false;
        }
        TLRPC.Message message = pa7Var.k;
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
        String s = gi3.s(j4);
        boolean v = bkc.v(xi7.s1(this.a).X1(Long.valueOf(j4)));
        boolean z31 = peer != null && gi3.n(peer) < 0;
        boolean D1 = D1(this.a, v1());
        q1();
        d3bVar.f(starGift, false, false, D1);
        d3bVar.setShowOptions(b1());
        if (z20) {
            if (i == 0 || starGift.title == null) {
                z7 = z20;
                z8 = P3;
                str5 = null;
                M03 = kh6.M0(2131749880, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = z20;
                sb.append(starGift.title);
                sb.append(" #");
                z8 = P3;
                M03 = j07.m(i, ',', sb);
                str5 = null;
            }
            this.N2 = M03;
            CharSequence charSequence4 = str5;
            if (!z) {
                if (z4) {
                    charSequence4 = bm.V2(kh6.M0(2131749937, str5));
                } else if (j > 0) {
                    charSequence4 = bm.V2(kh6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = bm.V2(kh6.M0(2131749944, null));
                }
            }
            d3bVar.i(0, M03, charSequence4, d2(starGift));
        } else {
            z7 = z20;
            z8 = P3;
            if (!z31 || this.v2) {
                if ((z8 || z4) && j2 > 0) {
                    String M05 = kh6.M0(z8 ? 2131749877 : 2131749881, null);
                    this.N2 = M05;
                    if (z) {
                        a0 = null;
                    } else if (z8) {
                        tL_textWithEntities2 = tL_textWithEntities;
                        a0 = kh6.a0(null, null, 2131750101, s);
                        d3bVar.i(0, M05, a0, d2(starGift));
                        tL_textWithEntities3 = tL_textWithEntities2;
                        z9 = z6;
                        starGift2 = starGift;
                    } else {
                        a0 = kh6.M0(2131750100, null);
                    }
                    tL_textWithEntities2 = tL_textWithEntities;
                    d3bVar.i(0, M05, a0, d2(starGift));
                    tL_textWithEntities3 = tL_textWithEntities2;
                    z9 = z6;
                    starGift2 = starGift;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities7 = tL_textWithEntities;
                    if (i == 0 || starGift.title == null) {
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = kh6.M0(z8 ? 2131749877 : 2131749881, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift.title);
                        sb2.append(" #");
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = j07.m(i, ',', sb2);
                    }
                    this.N2 = M0;
                    if (z) {
                        z9 = z10;
                        tL_textWithEntities3 = tL_textWithEntities7;
                        starGift2 = starGift3;
                        concat = null;
                        i2 = 0;
                    } else {
                        if (!v && p1() != null) {
                            pa7 pa7Var2 = this.y2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (pa7Var2 != null) {
                                TLRPC.MessageAction messageAction3 = pa7Var2.k.action;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z32 = tL_messageActionStarGift2.peer != null;
                                    pa7Var2.P3();
                                    pa7.B0(this.y2.k);
                                    njc.h(this.a).e();
                                    z9 = z10;
                                    int g = ((int) xi7.s1(this.a).n4.G3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.y2.k.date);
                                    if (z32) {
                                        TLRPC.Peer peer9 = tL_messageActionStarGift2.peer;
                                        if (peer9 != null) {
                                            tL_textWithEntities3 = tL_textWithEntities7;
                                        }
                                        tL_textWithEntities3 = tL_textWithEntities7;
                                        if (z8) {
                                            str2 = null;
                                            str3 = kh6.M0(!z9 ? z31 ? 2131750125 : 2131750130 : z31 ? 2131750124 : 2131750129, null);
                                            SpannableStringBuilder V2 = bm.V2(str3);
                                            if (v) {
                                            }
                                            starGift2 = starGift3;
                                            c = 1;
                                            charSequence = "";
                                            CharSequence[] charSequenceArr = new CharSequence[3];
                                            i2 = 0;
                                            charSequenceArr[0] = V2;
                                            charSequenceArr[c] = " ";
                                            charSequenceArr[2] = charSequence;
                                            concat = TextUtils.concat(charSequenceArr);
                                        } else {
                                            String str8 = null;
                                            str3 = kh6.a0(null, null, (!z4 || j2 <= 0) ? 2131750118 : 2131750117, s);
                                            str2 = str8;
                                            SpannableStringBuilder V22 = bm.V2(str3);
                                            if (v && Z0()) {
                                                starGift2 = starGift3;
                                                c = 1;
                                                charSequence = bm.G2(bm.S2(kh6.M0(2131750062, str2).replace(' ', (char) 160), new tza(this, (byte) 8)), true);
                                            } else {
                                                starGift2 = starGift3;
                                                c = 1;
                                                charSequence = "";
                                            }
                                            CharSequence[] charSequenceArr2 = new CharSequence[3];
                                            i2 = 0;
                                            charSequenceArr2[0] = V22;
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
                                    int g2 = ((int) xi7.s1(this.a).n4.G3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
                    d3bVar.i(i2, M0, concat, d2(starGift2));
                }
                urbVar = this.Z1;
                urbVar.removeAllViews();
                long n = peer2 == null ? gi3.n(peer2) : z8 ? e : j4;
                if (peer == null) {
                    j4 = gi3.n(peer);
                } else if (!z8) {
                    j4 = e;
                }
                TLRPC.User X1 = xi7.s1(this.a).X1(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = gi3.n(peer3);
                    this.Z1.n(kh6.M0(2131749876, null), this.a, n2, new vza(this, n2, (byte) 4), null, z31 ? null : new vza(this, n2, (byte) 5));
                } else {
                    if (n != e || z5 || z31) {
                        this.Z1.n(kh6.M0(2131750145, null), this.a, n, new vza(this, n, (byte) 6), (n == e || n == 2666000 || bkc.z(X1) || v || z31) ? null : kh6.M0(2131750236, null), z31 ? null : new vza(this, n, (byte) 8));
                    }
                    if (j4 != e || z31) {
                        this.Z1.n(kh6.M0(2131749876, null), this.a, j4, new vza(this, j4, (byte) 9), null, z31 ? null : new vza(this, j4, (byte) 10));
                    }
                }
                urbVar.h(i7, kh6.M0(2131744550, null));
                if (starGift2.stars > 0) {
                    String M06 = kh6.M0(2131749787, null);
                    String concat2 = "⭐️ ".concat(kh6.E(starGift2.stars + j2, ','));
                    if (!Z0() || z) {
                        r14 = 0;
                        charSequence3 = "";
                    } else {
                        r14 = 0;
                        charSequence3 = i61.b(kh6.H(',', "Gift2ButtonSell", (int) j), new tza(this, (byte) 13), this.H0, null);
                    }
                    urbVar.g(M06, y7b.b1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r14), r14, r14);
                }
                if (starGift2.limited && !z) {
                    y7b.C0(urbVar, this.a, starGift2, this.H0);
                }
                tL_textWithEntities4 = tL_textWithEntities3;
                if (tL_textWithEntities3 != null && !TextUtils.isEmpty(tL_textWithEntities4.text) && !z) {
                    urbVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
                }
                if (z8 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    wo2 wo2Var = this.V2;
                    if (wo2Var == null) {
                        i4 = 0;
                        wo2Var = new wo2(0, new e3b(l61Var, nwb.w0(nwb.Di, this.H0)));
                        this.V2 = wo2Var;
                    } else {
                        i4 = 0;
                    }
                    spannableStringBuilder2.setSpan(wo2Var, i4, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M02 = kh6.M0(2131749815, null);
                    } else {
                        charSequence2 = null;
                        M02 = kh6.M0(2131749814, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M02);
                    l61Var.setFilled(true);
                    l61Var.i(spannableStringBuilder2, !this.W2, true);
                    l61Var.g(charSequence2, !this.W2);
                    l61Var.setOnClickListener(new rza(this, (byte) 19));
                } else {
                    if (this.i2 || this.Q1 == null || this.x2 == null || r1() < 0 || this.x2.b(r1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str4 = null;
                            z11 = true;
                            l61Var.setFilled(true);
                            l61Var.i(kh6.M0(2131747497, null), !this.W2, true);
                            l61Var.g(null, !this.W2);
                            l61Var.setOnClickListener(new rza(this, (byte) 16));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            wo2 wo2Var2 = this.V2;
                            if (wo2Var2 == null) {
                                i3 = 0;
                                wo2Var2 = new wo2(0, new e3b(l61Var, nwb.w0(nwb.Di, this.H0)));
                                this.V2 = wo2Var2;
                            } else {
                                i3 = 0;
                            }
                            z11 = true;
                            spannableStringBuilder3.setSpan(wo2Var2, i3, 1, 33);
                            str4 = null;
                            spannableStringBuilder3.append((CharSequence) kh6.M0(2131750143, null));
                            l61Var.setFilled(true);
                            l61Var.i(spannableStringBuilder3, !this.W2, true);
                            l61Var.g(null, !this.W2);
                            l61Var.setOnClickListener(new rza(this, (byte) 15));
                        }
                        tL_textWithEntities5 = tL_textWithEntities4;
                        z19 = z2;
                        z13 = z;
                        z14 = z8;
                        z15 = z9;
                        if (this.g3) {
                        }
                        if (starGift2 != null) {
                        }
                        if (starGift2 == null) {
                        }
                        ic6 ic6Var22 = this.Y1;
                        if (z13) {
                        }
                        ic6Var = this.a2;
                        if (z16) {
                        }
                        if (z3) {
                        }
                        ic6Var.setVisibility(8);
                        if (this.W2) {
                        }
                        this.k1.setTitle(this.N2);
                        y2();
                    }
                    l61Var.setFilled(false);
                    int b5 = this.x2.b(r1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) kh6.M0(2131749795, null));
                    Object obj = this.x2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift4 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift4.getDocument()) == null) {
                        z12 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z12 = true;
                        spannableStringBuilder4.setSpan(new bn(document, l61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    l61Var.i(spannableStringBuilder4, this.W2 ^ z12, z12);
                    l61Var.g(null, this.W2 ^ z12);
                    l61Var.setOnClickListener(new sza(this, b5, b4));
                }
                str4 = null;
                z11 = true;
                tL_textWithEntities5 = tL_textWithEntities4;
                z19 = z2;
                z13 = z;
                z14 = z8;
                z15 = z9;
                if (this.g3) {
                }
                if (starGift2 != null) {
                }
                if (starGift2 == null) {
                }
                ic6 ic6Var222 = this.Y1;
                if (z13) {
                }
                ic6Var = this.a2;
                if (z16) {
                }
                if (z3) {
                }
                ic6Var.setVisibility(8);
                if (this.W2) {
                }
                this.k1.setTitle(this.N2);
                y2();
            }
            d3bVar.i(0, kh6.M0(2131749882, null), null, d2(starGift));
        }
        z9 = z6;
        starGift2 = starGift;
        tL_textWithEntities3 = tL_textWithEntities;
        urbVar = this.Z1;
        urbVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User X12 = xi7.s1(this.a).X1(Long.valueOf(n));
        if (peer3 == null) {
        }
        urbVar.h(i7, kh6.M0(2131744550, null));
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            y7b.C0(urbVar, this.a, starGift2, this.H0);
        }
        tL_textWithEntities4 = tL_textWithEntities3;
        if (tL_textWithEntities3 != null) {
            urbVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
        }
        if (z8) {
        }
        if (this.i2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str4 = null;
        z11 = true;
        l61Var.setFilled(true);
        l61Var.i(kh6.M0(2131747497, null), !this.W2, true);
        l61Var.g(null, !this.W2);
        l61Var.setOnClickListener(new rza(this, (byte) 16));
        tL_textWithEntities5 = tL_textWithEntities4;
        z19 = z2;
        z13 = z;
        z14 = z8;
        z15 = z9;
        if (this.g3) {
        }
        if (starGift2 != null) {
        }
        if (starGift2 == null) {
        }
        ic6 ic6Var2222 = this.Y1;
        if (z13) {
        }
        ic6Var = this.a2;
        if (z16) {
        }
        if (z3) {
        }
        ic6Var.setVisibility(8);
        if (this.W2) {
        }
        this.k1.setTitle(this.N2);
        y2();
    }

    public final void h2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, k5b k5bVar) {
        float f;
        t2b t2bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.z2 = str;
        this.A2 = tL_starGiftUnique;
        this.x2 = k5bVar;
        byte b = 1;
        byte b2 = 0;
        this.B2 = (this.a3 != null || tL_starGiftUnique.resell_amount == null || A1(this.a, gi3.n(tL_starGiftUnique.owner_id)) || y1(this.a, tL_starGiftUnique) || C1(tL_starGiftUnique)) ? false : true;
        if (!this.H2 && (t2bVar = this.G2) != null && t2bVar.o && (tL_starGiftUnique2 = t2bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            t2bVar.a();
            this.G2 = null;
            d3b d3bVar = this.W1;
            d3bVar.b.setAlpha(1.0f);
            d3bVar.c.setAlpha(0.0f);
        }
        this.V1.b(this.a, this.w2);
        j2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.a3;
        ic6 ic6Var = this.Y1;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            ic6Var.setVisibility(8);
        } else {
            f = 0.66f;
            ic6Var.setText(bm.H2(bm.Q2(kh6.M0(2131750133, null), -1, 0, new c0b(this, str3, b2), null), true, bm.M(2.6666667f), bm.M(0.66f)));
            ic6Var.setVisibility(0);
            lxb.X(ic6Var, nwb.q5, this.H0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.a3;
        ic6 ic6Var2 = this.a2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            ic6Var2.setVisibility(8);
        } else {
            ic6Var2.setText(bm.H2(bm.Q2(kh6.M0(2131750133, null), -1, 0, new c0b(this, str3, b), null), true, bm.M(2.6666667f), bm.M(f)));
            ic6Var2.setVisibility(0);
        }
        z2();
        if (this.B2) {
            k2(tL_starGiftUnique);
            this.b2.setOnClickListener(new rza(this, (byte) 12));
        }
        if (this.W2) {
            v2(0, false, null);
            this.i1.m0(1);
            this.W2 = false;
        }
        y2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0479 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0314  */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26, types: [h61[], trb[], wo2[]] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v53, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r13v56 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, urb] */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r34v0, types: [h3b, vy0, wz0] */
    /* JADX WARN: Type inference failed for: r6v15, types: [android.view.View, l61] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i2(TL_stars.SavedStarGift savedStarGift, k5b k5bVar) {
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
        t2b t2bVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.O1;
        this.v2 = A1(i6, j2);
        this.w2 = savedStarGift;
        this.x2 = k5bVar;
        this.y2 = null;
        boolean z6 = this.H2;
        d3b d3bVar = this.W1;
        if (!z6 && (t2bVar = this.G2) != null && t2bVar.o && t2bVar.l != null) {
            t2bVar.a();
            this.G2 = null;
            d3bVar.b.setVisibility(0);
            d3bVar.c.setVisibility(4);
        }
        this.V1.b(this.a, savedStarGift);
        String s = gi3.s(j2);
        long n = gi3.n(savedStarGift.from_id);
        boolean v = bkc.v(xi7.s1(this.a).X1(Long.valueOf(n)));
        int g = ((int) xi7.s1(this.a).n4.G3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = njc.h(this.a).e();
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
            j2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? xi7.s1(this.a).b2(gi3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.v2 && e == n && i7 >= 0;
            boolean D1 = D1(this.a, v1());
            q1();
            d3bVar.f(starGift5, false, false, D1);
            d3bVar.setShowOptions(b1());
            ?? r2 = this.Z1;
            r2.removeAllViews();
            ?? r33 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = kh6.M0(2131749880, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = j07.m(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.N2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = bm.V2(kh6.M0(2131749937, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? bm.V2(kh6.H(',', "Gift2SelfInfoConvert", (int) j3)) : bm.V2(kh6.M0(2131749944, null));
                    }
                }
                d3bVar.i(0, M03, charSequence3, d2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.v2) {
                    boolean z10 = this.v2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = kh6.M0(z10 ? 2131749881 : 2131749882, null);
                            this.N2 = M04;
                            d3bVar.i(0, M04, z8 ? null : this.v2 ? kh6.M0(2131750100, null) : null, d2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.Z1.n(kh6.M0(2131750145, null), this.a, n, new vza(this, n, (byte) 11), (n != j || n == 2666000 || v || bkc.z(xi7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : kh6.M0(2131750236, null), new vza(this, n, (byte) 12));
                            }
                            r2.g(kh6.M0(2131744550, null), kh6.a0(null, null, 2131742274, kh6.D0().r0().format(new Date(savedStarGift.date * 1000)), kh6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = kh6.M0(2131749787, null);
                            String concat = "⭐️ ".concat(kh6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (Z0() || z8) {
                                r12 = 0;
                                spannableString = r33;
                            } else {
                                r12 = 0;
                                spannableString = i61.b(kh6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new tza(this, (byte) 13), this.H0, null);
                            }
                            r2.g(M05, y7b.b1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r12), r12, r12);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                y7b.C0(r2, this.a, starGift2, this.H0);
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
                                wo2 wo2Var = this.V2;
                                if (wo2Var == null) {
                                    i5 = 0;
                                    wo2Var = new wo2(0, new e3b(r6, nwb.w0(nwb.Di, this.H0)));
                                    this.V2 = wo2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(wo2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = kh6.M0(2131749815, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = kh6.M0(2131749814, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r6.setFilled(true);
                                r6.i(spannableStringBuilder2, !this.W2, true);
                                r6.g(charSequence2, !this.W2);
                                r6.setOnClickListener(new j1b(this, (byte) 0));
                            } else if (!this.i2 && z2 && this.Q1 != null && this.x2 != null && r1() >= 0 && this.x2.b(r1()) >= 0) {
                                r6.setFilled(false);
                                int b2 = this.x2.b(r1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) kh6.M0(2131749795, null));
                                Object obj = this.x2.get(b2);
                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new bn(document, r6.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r6.i(spannableStringBuilder3, this.W2 ^ z3, z3);
                                r6.g(null, this.W2 ^ z3);
                                r6.setOnClickListener(new sza(this, b2, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r6.setFilled(true);
                                r6.i(kh6.M0(2131747497, null), !this.W2, true);
                                r6.g(null, !this.W2);
                                r6.setOnClickListener(new j1b(this, (byte) 2));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                wo2 wo2Var2 = this.V2;
                                if (wo2Var2 == null) {
                                    i4 = 0;
                                    wo2Var2 = new wo2(0, new e3b(r6, nwb.w0(nwb.Di, this.H0)));
                                    this.V2 = wo2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(wo2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) kh6.M0(2131750143, null));
                                r6.setFilled(true);
                                r6.i(spannableStringBuilder4, !this.W2, true);
                                r6.g(null, !this.W2);
                                r6.setOnClickListener(new j1b(this, (byte) 1));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = kh6.M0(z10 ? 2131749881 : 2131749882, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = j07.m(savedStarGift.gift_num, ',', sb2);
                    }
                    this.N2 = M0;
                    if (z8 || !this.v2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && Z0()) {
                            if (this.v2) {
                                a0 = kh6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = kh6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.v2) {
                            if (savedStarGift.unsaved) {
                                i3 = z7 ? 2131750125 : 2131750130;
                                str = null;
                            } else {
                                str = null;
                                i3 = z7 ? 2131750124 : 2131750129;
                            }
                            a0 = kh6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = kh6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750118 : 2131750117, s);
                        }
                        SpannableStringBuilder V2 = bm.V2(a0);
                        if (v || !Z0()) {
                            z = true;
                            b = 2;
                            spannableStringBuilder = r33;
                        } else {
                            b = 2;
                            z = true;
                            spannableStringBuilder = bm.G2(bm.S2(kh6.M0(2131750062, str).replace(' ', (char) 160), new h1b(this, b)), true);
                        }
                        boolean z11 = z;
                        byte b3 = b;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = V2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[b3] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    d3bVar.i(i2, M0, charSequence, d2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.Z1.n(kh6.M0(2131750145, null), this.a, n, new vza(this, n, (byte) 11), (n != j || n == 2666000 || v || bkc.z(xi7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : kh6.M0(2131750236, null), new vza(this, n, (byte) 12));
                    r2.g(kh6.M0(2131744550, null), kh6.a0(null, null, 2131742274, kh6.D0().r0().format(new Date(savedStarGift.date * 1000)), kh6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = kh6.M0(2131749787, null);
                    String concat2 = "⭐️ ".concat(kh6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (Z0()) {
                    }
                    r12 = 0;
                    spannableString = r33;
                    r2.g(M052, y7b.b1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r12), r12, r12);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        y7b.C0(r2, this.a, starGift2, this.H0);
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
                    r6.i(kh6.M0(2131747497, null), !this.W2, true);
                    r6.g(null, !this.W2);
                    r6.setOnClickListener(new j1b(this, (byte) 2));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = kh6.M0(2131749882, null);
                    this.N2 = M06;
                    d3bVar.i(0, M06, null, c2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.Z1.n(kh6.M0(2131750145, null), this.a, n, new vza(this, n, (byte) 11), (n != j || n == 2666000 || v || bkc.z(xi7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : kh6.M0(2131750236, null), new vza(this, n, (byte) 12));
            r2.g(kh6.M0(2131744550, null), kh6.a0(null, null, 2131742274, kh6.D0().r0().format(new Date(savedStarGift.date * 1000)), kh6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = kh6.M0(2131749787, null);
            String concat22 = "⭐️ ".concat(kh6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (Z0()) {
            }
            r12 = 0;
            spannableString = r33;
            r2.g(M0522, y7b.b1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r12), r12, r12);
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
            r6.i(kh6.M0(2131747497, null), !this.W2, true);
            r6.g(null, !this.W2);
            r6.setOnClickListener(new j1b(this, (byte) 2));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b4 = 8;
        ic6 ic6Var = this.Y1;
        if (z12) {
            ic6Var.setVisibility(0);
            ic6Var.setText(kh6.M0(2131749996, null));
            f = 0.66f;
            lxb.X(ic6Var, nwb.q7, this.H0);
            f2 = 2.6666667f;
        } else {
            f = 0.66f;
            if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                f2 = 2.6666667f;
                if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.v2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                    ic6Var.setVisibility(0);
                    ic6Var.setText(kh6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750132 : 2131750131, null));
                    lxb.X(ic6Var, nwb.q5, this.H0);
                } else {
                    ic6Var.setVisibility(8);
                }
            } else {
                f2 = 2.6666667f;
                ic6Var.setText(bm.H2(bm.Q2(kh6.M0(2131750133, null), -1, 0, new c0b(this, str3, (byte) 7), null), true, bm.M(2.6666667f), bm.M(0.66f)));
                ic6Var.setVisibility(0);
                lxb.X(ic6Var, nwb.q5, this.H0);
            }
        }
        ic6 ic6Var2 = this.a2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r13 = 0;
            ic6Var2.setText(bm.H2(bm.Q2(kh6.M0(2131750133, null), -1, 0, new c0b(this, str3, b4), null), true, bm.M(f2), bm.M(f)));
            ic6Var2.setVisibility(0);
        } else if (this.v2 && A1(this.a, j2)) {
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new wo2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) bm.Q2(kh6.M0(!savedStarGift.unsaved ? 2131750006 : 2131750009, null), -1, 0, new tza(this, (byte) 11), null));
                ic6Var2.setText(bm.H2(spannableStringBuilder5, true, bm.M(f2), bm.M(f)));
                z5 = false;
            } else {
                z5 = false;
                ic6Var2.setText(bm.H2(bm.Q2(kh6.M0(!savedStarGift.unsaved ? 2131750205 : 2131750206, null), -1, 0, new tza(this, (byte) 11), null), true, bm.M(f2), bm.M(f)));
            }
            ic6Var2.setVisibility(z5 ? 1 : 0);
            r13 = z5;
        } else {
            r13 = 0;
            ic6Var2.setVisibility(8);
        }
        if (this.W2) {
            v2(r13, r13, null);
            this.i1.m0(1);
            this.W2 = r13;
        }
        this.k1.setTitle(this.N2);
        y2();
    }

    @Override // vy0, ih0
    public m41 j() {
        return new m41(this.g2, this.H0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:373:0x0601, code lost:
    
        if (((org.telegram.tgnet.TLRPC.TL_messageActionStarGiftUnique) r7).drop_original_details_stars >= 0) goto L212;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0a5d  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0b9b  */
    /* JADX WARN: Removed duplicated region for block: B:298:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0a6c  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0a8b  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0a4f  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0249 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x029f  */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19, types: [h61[], java.lang.String, trb[]] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26, types: [h61[], java.lang.String, trb[]] */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v59, types: [h61[], java.lang.String, trb[]] */
    /* JADX WARN: Type inference failed for: r11v63, types: [h61[], java.lang.String, trb[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [h61[], java.lang.String, trb[]] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v4, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z, TLObject tLObject, TLRPC.TL_textWithEntities tL_textWithEntities) {
        d3b d3bVar;
        int i;
        byte b;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        ?? r14;
        ?? r12;
        ?? r13;
        TL_stars.starGiftAttributeOriginalDetails stargiftattributeoriginaldetails;
        float f;
        d3b d3bVar2;
        Class cls;
        Class cls2;
        Class<TL_stars.starGiftAttributeBackdrop> cls3;
        t2b t2bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        t2b t2bVar2;
        boolean z3;
        ?? r11;
        int i2;
        ?? r112;
        int i3;
        Object obj;
        Object obj2;
        int i4;
        CharSequence V;
        CharSequence V2;
        CharSequence V3;
        TLRPC.Message message;
        pa7 pa7Var;
        final byte b2;
        String str;
        int i5;
        TL_wallet.nftItem nftitem;
        String str2;
        TL_wallet.nftItem nftitem2;
        String str3;
        s1d s1dVar;
        t2b t2bVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = gi3.n(tL_starGiftUnique.owner_id);
        long n2 = gi3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.N2 = j07.m(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.H2;
        d3b d3bVar3 = this.W1;
        if (!z4 && (t2bVar3 = this.G2) != null && t2bVar3.o && (tL_starGiftUnique3 = t2bVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            t2bVar3.a();
            this.G2 = null;
            d3bVar3.b.setAlpha(1.0f);
            d3bVar3.c.setAlpha(0.0f);
        } else if (z4 && this.G2 == null) {
            this.G2 = new t2b(d3bVar3);
        }
        boolean z5 = this.a3 == null;
        d3bVar3.setInWallet(z5 && this.X2 == null && t2(tL_starGiftUnique));
        TextPaint textPaint = d3bVar3.H;
        boolean z6 = z5 && B1(this.a, n);
        boolean z7 = z5 && B1(this.a, n2);
        boolean D1 = D1(this.a, v1());
        q1();
        d3bVar3.f(tL_starGiftUnique, z6, z7, D1);
        d3bVar3.setShowOptions(false);
        byte b3 = 5;
        byte b4 = 4;
        byte b5 = 6;
        byte b6 = 3;
        if (this.X2 != null) {
            if (this.Z2 != null) {
                d3bVar3.j(new j1b(this, (byte) 4), this.Y2 == null ? null : new rza(this, b6), new rza(this, b4), true);
                yyc yycVar = this.Z2;
                t1d t1dVar = yycVar.b.p0;
                d3bVar3.setWalletCard((t1dVar == null || (nftitem2 = yycVar.a) == null || (str3 = nftitem2.address) == null || (s1dVar = (s1d) t1dVar.f.get(str3)) == null || !s1dVar.b()) ? false : true);
            } else {
                d3bVar3.j(new rza(this, b3), this.Y2 == null ? null : new rza(this, b5), new rza(this, (byte) 7), tL_starGiftUnique.host_id != null);
            }
            xyc xycVar = this.Y2;
            if (xycVar != null) {
                i5 = ((e) xycVar.c).currentAccount;
                boolean G = t1d.G(i5, xycVar.a.slug);
                xyc xycVar2 = this.Y2;
                t1d t1dVar2 = xycVar2.c.p0;
                boolean z8 = (t1dVar2 == null || (nftitem = xycVar2.b) == null || (str2 = nftitem.address) == null || !str2.equals(t1dVar2.Q0)) ? false : true;
                pu puVar = d3bVar3.K;
                puVar.e(R.drawable.filled_card_color, kh6.M0(z8 ? 2131742686 : 2131742692, null), false);
                puVar.setAlpha((G || z8) ? 1.0f : 0.5f);
            }
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(kh6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        Class<TL_stars.starGiftAttributeBackdrop> cls4 = TL_stars.starGiftAttributeBackdrop.class;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) s5b.i(tL_starGiftUnique.attributes, cls4);
        if (!d3bVar3.P || stargiftattributebackdrop == null) {
            d3bVar = d3bVar3;
            i = 33;
            spannableStringBuilder.setSpan(new ml((byte) 2, dv7.T2, false), length, spannableStringBuilder.length(), 33);
        } else {
            i = 33;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(stargiftattributebackdrop.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
            d3bVar = d3bVar3;
        }
        TL_wallet.walletTransaction wallettransaction = this.a3;
        if (wallettransaction == null || c18.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.a3;
            if (wallettransaction2 != null) {
                charSequence = kh6.M0(wallettransaction2.incoming ? 2131742658 : 2131742657, null);
            } else {
                if (tLObject != null) {
                    b = 1;
                    charSequence2 = bm.V2(kh6.a0(null, null, 2131743470, gi3.t(tLObject)));
                } else {
                    b = 1;
                    if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                        charSequence = null;
                        if (tL_textWithEntities != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                            pa7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                            spannable = pa7.C5(dy3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                        }
                        d3b d3bVar4 = d3bVar;
                        d3bVar4.h(0, spannableStringBuilder, charSequence, c2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.e3 = null;
                        urb urbVar = this.Z1;
                        urbVar.removeAllViews();
                        if (z) {
                            r14 = b;
                            r12 = 0;
                            r13 = 0;
                        } else if (tL_starGiftUnique.host_id != null) {
                            if (TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
                                b2 = 0;
                                str = null;
                            } else {
                                final String str4 = tL_starGiftUnique.owner_address;
                                str = null;
                                b2 = 0;
                                T0(urbVar, kh6.M0(2131750134, null), str4, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: uza
                                    public final /* synthetic */ h3b b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b7 = b2;
                                        String str5 = str4;
                                        h3b h3bVar = this.b;
                                        switch (b7) {
                                            case 0:
                                                bm.g(str5);
                                                h3bVar.j().Q(R.raw.copy, 36, kh6.M0(2131742786, null)).k(false);
                                                break;
                                            case 1:
                                                bm.g(str5);
                                                h3bVar.j().Q(R.raw.copy, 36, kh6.M0(2131742786, null)).k(false);
                                                break;
                                            default:
                                                bm.g(str5);
                                                h3bVar.j().Q(R.raw.copy, 36, kh6.M0(2131742786, null)).k(false);
                                                break;
                                        }
                                    }
                                });
                            }
                            if (n2 != 0) {
                                byte b7 = b2;
                                byte b8 = b;
                                this.e3 = ((rrb) this.Z1.p(kh6.M0(2131750135, str), this.a, n2, new vza(this, n2, b2)).getChildAt(b8)).getChildAt(b7);
                                r13 = b7;
                                r12 = str;
                                r14 = b8;
                                cls4 = cls4;
                            } else {
                                r14 = b;
                                r13 = b2;
                                r12 = str;
                            }
                        } else {
                            final byte b9 = b;
                            if (!d3bVar4.P) {
                                if (!TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
                                    final String str5 = tL_starGiftUnique.owner_address;
                                    T0(urbVar, kh6.M0(2131750037, null), str5, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: uza
                                        public final /* synthetic */ h3b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b72 = b9;
                                            String str52 = str5;
                                            h3b h3bVar = this.b;
                                            switch (b72) {
                                                case 0:
                                                    bm.g(str52);
                                                    h3bVar.j().Q(R.raw.copy, 36, kh6.M0(2131742786, null)).k(false);
                                                    break;
                                                case 1:
                                                    bm.g(str52);
                                                    h3bVar.j().Q(R.raw.copy, 36, kh6.M0(2131742786, null)).k(false);
                                                    break;
                                                default:
                                                    bm.g(str52);
                                                    h3bVar.j().Q(R.raw.copy, 36, kh6.M0(2131742786, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                } else if (n != 0) {
                                    r12 = 0;
                                    byte b10 = b9;
                                    r13 = 0;
                                    this.e3 = ((rrb) this.Z1.p(kh6.M0(2131750037, null), this.a, n, new vza(this, n, b9)).getChildAt(b10 == true ? 1 : 0)).getChildAt(0);
                                    r14 = b10;
                                } else if (tL_starGiftUnique.owner_name != null) {
                                    urbVar.g(kh6.M0(2131750037, null), tL_starGiftUnique.owner_name, null, null);
                                }
                            }
                            r13 = 0;
                            r12 = 0;
                            r14 = b9;
                        }
                        V0(s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        V0(s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        V0(s5b.i(tL_starGiftUnique.attributes, cls4));
                        if (!z) {
                            if (this.y2 == null) {
                                ?? r113 = r12;
                                urbVar.g(kh6.M0(2131750005, r113), kh6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(kh6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r113, r113);
                            } else if (this.D2) {
                                ?? r114 = r12;
                                urbVar.g(kh6.M0(2131750005, r114), kh6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(kh6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r114, r114);
                            } else {
                                TextView textView = (TextView) ((rrb) urbVar.g(kh6.M0(2131750005, r12), "", r12, r12).getChildAt(r14)).getChildAt(r13);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                tg6 tg6Var = new tg6(textView, bm.M(90.0f), r13, this.H0);
                                int i6 = nwb.G6;
                                tg6Var.a(nwb.r1(0.21f, nwb.w0(i6, this.H0)), nwb.r1(0.08f, nwb.w0(i6, this.H0)));
                                spannableStringBuilder3.setSpan(tg6Var, r13, r14, i);
                                textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                if (!this.C2 && !this.D2 && (pa7Var = this.y2) != null) {
                                    this.C2 = r14;
                                    int f1 = pa7Var.f1();
                                    TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                    tL_messages_getMessages.id.add(Integer.valueOf(f1));
                                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new s32(this, f1, (byte) 5));
                                }
                            }
                            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0 && !d3bVar4.P) {
                                lj0.h();
                                this.Z1.f(kh6.M0(2131749346, null), k10.i("~", lj0.f(tL_starGiftUnique.value_currency, lj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r14)), kh6.M0(2131749345, null), new n0b(this, tL_starGiftUnique, lj0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency)), null);
                            }
                        }
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails != null) {
                            if ((stargiftattributeoriginaldetails.flags & r14) != 0) {
                                long n3 = gi3.n(stargiftattributeoriginaldetails.sender_id);
                                SpannableString spannableString = new SpannableString(gi3.k(njc.t0, n3));
                                spannableString.setSpan(new o1b(this, n3), r13, spannableString.length(), i);
                                obj = spannableString;
                            } else {
                                obj = null;
                            }
                            long n4 = gi3.n(stargiftattributeoriginaldetails.recipient_id);
                            f = 14.0f;
                            SpannableString spannableString2 = new SpannableString(gi3.k(njc.t0, n4));
                            spannableString2.setSpan(new p1b(this, n4), r13, spannableString2.length(), i);
                            if (stargiftattributeoriginaldetails.message != null) {
                                TextPaint textPaint2 = new TextPaint((int) r14);
                                textPaint2.setTextSize(bm.M(14.0f));
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                pa7.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                obj2 = pa7.C5(dy3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), r13, null, r13), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), r13);
                            } else {
                                obj2 = null;
                            }
                            boolean z9 = r14;
                            Object replaceAll = kh6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                            if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                if (obj == null) {
                                    i4 = r13;
                                    if (obj2 == null) {
                                        Object[] objArr = new Object[2];
                                        objArr[i4] = spannableString2;
                                        objArr[z9 ? 1 : 0] = replaceAll;
                                        V2 = kh6.V(null, null, 2131750338, objArr);
                                    } else {
                                        Object[] objArr2 = new Object[3];
                                        objArr2[i4] = spannableString2;
                                        objArr2[z9 ? 1 : 0] = replaceAll;
                                        objArr2[2] = obj2;
                                        V = kh6.V(null, null, 2131750337, objArr2);
                                        if (A1(this.a, gi3.n(tL_starGiftUnique.owner_id))) {
                                        }
                                        srb b11 = urbVar.b(V);
                                        b11.setFilled(z9);
                                        dya dyaVar = (dya) b11.getChildAt(0);
                                        dyaVar.setTextSize(z9 ? 1 : 0, 12.0f);
                                        dyaVar.setGravity(17);
                                    }
                                } else if (obj2 == null) {
                                    Object[] objArr3 = new Object[3];
                                    objArr3[r13] = obj;
                                    objArr3[z9 ? 1 : 0] = spannableString2;
                                    objArr3[2] = replaceAll;
                                    V3 = kh6.V(null, null, 2131750340, objArr3);
                                } else {
                                    i4 = r13;
                                    Object[] objArr4 = new Object[4];
                                    objArr4[i4] = obj;
                                    objArr4[z9 ? 1 : 0] = spannableString2;
                                    objArr4[2] = replaceAll;
                                    objArr4[3] = obj2;
                                    V2 = kh6.V(null, null, 2131750339, objArr4);
                                }
                                V = V2;
                                if (A1(this.a, gi3.n(tL_starGiftUnique.owner_id))) {
                                }
                                srb b112 = urbVar.b(V);
                                b112.setFilled(z9);
                                dya dyaVar2 = (dya) b112.getChildAt(0);
                                dyaVar2.setTextSize(z9 ? 1 : 0, 12.0f);
                                dyaVar2.setGravity(17);
                            } else if (obj2 == null) {
                                Object[] objArr5 = new Object[2];
                                objArr5[r13] = obj;
                                objArr5[z9 ? 1 : 0] = replaceAll;
                                V = kh6.V(null, null, 2131750336, objArr5);
                                i4 = r13;
                                if (A1(this.a, gi3.n(tL_starGiftUnique.owner_id))) {
                                    TL_stars.SavedStarGift savedStarGift = this.w2;
                                    if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                        pa7 pa7Var2 = this.y2;
                                        if (pa7Var2 != null && (message = pa7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                            }
                                        }
                                    }
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                                    linearLayout.setOrientation(i4);
                                    dya dyaVar3 = new dya(getContext());
                                    lxb.X(dyaVar3, nwb.G6, this.H0);
                                    lxb.G(dyaVar3, nwb.Xc, this.H0);
                                    dyaVar3.setTextSize(z9 ? 1 : 0, 12.0f);
                                    dyaVar3.setGravity(3);
                                    dyaVar3.setText(V);
                                    linearLayout.addView(dyaVar3, k1f.p(-1, -2, 1.0f, 19));
                                    ImageView imageView = new ImageView(getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    int i7 = nwb.Di;
                                    pg0 Y = nwb.Y(nwb.r1(0.1f, nwb.w0(i7, this.H0)), 6, 6);
                                    hxb K = lxb.K(0.1f, i7);
                                    iwb iwbVar = this.H0;
                                    imageView.setBackground(Y);
                                    lxb.j(imageView, Y, null, K, iwbVar);
                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                    lxb.s(imageView, i7, this.H0, PorterDuff.Mode.SRC_IN);
                                    w7f.a(imageView);
                                    imageView.setOnClickListener(new px8(this, V, (byte) 23));
                                    linearLayout.addView(imageView, k1f.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                    TableRow tableRow = new TableRow(getContext());
                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                    layoutParams.span = 2;
                                    tableRow.addView(new srb(urbVar, linearLayout, true), layoutParams);
                                    urbVar.addView(tableRow);
                                }
                                srb b1122 = urbVar.b(V);
                                b1122.setFilled(z9);
                                dya dyaVar22 = (dya) b1122.getChildAt(0);
                                dyaVar22.setTextSize(z9 ? 1 : 0, 12.0f);
                                dyaVar22.setGravity(17);
                            } else {
                                Object[] objArr6 = new Object[3];
                                objArr6[r13] = obj;
                                objArr6[z9 ? 1 : 0] = replaceAll;
                                objArr6[2] = obj2;
                                V3 = kh6.V(null, null, 2131750335, objArr6);
                            }
                            V = V3;
                            i4 = r13;
                            if (A1(this.a, gi3.n(tL_starGiftUnique.owner_id))) {
                            }
                            srb b11222 = urbVar.b(V);
                            b11222.setFilled(z9);
                            dya dyaVar222 = (dya) b11222.getChildAt(0);
                            dyaVar222.setTextSize(z9 ? 1 : 0, 12.0f);
                            dyaVar222.setGravity(17);
                        } else {
                            f = 14.0f;
                        }
                        if (this.a3 != null) {
                            this.e3 = null;
                            urbVar.removeAllViews();
                            c18 c = c18.c(this.a3);
                            int i8 = c != null ? 0 : 8;
                            LinearLayout linearLayout2 = this.b3;
                            linearLayout2.setVisibility(i8);
                            if (c != null) {
                                long j = c.e;
                                int i9 = c.j;
                                byte b12 = c.a;
                                long j2 = c.g;
                                long j3 = c.f;
                                long abs = Math.abs(j);
                                cls3 = cls4;
                                SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                                if (abs != 0) {
                                    d3bVar2 = d3bVar4;
                                    u.insert(0, (CharSequence) (j > 0 ? "+" : "–"));
                                } else {
                                    d3bVar2 = d3bVar4;
                                }
                                cls2 = TL_stars.starGiftAttributePattern.class;
                                cls = TL_stars.starGiftAttributeModel.class;
                                u.setSpan(new ForegroundColorSpan(nwb.w0(j > 0 ? nwb.jk : nwb.G6, this.H0)), 0, u.length(), 33);
                                linearLayout2.setVisibility((abs == 0 || (b12 == 9 || b12 == 4)) ? 8 : 0);
                                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c.p("GramCapital", u, 2131749274));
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
                                this.c3.setText(spannableStringBuilder5);
                                this.d3.setText(c.D(this.a).q(abs, false));
                                boolean z10 = b12 == 0 || b12 == 1 || b12 == 2;
                                if (b12 == 0 && j3 > 0 && j2 > 0) {
                                    urbVar.g(kh6.M0(2131749478, null), b18.k(j3), null, null);
                                } else if (z10 && j3 > 0) {
                                    urbVar.g(kh6.M0(2131749480, null), b18.k(j3), null, null);
                                }
                                if (z10 && j2 > 0) {
                                    CharSequence k = b18.k(j2);
                                    if (j3 > 0) {
                                        double d = (j2 * 100.0d) / j3;
                                        SpannableString spannableString3 = new SpannableString(bh4.y("(", k10.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                        spannableString3.setSpan(new rr4(nwb.z6, this.H0), 0, spannableString3.length(), 33);
                                        k = TextUtils.concat(k, " ", spannableString3);
                                    }
                                    urbVar.g(kh6.M0(2131749520, null), k, null, null);
                                }
                                long j4 = this.a3.fee;
                                if (j4 != 0) {
                                    long abs2 = Math.abs(j4);
                                    StringBuilder sb2 = new StringBuilder("⭐️ ");
                                    BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                    sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(y7b.b1(true, sb2.toString(), 0.8f, null));
                                    CharSequence q = c.D(this.a).q(abs2, true);
                                    if (!TextUtils.isEmpty(q)) {
                                        int length3 = spannableStringBuilder6.length();
                                        spannableStringBuilder6.append((CharSequence) " ~").append(q);
                                        spannableStringBuilder6.setSpan(new rr4(nwb.z6, this.H0), length3, spannableStringBuilder6.length(), 33);
                                    }
                                    urbVar.g(kh6.M0(2131749483, null), spannableStringBuilder6, null, null);
                                }
                                boolean z11 = b12 == 9;
                                if ((b12 == 3 || z11) && j3 > 0) {
                                    r112 = 0;
                                    urbVar.g(kh6.M0(z11 ? 2131749482 : 2131749480, null), b18.k(j3), null, null);
                                } else {
                                    r112 = 0;
                                }
                                if (z11 && c.i > 0) {
                                    urbVar.g(kh6.M0(2131749481, r112), b18.l(c.i), r112, r112);
                                }
                                if (b12 == 5 && i9 > 0) {
                                    urbVar.g(kh6.M0(2131749484, r112), j1(i9), r112, r112);
                                }
                                if (b12 == 6 && c.k) {
                                    urbVar.g(kh6.M0(2131749486, r112), b18.k(c.h), r112, r112);
                                }
                                final String str6 = c.l;
                                if (str6 != null && (i3 = c.m) != 0) {
                                    final byte b13 = 2;
                                    T0(urbVar, kh6.M0(i3, r112), str6, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: uza
                                        public final /* synthetic */ h3b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b72 = b13;
                                            String str52 = str6;
                                            h3b h3bVar = this.b;
                                            switch (b72) {
                                                case 0:
                                                    bm.g(str52);
                                                    h3bVar.j().Q(R.raw.copy, 36, kh6.M0(2131742786, null)).k(false);
                                                    break;
                                                case 1:
                                                    bm.g(str52);
                                                    h3bVar.j().Q(R.raw.copy, 36, kh6.M0(2131742786, null)).k(false);
                                                    break;
                                                default:
                                                    bm.g(str52);
                                                    h3bVar.j().Q(R.raw.copy, 36, kh6.M0(2131742786, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (this.a3.date != 0) {
                                    urbVar.g(kh6.M0(2131742728, null), j1(this.a3.date), null, null);
                                }
                            } else {
                                d3bVar2 = d3bVar4;
                                cls = TL_stars.starGiftAttributeModel.class;
                                cls2 = TL_stars.starGiftAttributePattern.class;
                                cls3 = cls4;
                                long e = njc.h(this.a).e();
                                this.Z1.o(kh6.M0(this.a3.incoming ? 2131742579 : 2131742604, null), this.a, e, new vza(this, e, (byte) 3));
                                long abs3 = Math.abs(this.a3.fee);
                                if (abs3 > 0) {
                                    TextView textView2 = new TextView(getContext());
                                    textView2.setGravity(16);
                                    textView2.setIncludeFontPadding(false);
                                    textView2.setTextSize(1, f);
                                    lxb.X(textView2, nwb.G6, this.H0);
                                    textView2.setText(ozc.p0(this.a, abs3, this.H0));
                                    r11 = 0;
                                    urbVar.d(textView2, kh6.M0(2131742704, null));
                                } else {
                                    r11 = 0;
                                }
                                if (this.a3.date != 0) {
                                    urbVar.g(kh6.M0(2131742728, r11), kh6.Q(this.a3.date), r11, r11);
                                }
                            }
                        } else {
                            d3bVar2 = d3bVar4;
                            cls = TL_stars.starGiftAttributeModel.class;
                            cls2 = TL_stars.starGiftAttributePattern.class;
                            cls3 = cls4;
                        }
                        t2bVar = this.G2;
                        l61 l61Var = this.b2;
                        if (t2bVar != null || !t2bVar.o) {
                            if (this.a3 != null) {
                                l61Var.setFilled(true);
                                l61Var.i(kh6.M0(2131747497, null), !this.W2, true);
                                l61Var.g(null, !this.W2);
                                l61Var.setOnClickListener(new j1b(this, (byte) 5));
                            } else {
                                if (!C1(tL_starGiftUnique) || !c1()) {
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    if (!A1(this.a, gi3.n(tL_starGiftUnique2.owner_id)) && tL_starGiftUnique2.resell_amount != null && !y1(this.a, tL_starGiftUnique2)) {
                                        l61Var.setFilled(true);
                                        k2(tL_starGiftUnique);
                                        l61Var.setOnClickListener(new rza(this, (byte) 0));
                                    } else if (!this.i2 || this.Q1 == null || this.x2 == null || r1() < 0 || this.x2.b(r1()) < 0) {
                                        l61Var.setFilled(true);
                                        l61Var.i(kh6.M0(2131747497, null), !this.W2, true);
                                        l61Var.g(null, !this.W2);
                                        l61Var.setOnClickListener(new rza(this, (byte) 1));
                                    } else {
                                        l61Var.setFilled(false);
                                        int b14 = this.x2.b(r1());
                                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                        spannableStringBuilder7.append((CharSequence) kh6.M0(2131749795, null));
                                        Object obj3 = this.x2.get(b14);
                                        if (!(obj3 instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj3).gift) == null || (document = starGift.getDocument()) == null) {
                                            z2 = true;
                                        } else {
                                            spannableStringBuilder7.append((CharSequence) " e");
                                            z2 = true;
                                            spannableStringBuilder7.setSpan(new bn(document, l61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                        }
                                        l61Var.i(spannableStringBuilder7, this.W2 ^ z2, z2);
                                        l61Var.g(null, this.W2 ^ z2);
                                        l61Var.setOnClickListener(new sza(this, b14, (byte) 0));
                                    }
                                    this.k1.setTitle(this.N2);
                                    t2bVar2 = this.G2;
                                    if (t2bVar2 == null) {
                                        boolean z12 = this.H2;
                                        tza tzaVar = new tza(this, (byte) 0);
                                        tza tzaVar2 = new tza(this, (byte) 1);
                                        ArrayList arrayList = t2bVar2.f;
                                        d3b d3bVar5 = t2bVar2.a;
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique4 = t2bVar2.l;
                                        if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                            z3 = t2bVar2.o;
                                        } else if (z12) {
                                            lf0 upgradeImageView = d3bVar5.getUpgradeImageView();
                                            w2b w2bVar = d3bVar5.c;
                                            TL_stars.starGiftAttributeModel upgradeImageViewAttribute = d3bVar5.getUpgradeImageViewAttribute();
                                            TL_stars.starGiftAttributePattern upgradePatternAttribute = d3bVar5.getUpgradePatternAttribute();
                                            TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = d3bVar5.getUpgradeBackdropAttribute();
                                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) s5b.i(tL_starGiftUnique2.attributes, cls);
                                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) s5b.i(tL_starGiftUnique2.attributes, cls2);
                                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) s5b.i(tL_starGiftUnique2.attributes, cls3);
                                            t2bVar2.o = true;
                                            t2bVar2.l = tL_starGiftUnique2;
                                            t2bVar2.r = tzaVar;
                                            t2bVar2.s = tzaVar2;
                                            t2bVar2.t = (float) Math.random();
                                            t2bVar2.m = System.currentTimeMillis();
                                            t2bVar2.n = 0.0f;
                                            t2bVar2.p = false;
                                            t2bVar2.q = false;
                                            t2bVar2.o = true;
                                            p2b p2bVar = t2bVar2.h;
                                            if (p2bVar != null) {
                                                p2bVar.a();
                                            }
                                            r2b r2bVar = new r2b(w2bVar, stargiftattributemodel2);
                                            if (w2bVar.isAttachedToWindow() && r2bVar.c) {
                                                r2bVar.d.I();
                                            }
                                            t2bVar2.h = new p2b(new n2b(t2bVar2, (byte) 0), t2bVar2.e, new r2b(upgradeImageView, upgradeImageViewAttribute), r2bVar, 0.9f, t2bVar2.t > 0.5f ? 3 : 2);
                                            p2b p2bVar2 = t2bVar2.i;
                                            if (p2bVar2 != null) {
                                                p2bVar2.a();
                                            }
                                            t2bVar2.i = new p2b(new n2b(t2bVar2, (byte) 0), t2bVar2.g, new s2b(upgradePatternAttribute), new s2b(stargiftattributepattern), 1.0f, t2bVar2.t > 0.5f ? 2 : 1);
                                            p2b p2bVar3 = t2bVar2.j;
                                            if (p2bVar3 != null) {
                                                p2bVar3.a();
                                            }
                                            t2bVar2.j = new p2b(new n2b(t2bVar2, (byte) 0), arrayList, new q2b(upgradeBackdropAttribute), new q2b(stargiftattributebackdrop2), 0.5f, t2bVar2.t > 0.5f ? 2 : 1);
                                            p2b p2bVar4 = t2bVar2.k;
                                            if (p2bVar4 != null) {
                                                p2bVar4.a();
                                            }
                                            t2bVar2.k = new p2b(new n2b(t2bVar2, (byte) 0), arrayList, new q2b(upgradeBackdropAttribute), new q2b(stargiftattributebackdrop2), 1.25f, t2bVar2.t > 0.5f ? 2 : 1);
                                            t2bVar2.b();
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            d3b d3bVar6 = d3bVar2;
                                            d3bVar6.b.setAlpha(0.0f);
                                            d3bVar6.c.setAlpha(1.0f);
                                            l61Var.i(kh6.M0(2131749380, null), true, true);
                                            l61Var.setFilled(true);
                                            byte b15 = 2;
                                            l61Var.setOnClickListener(new rza(this, b15));
                                            int length4 = ((h3b) this.L2.d).K2.length - 1;
                                            hf9 hf9Var = this.j1;
                                            hf9Var.z0(length4);
                                            hf9Var.post(new tza(this, b15));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                l61Var.setFilled(true);
                                l61Var.i(kh6.M0(2131750386, null), !this.W2, true);
                                l61Var.g(null, !this.W2);
                                l61Var.setOnClickListener(new j1b(this, (byte) 6));
                            }
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.k1.setTitle(this.N2);
                        t2bVar2 = this.G2;
                        if (t2bVar2 == null) {
                        }
                    } else {
                        charSequence2 = stargiftattributemodel.name;
                    }
                }
                charSequence = charSequence2;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                d3b d3bVar42 = d3bVar;
                d3bVar42.h(0, spannableStringBuilder, charSequence, c2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.e3 = null;
                urb urbVar2 = this.Z1;
                urbVar2.removeAllViews();
                if (z) {
                }
                V0(s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                V0(s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                V0(s5b.i(tL_starGiftUnique.attributes, cls4));
                if (!z) {
                }
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails != null) {
                }
                if (this.a3 != null) {
                }
                t2bVar = this.G2;
                l61 l61Var2 = this.b2;
                if (t2bVar != null) {
                }
                if (this.a3 != null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.k1.setTitle(this.N2);
                t2bVar2 = this.G2;
                if (t2bVar2 == null) {
                }
            }
        } else {
            charSequence = c18.c(this.a3).e();
        }
        b = 1;
        if (tL_textWithEntities != null) {
        }
        spannable = null;
        d3b d3bVar422 = d3bVar;
        d3bVar422.h(0, spannableStringBuilder, charSequence, c2(tL_starGiftUnique.released_by), null, tLObject, spannable);
        this.e3 = null;
        urb urbVar22 = this.Z1;
        urbVar22.removeAllViews();
        if (z) {
        }
        V0(s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
        V0(s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
        V0(s5b.i(tL_starGiftUnique.attributes, cls4));
        if (!z) {
        }
        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
        if (stargiftattributeoriginaldetails != null) {
        }
        if (this.a3 != null) {
        }
        t2bVar = this.G2;
        l61 l61Var22 = this.b2;
        if (t2bVar != null) {
        }
        if (this.a3 != null) {
        }
        tL_starGiftUnique2 = tL_starGiftUnique;
        this.k1.setTitle(this.N2);
        t2bVar2 = this.G2;
        if (t2bVar2 == null) {
        }
    }

    @Override // vy0
    public final void k0() {
        yl5 yl5Var = this.t3;
        if (yl5Var != null) {
            yl5Var.f(true);
            this.t3 = null;
        }
    }

    public final int k1() {
        if (this.T2.d(1)) {
            return this.j2.getMeasuredHeight();
        }
        if (this.T2.d(2)) {
            return this.s2.getMeasuredHeight();
        }
        if (this.T2.d(3)) {
            return this.u2.getMeasuredHeight();
        }
        if (this.T2.d(4)) {
            return 0;
        }
        return this.X1.getMeasuredHeight();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0087, code lost:
    
        if (r8 == 0) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long e;
        ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        jk jkVar = jk.b;
        CharSequence charSequence = null;
        l61 l61Var = this.b2;
        if (z) {
            l61Var.i(y7b.t1(y7b.V0(kh6.a0(null, null, 2131745809, tL_starGiftUnique.getResellAmount(jkVar).d()), true), true), !this.W2, true);
            if (!b18.o(tL_starGiftUnique) && !this.W1.P) {
                charSequence = y7b.T0(kh6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            l61Var.g(charSequence, !this.W2);
            return;
        }
        l61Var.i(y7b.T0(kh6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.W2, true);
        ik resellAmount2 = tL_starGiftUnique.getResellAmount(jkVar);
        if (resellAmount2 != null && resellAmount2.b > 0) {
            int i = this.a;
            if (this.A2 != null && this.B2) {
                e = this.O1;
            }
            e = njc.h(i).e();
            if (b18.g(i, tL_starGiftUnique, e)) {
                charSequence = y7b.t1(y7b.V0(kh6.a0(null, null, 2131745810, resellAmount2.d()), true), true);
            }
        }
        l61Var.g(charSequence, !this.W2);
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            I(nwb.h5);
            d3b d3bVar = this.W1;
            if (d3bVar != null) {
                d3bVar.l();
            }
            wo2 wo2Var = this.V2;
            if (wo2Var != null) {
                Drawable drawable = wo2Var.c;
                if (drawable instanceof e3b) {
                    ((e3b) drawable).d.setColor(nwb.w0(nwb.Di, this.H0));
                    l61 l61Var = this.b2;
                    if (l61Var != null) {
                        l61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final long l1() {
        TLRPC.Peer peer;
        pa7 pa7Var = this.y2;
        if (pa7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? gi3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.O1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            if (tL_starGiftUnique != null) {
                return gi3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = pa7Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? gi3.n(peer2) : pa7Var.P3() ? pa7.B0(this.y2.k) : njc.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return gi3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return gi3.n(peer3);
        }
        return 0L;
    }

    public final void l2() {
        d3b d3bVar = this.W1;
        d3bVar.P = true;
        r1b r1bVar = this.X1;
        r1bVar.setPadding(r1bVar.getPaddingLeft(), bm.M(18.0f), r1bVar.getPaddingRight(), r1bVar.getPaddingBottom());
        urb urbVar = this.Z1;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) urbVar.getLayoutParams();
        marginLayoutParams.bottomMargin = bm.M(9.33f);
        urbVar.setLayoutParams(marginLayoutParams);
        d3bVar.d[0].setOnClickListener(new rza(this, (byte) 11));
        ic6 ic6Var = d3bVar.E[0];
        if (ic6Var != null) {
            ic6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final TL_stars.StarGift m1() {
        pa7 pa7Var = this.y2;
        if (pa7Var != null) {
            TLRPC.Message message = pa7Var.k;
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

    public final void m2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = njc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= TLObject.FLAG_12;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.W1.setWalletDisplayed(z);
        z2();
    }

    public final String n1() {
        TL_stars.StarGift m1 = m1();
        if (!(m1 instanceof TL_stars.TL_starGiftUnique)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) m1).title);
        sb.append(" #");
        return j07.m(r3.num, ',', sb);
    }

    public final void n2(boolean z) {
        int r1 = r1();
        if (r1 >= 0) {
            int i = (z ? 1 : -1) + r1;
            int i2 = this.M2;
            if (i2 >= 0 && (!z ? i2 < r1 : i2 > r1)) {
                i = i2;
            }
            k5b k5bVar = this.x2;
            Object obj = (k5bVar == null || i < 0 || i >= k5bVar.e()) ? null : this.x2.get(i);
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
                o25 o25Var = new o25(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (this.W1.P) {
                    o25Var.l2();
                }
                ik9 ik9Var = this.J2;
                if (ik9Var != null) {
                    o25Var.J2 = ik9Var;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    o25Var.i2((TL_stars.SavedStarGift) obj, this.x2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    o25Var.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.x2);
                }
                bm.E2(o25Var.b);
                if (z) {
                    this.U1 = o25Var;
                } else {
                    this.T1 = o25Var;
                }
            }
        }
    }

    public final void o2() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        TLRPC.Peer peer = v1.owner_id;
        if (peer == null) {
            peer = v1.host_id;
        }
        long n = gi3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(kh6.a0(null, null, 2131749773, j07.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131749775, null));
        if (n == njc.h(this.a).e() && !njc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            wo2 wo2Var = this.P2;
            if (wo2Var == null) {
                wo2Var = new wo2(R.drawable.msg_mini_lock3, 0);
                this.P2 = wo2Var;
            }
            spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        l61 l61Var = this.b2;
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new rza(this, (byte) 9));
        this.W1.setWearPreview(xi7.s1(this.a).b2(n));
        v2(2, false, null);
        this.r2 = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.a).b(this, dv7.J3);
        dv7.f(this.a).b(this, dv7.e4);
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        d3b d3bVar;
        g2b g2bVar;
        if (this.T2.c(4) && (d3bVar = this.W1) != null && (g2bVar = d3bVar.N) != null) {
            if (g2bVar.i0) {
                return;
            }
            if (g2bVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.r2 || this.T2.b <= 0 || this.b2.R || this.i3) {
            super.onBackPressed();
            return;
        }
        pa7 pa7Var = this.y2;
        if (pa7Var != null) {
            g2(pa7Var, null);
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
        v2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.a).n(this, dv7.J3);
        dv7.f(this.a).n(this, dv7.e4);
    }

    public final TL_stars.InputSavedStarGift p1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.O1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = xi7.s1(this.a).j1(j);
            pa7 pa7Var = this.y2;
            if (pa7Var == null || (message3 = pa7Var.k) == null) {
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
        pa7 pa7Var2 = this.y2;
        if (pa7Var2 != null && (message2 = pa7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                xi7 s1 = xi7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                tL_inputSavedStarGiftChat2.peer = s1.j1(peer != null ? gi3.n(peer) : pa7.B0(this.y2.k));
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (pa7Var2 != null && (message = pa7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                xi7 s12 = xi7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                tL_inputSavedStarGiftChat3.peer = s12.j1(peer2 != null ? gi3.n(peer2) : pa7.B0(this.y2.k));
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        pa7 pa7Var3 = this.y2;
        if (pa7Var3 != null) {
            TLRPC.Message message4 = pa7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = pa7Var3.f1();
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

    public final void p2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique v1 = v1();
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 == null || v1 == null) {
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
        tL_inputInvoiceStarGiftDropOriginalDetails.stargift = p1;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
        JSONObject u = fy0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new jv0((Object) this, (Object) charSequence, (Object) v1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 23));
    }

    public final String q1() {
        TL_stars.StarGift m1 = m1();
        if (!(m1 instanceof TL_stars.TL_starGiftUnique) || m1.slug == null) {
            return null;
        }
        return xi7.s1(this.a).P2 + "/nft/" + m1.slug;
    }

    public final void q2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        yl5 yl5Var = this.t3;
        if ((yl5Var != null && yl5Var.W && this.u3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof qua)) {
                return;
            } else {
                layout = ((qua) view).getLayout();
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
            if (!(view instanceof qua)) {
                return;
            }
            qua quaVar = (qua) view;
            primaryHorizontal = (quaVar.getRightDrawableWidth() / 2.0f) + quaVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        u1b u1bVar = this.P1;
        u1bVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        yl5 yl5Var2 = this.t3;
        if (yl5Var2 != null) {
            yl5Var2.f(true);
            this.t3 = null;
        }
        yl5 yl5Var3 = new yl5(getContext(), 3);
        yl5Var3.q(!z);
        yl5Var3.u(charSequence);
        yl5Var3.p(0.0f, (iArr[0] + primaryHorizontal) - (bm.M(16.0f) + this.s0));
        yl5Var3.setTranslationY(((iArr[1] - bm.M(100.0f)) - (view.getHeight() / 2.0f)) + bm.M((z ? 18 : 0) + 4.33f));
        yl5Var3.d = 3000L;
        yl5Var3.setPadding(bm.M(16.0f) + this.s0, 0, bm.M(16.0f) + this.s0, 0);
        yl5Var3.r0 = new oh(yl5Var3, (byte) 8);
        yl5Var3.w();
        u1bVar.addView(yl5Var3, k1f.c(100.0f, -1));
        this.t3 = yl5Var3;
        this.u3 = view;
    }

    public final int r1() {
        int indexOf;
        k5b k5bVar = this.x2;
        if (k5bVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift != null) {
            indexOf = k5bVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = k5bVar.indexOf(tL_starGiftUnique);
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

    public final void r2(int i, Context context, boolean z) {
        LinearLayout j = op9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(64.0f);
        int i2 = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.w0(i2, this.H0));
        hxb M2 = lxb.M(i2);
        iwb iwbVar = this.H0;
        frameLayout.setBackground(K);
        lxb.j(frameLayout, K, M2, null, iwbVar);
        j.addView(frameLayout, k1f.t(64, 64, 49, 0, 6, 0, 0));
        la9 la9Var = new la9(context);
        la9Var.setScaleType(ImageView.ScaleType.CENTER);
        la9Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(la9Var, k1f.r(64, 64, 17));
        la9Var.d();
        TextView b = n9f.b(context, 20.0f, nwb.G6, true, null);
        b.setGravity(17);
        b.setText(kh6.M0(z ? 2131749945 : 2131749851, null));
        j.addView(b, k1f.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = n9f.b(context, 14.0f, nwb.F6, false, null);
        b2.setGravity(17);
        b2.setText(kh6.a0(null, null, z ? 2131749946 : 2131749852, kh6.c0(Math.max(10, i))));
        j.addView(b2, k1f.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        alertDialog$Builder.o();
    }

    public final TL_stars.SavedStarGift s1(boolean z) {
        int r1 = r1();
        if (r1 >= 0) {
            int i = (z ? 1 : -1) + r1;
            int i2 = this.M2;
            if (i2 >= 0 && (!z ? i2 < r1 : i2 > r1)) {
                i = i2;
            }
            k5b k5bVar = this.x2;
            Object obj = (k5bVar == null || i < 0 || i >= k5bVar.e()) ? null : this.x2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final boolean s2() {
        if (!b18.o(v1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = kh6.M0(2131749858, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131749460, null);
        if (c1()) {
            alertDialog$Builder.j(kh6.M0(2131750386, null), new j0b(this, (byte) 2));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        } else {
            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        pa7 pa7Var;
        TLRPC.Message message;
        String str;
        if (xi7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.X2;
        if (nftitem != null && (str = this.z2) != null && this.A2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new ov8(this, nftitem, str, (byte) 19));
        }
        if (this.z2 != null && this.A2 == null) {
            de deVar = new de(3, null, getContext());
            deVar.r(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.z2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new qr7(this, deVar, (byte) 28));
        } else if (this.w2 == null && (pa7Var = this.y2) != null && (message = pa7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        de deVar2 = new de(3, null, getContext());
                        deVar2.r(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new ov8(this, tL_messageActionStarGift, deVar2, (byte) 17));
                        return;
                    }
                    if (p1() != null) {
                        de deVar3 = new de(3, null, getContext());
                        deVar3.r(500L);
                        s5b.v(this.a, false).J(p1(), new jp9(this, deVar3, (byte) 9));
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

    public final TL_stars.TL_starGiftUnique t1(boolean z) {
        int r1 = r1();
        if (r1 >= 0) {
            int i = (z ? 1 : -1) + r1;
            int i2 = this.M2;
            if (i2 >= 0 && (!z ? i2 < r1 : i2 > r1)) {
                i = i2;
            }
            k5b k5bVar = this.x2;
            Object obj = (k5bVar == null || i < 0 || i >= k5bVar.e()) ? null : this.x2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final boolean t2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!js8.A(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || b18.o(tL_starGiftUnique)) {
            return false;
        }
        c D = c.D(this.a);
        return c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address);
    }

    public final void u2(boolean z, de deVar, u11 u11Var, Runnable runnable) {
        u11Var.d();
        njc h = njc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            U1(z, u11Var, runnable);
        } else {
            x1(tmppassword2.tmp_password, null, z, new ea5(this, z, u11Var, runnable, deVar));
        }
    }

    public final TL_stars.TL_starGiftUnique v1() {
        TL_stars.StarGift m1 = m1();
        if (m1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) m1;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v2(int i, boolean z, lb8 lb8Var) {
        int i2;
        yl5 yl5Var;
        t2b t2bVar;
        ValueAnimator valueAnimator = this.U2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.U2 = null;
        }
        d3b d3bVar = this.W1;
        if (i != 1) {
            bm.r(d3bVar.q0);
        }
        if (!this.W2) {
            this.S2 = Float.valueOf(this.P1.b());
        }
        j2b j2bVar = this.T2;
        this.T2 = new j2b(j2bVar == null ? (byte) 0 : j2bVar.b, i);
        wy0 wy0Var = this.L2;
        int finalHeight = d3bVar.getFinalHeight();
        int k1 = k1();
        if (this.T2.d(1)) {
            FrameLayout frameLayout = this.e2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                wy0Var.H(finalHeight, k1 + i2);
                if (this.T2.b == 0 && (t2bVar = this.G2) != null) {
                    t2bVar.c();
                }
                j2b j2bVar2 = this.T2;
                r1b r1bVar = this.u2;
                r1b r1bVar2 = this.s2;
                r1b r1bVar3 = this.j2;
                r1b r1bVar4 = this.X1;
                if (z) {
                    j2bVar2.c = 1.0f;
                    J1();
                    r1bVar4.setVisibility(i == 0 ? 0 : 8);
                    r1bVar3.setVisibility(i == 1 ? 0 : 8);
                    r1bVar2.setVisibility(i == 2 ? 0 : 8);
                    r1bVar.setVisibility(i != 3 ? 8 : 0);
                    x2();
                    if (lb8Var != null) {
                        lb8Var.run();
                    }
                } else {
                    r1bVar4.setVisibility(j2bVar2.b(0) ? 0 : 8);
                    r1bVar3.setVisibility(this.T2.b(1) ? 0 : 8);
                    r1bVar2.setVisibility(this.T2.b(2) ? 0 : 8);
                    r1bVar.setVisibility(this.T2.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.U2 = ofFloat;
                    ofFloat.addUpdateListener(new y8a(this, (byte) 14));
                    this.U2.addListener(new l1b(this, i, lb8Var));
                    this.U2.setInterpolator(t63.h);
                    this.U2.setDuration(320L);
                    this.U2.start();
                    j2b j2bVar3 = this.T2;
                    lf0[] lf0VarArr = d3bVar.d;
                    byte b = j2bVar3.a;
                    byte b2 = j2bVar3.b;
                    if (b != b2) {
                        ia9 y = lf0VarArr[b].getImageReceiver().y();
                        ia9 y2 = lf0VarArr[b2].getImageReceiver().y();
                        if (y2 != null && y != null) {
                            y2.P(false, y.p());
                        }
                    }
                }
                yl5Var = this.t3;
                if (yl5Var == null) {
                    yl5Var.f(true);
                    this.t3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        wy0Var.H(finalHeight, k1 + i2);
        if (this.T2.b == 0) {
            t2bVar.c();
        }
        j2b j2bVar22 = this.T2;
        r1b r1bVar5 = this.u2;
        r1b r1bVar22 = this.s2;
        r1b r1bVar32 = this.j2;
        r1b r1bVar42 = this.X1;
        if (z) {
        }
        yl5Var = this.t3;
        if (yl5Var == null) {
        }
    }

    public final boolean w1(boolean z) {
        return (s1(z) == null && t1(z) == null) ? false : true;
    }

    public final void w2(boolean z) {
        h3b h3bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        xi7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean D1 = D1(this.a, v1());
        boolean z2 = !D1;
        boolean D12 = D1(this.a, v1());
        l61 l61Var = this.b2;
        if (D12) {
            xi7.s1(this.a).v5(l1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            h3bVar = this;
        } else {
            long l1 = l1();
            if (l1 >= 0) {
                if (!njc.h(this.a).p()) {
                    e41 P = j().P(R.raw.star_premium_2, bm.Q2(kh6.M0(2131750377, null), -1, 2, new tza(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                xi7 s1 = xi7.s1(this.a);
                l61Var.setLoading(true);
                xi7.s1(this.a).G0().a(l1, new bdc((Object) this, (Object) s1, l1, (byte) 8));
                return;
            }
            h3bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = v1.id;
            xi7.s1(h3bVar.a).v5(h3bVar.l1(), tL_inputEmojiStatusCollectible, v1, null);
        }
        pu puVar = h3bVar.W1.J[1];
        if (D1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750379;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750376;
        }
        puVar.e(i, kh6.M0(i2, null), true);
        if (h3bVar.r2) {
            h3bVar.dismiss();
            return;
        }
        lb8 lb8Var = new lb8((byte) 15, (Object) h3bVar, z2);
        if (h3bVar.T2.c(0)) {
            lb8Var.run();
        } else {
            h3bVar.v2(0, true, lb8Var);
        }
        l61Var.i(kh6.M0(2131747497, null), !h3bVar.W2, true);
        l61Var.g(null, !h3bVar.W2);
        l61Var.setOnClickListener(new rza(h3bVar, (byte) 14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, ea5 ea5Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 == null) {
            if (ea5Var != null) {
                ea5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TL_stars.withdrawStarGift withdrawstargift = new TL_stars.withdrawStarGift();
            withdrawstargift.keep_on_profile = this.s3;
            withdrawstargift.stargift = p1;
            withdrawstargift.tmp_password = bArr;
            getstargiftwithdrawalurl = withdrawstargift;
        } else {
            TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl2 = new TL_stars.getStarGiftWithdrawalUrl();
            getstargiftwithdrawalurl2.stargift = p1;
            getstargiftwithdrawalurl2.tmp_password = bArr;
            getstargiftwithdrawalurl = getstargiftwithdrawalurl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new ek1(this, ea5Var, twoStepVerificationActivity, z));
    }

    public final void x2() {
        FrameLayout frameLayout = this.e2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.g2;
        FrameLayout frameLayout3 = this.c2;
        if (visibility != 0) {
            frameLayout3.setTranslationY(0.0f);
            frameLayout.setTranslationY(0.0f);
            frameLayout2.setTranslationY(0.0f);
        } else {
            frameLayout3.setTranslationY(this.T2.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.T2.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.T2.a(1) * (-frameLayout.getMeasuredHeight()));
        }
    }

    public final void y2() {
        boolean w1 = w1(false);
        q1b q1bVar = this.Q1;
        q1bVar.setPosition(w1 ? 1 : 0);
        q1bVar.D(false);
        if (this.x2 == null || w1(true) || this.x2.e() >= this.x2.c()) {
            return;
        }
        this.x2.a();
    }

    public final boolean z1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c D = c.D(this.a);
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                return peer != null && gi3.n(peer) == njc.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, y) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void z2() {
        TL_stars.TL_starGiftUnique v1 = v1();
        TL_wallet.nftItem nftitem = this.X2;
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
}
