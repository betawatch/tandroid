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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class sxa extends nz0 implements kp7 {
    public TL_stars.SavedStarGift A2;
    public wza B2;
    public s67 C2;
    public String D2;
    public TL_stars.TL_starGiftUnique E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public exa K2;
    public boolean L2;
    public dwa M2;
    public final int[] N2;
    public ny0 O2;
    public int P2;
    public String Q2;
    public fg9 R2;
    public final long S1;
    public do2 S2;
    public final ewa T1;
    public boolean T2;
    public final awa U1;
    public uva U2;
    public final xk4 V1;
    public Float V2;
    public final View W1;
    public uwa W2;
    public fz4 X1;
    public ValueAnimator X2;
    public fz4 Y1;
    public do2 Y2;
    public final cwa Z1;
    public boolean Z2;
    public final oxa a2;
    public TL_wallet.nftItem a3;
    public final bwa b2;
    public htc b3;
    public final n86 c2;
    public itc c3;
    public final hmb d2;
    public TL_wallet.walletTransaction d3;
    public final n86 e2;
    public final LinearLayout e3;
    public final c61 f2;
    public final TextView f3;
    public final FrameLayout g2;
    public final TextView g3;
    public final n86 h2;
    public View h3;
    public final FrameLayout i2;
    public gw8 i3;
    public final View j2;
    public boolean j3;
    public final FrameLayout k2;
    public Boolean k3;
    public qxa l2;
    public boolean l3;
    public boolean m2;
    public ArrayList m3;
    public final bwa n2;
    public ArrayList n3;
    public final bc[] o2;
    public ArrayList o3;
    public final View p2;
    public boolean p3;
    public final LinearLayout q2;
    public TLRPC.PaymentForm q3;
    public final vh2 r2;
    public final do2[] r3;
    public final TextView s2;
    public final eua s3;
    public final LinearLayout t2;
    public int t3;
    public final vh2 u2;
    public Boolean u3;
    public boolean v2;
    public boolean v3;
    public final bwa w2;
    public ei5 w3;
    public final TextView x2;
    public View x3;
    public final bwa y2;
    public boolean z2;

    public sxa(Context context, int i, long j, wqb wqbVar, View view) {
        super(context, null, false, false, wqbVar);
        this.m2 = false;
        this.N2 = new int[2];
        this.P2 = -1;
        this.Q2 = "";
        this.W2 = new uwa(0, 0);
        this.Z2 = true;
        this.r3 = new do2[1];
        this.s3 = new eua(this, (byte) 15);
        this.v3 = true;
        this.a = i;
        this.S1 = j;
        this.u1 = Math.max(0.05f, hm.L(82.0f) / (hm.q.y + hm.m));
        this.x = true;
        this.b = new a46((byte) 26, context, this);
        ewa ewaVar = new ewa(this, context);
        this.T1 = ewaVar;
        awa awaVar = new awa(this, context);
        this.U1 = awaVar;
        awaVar.setAdapter(new bo0((byte) 7, context, this));
        D2();
        View view2 = new View(context);
        this.W1 = view2;
        int i2 = brb.h5;
        asb.h(i2, wqbVar, view2);
        FrameLayout.LayoutParams e = dve.e(-1, 50, 80);
        int i3 = this.u0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(awaVar, dve.e(-1, -1, op7.D1));
        L(i2);
        hm.B2(this.n1);
        ewaVar.addView(this.n1, dve.e(-1, -1, op7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.n1.setDefaultFocusHighlightEnabled(false);
        }
        bwa bwaVar = new bwa(this, context, (byte) 0);
        this.b2 = bwaVar;
        bwaVar.setOrientation(1);
        bwaVar.setPadding(hm.L(14.0f) + this.u0, hm.L(16.0f), hm.L(14.0f) + this.u0, hm.L(68.0f));
        ewaVar.addView(bwaVar, dve.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.e3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.f3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        ht2.t(textView, 1, 40.0f);
        int i4 = brb.Fi;
        asb.X(textView, i4, wqbVar);
        linearLayout.addView(textView, dve.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.g3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, brb.z6, wqbVar);
        linearLayout.addView(textView2, dve.t(-1, 20, 1, 0, 3, 0, 0));
        bwaVar.addView(linearLayout, dve.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        n86 n86Var = new n86(context, wqbVar);
        this.c2 = n86Var;
        int i5 = brb.q5;
        asb.X(n86Var, i5, wqbVar);
        n86Var.setTextSize(1, 12.0f);
        n86Var.setGravity(17);
        n86Var.setLineSpacing(hm.L(2.0f), 1.0f);
        asb.G(n86Var, brb.Xc, wqbVar);
        n86Var.setDisablePaddingsOffsetY(true);
        bwaVar.addView(n86Var, dve.t(-2, -2, 1, 4, -2, 4, 16));
        n86Var.setVisibility(8);
        hmb hmbVar = new hmb(context, wqbVar);
        this.d2 = hmbVar;
        bwaVar.addView(hmbVar, dve.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        n86 n86Var2 = new n86(context, wqbVar);
        this.e2 = n86Var2;
        asb.X(n86Var2, i5, wqbVar);
        n86Var2.setTextSize(1, 12.0f);
        n86Var2.setGravity(17);
        n86Var2.setLineSpacing(hm.L(2.0f), 1.0f);
        asb.G(n86Var2, i4, wqbVar);
        n86Var2.setDisablePaddingsOffsetY(true);
        n86Var2.setPadding(hm.L(5.0f), 0, hm.L(5.0f), 0);
        bwaVar.addView(n86Var2, dve.t(-2, -2, 1, 4, 2, 4, 8));
        n86Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.t2 = linearLayout2;
        linearLayout2.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(12.0f), hm.L(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = brb.i6;
        hg0 Y = brb.Y(brb.v0(i6, wqbVar), 21, 21);
        wrb M = asb.M(i6);
        linearLayout2.setBackground(Y);
        asb.j(linearLayout2, Y, null, M, wqbVar);
        vh2 vh2Var = new vh2(24, wqbVar, context);
        this.u2 = vh2Var;
        int i7 = brb.h7;
        int i8 = brb.j7;
        int i9 = brb.k7;
        vh2Var.b(i7, i8, i9);
        vh2Var.setDrawUnchecked(true);
        vh2Var.a(false, false);
        vh2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(vh2Var, dve.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = brb.j5;
        asb.X(textView3, i10, wqbVar);
        ht2.r(14.0f, 1, 2131750318, textView3, null);
        linearLayout2.addView(textView3, dve.t(-2, -2, 16, 9, 0, 0, 0));
        bwaVar.addView(linearLayout2, dve.t(-2, -2, 1, 0, -4, 0, 4));
        s1f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new cua(this, (byte) 21));
        linearLayout2.setVisibility(8);
        bwa bwaVar2 = new bwa(this, context, (byte) 1);
        this.n2 = bwaVar2;
        bwaVar2.setOrientation(1);
        bwaVar2.setPadding(hm.L(4.0f) + this.u0, hm.L(24.0f), hm.L(4.0f) + this.u0, hm.L(66.0f));
        ewaVar.addView(bwaVar2, dve.e(-1, -1, 55));
        bc[] bcVarArr = {r7, r7, r7};
        this.o2 = bcVarArr;
        bc bcVar = new bc(wqbVar, context, false);
        bcVar.a(R.drawable.menu_feature_unique, nd6.M0(2131749779, null), nd6.M0(2131749314, null));
        bwaVar2.addView(bcVarArr[0], dve.o(-1, -2));
        bc bcVar2 = new bc(wqbVar, context, false);
        bcVar2.a(R.drawable.menu_feature_tradable, nd6.M0(2131749773, null), nd6.M0(2131749312, null));
        bwaVar2.addView(bcVarArr[1], dve.o(-1, -2));
        bc bcVar3 = new bc(wqbVar, context, false);
        bcVar3.a(R.drawable.menu_wear, nd6.M0(2131749309, null), nd6.M0(2131749310, null));
        bwaVar2.addView(bcVarArr[2], dve.o(-1, -2));
        View view3 = new View(context);
        this.p2 = view3;
        int i11 = brb.d7;
        asb.h(i11, wqbVar, view3);
        bwaVar2.addView(view3, dve.n(1.0f / hm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.q2 = linearLayout3;
        linearLayout3.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(12.0f), hm.L(8.0f));
        linearLayout3.setOrientation(0);
        hg0 Y2 = brb.Y(brb.v0(i6, wqbVar), 6, 6);
        wrb M2 = asb.M(i6);
        linearLayout3.setBackground(Y2);
        asb.j(linearLayout3, Y2, null, M2, wqbVar);
        vh2 vh2Var2 = new vh2(24, wqbVar, context);
        this.r2 = vh2Var2;
        vh2Var2.b(i7, i8, i9);
        vh2Var2.setDrawUnchecked(true);
        vh2Var2.a(false, false);
        vh2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(vh2Var2, dve.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.s2 = textView4;
        asb.X(textView4, i10, wqbVar);
        ht2.r(14.0f, 1, 2131750326, textView4, null);
        linearLayout3.addView(textView4, dve.t(-2, -2, 16, 9, 0, 0, 0));
        bwaVar2.addView(linearLayout3, dve.t(-2, -2, 1, 0, 0, 0, 4));
        s1f.b(linearLayout3, 0.025f, 1.5f);
        bwa bwaVar3 = new bwa(this, context, (byte) 2);
        this.w2 = bwaVar3;
        bwaVar3.setOrientation(1);
        bwaVar3.setPadding(hm.L(4.0f) + this.u0, hm.L(20.0f), hm.L(4.0f) + this.u0, hm.L(66.0f));
        ewaVar.addView(bwaVar3, dve.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.x2 = textView5;
        asb.X(textView5, i10, wqbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(hm.o());
        bwaVar3.addView(textView5, dve.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        asb.X(textView6, i10, wqbVar);
        textView6.setTextSize(1, 14.0f);
        mk9.q(textView6, 17, null, 2131749748);
        bwaVar3.addView(textView6, dve.t(-1, -2, 7, 20, 6, 20, 24));
        bc bcVar4 = new bc(wqbVar, context, false);
        bcVar4.a(R.drawable.menu_feature_unique, nd6.M0(2131749754, null), nd6.M0(2131749755, null));
        bwaVar3.addView(r6[0], dve.o(-1, -2));
        bc bcVar5 = new bc(wqbVar, context, false);
        bcVar5.a(R.drawable.menu_feature_cover, nd6.M0(2131749752, null), nd6.M0(2131749753, null));
        bwaVar3.addView(r6[1], dve.o(-1, -2));
        bc bcVar6 = new bc(wqbVar, context, false);
        bc[] bcVarArr2 = {bcVar4, bcVar5, bcVar6};
        bcVar6.a(R.drawable.menu_verification, nd6.M0(2131749750, null), nd6.M0(2131749751, null));
        bwaVar3.addView(bcVarArr2[2], dve.o(-1, -2));
        bwa bwaVar4 = new bwa(this, context, (byte) 3);
        this.y2 = bwaVar4;
        bwaVar4.setOrientation(1);
        bwaVar4.setPadding(hm.L(4.0f) + this.u0, hm.L(10.0f), hm.L(4.0f) + this.u0, hm.L(92.0f));
        ewaVar.addView(bwaVar4, dve.e(-1, -1, 55));
        bc bcVar7 = new bc(wqbVar, context, false);
        bcVar7.a(R.drawable.menu_feature_unique, nd6.M0(2131749699, null), nd6.M0(2131749700, null));
        bwaVar4.addView(r7[0], dve.o(-1, -2));
        bc bcVar8 = new bc(wqbVar, context, false);
        bcVar8.a(R.drawable.menu_random, nd6.M0(2131749697, null), nd6.M0(2131749698, null));
        bwaVar4.addView(r7[1], dve.o(-1, -2));
        bc bcVar9 = new bc(wqbVar, context, false);
        bc[] bcVarArr3 = {bcVar7, bcVar8, bcVar9};
        bcVar9.a(R.drawable.menu_feature_affect, nd6.M0(2131749695, null), nd6.M0(2131749696, null));
        bwaVar4.addView(bcVarArr3[2], dve.o(-1, -2));
        bwaVar.setAlpha(1.0f);
        bwaVar2.setAlpha(0.0f);
        bwaVar3.setAlpha(0.0f);
        bwaVar4.setAlpha(0.0f);
        byte b = 26;
        oxa oxaVar = new oxa(context, wqbVar, new eua(this, (byte) 16), new cua(this, (byte) 22), new cua(this, (byte) 23), new cua(this, (byte) 24), new cua(this, (byte) 25), new cua(this, b), new cua(this, (byte) 27), new cua(this, (byte) 28));
        this.a2 = oxaVar;
        oxaVar.N.c.setOnClickListener(new cua(this, (byte) 19));
        int i12 = this.u0;
        oxaVar.setPadding(i12, 0, i12, 0);
        ewaVar.addView(oxaVar, dve.e(-1, -2, 55));
        zs zsVar = this.m1;
        this.J1 = true;
        zsVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.g2 = frameLayout;
        asb.h(i2, wqbVar, frameLayout);
        View view4 = new View(context);
        this.j2 = view4;
        asb.h(i11, wqbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, dve.a(-1.0f, 1.0f / hm.p, 55));
        c61 i13 = yqb.i(24, wqbVar, context, true);
        this.f2 = i13;
        i13.i(nd6.M0(2131747526, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = dve.d(-1, 48.0f, op7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = hm.L(14.0f) + this.u0;
        d.rightMargin = hm.L(14.0f) + this.u0;
        frameLayout.addView(i13, d);
        ewaVar.addView(frameLayout, dve.e(-1, 72, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.i2 = frameLayout2;
        asb.h(i2, wqbVar, frameLayout2);
        n86 n86Var3 = new n86(context, null);
        this.h2 = n86Var3;
        n86Var3.setTextSize(1, 12.0f);
        asb.X(n86Var3, i4, wqbVar);
        asb.G(n86Var3, i4, wqbVar);
        n86Var3.setGravity(17);
        frameLayout2.addView(n86Var3, dve.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        ewaVar.addView(frameLayout2, dve.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.n1.setOnScrollListener(new ur7(this, b));
        linearLayout3.setOnClickListener(new cua(this, (byte) 20));
        xk4 xk4Var = new xk4(context);
        this.V1 = xk4Var;
        ewaVar.addView(xk4Var, dve.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.k2 = frameLayout3;
        frameLayout3.setPadding(hm.L(6.0f) + this.u0, 0, hm.L(6.0f) + this.u0, 0);
        ewaVar.addView(frameLayout3, dve.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        hm.B2(this.o1);
        ewaVar.addView(this.o1, dve.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        cwa cwaVar = new cwa(context);
        this.Z1 = cwaVar;
        ewaVar.addView(cwaVar, dve.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        hm.k2(new kk9(cwaVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static String A1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return nd6.M0(2131749376, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return nd6.M0(2131749377, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return nd6.M0(2131749379, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return nd6.M0(2131749378, null);
        }
        if (!(starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
            return "";
        }
        int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        return i <= 0 ? "<0.1%" : cc.J0(i);
    }

    public static boolean E1(int i, TL_stars.StarGift starGift) {
        if (!nv7.n(starGift)) {
            return false;
        }
        if (!ye7.t1(i).m4.v0.f) {
            return true;
        }
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !r2.s.f;
    }

    public static boolean G1(int i, long j) {
        return j >= 0 ? aec.h(i).e() == j : de2.w(5, ye7.t1(i).N0(Long.valueOf(-j)));
    }

    public static boolean H1(int i, long j) {
        if (j >= 0) {
            return aec.h(i).e() == j;
        }
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
        return N0 != null && N0.creator;
    }

    public static boolean J1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = fh3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(n));
            if (Y1 != null) {
                TLRPC.EmojiStatus emojiStatus = Y1.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-n));
            if (N0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = N0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow Z0(hmb hmbVar, String str, String str2, wqb wqbVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return hmbVar.g(str, str2, null, null);
        }
        float L = hm.L(14.0f);
        TextView xvaVar = new xva(hmbVar.getContext(), L);
        xvaVar.setTypeface(hm.n1("fonts/rmono.ttf"));
        int i = 0;
        xvaVar.setTextSize(0, L);
        xvaVar.setLineSpacing(hm.L(2.0f), 1.0f);
        asb.X(xvaVar, brb.G6, wqbVar);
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
                spannableStringBuilder.setSpan(new kp4(brb.y6, wqbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        xvaVar.setText(spannableStringBuilder);
        return hmbVar.d(xvaVar, str);
    }

    public static void a1(hmb hmbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = nd6.M0(2131750316, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = nd6.M0(2131750309, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = nd6.M0(2131750317, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        hmbVar.f(str, starGiftAttribute.name, A1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void h2(e eVar) {
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        ch0 ch0Var = new ch0();
        ch0Var.a = true;
        S.showAsSheet(eVar, ch0Var);
    }

    public static SpannableStringBuilder k2(String str) {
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
            spannableStringBuilder.setSpan(new ia2((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder l2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new do2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new do2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        hm.I2(spannableStringBuilder, spannableString, "👌");
        hm.I2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean n1(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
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

    public static boolean o1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
        if (tL_starGiftUnique == tL_starGiftUnique2) {
            return true;
        }
        if (tL_starGiftUnique != null) {
            return tL_starGiftUnique.id == tL_starGiftUnique2.id || TextUtils.equals(tL_starGiftUnique.slug, tL_starGiftUnique2.slug);
        }
        return false;
    }

    public static String p1(int i) {
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        nd6 D0 = nd6.D0();
        return nd6.a0(null, null, 2131742382, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String u1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? nd6.M0(2131750119, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return ow6.m(r3.num, ',', sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A2(int i, boolean z, z58 z58Var) {
        int i2;
        ei5 ei5Var;
        exa exaVar;
        ValueAnimator valueAnimator = this.X2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.X2 = null;
        }
        oxa oxaVar = this.a2;
        if (i != 1) {
            hm.r(oxaVar.p0);
        }
        if (!this.Z2) {
            this.V2 = Float.valueOf(this.T1.b());
        }
        uwa uwaVar = this.W2;
        this.W2 = new uwa(uwaVar == null ? (byte) 0 : uwaVar.b, i);
        ny0 ny0Var = this.O2;
        int finalHeight = oxaVar.getFinalHeight();
        int q1 = q1();
        if (this.W2.d(1)) {
            FrameLayout frameLayout = this.i2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                ny0Var.H(finalHeight, q1 + i2);
                if (this.W2.b == 0 && (exaVar = this.K2) != null) {
                    exaVar.c();
                }
                uwa uwaVar2 = this.W2;
                bwa bwaVar = this.y2;
                bwa bwaVar2 = this.w2;
                bwa bwaVar3 = this.n2;
                bwa bwaVar4 = this.b2;
                if (z) {
                    uwaVar2.c = 1.0f;
                    P1();
                    bwaVar4.setVisibility(i == 0 ? 0 : 8);
                    bwaVar3.setVisibility(i == 1 ? 0 : 8);
                    bwaVar2.setVisibility(i == 2 ? 0 : 8);
                    bwaVar.setVisibility(i != 3 ? 8 : 0);
                    C2();
                    if (z58Var != null) {
                        z58Var.run();
                    }
                } else {
                    bwaVar4.setVisibility(uwaVar2.b(0) ? 0 : 8);
                    bwaVar3.setVisibility(this.W2.b(1) ? 0 : 8);
                    bwaVar2.setVisibility(this.W2.b(2) ? 0 : 8);
                    bwaVar.setVisibility(this.W2.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.X2 = ofFloat;
                    ofFloat.addUpdateListener(new pia(this, (byte) 4));
                    this.X2.addListener(new vva(this, i, z58Var));
                    this.X2.setInterpolator(r53.h);
                    this.X2.setDuration(320L);
                    this.X2.start();
                    uwa uwaVar3 = this.W2;
                    df0[] df0VarArr = oxaVar.d;
                    byte b = uwaVar3.a;
                    byte b2 = uwaVar3.b;
                    if (b != b2) {
                        q49 y = df0VarArr[b].getImageReceiver().y();
                        q49 y2 = df0VarArr[b2].getImageReceiver().y();
                        if (y2 != null && y != null) {
                            y2.O(false, y.o());
                        }
                    }
                }
                ei5Var = this.w3;
                if (ei5Var == null) {
                    ei5Var.f(true);
                    this.w3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        ny0Var.H(finalHeight, q1 + i2);
        if (this.W2.b == 0) {
            exaVar.c();
        }
        uwa uwaVar22 = this.W2;
        bwa bwaVar5 = this.y2;
        bwa bwaVar22 = this.w2;
        bwa bwaVar32 = this.n2;
        bwa bwaVar42 = this.b2;
        if (z) {
        }
        ei5Var = this.w3;
        if (ei5Var == null) {
        }
    }

    public final TL_stars.TL_starGiftUnique B1() {
        TL_stars.StarGift s1 = s1();
        if (s1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) s1;
        }
        return null;
    }

    public final void B2(boolean z) {
        boolean z2;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        ye7.f1().edit().putInt("statusgiftpage", 3).apply();
        boolean J1 = J1(this.a, B1());
        boolean z3 = !J1;
        boolean J12 = J1(this.a, B1());
        c61 c61Var = this.f2;
        if (J12) {
            ye7.t1(this.a).v5(r1(), new TLRPC.TL_emojiStatusEmpty(), null);
            z2 = z3;
        } else {
            z2 = z3;
            long r1 = r1();
            if (r1 >= 0) {
                if (!aec.h(this.a).p()) {
                    v31 P = j().P(R.raw.star_premium_2, hm.N2(nd6.M0(2131750352, null), -1, 2, new eua(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                ye7 t1 = ye7.t1(this.a);
                c61Var.setLoading(true);
                ye7.t1(this.a).H0().a(r1, new q7c((Object) this, (Object) t1, r1, (byte) 8));
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = B1.id;
            ye7.t1(this.a).v5(r1(), tL_inputEmojiStatusCollectible, B1);
        }
        su suVar = this.a2.J[1];
        if (J1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750354;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750351;
        }
        suVar.e(i, nd6.M0(i2, null), true);
        if (this.v2) {
            dismiss();
            return;
        }
        z58 z58Var = new z58((byte) 18, (Object) this, z2);
        if (this.W2.c(0)) {
            z58Var.run();
        } else {
            A2(0, true, z58Var);
        }
        c61Var.i(nd6.M0(2131747526, null), !this.Z2, true);
        c61Var.g(null, !this.Z2);
        c61Var.setOnClickListener(new cua(this, (byte) 13));
    }

    public final boolean C1(boolean z) {
        return (y1(z) == null && z1(z) == null) ? false : true;
    }

    public final void C2() {
        FrameLayout frameLayout = this.i2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.k2;
        FrameLayout frameLayout3 = this.g2;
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

    @Override // nz0, my0
    public final boolean D() {
        if (this.W2.c(4)) {
            boolean z = this.a2.N.i0;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, k65 k65Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift v1 = v1();
        if (v1 == null) {
            if (k65Var != null) {
                k65Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TL_stars.withdrawStarGift withdrawstargift = new TL_stars.withdrawStarGift();
            withdrawstargift.keep_on_profile = this.v3;
            withdrawstargift.stargift = v1;
            withdrawstargift.tmp_password = bArr;
            getstargiftwithdrawalurl = withdrawstargift;
        } else {
            TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl2 = new TL_stars.getStarGiftWithdrawalUrl();
            getstargiftwithdrawalurl2.stargift = v1;
            getstargiftwithdrawalurl2.tmp_password = bArr;
            getstargiftwithdrawalurl = getstargiftwithdrawalurl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new sj1(this, k65Var, twoStepVerificationActivity, z));
    }

    public final void D2() {
        boolean C1 = C1(false);
        awa awaVar = this.U1;
        awaVar.setPosition(C1 ? 1 : 0);
        awaVar.E(false);
        if (this.B2 == null || C1(true) || this.B2.e() >= this.B2.c()) {
            return;
        }
        this.B2.a();
    }

    @Override // my0
    public final boolean E() {
        if (this.W2.c(4) && this.a2.N.i0) {
            return false;
        }
        return this.d0;
    }

    public final void E2() {
        TL_stars.TL_starGiftUnique B1 = B1();
        TL_wallet.nftItem nftitem = this.a3;
        LinearLayout linearLayout = this.t2;
        if (nftitem == null || B1 == null) {
            linearLayout.setVisibility(8);
            return;
        }
        this.c2.setVisibility(8);
        this.e2.setVisibility(8);
        linearLayout.setVisibility(0);
        this.u2.a(B1.host_id != null, linearLayout.isAttachedToWindow());
    }

    @Override // my0
    public final boolean F(MotionEvent motionEvent) {
        if (this.W2.c(4)) {
            boolean z = this.a2.N.i0;
        }
        return false;
    }

    public final boolean F1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c C = c.C(this.a);
            String x = C.x();
            if (TextUtils.isEmpty(x)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                return peer != null && fh3.n(peer) == aec.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, x) || C.A().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final TL_wallet.nftItem F2() {
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique B1 = B1();
        if (!y2(B1)) {
            return null;
        }
        c C = c.C(this.a);
        if (B1 == null || TextUtils.isEmpty(B1.gift_address)) {
            return null;
        }
        ArrayList arrayList = C.A().b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) obj;
            if (c.b(nftitem2.address, B1.gift_address)) {
                return nftitem2;
            }
        }
        TL_wallet.nftItem nftitem3 = new TL_wallet.nftItem();
        nftitem3.address = B1.gift_address;
        nftitem3.owner_address = C.x();
        nftitem3.index = "";
        nftitem3.name = B1.title + " #" + B1.num;
        nftitem3.gift = B1;
        return nftitem3;
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        ny0 ny0Var = new ny0(this, (byte) 10);
        this.O2 = ny0Var;
        return ny0Var;
    }

    public final boolean I1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!um8.A(tL_starGiftUnique) || !nv7.n(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.a3 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || fh3.n(peer) != aec.h(this.a).e()) {
            return !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.C(this.a).x());
        }
        return true;
    }

    @Override // nz0
    public final int J0() {
        return hm.L(12.0f);
    }

    @Override // nz0
    public final CharSequence K0() {
        return this.Q2;
    }

    public final void K1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.E2 = tL_starGiftUnique;
        p2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void L1(ie ieVar, s67 s67Var) {
        ieVar.dismiss();
        this.H2 = true;
        m2(s67Var, null);
        super.show();
    }

    public final void M1(ie ieVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            ieVar.dismiss();
            this.J2 = true;
            o2(savedStarGift, null);
            super.show();
            return;
        }
        ieVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            v31 Q = d41.b0(S).Q(R.raw.error, 36, nd6.M0(2131748274, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void N1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        c61 c61Var = this.f2;
        if (c61Var.R || B1 == null || E1(this.a, B1) || I1(B1)) {
            return;
        }
        boolean n = nv7.n(B1);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
        long j = this.S1;
        if (n) {
            if (tL_starGiftUnique == null || !this.F2 || j == 0) {
                j = aec.h(this.a).e();
            }
            long j2 = j;
            if (this.E2 == null || !this.F2 || j2 == aec.h(this.a).e()) {
                e1(B1, j2, null, true, null);
                return;
            }
            ay4 ay4Var = new ay4(getContext(), this.J0, B1, j2);
            ay4Var.E1 = new jo1((Object) this, (Object) ay4Var, (Object) B1, j2, (byte) 8);
            ay4Var.show();
            return;
        }
        if (tL_starGiftUnique == null || !this.F2 || j == 0) {
            j = aec.h(this.a).e();
        }
        long j3 = j;
        pk pkVar = B1.resale_ton_only ? pk.b : pk.a;
        if (this.E2 == null || !this.F2 || j3 == aec.h(this.a).e()) {
            c61Var.setLoading(true);
            e0b.u(this.a, pkVar).E(B1, j3, null, true, new kua(this, null, pkVar, B1, j3, null, true));
        } else {
            ay4 ay4Var2 = new ay4(getContext(), this.J0, B1, j3);
            ay4Var2.E1 = new op1(this, ay4Var2, B1, j3, pkVar, (byte) 3);
            ay4Var2.show();
        }
    }

    public final void O1() {
        uva uvaVar = this.U2;
        if (uvaVar != null && !uvaVar.J) {
            uvaVar.dismiss();
        }
        String w1 = w1();
        uva uvaVar2 = new uva(this, getContext(), w1, w1, this.J0);
        this.U2 = uvaVar2;
        uvaVar2.n2 = new et8((Object) this, (byte) 15);
        uvaVar2.show();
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
    public final void P1() {
        TL_stars.TL_starGiftUnique B1;
        this.b2.setAlpha(this.W2.a(0));
        this.n2.setAlpha(this.W2.a(1));
        this.w2.setAlpha(this.W2.a(2));
        this.y2.setAlpha(this.W2.a(3));
        float a = 1.0f - this.W2.a(4);
        FrameLayout frameLayout = this.g2;
        frameLayout.setAlpha(a);
        uwa uwaVar = this.W2;
        oxa oxaVar = this.a2;
        oxaVar.d(uwaVar);
        ImageView imageView = oxaVar.R;
        if (this.W2.c(0) && (B1 = B1()) != null && !B1.crafted && H1(this.a, fh3.n(B1.owner_id))) {
            s67 s67Var = this.C2;
            if (s67Var != null) {
                TLRPC.Message message = s67Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    }
                }
            } else {
                TL_stars.SavedStarGift savedStarGift = this.A2;
                if (savedStarGift != null) {
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                    }
                }
            }
            imageView.setVisibility(r4);
            ewa ewaVar = this.T1;
            float b = ewaVar.b();
            this.Z1.setAlpha(this.W2.a(0) * Utilities.l(hm.x1(b - r6.getHeight(), 0.0f, hm.L(32.0f))));
            ewaVar.c();
            ewaVar.invalidate();
            frameLayout.setVisibility(this.W2.c(4) ? 8 : 0);
            C2();
        }
        int i = 8;
        imageView.setVisibility(i);
        ewa ewaVar2 = this.T1;
        float b2 = ewaVar2.b();
        this.Z1.setAlpha(this.W2.a(0) * Utilities.l(hm.x1(b2 - r6.getHeight(), 0.0f, hm.L(32.0f))));
        ewaVar2.c();
        ewaVar2.invalidate();
        frameLayout.setVisibility(this.W2.c(4) ? 8 : 0);
        C2();
    }

    public final void Q1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        if (getContext() == null) {
            return;
        }
        if (tL_error == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
            }
            d41.c0("NULL_ERROR");
            return;
        }
        byte b = 1;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new lva(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                nv7.t(getContext(), this.a, this.J0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                d41.e0(tL_error);
                return;
            } else {
                yqb.x(null, 2131750615, d41.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.t0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = nd6.M0(2131749814, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(hm.L(24.0f), hm.L(2.0f), hm.L(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = brb.j5;
        asb.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((nd6.a0 ? 5 : 3) | 48);
        textView.setText(hm.S2(nd6.M0(2131749818, null)));
        linearLayout.addView(textView, dve.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(nd6.a0 ? hm.L(11.0f) : 0, hm.L(9.0f), nd6.a0 ? 0 : hm.L(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        asb.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((nd6.a0 ? 5 : 3) | 48);
        textView2.setText(hm.S2(nd6.M0(2131749817, null)));
        if (nd6.a0) {
            linearLayout2.addView(textView2, dve.o(-1, -2));
            linearLayout2.addView(imageView, dve.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, dve.o(-2, -2));
            linearLayout2.addView(textView2, dve.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(nd6.a0 ? hm.L(11.0f) : 0, hm.L(9.0f), nd6.a0 ? 0 : hm.L(11.0f), 0);
        asb.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        asb.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((nd6.a0 ? 5 : 3) | 48);
        textView3.setText(hm.S2(nd6.M0(2131749816, null)));
        if (nd6.a0) {
            linearLayout3.addView(textView3, dve.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, dve.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, dve.o(-2, -2));
            linearLayout3.addView(textView3, dve.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(nd6.M0(2131749813, null), new vpa(this));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            asb.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            mk9.q(textView4, (nd6.a0 ? i : 3) | 48, null, 2131749815);
            linearLayout.addView(textView4, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(nd6.M0(2131747526, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(ieVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    public final void R1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        if (!nv7.y(B1)) {
            h2b.j1(getContext(), this.a, B1, new pva(this, B1, (byte) 2), this.J0);
        } else if (i1()) {
            W1();
        } else {
            nv7.t(getContext(), this.a, this.J0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(B1.fixed_sale));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ed A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S1() {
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
        htc htcVar = this.b3;
        if (htcVar != null) {
            i = ((e) htcVar.c).currentAccount;
            if (!cwc.G(i, htcVar.a.slug)) {
                htc htcVar2 = this.b3;
                cwc cwcVar = htcVar2.c.k0;
                if (cwcVar == null || (nftitem = htcVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(cwcVar.Q0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    d41 j3 = j();
                    wqb wqbVar = this.J0;
                    TL_stars.TL_starGiftUnique B1 = B1();
                    ArrayList arrayList2 = new ArrayList(ye7.t1(i2).m4.y0.f);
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
                            e0b v = e0b.v(i2, z);
                            v.U();
                            ArrayList arrayList4 = v.H;
                            int size2 = arrayList4.size();
                            ArrayList arrayList5 = arrayList4;
                            int i5 = z;
                            while (i5 < size2) {
                                Object obj = arrayList5.get(i5);
                                int i6 = i5 + 1;
                                tL_starGiftUnique = B1;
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
                                B1 = tL_starGiftUnique;
                                str7 = str2;
                                i5 = i6;
                            }
                            tL_starGiftUnique = B1;
                            j = 0;
                            str = null;
                            if (str != null) {
                                str = str6.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
                            }
                            String str9 = str;
                            SpannableString spannableString = new SpannableString(str9);
                            spannableString.setSpan(new wva(new boolean[1], i2, context, wqbVar, j, str9, str6), 0, spannableString.length(), 33);
                            arrayList3.add(spannableString);
                            z = 0;
                            i3 = i4;
                            B1 = tL_starGiftUnique;
                        } else {
                            str3 = B1.title;
                            j2 = B1.gift_id;
                            tL_starGiftUnique = B1;
                        }
                        str = str3;
                        j = j2;
                        if (str != null) {
                        }
                        String str92 = str;
                        SpannableString spannableString2 = new SpannableString(str92);
                        spannableString2.setSpan(new wva(new boolean[1], i2, context, wqbVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        B1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = nd6.V(null, null, 2131742725, objArr);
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
                        V = nd6.V(null, null, 2131742726, spannableStringBuilder, b10.g(1, arrayList3));
                    }
                    v31 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    z21 z21Var = M.e;
                    if (z21Var instanceof c31) {
                        TextView textView = ((c31) z21Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            htc htcVar3 = this.b3;
            dismiss();
            Objects.requireNonNull(htcVar3);
            hm.d3(new mma((Object) htcVar3, (byte) 5), 250L);
        }
    }

    public final void T1() {
        if (aec.h(this.a).p() && (J1(this.a, B1()) || this.T2)) {
            B2(false);
            return;
        }
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        TLRPC.Peer peer = B1.owner_id;
        if (peer == null) {
            peer = B1.host_id;
        }
        long n = fh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.x2.setText(nd6.a0(null, null, 2131749747, ow6.m(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131749749, null));
        if (!aec.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            do2 do2Var = this.S2;
            if (do2Var == null) {
                do2Var = new do2(R.drawable.msg_mini_lock3, 0);
                this.S2 = do2Var;
            }
            spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        c61 c61Var = this.f2;
        c61Var.i(spannableStringBuilder, true, true);
        c61Var.g(null, true);
        c61Var.setOnClickListener(new cua(this, (byte) 8));
        this.a2.setWearPreview(ye7.t1(this.a).c2(n));
        A2(2, true, null);
    }

    public final void U1(boolean z) {
        int i;
        s67 s67Var = this.C2;
        int i2 = 0;
        if (s67Var != null) {
            TLRPC.Message message = s67Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
                }
            }
            i = 0;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                i = savedStarGift.can_craft_at;
            }
            i = 0;
        }
        byte b = 1;
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
            alertDialog$Builder.a.S = nd6.M0(2131749691, null);
            alertDialog$Builder.a.U = nd6.a0(null, null, 2131749692, nd6.x(i, true));
            b10.u(null, 2131747526, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(B1.gift_address) && !ye7.t1(this.a).m4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.J0, getContext());
            alertDialog$Builder2.a.S = nd6.M0(2131749706, null);
            alertDialog$Builder2.a.U = nd6.M0(2131749707, null);
            b10.u(null, 2131747526, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.a2.N.a(this.a, B1.gift_id, B1.getDocument(), B1.title);
            if (g1()) {
                rwa rwaVar = this.a2.N;
                TL_stars.TL_starGiftUnique B12 = B1();
                if (B12 == null) {
                    rwaVar.getClass();
                } else {
                    while (true) {
                        pwa[] pwaVarArr = rwaVar.n;
                        if (i2 >= pwaVarArr.length) {
                            break;
                        }
                        pwa pwaVar = pwaVarArr[i2];
                        TL_stars.StarGift starGift = pwaVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            pwaVar.a(B12, true);
                            break;
                        }
                        i2++;
                    }
                    rwaVar.d(true);
                }
            }
        }
        this.a2.N.setOnCraft(new jua(this, b));
        if (this.R2 == null) {
            fg9 fg9Var = new fg9(this.a, B1.gift_id);
            this.R2 = fg9Var;
            fg9Var.a();
        }
        this.a2.N.setOnAddGift(new pva(this, B1, b));
        this.a2.N.setOnClose(new nva(this, b));
        A2(4, true, null);
    }

    @Override // nz0
    public final boolean V0() {
        return false;
    }

    public final void V1(long j) {
        byte b = 0;
        if (j <= 0 || !nec.c(ye7.t1(this.a).Z1(j))) {
            new rz4(getContext(), this.a, j, null, new hua(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, hm.S2(nd6.a0(null, null, 2131743365, fh3.s(j)))).k(false);
        }
    }

    public final void W1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        byte b = 0;
        if (B1 == null || !B1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
            String M0 = nd6.M0(2131750191, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131749580, null);
            alertDialog$Builder.j(nd6.M0(2131750361, null), new tua(this, b));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (i1()) {
            uv7 uv7Var = new uv7(this.a, this.J0, new nua(this, r5, B1, (byte) 1), getContext());
            uv7[] uv7VarArr = {uv7Var};
            pk pkVar = pk.b;
            long j = B1.getResellAmount(pkVar).b;
            uv7Var.u1 = true;
            uv7Var.v1 = j;
            uv7Var.r1.setText(nd6.M0(2131750191, null));
            if (j > 0) {
                String b2 = ok.j(j, pkVar).b();
                EditTextBoldCursor editTextBoldCursor = uv7Var.n1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                uv7Var.w1 = true;
                editTextBoldCursor.setText(b2);
                uv7Var.w1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            uv7Var.E0(uv7Var.s1);
            uv7VarArr[0].show();
        }
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (i1()) {
            uv7[] uv7VarArr = new uv7[1];
            uv7VarArr[0] = new uv7(this.a, this.J0, new nua(this, uv7VarArr, B1, (byte) 0), getContext());
            gs gsVar = ye7.t1(this.a).m4;
            uv7 uv7Var = uv7VarArr[0];
            boolean z = (B1 == null || !B1.onchain_sale) ? gsVar.t.f : B1.fixed_sale;
            uv7Var.x1 = z;
            if (!uv7Var.u1) {
                uv7Var.r1.setText(nd6.M0(z ? 2131749458 : 2131749445, null));
            }
            uv7Var.E0(uv7Var.s1);
            uv7VarArr[0].show();
        }
    }

    public final void Y1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (i1()) {
            Context context = getContext();
            int i = this.a;
            wqb wqbVar = this.J0;
            c61 c61Var = this.f2;
            Objects.requireNonNull(c61Var);
            byte b = 7;
            nk7 nk7Var = new nk7(c61Var, b);
            d41 j = j();
            eua euaVar = new eua(this, b);
            HashMap hashMap = nv7.a;
            if (B1 == null || TextUtils.isEmpty(B1.slug)) {
                return;
            }
            TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
            cancelstargiftonchainsale.slug = B1.slug;
            nv7.q(context, i, cancelstargiftonchainsale, Boolean.valueOf(B1.fixed_sale), wqbVar, nk7Var, j, new t65(B1, context, i, wqbVar, nv7.i(B1), euaVar));
        }
    }

    public final void Z1(long j) {
        ei5 ei5Var = this.w3;
        if (ei5Var != null) {
            ei5Var.f(true);
            this.w3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S == null || nec.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == aec.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void a2(boolean z, l11 l11Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        bi biVar = new bi((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.a0 = b;
        twoStepVerificationActivity.c0 = biVar;
        twoStepVerificationActivity.b0 = t1();
        twoStepVerificationActivity.x0(new cu9(this, runnable, l11Var, twoStepVerificationActivity));
    }

    public final void b1(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        exa exaVar;
        sxa sxaVar;
        TL_stars.StarGiftAttribute starGiftAttribute2;
        as8 as8Var;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = nd6.M0(2131750316, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = nd6.M0(2131750309, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = nd6.M0(2131750317, null);
            c = 0;
        }
        if (!this.L2 && ((exaVar = this.K2) == null || !exaVar.o)) {
            boolean[] zArr = new boolean[1];
            y51[] y51VarArr = new y51[1];
            Integer[] numArr = new Integer[1];
            String A1 = A1(starGiftAttribute.rarity, numArr);
            if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                sxaVar = this;
                starGiftAttribute2 = starGiftAttribute;
                as8Var = new as8((Object) sxaVar, (Object) zArr, (Object) starGiftAttribute2, (Object) y51VarArr, (byte) 25);
            } else {
                sxaVar = this;
                starGiftAttribute2 = starGiftAttribute;
                as8Var = null;
            }
            y51VarArr[0] = (y51) ((emb) sxaVar.d2.f(M0, starGiftAttribute2.name, A1, as8Var, numArr[0]).getChildAt(1)).getChildAt(0);
            return;
        }
        jxa jxaVar = new jxa(getContext(), this.J0, new jua(this, b));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        hmb hmbVar = this.d2;
        tableRow.addView(new gmb(hmbVar, M0), layoutParams);
        tableRow.addView(new emb(hmbVar, jxaVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        hmbVar.addView(tableRow);
        exa exaVar2 = this.K2;
        if (exaVar2 != null) {
            if (c == 0) {
                exaVar2.d = jxaVar;
            }
            if (c == 1) {
                exaVar2.c = jxaVar;
            }
            if (c == 2) {
                exaVar2.b = jxaVar;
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
    public final void b2() {
        int i;
        TLRPC.Message message;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        int i2;
        int i3;
        TLRPC.Message message2;
        TLRPC.Message message3;
        ei5 ei5Var = this.w3;
        if (ei5Var != null) {
            ei5Var.f(true);
            this.w3 = null;
        }
        if (x2()) {
            return;
        }
        s67 s67Var = this.C2;
        if (s67Var != null && (message3 = s67Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    s67 s67Var2 = this.C2;
                    if (s67Var2 != null && (message2 = s67Var2.k) != null) {
                        TLRPC.MessageAction messageAction2 = message2.action;
                        if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            i3 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_transfer_at;
                            w2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    TL_stars.SavedStarGift savedStarGift = this.A2;
                    i3 = savedStarGift != null ? savedStarGift.can_transfer_at : 0;
                    w2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                    return;
                }
                TL_stars.SavedStarGift savedStarGift2 = this.A2;
                if (savedStarGift2 != null) {
                    TL_stars.StarGift starGift = savedStarGift2.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        i2 = savedStarGift2.can_export_at;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        int max = currentTime <= i2 ? 0 : Math.max(1, Math.round(Math.max(0, i2 - currentTime) / 86400.0f));
                        sy4 sy4Var = new sy4();
                        sy4Var.a = nd6.M0(2131749828, null);
                        sy4Var.c = true;
                        sy4Var.d = max;
                        sy4Var.e = new jh(this, currentTime, i2, max, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        uy4 uy4Var = new uy4(context2, i4, false, pk0.a(i4).b(), null, sy4Var, this.J0);
                        uy4[] uy4VarArr = {uy4Var};
                        uy4Var.show();
                        return;
                    }
                }
                s67 s67Var3 = this.C2;
                if (s67Var3 == null || (message = s67Var3.k) == null) {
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
                        sy4 sy4Var2 = new sy4();
                        sy4Var2.a = nd6.M0(2131749828, null);
                        sy4Var2.c = true;
                        sy4Var2.d = max;
                        sy4Var2.e = new jh(this, currentTime2, i2, max, uy4VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        uy4 uy4Var2 = new uy4(context22, i42, false, pk0.a(i42).b(), null, sy4Var2, this.J0);
                        uy4[] uy4VarArr2 = {uy4Var2};
                        uy4Var2.show();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        TL_stars.SavedStarGift savedStarGift3 = this.A2;
        i = savedStarGift3 != null ? savedStarGift3.can_transfer_at : 0;
        if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
        }
    }

    public final void c1(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        wqb wqbVar = this.J0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView, i3, wqbVar, mode);
        linearLayout.addView(imageView, dve.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = brb.r5;
        asb.X(textView, i4, this.J0);
        textView.setText(str);
        linearLayout.addView(textView, dve.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            asb.s(imageView2, i4, this.J0, mode);
            linearLayout.addView(imageView2, dve.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, rfc rfcVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder S2;
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            str = nec.l(Y1);
            chat = Y1;
        } else {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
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
        linearLayout.addView(new twa(getContext(), B1, chat), dve.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        asb.X(textView, brb.j5, this.J0);
        textView.setTextSize(1, 16.0f);
        byte b = 2;
        if (spannableStringBuilder != null) {
            S2 = spannableStringBuilder;
        } else {
            S2 = hm.S2(j2 > 0 ? nd6.K("Gift2TransferPriceText", (int) j2, ',', t1(), fh3.s(j)) : nd6.a0(null, null, 2131749827, t1(), str));
        }
        textView.setText(S2);
        linearLayout.addView(textView, dve.t(-1, -2, 48, 24, 4, 24, 4));
        hmb hmbVar = new hmb(getContext(), this.J0);
        a1(hmbVar, e0b.i(B1.attributes, TL_stars.starGiftAttributeModel.class));
        a1(hmbVar, e0b.i(B1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        a1(hmbVar, e0b.i(B1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(B1.slug) && (B1.flags & 256) != 0) {
            dj0.h();
            hmbVar.g(nd6.M0(2131749330, null), b10.i("~", dj0.f(B1.value_currency, dj0.h().g(B1.value_currency), B1.value_amount, true)), null, null);
        }
        linearLayout.addView(hmbVar, dve.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? h2b.T0(nd6.a0(null, null, 2131749834, Integer.valueOf((int) j2))) : nd6.M0(2131749835, null), new i72(rfcVar, b));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.Y0 = z;
        ieVar.show();
    }

    public final void d1(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            e0b.v(this.a, false).M(r1());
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
            e0b.v(this.a, false).M(r1());
            dismiss();
            return;
        }
        TL_stars.SavedStarGift savedStarGift = this.A2;
        if (savedStarGift != null && (!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) ? !(!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) ? !(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftSlug) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((TL_stars.TL_inputSavedStarGiftSlug) inputSavedStarGift).slug) : savedStarGift.saved_id != ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id) : savedStarGift.msg_id == ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id)) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                this.L2 = true;
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                TL_stars.SavedStarGift savedStarGift2 = this.A2;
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
                o2(savedStarGift2, this.B2);
                this.m3 = null;
                this.L2 = false;
                wza wzaVar = this.B2;
                if (wzaVar != null) {
                    wzaVar.d();
                } else {
                    e0b.v(this.a, false).M(this.S1);
                }
                hm.c3(runnable);
                return;
            }
        }
        if (this.B2 == null) {
            e0b.v(this.a, false).M(r1());
        }
        this.L2 = true;
        this.A2 = null;
        this.z2 = false;
        s67 s67Var = new s67(this.a, message, false, false);
        s67Var.K5();
        m2(s67Var, this.B2);
        this.m3 = null;
        this.L2 = false;
        hm.c3(runnable);
    }

    public final void d2(long j, rfc rfcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.A2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            s67 s67Var = this.C2;
            if (s67Var == null || (message = s67Var.k) == null) {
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
        c2(j, j2, null, true, rfcVar);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.H3;
        oxa oxaVar = this.a2;
        if (i != i3) {
            if (i == op7.d4) {
                oxaVar.setInWallet(this.d3 == null && this.a3 == null && y2(B1()));
                return;
            }
            return;
        }
        if (this.B2 == ((vza) objArr[1])) {
            rwa rwaVar = oxaVar.N;
            if (rwaVar == null || !rwaVar.i0) {
                D2();
            }
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        if (this.W2.c(4) && this.a2.N.i0) {
            return;
        }
        fg9 fg9Var = this.R2;
        if (fg9Var != null) {
            fg9Var.b();
            this.R2 = null;
        }
        exa exaVar = this.K2;
        if (exaVar != null) {
            exaVar.a();
        }
        super.dismiss();
    }

    public final void e1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ay4 ay4Var) {
        d41 j2;
        wza wzaVar = this.B2;
        if (ay4Var != null) {
            dy0 dy0Var = ay4Var.c;
            hm.t1(dy0Var.findFocus());
            j2 = new d41(dy0Var, this.J0);
        } else {
            j2 = j();
        }
        byte b = 0;
        nv7.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.J0, new qua(this, ay4Var, b), j2, new rua(this, ay4Var, b), new sua(wzaVar, tL_starGiftUnique, (byte) 0));
    }

    public final void e2() {
        TL_stars.InputSavedStarGift v1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        ei5 ei5Var = this.w3;
        if (ei5Var != null) {
            ei5Var.f(true);
            this.w3 = null;
        }
        if (this.X2 != null || (v1 = v1()) == null) {
            return;
        }
        s67 s67Var = this.C2;
        long j4 = this.S1;
        if (s67Var != null) {
            TLRPC.MessageAction messageAction = s67Var.k.action;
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
            z4 = tL_messageActionStarGift.prepaid_upgrade ? fh3.n(tL_messageActionStarGift.from_id) != this.C2.Z0() : tL_messageActionStarGift.upgrade_separate;
        } else {
            j = 0;
            TL_stars.SavedStarGift savedStarGift = this.A2;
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
            TL_stars.SavedStarGift savedStarGift2 = this.A2;
            str = savedStarGift2.prepaid_upgrade_hash;
            z4 = savedStarGift2.upgrade_separate;
        }
        TextView textView = this.s2;
        if (z) {
            textView.setText(nd6.M0(z3 ? 2131750327 : 2131750328, null));
        } else if (z2) {
            textView.setText(nd6.M0(2131750325, null));
        } else {
            textView.setText(nd6.M0(2131750326, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        vh2 vh2Var = this.r2;
        vh2Var.a(z5, false);
        if (this.m3 == null) {
            e0b.v(this.a, false).H(j2, new hua(this, (byte) 2));
        } else if (j3 > j || this.q3 != null) {
            f2();
            return;
        }
        if (j3 > j || this.q3 != null) {
            return;
        }
        this.p3 = true;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        if (TextUtils.isEmpty(str)) {
            TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = vh2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = v1;
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ye7.t1(this.a).k1(j4);
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = wx0.u(this.J0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new sva(this, (byte) 0));
    }

    public final boolean f1() {
        TLRPC.Peer peer;
        if (v1() == null) {
            return false;
        }
        s67 s67Var = this.C2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (s67Var != null) {
            TLRPC.MessageAction messageAction = s67Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!s67Var.O3() || ((s67.B0(this.C2.k) > aec.h(this.a).e() ? 1 : (s67.B0(this.C2.k) == aec.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && H1(this.a, fh3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) ye7.t1(this.a).m4.D3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.C2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                int g = ((int) ye7.t1(this.a).m4.D3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i = this.a;
                long j = this.S1;
                if (H1(i, j)) {
                    int i2 = this.A2.flags;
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
    public final void f2() {
        long j;
        boolean z;
        boolean z2;
        byte b;
        int i;
        String M0;
        String M02;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        s67 s67Var = this.C2;
        if (s67Var != null) {
            TLRPC.MessageAction messageAction = s67Var.k.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                return;
            }
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
            j = tL_messageActionStarGift.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.A2;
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
                exa exaVar = this.K2;
                oxa oxaVar = this.a2;
                if (exaVar == null) {
                    exaVar = new exa(oxaVar);
                    this.K2 = exaVar;
                }
                ArrayList arrayList = this.m3;
                oxa oxaVar2 = exaVar.a;
                ArrayList arrayList2 = exaVar.g;
                ArrayList arrayList3 = exaVar.f;
                ArrayList arrayList4 = exaVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((cxa) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = e0b.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    cxa cxaVar = new cxa(oxaVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (oxaVar2.isAttachedToWindow() && cxaVar.c) {
                        cxaVar.d.I();
                    }
                    arrayList4.add(cxaVar);
                }
                ArrayList j4 = e0b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new bxa((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = e0b.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new dxa((TL_stars.starGiftAttributePattern) obj4));
                }
                oxaVar.setPreviewingAttributes(this.m3);
                long j6 = this.S1;
                if (z) {
                    z2 = true;
                    oxaVar.i(1, nd6.M0(2131749988, null), nd6.a0(null, null, 2131749989, fh3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    oxaVar.i(1, nd6.M0(2131749765, null), nd6.M0(2131749766, null), null);
                }
                c61 c61Var = this.f2;
                c61Var.setFilled(z2);
                c61Var.g(null, z2);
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
                    FrameLayout frameLayout = this.i2;
                    if (arrayList5 == null || starGiftUpgradePrice == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.h2.setText(hm.E2(hm.N2("**" + nd6.M0(2131749784, null) + "**", -1, 0, new eua(this, (byte) 4), null), false, hm.L(0.6666667f), hm.L(0.66f)));
                    }
                    C2();
                    do2[] do2VarArr = this.r3;
                    if (z) {
                        c61Var.i(h2b.U0(nd6.a0(null, null, 2131749993, Long.valueOf(j2)), 1.13f, do2VarArr), true, true);
                    } else {
                        c61Var.i(h2b.U0(nd6.a0(null, null, 2131749791, Long.valueOf(j2)), 1.13f, do2VarArr), true, true);
                    }
                } else {
                    c61Var.i(nd6.M0(2131751750, null), true, true);
                }
                c61Var.setOnClickListener(new cua(this, (byte) 11));
                View view = this.p2;
                bc[] bcVarArr = this.o2;
                LinearLayout linearLayout = this.q2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    bc bcVar = bcVarArr[0];
                    String M03 = nd6.M0(2131749779, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = nd6.a0(null, null, 2131749992, fh3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = nd6.M0(2131749781, null);
                    }
                    bcVar.a(R.drawable.menu_feature_unique, M03, M0);
                    bc bcVar2 = bcVarArr[i];
                    String M04 = nd6.M0(2131749776, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = fh3.r(this.a, j6);
                        M02 = nd6.a0(null, null, 2131749991, objArr);
                    } else {
                        M02 = nd6.M0(2131749778, null);
                    }
                    bcVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    bcVarArr[b].a(R.drawable.menu_feature_tradable, nd6.M0(2131749773, null), z ? nd6.a0(null, null, 2131749990, fh3.r(this.a, j6)) : nd6.M0(2131749775, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    bcVarArr[0].a(R.drawable.menu_feature_unique, nd6.M0(2131749779, null), nd6.M0(2131749314, null));
                    bcVarArr[1].a(R.drawable.menu_feature_tradable, nd6.M0(2131749773, null), nd6.M0(2131749312, null));
                    bcVarArr[2].a(R.drawable.menu_wear, nd6.M0(2131749309, null), nd6.M0(2131749310, null));
                }
                hm.c3(new gua(this, j2, b));
            }
        }
    }

    public final boolean g1() {
        int i;
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null || B1.crafted || nv7.n(B1) || !H1(this.a, fh3.n(B1.owner_id))) {
            return false;
        }
        s67 s67Var = this.C2;
        if (s67Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                i = savedStarGift.can_craft_at;
            }
        }
        TLRPC.Message message = s67Var.k;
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

    public final void g2() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (x2() || F2() == null || B1 == null || TextUtils.isEmpty(B1.slug)) {
            return;
        }
        sy4 sy4Var = new sy4();
        sy4Var.a = nd6.M0(2131749828, null);
        sy4Var.b = true;
        sy4Var.e = new xt9(this, r1, (byte) 10);
        Context context = getContext();
        int i = this.a;
        uy4 uy4Var = new uy4(context, i, false, pk0.a(i).b(), null, sy4Var, this.J0);
        uy4[] uy4VarArr = {uy4Var};
        uy4Var.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h1() {
        if (this.a3 == null && v1() != null) {
            s67 s67Var = this.C2;
            if (s67Var != null) {
                TLRPC.Message message = s67Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean O3 = s67Var.O3();
                            boolean z = s67.B0(this.C2.k) == aec.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return H1(this.a, fh3.n(peer));
                            }
                            if (!O3 || z) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                TL_stars.SavedStarGift savedStarGift = this.A2;
                if (savedStarGift != null) {
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (!(starGift2 instanceof TL_stars.TL_starGift) || starGift2.limited || starGift2.availability_total > 0 || starGift2.auction || savedStarGift.refunded || !H1(this.a, this.S1)) {
                    }
                }
            }
        }
        return false;
    }

    public final boolean i1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null || TextUtils.isEmpty(B1.slug)) {
            return false;
        }
        if (this.a3 == null && !I1(B1) && !F1(B1) && (!nv7.y(B1) || !G1(this.a, fh3.n(B1.owner_id)))) {
            return false;
        }
        gs gsVar = ye7.t1(this.a).m4;
        if (gsVar.v0.f) {
            return gsVar.s.f || gsVar.t.f || I1(B1);
        }
        return false;
    }

    public final SpannableStringBuilder i2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = fh3.q(ye7.t1(this.a).c2(fh3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return hm.N2(nd6.a0(null, null, 2131749969, b10.i("@", q)), -1, 0, new oua(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    @Override // my0, bh0
    public d41 j() {
        return new d41(this.k2, this.J0);
    }

    public final void j1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = nd6.M0(2131750193, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131750194, null);
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
            alertDialog$Builder.j(nd6.M0(2131747500, null), new ova(this, B1, (byte) 1));
        }
        um8.y(null, 2131752538, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return i2(starGift.released_by);
    }

    public final void k1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, l11 l11Var, uy4 uy4Var) {
        TL_wallet.nftItem F2 = F2();
        TL_stars.TL_starGiftUnique B1 = B1();
        if (F2 == null || B1 == null || TextUtils.isEmpty(B1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.a3 != null;
        String t1 = t1();
        l11Var.d();
        cva cvaVar = new cva(this, j2, l11Var, j, B1, F2, uy4Var, z, t1);
        if (stargiftdepositpayload != null) {
            cvaVar.a(stargiftdepositpayload);
            return;
        }
        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
        depositstargift.peer = ye7.t1(this.a).k1(j);
        depositstargift.slug = B1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new lc(b), new nv0((Object) this, (Object) l11Var, (Object) uy4Var, (Object) cvaVar, (byte) 15));
    }

    public final void l1(long j, rfc rfcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift v1 = v1();
        if (v1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                s67 s67Var = this.C2;
                if (s67Var == null || (message = s67Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = fh3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.S1;
            }
            long j3 = n;
            if (j2 <= 0) {
                TL_stars.transferStarGift transferstargift = new TL_stars.transferStarGift();
                transferstargift.stargift = v1;
                transferstargift.to_id = ye7.t1(this.a).k1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new mr6(this, rfcVar, j, j3, (byte) 2));
                return;
            }
            e0b v = e0b.v(this.a, false);
            if (!v.e) {
                v.o(new o39((Object) this, (Object) v, j, (Object) rfcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = v1;
            tL_inputInvoiceStarGiftTransfer.to_id = ye7.t1(this.a).k1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = wx0.u(this.J0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new tb5(this, tL_inputInvoiceStarGiftTransfer, j, j3, rfcVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1() {
        TL_stars.InputSavedStarGift v1;
        long j;
        c61 c61Var = this.f2;
        if (c61Var.R || (v1 = v1()) == null) {
            return;
        }
        s67 s67Var = this.C2;
        String str = null;
        long j2 = 0;
        if (s67Var != null) {
            TLRPC.MessageAction messageAction = s67Var.k.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                return;
            }
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
            j = tL_messageActionStarGift.upgrade_stars;
            if (j <= 0) {
                str = tL_messageActionStarGift.prepaid_upgrade_hash;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift == null) {
                return;
            }
            j = savedStarGift.upgrade_stars;
            if (j <= 0) {
                str = savedStarGift.prepaid_upgrade_hash;
            }
        }
        if (j > 0 || this.q3 != null) {
            c61Var.setLoading(true);
            int i = 0;
            Object[] objArr = 0;
            vh2 vh2Var = this.r2;
            if (j > 0) {
                TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                upgradestargift.keep_original_details = vh2Var.a.q;
                upgradestargift.stargift = v1;
                ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new dva(this, v1, objArr == true ? 1 : 0));
                return;
            }
            e0b v = e0b.v(this.a, false);
            if (!v.e) {
                v.o(new naa((Object) this, (Object) v, (byte) 15));
                return;
            }
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = this.q3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = vh2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = v1;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ye7.t1(this.a).k1(this.S1);
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = this.q3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new fu0((Object) this, (Object) str, (Object) v1, j2, (byte) 5));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:320:0x037e, code lost:
    
        if (H1(r57.a, fh3.n(r6)) != false) goto L162;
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
        r4 = nd6.a0(null, null, 2131750092, r35);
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
    
        r4 = nd6.a0(null, null, 2131750070, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0405, code lost:
    
        if (r24 == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0407, code lost:
    
        r4 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x040c, code lost:
    
        r4 = nd6.K(r4, (int) r8, ',', r35);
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
    
        r4 = nd6.H(',', r4, (int) r8);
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
    /* JADX WARN: Type inference failed for: r14v5, types: [do2[], gmb[], y51[]] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2(s67 s67Var, wza wzaVar) {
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
        hmb hmbVar;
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
        exa exaVar;
        String str6;
        String str7;
        boolean z16;
        float f;
        String M04;
        n86 n86Var;
        int i5;
        int i6;
        TLObject c2;
        boolean z17;
        boolean z18;
        exa exaVar2;
        TL_stars.InputSavedStarGift v1;
        if (s67Var == null || s67Var.k == null) {
            return;
        }
        boolean z19 = false;
        this.z2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities5 = null;
        this.A2 = null;
        this.C2 = s67Var;
        this.B2 = wzaVar;
        this.Z1.set(s67Var);
        long e = aec.h(this.a).e();
        boolean z20 = s67.B0(s67Var.k) == e;
        TLRPC.MessageAction messageAction = s67Var.k.action;
        boolean z21 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        oxa oxaVar = this.a2;
        c61 c61Var = this.f2;
        if (!z21) {
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return;
            }
            if (!(((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift instanceof TL_stars.TL_starGift)) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique) {
                    if (tL_messageActionStarGiftUnique.name_hidden) {
                        c2 = null;
                    } else {
                        ye7 t1 = ye7.t1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        c2 = t1.c2(peer4 != null ? fh3.n(peer4) : s67Var.Z0());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z22 = tL_messageActionStarGiftUnique.refunded;
                    p2(tL_starGiftUnique, z22, c2, tL_messageActionStarGiftUnique.message);
                    z15 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift5 = tL_messageActionStarGiftUnique.gift;
                    boolean z23 = (tL_messageActionStarGiftUnique.upgrade ^ true) == s67Var.O3();
                    if (s67.B0(s67Var.k) == e) {
                        z23 = false;
                    }
                    if (!this.I2 && !this.J2 && this.C2 != null && (v1 = v1()) != null) {
                        this.I2 = true;
                        e0b.v(this.a, false).J(v1, new hua(this, b));
                    }
                    if (this.L2 || (exaVar2 = this.K2) == null || !exaVar2.o || (r5 = exaVar2.l) == null) {
                        z17 = z23;
                        z18 = z22;
                    } else {
                        z17 = z23;
                        if (starGift5 != null) {
                            z18 = z22;
                        } else {
                            z18 = z22;
                        }
                        exaVar2.a();
                        this.K2 = null;
                        oxaVar.b.setAlpha(1.0f);
                        oxaVar.c.setAlpha(0.0f);
                    }
                    z3 = false;
                    peer3 = null;
                    z7 = z20;
                    starGift2 = starGift5;
                    z14 = z17;
                    z13 = z18;
                    z11 = true;
                    str4 = null;
                    if (this.j3) {
                        c61Var.setFilled(z11);
                        c61Var.i(nd6.M0(2131749708, str4), false, z11);
                        c61Var.setOnClickListener(new cua(this, (byte) 16));
                    }
                    if (starGift2 != null) {
                        str6 = null;
                        str7 = null;
                    } else {
                        str6 = starGift2.owner_address;
                        str7 = starGift2.gift_address;
                    }
                    z16 = starGift2 == null && starGift2.host_id != null;
                    n86 n86Var2 = this.c2;
                    if (z13) {
                        f = 0.66f;
                        if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                            n86Var2.setVisibility(0);
                            n86Var2.setText(hm.E2(hm.N2(nd6.M0(2131750108, null), -1, 0, new oua(this, str7, (byte) 2), null), true, hm.L(2.6666667f), hm.L(0.66f)));
                            asb.X(n86Var2, brb.q5, this.J0);
                        } else if (TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && z19 && !z7) {
                            n86Var2.setVisibility(0);
                            if (z14) {
                                M04 = nd6.a0(null, null, (tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750014 : 2131750013, fh3.s(s67.B0(s67Var.k)));
                            } else {
                                M04 = nd6.M0((tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750107 : 2131750106, null);
                            }
                            n86Var2.setText(M04);
                            asb.X(n86Var2, brb.q5, this.J0);
                        } else {
                            n86Var2.setVisibility(8);
                        }
                    } else {
                        f = 0.66f;
                        n86Var2.setVisibility(0);
                        n86Var2.setText(nd6.M0(2131749971, null));
                        asb.X(n86Var2, brb.q7, this.J0);
                    }
                    n86Var = this.e2;
                    if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                        n86Var.setVisibility(0);
                        n86Var.setText(hm.E2(hm.N2(nd6.M0(2131750108, null), -1, 0, new oua(this, str7, (byte) 3), null), true, hm.L(2.6666667f), hm.L(f)));
                    } else if (z3 && !z13 && starGift2 != null && G1(this.a, r1()) && peer3 == null) {
                        n86Var.setVisibility(0);
                        byte b2 = 12;
                        if (r1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z15) {
                                i5 = 0;
                                i6 = 2131749981;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i5 = 0;
                                spannableStringBuilder.setSpan(new do2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i6 = 2131749984;
                            }
                            spannableStringBuilder.append((CharSequence) hm.N2(nd6.M0(i6, null), -1, i5, new eua(this, b2), null));
                            n86Var.setText(hm.E2(spannableStringBuilder, true, hm.L(2.6666667f), hm.L(f)));
                        } else {
                            n86Var.setText(hm.E2(hm.N2(nd6.M0(z15 ? 2131750180 : 2131750181, null), -1, 0, new eua(this, b2), null), true, hm.L(2.6666667f), hm.L(f)));
                        }
                    } else {
                        n86Var.setVisibility(8);
                    }
                    if (this.Z2) {
                        A2(0, false, null);
                        this.m1.m0(1);
                        this.Z2 = false;
                    }
                    this.o1.setTitle(this.Q2);
                    D2();
                }
                return;
            }
        }
        byte b3 = 2;
        if (!this.L2 && (exaVar = this.K2) != null && exaVar.o && exaVar.l != null) {
            exaVar.a();
            this.K2 = null;
            oxaVar.b.setVisibility(0);
            oxaVar.c.setVisibility(4);
        }
        boolean O3 = s67Var.O3();
        if (z20) {
            O3 = false;
        }
        TLRPC.Message message = s67Var.k;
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
        long j4 = this.S1;
        String s = fh3.s(j4);
        boolean v = nec.v(ye7.t1(this.a).Y1(Long.valueOf(j4)));
        boolean z31 = peer != null && fh3.n(peer) < 0;
        boolean J1 = J1(this.a, B1());
        w1();
        oxaVar.f(starGift, false, false, J1);
        oxaVar.setShowOptions(h1());
        if (z20) {
            if (i == 0 || starGift.title == null) {
                z7 = z20;
                z8 = O3;
                str5 = null;
                M03 = nd6.M0(2131749854, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = z20;
                sb.append(starGift.title);
                sb.append(" #");
                z8 = O3;
                M03 = ow6.m(i, ',', sb);
                str5 = null;
            }
            this.Q2 = M03;
            CharSequence charSequence4 = str5;
            if (!z) {
                if (z4) {
                    charSequence4 = hm.S2(nd6.M0(2131749911, str5));
                } else if (j > 0) {
                    charSequence4 = hm.S2(nd6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = hm.S2(nd6.M0(2131749918, null));
                }
            }
            oxaVar.i(0, M03, charSequence4, j2(starGift));
        } else {
            z7 = z20;
            z8 = O3;
            if (!z31 || this.z2) {
                if ((z8 || z4) && j2 > 0) {
                    String M05 = nd6.M0(z8 ? 2131749851 : 2131749855, null);
                    this.Q2 = M05;
                    if (z) {
                        a0 = null;
                    } else if (z8) {
                        tL_textWithEntities2 = tL_textWithEntities;
                        a0 = nd6.a0(null, null, 2131750076, s);
                        oxaVar.i(0, M05, a0, j2(starGift));
                        tL_textWithEntities3 = tL_textWithEntities2;
                        z9 = z6;
                        starGift2 = starGift;
                    } else {
                        a0 = nd6.M0(2131750075, null);
                    }
                    tL_textWithEntities2 = tL_textWithEntities;
                    oxaVar.i(0, M05, a0, j2(starGift));
                    tL_textWithEntities3 = tL_textWithEntities2;
                    z9 = z6;
                    starGift2 = starGift;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities7 = tL_textWithEntities;
                    if (i == 0 || starGift.title == null) {
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = nd6.M0(z8 ? 2131749851 : 2131749855, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift.title);
                        sb2.append(" #");
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = ow6.m(i, ',', sb2);
                    }
                    this.Q2 = M0;
                    if (z) {
                        z9 = z10;
                        tL_textWithEntities3 = tL_textWithEntities7;
                        starGift2 = starGift3;
                        concat = null;
                        i2 = 0;
                    } else {
                        if (!v && v1() != null) {
                            s67 s67Var2 = this.C2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (s67Var2 != null) {
                                TLRPC.MessageAction messageAction3 = s67Var2.k.action;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z32 = tL_messageActionStarGift2.peer != null;
                                    s67Var2.O3();
                                    s67.B0(this.C2.k);
                                    aec.h(this.a).e();
                                    z9 = z10;
                                    int g = ((int) ye7.t1(this.a).m4.D3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.C2.k.date);
                                    if (z32) {
                                        TLRPC.Peer peer9 = tL_messageActionStarGift2.peer;
                                        if (peer9 != null) {
                                            tL_textWithEntities3 = tL_textWithEntities7;
                                        }
                                        tL_textWithEntities3 = tL_textWithEntities7;
                                        if (z8) {
                                            str2 = null;
                                            str3 = nd6.M0(!z9 ? z31 ? 2131750100 : 2131750105 : z31 ? 2131750099 : 2131750104, null);
                                            SpannableStringBuilder S2 = hm.S2(str3);
                                            if (v) {
                                            }
                                            starGift2 = starGift3;
                                            c = 1;
                                            charSequence = "";
                                            CharSequence[] charSequenceArr = new CharSequence[3];
                                            i2 = 0;
                                            charSequenceArr[0] = S2;
                                            charSequenceArr[c] = " ";
                                            charSequenceArr[2] = charSequence;
                                            concat = TextUtils.concat(charSequenceArr);
                                        } else {
                                            String str8 = null;
                                            str3 = nd6.a0(null, null, (!z4 || j2 <= 0) ? 2131750093 : 2131750092, s);
                                            str2 = str8;
                                            SpannableStringBuilder S22 = hm.S2(str3);
                                            if (v && f1()) {
                                                starGift2 = starGift3;
                                                c = 1;
                                                charSequence = hm.D2(hm.P2(nd6.M0(2131750037, str2).replace(' ', (char) 160), new eua(this, (byte) 8)), true);
                                            } else {
                                                starGift2 = starGift3;
                                                c = 1;
                                                charSequence = "";
                                            }
                                            CharSequence[] charSequenceArr2 = new CharSequence[3];
                                            i2 = 0;
                                            charSequenceArr2[0] = S22;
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
                                TL_stars.SavedStarGift savedStarGift = this.A2;
                                if (savedStarGift != null) {
                                    int g2 = ((int) ye7.t1(this.a).m4.D3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                                    if (H1(this.a, j4)) {
                                        int i8 = this.A2.flags;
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
                    oxaVar.i(i2, M0, concat, j2(starGift2));
                }
                hmbVar = this.d2;
                hmbVar.removeAllViews();
                long n = peer2 == null ? fh3.n(peer2) : z8 ? e : j4;
                if (peer == null) {
                    j4 = fh3.n(peer);
                } else if (!z8) {
                    j4 = e;
                }
                TLRPC.User Y1 = ye7.t1(this.a).Y1(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = fh3.n(peer3);
                    this.d2.n(nd6.M0(2131749850, null), this.a, n2, new gua(this, n2, (byte) 4), null, z31 ? null : new gua(this, n2, (byte) 6));
                } else {
                    if (n != e || z5 || z31) {
                        this.d2.n(nd6.M0(2131750120, null), this.a, n, new gua(this, n, (byte) 7), (n == e || n == 2666000 || nec.z(Y1) || v || z31) ? null : nd6.M0(2131750211, null), z31 ? null : new gua(this, n, (byte) 8));
                    }
                    if (j4 != e || z31) {
                        this.d2.n(nd6.M0(2131749850, null), this.a, j4, new gua(this, j4, (byte) 9), null, z31 ? null : new gua(this, j4, (byte) 10));
                    }
                }
                hmbVar.h(i7, nd6.M0(2131744585, null));
                byte b4 = 14;
                if (starGift2.stars > 0) {
                    String M06 = nd6.M0(2131749761, null);
                    String concat2 = "⭐️ ".concat(nd6.E(starGift2.stars + j2, ','));
                    if (!f1() || z) {
                        r14 = 0;
                        charSequence3 = "";
                    } else {
                        r14 = 0;
                        charSequence3 = z51.b(nd6.H(',', "Gift2ButtonSell", (int) j), new eua(this, b4), this.J0, null);
                    }
                    hmbVar.g(M06, h2b.b1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r14), r14, r14);
                }
                if (starGift2.limited && !z) {
                    h2b.C0(hmbVar, this.a, starGift2, this.J0);
                }
                tL_textWithEntities4 = tL_textWithEntities3;
                if (tL_textWithEntities3 != null && !TextUtils.isEmpty(tL_textWithEntities4.text) && !z) {
                    hmbVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
                }
                if (z8 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    do2 do2Var = this.Y2;
                    if (do2Var == null) {
                        i4 = 0;
                        do2Var = new do2(0, new pxa(c61Var, brb.v0(brb.Fi, this.J0)));
                        this.Y2 = do2Var;
                    } else {
                        i4 = 0;
                    }
                    spannableStringBuilder2.setSpan(do2Var, i4, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M02 = nd6.M0(2131749789, null);
                    } else {
                        charSequence2 = null;
                        M02 = nd6.M0(2131749788, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M02);
                    c61Var.setFilled(true);
                    c61Var.i(spannableStringBuilder2, !this.Z2, true);
                    c61Var.g(charSequence2, !this.Z2);
                    c61Var.setOnClickListener(new cua(this, (byte) 18));
                } else {
                    if (this.m2 || this.U1 == null || this.B2 == null || x1() < 0 || this.B2.b(x1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str4 = null;
                            z11 = true;
                            c61Var.setFilled(true);
                            c61Var.i(nd6.M0(2131747526, null), !this.Z2, true);
                            c61Var.g(null, !this.Z2);
                            c61Var.setOnClickListener(new cua(this, (byte) 15));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            do2 do2Var2 = this.Y2;
                            if (do2Var2 == null) {
                                i3 = 0;
                                do2Var2 = new do2(0, new pxa(c61Var, brb.v0(brb.Fi, this.J0)));
                                this.Y2 = do2Var2;
                            } else {
                                i3 = 0;
                            }
                            z11 = true;
                            spannableStringBuilder3.setSpan(do2Var2, i3, 1, 33);
                            str4 = null;
                            spannableStringBuilder3.append((CharSequence) nd6.M0(2131750118, null));
                            c61Var.setFilled(true);
                            c61Var.i(spannableStringBuilder3, !this.Z2, true);
                            c61Var.g(null, !this.Z2);
                            c61Var.setOnClickListener(new cua(this, b4));
                        }
                        tL_textWithEntities5 = tL_textWithEntities4;
                        z19 = z2;
                        z13 = z;
                        z14 = z8;
                        z15 = z9;
                        if (this.j3) {
                        }
                        if (starGift2 != null) {
                        }
                        if (starGift2 == null) {
                        }
                        n86 n86Var22 = this.c2;
                        if (z13) {
                        }
                        n86Var = this.e2;
                        if (z16) {
                        }
                        if (z3) {
                        }
                        n86Var.setVisibility(8);
                        if (this.Z2) {
                        }
                        this.o1.setTitle(this.Q2);
                        D2();
                    }
                    c61Var.setFilled(false);
                    int b5 = this.B2.b(x1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) nd6.M0(2131749769, null));
                    Object obj = this.B2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift4 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift4.getDocument()) == null) {
                        z12 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z12 = true;
                        spannableStringBuilder4.setSpan(new hn(document, c61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    c61Var.i(spannableStringBuilder4, this.Z2 ^ z12, z12);
                    c61Var.g(null, this.Z2 ^ z12);
                    c61Var.setOnClickListener(new dua(this, b5, b3));
                }
                str4 = null;
                z11 = true;
                tL_textWithEntities5 = tL_textWithEntities4;
                z19 = z2;
                z13 = z;
                z14 = z8;
                z15 = z9;
                if (this.j3) {
                }
                if (starGift2 != null) {
                }
                if (starGift2 == null) {
                }
                n86 n86Var222 = this.c2;
                if (z13) {
                }
                n86Var = this.e2;
                if (z16) {
                }
                if (z3) {
                }
                n86Var.setVisibility(8);
                if (this.Z2) {
                }
                this.o1.setTitle(this.Q2);
                D2();
            }
            oxaVar.i(0, nd6.M0(2131749856, null), null, j2(starGift));
        }
        z9 = z6;
        starGift2 = starGift;
        tL_textWithEntities3 = tL_textWithEntities;
        hmbVar = this.d2;
        hmbVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User Y12 = ye7.t1(this.a).Y1(Long.valueOf(n));
        if (peer3 == null) {
        }
        hmbVar.h(i7, nd6.M0(2131744585, null));
        byte b42 = 14;
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            h2b.C0(hmbVar, this.a, starGift2, this.J0);
        }
        tL_textWithEntities4 = tL_textWithEntities3;
        if (tL_textWithEntities3 != null) {
            hmbVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
        }
        if (z8) {
        }
        if (this.m2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str4 = null;
        z11 = true;
        c61Var.setFilled(true);
        c61Var.i(nd6.M0(2131747526, null), !this.Z2, true);
        c61Var.g(null, !this.Z2);
        c61Var.setOnClickListener(new cua(this, (byte) 15));
        tL_textWithEntities5 = tL_textWithEntities4;
        z19 = z2;
        z13 = z;
        z14 = z8;
        z15 = z9;
        if (this.j3) {
        }
        if (starGift2 != null) {
        }
        if (starGift2 == null) {
        }
        n86 n86Var2222 = this.c2;
        if (z13) {
        }
        n86Var = this.e2;
        if (z16) {
        }
        if (z3) {
        }
        n86Var.setVisibility(8);
        if (this.Z2) {
        }
        this.o1.setTitle(this.Q2);
        D2();
    }

    public final void n2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, wza wzaVar) {
        float f;
        exa exaVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.D2 = str;
        this.E2 = tL_starGiftUnique;
        this.B2 = wzaVar;
        byte b = 1;
        byte b2 = 0;
        this.F2 = (this.d3 != null || tL_starGiftUnique.resell_amount == null || G1(this.a, fh3.n(tL_starGiftUnique.owner_id)) || E1(this.a, tL_starGiftUnique) || I1(tL_starGiftUnique)) ? false : true;
        if (!this.L2 && (exaVar = this.K2) != null && exaVar.o && (tL_starGiftUnique2 = exaVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            exaVar.a();
            this.K2 = null;
            oxa oxaVar = this.a2;
            oxaVar.b.setAlpha(1.0f);
            oxaVar.c.setAlpha(0.0f);
        }
        this.Z1.b(this.a, this.A2);
        p2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.d3;
        n86 n86Var = this.c2;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            n86Var.setVisibility(8);
        } else {
            f = 0.66f;
            n86Var.setText(hm.E2(hm.N2(nd6.M0(2131750108, null), -1, 0, new oua(this, str3, b2), null), true, hm.L(2.6666667f), hm.L(0.66f)));
            n86Var.setVisibility(0);
            asb.X(n86Var, brb.q5, this.J0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.d3;
        n86 n86Var2 = this.e2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            n86Var2.setVisibility(8);
        } else {
            n86Var2.setText(hm.E2(hm.N2(nd6.M0(2131750108, null), -1, 0, new oua(this, str3, b), null), true, hm.L(2.6666667f), hm.L(f)));
            n86Var2.setVisibility(0);
        }
        E2();
        if (this.F2) {
            q2(tL_starGiftUnique);
            this.f2.setOnClickListener(new cua(this, (byte) 12));
        }
        if (this.Z2) {
            A2(0, false, null);
            this.m1.m0(1);
            this.Z2 = false;
        }
        D2();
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
    /* JADX WARN: Type inference failed for: r12v26, types: [do2[], gmb[], y51[]] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v53, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r13v56 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, hmb] */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r34v0, types: [my0, nz0, sxa] */
    /* JADX WARN: Type inference failed for: r6v15, types: [android.view.View, c61] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o2(TL_stars.SavedStarGift savedStarGift, wza wzaVar) {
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
        exa exaVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.S1;
        this.z2 = G1(i6, j2);
        this.A2 = savedStarGift;
        this.B2 = wzaVar;
        this.C2 = null;
        boolean z6 = this.L2;
        oxa oxaVar = this.a2;
        if (!z6 && (exaVar = this.K2) != null && exaVar.o && exaVar.l != null) {
            exaVar.a();
            this.K2 = null;
            oxaVar.b.setVisibility(0);
            oxaVar.c.setVisibility(4);
        }
        this.Z1.b(this.a, savedStarGift);
        String s = fh3.s(j2);
        long n = fh3.n(savedStarGift.from_id);
        boolean v = nec.v(ye7.t1(this.a).Y1(Long.valueOf(n)));
        int g = ((int) ye7.t1(this.a).m4.D3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = aec.h(this.a).e();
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
            p2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? ye7.t1(this.a).c2(fh3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.z2 && e == n && i7 >= 0;
            boolean J1 = J1(this.a, B1());
            w1();
            oxaVar.f(starGift5, false, false, J1);
            oxaVar.setShowOptions(h1());
            ?? r2 = this.d2;
            r2.removeAllViews();
            ?? r33 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = nd6.M0(2131749854, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = ow6.m(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.Q2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = hm.S2(nd6.M0(2131749911, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? hm.S2(nd6.H(',', "Gift2SelfInfoConvert", (int) j3)) : hm.S2(nd6.M0(2131749918, null));
                    }
                }
                oxaVar.i(0, M03, charSequence3, j2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.z2) {
                    boolean z10 = this.z2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = nd6.M0(z10 ? 2131749855 : 2131749856, null);
                            this.Q2 = M04;
                            oxaVar.i(0, M04, z8 ? null : this.z2 ? nd6.M0(2131750075, null) : null, j2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.d2.n(nd6.M0(2131750120, null), this.a, n, new gua(this, n, (byte) 11), (n != j || n == 2666000 || v || nec.z(ye7.t1(this.a).Y1(Long.valueOf(n))) || z7) ? null : nd6.M0(2131750211, null), new gua(this, n, (byte) 12));
                            }
                            r2.g(nd6.M0(2131744585, null), nd6.a0(null, null, 2131742382, nd6.D0().r0().format(new Date(savedStarGift.date * 1000)), nd6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = nd6.M0(2131749761, null);
                            String concat = "⭐️ ".concat(nd6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (f1() || z8) {
                                r12 = 0;
                                spannableString = r33;
                            } else {
                                r12 = 0;
                                spannableString = z51.b(nd6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new eua(this, (byte) 14), this.J0, null);
                            }
                            r2.g(M05, h2b.b1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r12), r12, r12);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                h2b.C0(r2, this.a, starGift2, this.J0);
                            }
                            tL_textWithEntities = savedStarGift.message;
                            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !z8) {
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = savedStarGift.message;
                                r2.c(tL_textWithEntities3.text, tL_textWithEntities3.entities);
                            }
                            z2 = this.z2;
                            r6 = this.f2;
                            if (!z2 && savedStarGift.can_upgrade) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                                do2 do2Var = this.Y2;
                                if (do2Var == null) {
                                    i5 = 0;
                                    do2Var = new do2(0, new pxa(r6, brb.v0(brb.Fi, this.J0)));
                                    this.Y2 = do2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(do2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = nd6.M0(2131749789, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = nd6.M0(2131749788, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r6.setFilled(true);
                                r6.i(spannableStringBuilder2, !this.Z2, true);
                                r6.g(charSequence2, !this.Z2);
                                r6.setOnClickListener(new cua(this, (byte) 29));
                            } else if (!this.m2 && z2 && this.U1 != null && this.B2 != null && x1() >= 0 && this.B2.b(x1()) >= 0) {
                                r6.setFilled(false);
                                int b2 = this.B2.b(x1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) nd6.M0(2131749769, null));
                                Object obj = this.B2.get(b2);
                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new hn(document, r6.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r6.i(spannableStringBuilder3, this.Z2 ^ z3, z3);
                                r6.g(null, this.Z2 ^ z3);
                                r6.setOnClickListener(new dua(this, b2, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r6.setFilled(true);
                                r6.i(nd6.M0(2131747526, null), !this.Z2, true);
                                r6.g(null, !this.Z2);
                                r6.setOnClickListener(new tva(this, (byte) 1));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                do2 do2Var2 = this.Y2;
                                if (do2Var2 == null) {
                                    i4 = 0;
                                    do2Var2 = new do2(0, new pxa(r6, brb.v0(brb.Fi, this.J0)));
                                    this.Y2 = do2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(do2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) nd6.M0(2131750118, null));
                                r6.setFilled(true);
                                r6.i(spannableStringBuilder4, !this.Z2, true);
                                r6.g(null, !this.Z2);
                                r6.setOnClickListener(new tva(this, (byte) 0));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = nd6.M0(z10 ? 2131749855 : 2131749856, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = ow6.m(savedStarGift.gift_num, ',', sb2);
                    }
                    this.Q2 = M0;
                    if (z8 || !this.z2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && f1()) {
                            if (this.z2) {
                                a0 = nd6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = nd6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.z2) {
                            if (savedStarGift.unsaved) {
                                i3 = z7 ? 2131750100 : 2131750105;
                                str = null;
                            } else {
                                str = null;
                                i3 = z7 ? 2131750099 : 2131750104;
                            }
                            a0 = nd6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = nd6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750093 : 2131750092, s);
                        }
                        SpannableStringBuilder S2 = hm.S2(a0);
                        if (v || !f1()) {
                            z = true;
                            b = 2;
                            spannableStringBuilder = r33;
                        } else {
                            b = 2;
                            z = true;
                            spannableStringBuilder = hm.D2(hm.P2(nd6.M0(2131750037, str).replace(' ', (char) 160), new nva(this, b)), true);
                        }
                        boolean z11 = z;
                        byte b3 = b;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = S2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[b3] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    oxaVar.i(i2, M0, charSequence, j2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.d2.n(nd6.M0(2131750120, null), this.a, n, new gua(this, n, (byte) 11), (n != j || n == 2666000 || v || nec.z(ye7.t1(this.a).Y1(Long.valueOf(n))) || z7) ? null : nd6.M0(2131750211, null), new gua(this, n, (byte) 12));
                    r2.g(nd6.M0(2131744585, null), nd6.a0(null, null, 2131742382, nd6.D0().r0().format(new Date(savedStarGift.date * 1000)), nd6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = nd6.M0(2131749761, null);
                    String concat2 = "⭐️ ".concat(nd6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (f1()) {
                    }
                    r12 = 0;
                    spannableString = r33;
                    r2.g(M052, h2b.b1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r12), r12, r12);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        h2b.C0(r2, this.a, starGift2, this.J0);
                    }
                    tL_textWithEntities = savedStarGift.message;
                    if (tL_textWithEntities != null) {
                        TLRPC.TL_textWithEntities tL_textWithEntities32 = savedStarGift.message;
                        r2.c(tL_textWithEntities32.text, tL_textWithEntities32.entities);
                    }
                    z2 = this.z2;
                    r6 = this.f2;
                    if (!z2) {
                    }
                    if (!this.m2) {
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGift) {
                    }
                    r6.setFilled(true);
                    r6.i(nd6.M0(2131747526, null), !this.Z2, true);
                    r6.g(null, !this.Z2);
                    r6.setOnClickListener(new tva(this, (byte) 1));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = nd6.M0(2131749856, null);
                    this.Q2 = M06;
                    oxaVar.i(0, M06, null, i2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.d2.n(nd6.M0(2131750120, null), this.a, n, new gua(this, n, (byte) 11), (n != j || n == 2666000 || v || nec.z(ye7.t1(this.a).Y1(Long.valueOf(n))) || z7) ? null : nd6.M0(2131750211, null), new gua(this, n, (byte) 12));
            r2.g(nd6.M0(2131744585, null), nd6.a0(null, null, 2131742382, nd6.D0().r0().format(new Date(savedStarGift.date * 1000)), nd6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = nd6.M0(2131749761, null);
            String concat22 = "⭐️ ".concat(nd6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (f1()) {
            }
            r12 = 0;
            spannableString = r33;
            r2.g(M0522, h2b.b1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r12), r12, r12);
            starGift2 = savedStarGift.gift;
            if (starGift2.limited) {
            }
            tL_textWithEntities = savedStarGift.message;
            if (tL_textWithEntities != null) {
            }
            z2 = this.z2;
            r6 = this.f2;
            if (!z2) {
            }
            if (!this.m2) {
            }
            if (savedStarGift.gift instanceof TL_stars.TL_starGift) {
            }
            r6.setFilled(true);
            r6.i(nd6.M0(2131747526, null), !this.Z2, true);
            r6.g(null, !this.Z2);
            r6.setOnClickListener(new tva(this, (byte) 1));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b4 = 8;
        n86 n86Var = this.c2;
        if (z12) {
            n86Var.setVisibility(0);
            n86Var.setText(nd6.M0(2131749971, null));
            f = 0.66f;
            asb.X(n86Var, brb.q7, this.J0);
            f2 = 2.6666667f;
        } else {
            f = 0.66f;
            if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                f2 = 2.6666667f;
                if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.z2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                    n86Var.setVisibility(0);
                    n86Var.setText(nd6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750107 : 2131750106, null));
                    asb.X(n86Var, brb.q5, this.J0);
                } else {
                    n86Var.setVisibility(8);
                }
            } else {
                f2 = 2.6666667f;
                n86Var.setText(hm.E2(hm.N2(nd6.M0(2131750108, null), -1, 0, new oua(this, str3, (byte) 7), null), true, hm.L(2.6666667f), hm.L(0.66f)));
                n86Var.setVisibility(0);
                asb.X(n86Var, brb.q5, this.J0);
            }
        }
        n86 n86Var2 = this.e2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r13 = 0;
            n86Var2.setText(hm.E2(hm.N2(nd6.M0(2131750108, null), -1, 0, new oua(this, str3, b4), null), true, hm.L(f2), hm.L(f)));
            n86Var2.setVisibility(0);
        } else if (this.z2 && G1(this.a, j2)) {
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new do2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) hm.N2(nd6.M0(!savedStarGift.unsaved ? 2131749981 : 2131749984, null), -1, 0, new eua(this, (byte) 12), null));
                n86Var2.setText(hm.E2(spannableStringBuilder5, true, hm.L(f2), hm.L(f)));
                z5 = false;
            } else {
                z5 = false;
                n86Var2.setText(hm.E2(hm.N2(nd6.M0(!savedStarGift.unsaved ? 2131750180 : 2131750181, null), -1, 0, new eua(this, (byte) 12), null), true, hm.L(f2), hm.L(f)));
            }
            n86Var2.setVisibility(z5 ? 1 : 0);
            r13 = z5;
        } else {
            r13 = 0;
            n86Var2.setVisibility(8);
        }
        if (this.Z2) {
            A2(r13, r13, null);
            this.m1.m0(1);
            this.Z2 = r13;
        }
        this.o1.setTitle(this.Q2);
        D2();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.a).b(this, op7.H3);
        op7.f(this.a).b(this, op7.d4);
    }

    @Override // my0, android.app.Dialog
    public final void onBackPressed() {
        oxa oxaVar;
        rwa rwaVar;
        if (this.W2.c(4) && (oxaVar = this.a2) != null && (rwaVar = oxaVar.N) != null) {
            if (rwaVar.i0) {
                return;
            }
            if (rwaVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.v2 || this.W2.b <= 0 || this.f2.R || this.l3) {
            super.onBackPressed();
            return;
        }
        s67 s67Var = this.C2;
        if (s67Var != null) {
            m2(s67Var, null);
        } else {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                o2(savedStarGift, this.B2);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
                if (tL_starGiftUnique != null) {
                    n2(this.D2, tL_starGiftUnique, this.B2);
                }
            }
        }
        A2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.a).n(this, op7.H3);
        op7.f(this.a).n(this, op7.d4);
    }

    @Override // my0
    public final void p0() {
        ei5 ei5Var = this.w3;
        if (ei5Var != null) {
            ei5Var.f(true);
            this.w3 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:369:0x05c8, code lost:
    
        if (((org.telegram.tgnet.TLRPC.TL_messageActionStarGiftUnique) r4).drop_original_details_stars >= 0) goto L202;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0a25  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0b62  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0274  */
    /* JADX WARN: Type inference failed for: r10v68 */
    /* JADX WARN: Type inference failed for: r10v69 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v72 */
    /* JADX WARN: Type inference failed for: r10v8, types: [gmb[], java.lang.String, y51[]] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [gmb[], java.lang.String, y51[]] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [gmb[], java.lang.String, y51[]] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v54, types: [gmb[], java.lang.String, y51[]] */
    /* JADX WARN: Type inference failed for: r11v56, types: [gmb[], java.lang.String, y51[]] */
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
    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z, TLObject tLObject, TLRPC.TL_textWithEntities tL_textWithEntities) {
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
        oxa oxaVar;
        Class cls;
        Class cls2;
        Class cls3;
        exa exaVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        exa exaVar2;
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
        s67 s67Var;
        byte b2;
        String str;
        final byte b3;
        int i5;
        TL_wallet.nftItem nftitem;
        String str2;
        TL_wallet.nftItem nftitem2;
        String str3;
        bwc bwcVar;
        exa exaVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = fh3.n(tL_starGiftUnique.owner_id);
        long n2 = fh3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.Q2 = ow6.m(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.L2;
        oxa oxaVar2 = this.a2;
        if (!z4 && (exaVar3 = this.K2) != null && exaVar3.o && (tL_starGiftUnique3 = exaVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            exaVar3.a();
            this.K2 = null;
            oxaVar2.b.setAlpha(1.0f);
            oxaVar2.c.setAlpha(0.0f);
        } else if (z4 && this.K2 == null) {
            this.K2 = new exa(oxaVar2);
        }
        boolean z5 = this.d3 == null;
        oxaVar2.setInWallet(z5 && this.a3 == null && y2(tL_starGiftUnique));
        TextPaint textPaint = oxaVar2.H;
        boolean z6 = z5 && H1(this.a, n);
        boolean z7 = z5 && H1(this.a, n2);
        boolean J1 = J1(this.a, B1());
        w1();
        oxaVar2.f(tL_starGiftUnique, z6, z7, J1);
        oxaVar2.setShowOptions(false);
        byte b4 = 5;
        byte b5 = 4;
        byte b6 = 6;
        byte b7 = 3;
        if (this.a3 != null) {
            if (this.c3 != null) {
                oxaVar2.j(new tva(this, (byte) 3), this.b3 == null ? null : new cua(this, b7), new cua(this, b5), true);
                itc itcVar = this.c3;
                cwc cwcVar = itcVar.b.k0;
                oxaVar2.setWalletCard((cwcVar == null || (nftitem2 = itcVar.a) == null || (str3 = nftitem2.address) == null || (bwcVar = (bwc) cwcVar.f.get(str3)) == null || !bwcVar.b()) ? false : true);
            } else {
                oxaVar2.j(new cua(this, b4), this.b3 == null ? null : new cua(this, b6), new cua(this, (byte) 7), tL_starGiftUnique.host_id != null);
            }
            htc htcVar = this.b3;
            if (htcVar != null) {
                i5 = ((e) htcVar.c).currentAccount;
                boolean G = cwc.G(i5, htcVar.a.slug);
                htc htcVar2 = this.b3;
                cwc cwcVar2 = htcVar2.c.k0;
                boolean z8 = (cwcVar2 == null || (nftitem = htcVar2.b) == null || (str2 = nftitem.address) == null || !str2.equals(cwcVar2.Q0)) ? false : true;
                su suVar = oxaVar2.K;
                suVar.e(R.drawable.filled_card_color, nd6.M0(z8 ? 2131742721 : 2131742727, null), false);
                suVar.setAlpha((G || z8) ? 1.0f : 0.5f);
            }
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(nd6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new sl((byte) 2, op7.T2, false), length, spannableStringBuilder.length(), 33);
        TL_wallet.walletTransaction wallettransaction = this.d3;
        if (wallettransaction == null || ov7.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.d3;
            if (wallettransaction2 != null) {
                M0 = nd6.M0(wallettransaction2.incoming ? 2131742693 : 2131742692, null);
            } else {
                if (tLObject != null) {
                    b = 1;
                    charSequence2 = hm.S2(nd6.a0(null, null, 2131743505, fh3.t(tLObject)));
                } else {
                    b = 1;
                    if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                        charSequence = null;
                        if (tL_textWithEntities != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                            s67.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                            spannable = s67.A5(uw3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                        }
                        oxaVar2.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.h3 = null;
                        hmb hmbVar = this.d2;
                        hmbVar.removeAllViews();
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
                                    Z0(hmbVar, nd6.M0(2131750109, null), str5, this.J0).setOnClickListener(new View.OnClickListener(this) { // from class: fua
                                        public final /* synthetic */ sxa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b8 = b3;
                                            String str6 = str5;
                                            sxa sxaVar = this.b;
                                            switch (b8) {
                                                case 0:
                                                    hm.g(str6);
                                                    sxaVar.j().Q(R.raw.copy, 36, nd6.M0(2131742821, null)).k(false);
                                                    break;
                                                case 1:
                                                    hm.g(str6);
                                                    sxaVar.j().Q(R.raw.copy, 36, nd6.M0(2131742821, null)).k(false);
                                                    break;
                                                default:
                                                    hm.g(str6);
                                                    sxaVar.j().Q(R.raw.copy, 36, nd6.M0(2131742821, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (n2 != 0) {
                                    b2 = b3;
                                    this.h3 = ((emb) this.d2.p(nd6.M0(2131750110, str), this.a, n2, new gua(this, n2, b3)).getChildAt(b)).getChildAt(b2);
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
                                    Z0(hmbVar, nd6.M0(2131750012, null), str6, this.J0).setOnClickListener(new View.OnClickListener(this) { // from class: fua
                                        public final /* synthetic */ sxa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b8 = b;
                                            String str62 = str6;
                                            sxa sxaVar = this.b;
                                            switch (b8) {
                                                case 0:
                                                    hm.g(str62);
                                                    sxaVar.j().Q(R.raw.copy, 36, nd6.M0(2131742821, null)).k(false);
                                                    break;
                                                case 1:
                                                    hm.g(str62);
                                                    sxaVar.j().Q(R.raw.copy, 36, nd6.M0(2131742821, null)).k(false);
                                                    break;
                                                default:
                                                    hm.g(str62);
                                                    sxaVar.j().Q(R.raw.copy, 36, nd6.M0(2131742821, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                } else if (n != 0) {
                                    r10 = 0;
                                    r14 = 0;
                                    i = 33;
                                    byte b8 = b;
                                    this.h3 = ((emb) this.d2.p(nd6.M0(2131750012, null), this.a, n, new gua(this, n, b)).getChildAt(b8 == true ? 1 : 0)).getChildAt(0);
                                    r12 = b8;
                                } else if (tL_starGiftUnique.owner_name != null) {
                                    hmbVar.g(nd6.M0(2131750012, null), tL_starGiftUnique.owner_name, null, null);
                                }
                                r14 = b2;
                                r10 = str;
                                r12 = b;
                                i = 33;
                            }
                        }
                        b1(e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        b1(e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        b1(e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        if (!z) {
                            if (this.C2 == null) {
                                ?? r113 = r10;
                                hmbVar.g(nd6.M0(2131749980, r113), nd6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(nd6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r113, r113);
                            } else if (this.H2) {
                                ?? r114 = r10;
                                hmbVar.g(nd6.M0(2131749980, r114), nd6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(nd6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r114, r114);
                            } else {
                                TextView textView = (TextView) ((emb) hmbVar.g(nd6.M0(2131749980, r10), "", r10, r10).getChildAt(r12)).getChildAt(r14);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                xc6 xc6Var = new xc6(textView, hm.L(90.0f), r14, this.J0);
                                int i6 = brb.G6;
                                xc6Var.a(brb.p1(0.21f, brb.v0(i6, this.J0)), brb.p1(0.08f, brb.v0(i6, this.J0)));
                                spannableStringBuilder3.setSpan(xc6Var, r14, r12, i);
                                textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                if (!this.G2 && !this.H2 && (s67Var = this.C2) != null) {
                                    this.G2 = r12;
                                    int e1 = s67Var.e1();
                                    TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                    tL_messages_getMessages.id.add(Integer.valueOf(e1));
                                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new c32(this, e1, (byte) 5));
                                }
                            }
                            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                                dj0.h();
                                this.d2.f(nd6.M0(2131749330, null), b10.i("~", dj0.f(tL_starGiftUnique.value_currency, dj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r12)), nd6.M0(2131749329, null), new cu9((Object) this, (Object) tL_starGiftUnique, (Object) dj0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency), (byte) 27), null);
                            }
                        }
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails != null) {
                            if ((stargiftattributeoriginaldetails.flags & r12) != 0) {
                                long n3 = fh3.n(stargiftattributeoriginaldetails.sender_id);
                                SpannableString spannableString = new SpannableString(fh3.k(aec.t0, n3));
                                spannableString.setSpan(new yva(this, n3), r14, spannableString.length(), i);
                                obj = spannableString;
                            } else {
                                obj = null;
                            }
                            long n4 = fh3.n(stargiftattributeoriginaldetails.recipient_id);
                            f = 14.0f;
                            SpannableString spannableString2 = new SpannableString(fh3.k(aec.t0, n4));
                            spannableString2.setSpan(new zva(this, n4), r14, spannableString2.length(), i);
                            if (stargiftattributeoriginaldetails.message != null) {
                                TextPaint textPaint2 = new TextPaint((int) r12);
                                textPaint2.setTextSize(hm.L(14.0f));
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                s67.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                obj2 = s67.A5(uw3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), r14, null, r14), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), r14);
                            } else {
                                obj2 = null;
                            }
                            boolean z9 = r12;
                            Object replaceAll = nd6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                            if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                if (obj == null) {
                                    i4 = r14;
                                    if (obj2 == null) {
                                        Object[] objArr = new Object[2];
                                        objArr[i4] = spannableString2;
                                        objArr[z9 ? 1 : 0] = replaceAll;
                                        V = nd6.V(null, null, 2131750313, objArr);
                                    } else {
                                        Object[] objArr2 = new Object[3];
                                        objArr2[i4] = spannableString2;
                                        objArr2[z9 ? 1 : 0] = replaceAll;
                                        objArr2[2] = obj2;
                                        V = nd6.V(null, null, 2131750312, objArr2);
                                    }
                                } else if (obj2 == null) {
                                    Object[] objArr3 = new Object[3];
                                    objArr3[r14] = obj;
                                    objArr3[z9 ? 1 : 0] = spannableString2;
                                    objArr3[2] = replaceAll;
                                    V = nd6.V(null, null, 2131750315, objArr3);
                                } else {
                                    i4 = r14;
                                    Object[] objArr4 = new Object[4];
                                    objArr4[i4] = obj;
                                    objArr4[z9 ? 1 : 0] = spannableString2;
                                    objArr4[2] = replaceAll;
                                    objArr4[3] = obj2;
                                    V = nd6.V(null, null, 2131750314, objArr4);
                                }
                                if (G1(this.a, fh3.n(tL_starGiftUnique.owner_id))) {
                                    TL_stars.SavedStarGift savedStarGift = this.A2;
                                    if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                        s67 s67Var2 = this.C2;
                                        if (s67Var2 != null && (message = s67Var2.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                            }
                                        }
                                    }
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
                                    linearLayout.setOrientation(i4);
                                    osa osaVar = new osa(getContext());
                                    asb.X(osaVar, brb.G6, this.J0);
                                    asb.G(osaVar, brb.Xc, this.J0);
                                    osaVar.setTextSize(z9 ? 1 : 0, 12.0f);
                                    osaVar.setGravity(3);
                                    osaVar.setText(V);
                                    linearLayout.addView(osaVar, dve.p(-1, -2, 1.0f, 19));
                                    ImageView imageView = new ImageView(getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    int i7 = brb.Fi;
                                    hg0 Y = brb.Y(brb.p1(0.1f, brb.v0(i7, this.J0)), 6, 6);
                                    wrb K = asb.K(0.1f, i7);
                                    wqb wqbVar = this.J0;
                                    imageView.setBackground(Y);
                                    asb.j(imageView, Y, null, K, wqbVar);
                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                    asb.s(imageView, i7, this.J0, PorterDuff.Mode.SRC_IN);
                                    s1f.a(imageView);
                                    imageView.setOnClickListener(new y09(this, V, (byte) 18));
                                    linearLayout.addView(imageView, dve.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                    TableRow tableRow = new TableRow(getContext());
                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                    layoutParams.span = 2;
                                    tableRow.addView(new fmb(hmbVar, linearLayout, true), layoutParams);
                                    hmbVar.addView(tableRow);
                                }
                                fmb b9 = hmbVar.b(V);
                                b9.setFilled(z9);
                                osa osaVar2 = (osa) b9.getChildAt(0);
                                osaVar2.setTextSize(z9 ? 1 : 0, 12.0f);
                                osaVar2.setGravity(17);
                            } else if (obj2 == null) {
                                Object[] objArr5 = new Object[2];
                                objArr5[r14] = obj;
                                objArr5[z9 ? 1 : 0] = replaceAll;
                                V = nd6.V(null, null, 2131750311, objArr5);
                            } else {
                                Object[] objArr6 = new Object[3];
                                objArr6[r14] = obj;
                                objArr6[z9 ? 1 : 0] = replaceAll;
                                objArr6[2] = obj2;
                                V = nd6.V(null, null, 2131750310, objArr6);
                            }
                            i4 = r14;
                            if (G1(this.a, fh3.n(tL_starGiftUnique.owner_id))) {
                            }
                            fmb b92 = hmbVar.b(V);
                            b92.setFilled(z9);
                            osa osaVar22 = (osa) b92.getChildAt(0);
                            osaVar22.setTextSize(z9 ? 1 : 0, 12.0f);
                            osaVar22.setGravity(17);
                        } else {
                            f = 14.0f;
                        }
                        if (this.d3 != null) {
                            this.h3 = null;
                            hmbVar.removeAllViews();
                            ov7 c = ov7.c(this.d3);
                            int i8 = c != null ? 0 : 8;
                            LinearLayout linearLayout2 = this.e3;
                            linearLayout2.setVisibility(i8);
                            if (c != null) {
                                long j = c.e;
                                int i9 = c.j;
                                byte b10 = c.a;
                                long j2 = c.g;
                                long j3 = c.f;
                                long abs = Math.abs(j);
                                oxaVar = oxaVar2;
                                SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                                if (abs != 0) {
                                    cls2 = TL_stars.starGiftAttributeBackdrop.class;
                                    u.insert(0, (CharSequence) (j > 0 ? "+" : "–"));
                                } else {
                                    cls2 = TL_stars.starGiftAttributeBackdrop.class;
                                }
                                cls = TL_stars.starGiftAttributePattern.class;
                                cls3 = TL_stars.starGiftAttributeModel.class;
                                u.setSpan(new ForegroundColorSpan(brb.v0(j > 0 ? brb.lk : brb.G6, this.J0)), 0, u.length(), 33);
                                linearLayout2.setVisibility((abs == 0 || (b10 == 9 || b10 == 4)) ? 8 : 0);
                                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c.p("GramCapital", u, 2131749258));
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
                                this.f3.setText(spannableStringBuilder5);
                                this.g3.setText(c.C(this.a).q(abs, false));
                                boolean z10 = b10 == 0 || b10 == 1 || b10 == 2;
                                if (b10 == 0 && j3 > 0 && j2 > 0) {
                                    hmbVar.g(nd6.M0(2131749462, null), nv7.j(j3), null, null);
                                } else if (z10 && j3 > 0) {
                                    hmbVar.g(nd6.M0(2131749464, null), nv7.j(j3), null, null);
                                }
                                if (z10 && j2 > 0) {
                                    CharSequence j4 = nv7.j(j2);
                                    if (j3 > 0) {
                                        double d = (j2 * 100.0d) / j3;
                                        SpannableString spannableString3 = new SpannableString(te4.y("(", b10.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                        spannableString3.setSpan(new kp4(brb.z6, this.J0), 0, spannableString3.length(), 33);
                                        j4 = TextUtils.concat(j4, " ", spannableString3);
                                    }
                                    hmbVar.g(nd6.M0(2131749504, null), j4, null, null);
                                }
                                long j5 = this.d3.fee;
                                if (j5 != 0) {
                                    long abs2 = Math.abs(j5);
                                    StringBuilder sb2 = new StringBuilder("⭐️ ");
                                    BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                    sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(h2b.b1(true, sb2.toString(), 0.8f, null));
                                    CharSequence q = c.C(this.a).q(abs2, true);
                                    if (!TextUtils.isEmpty(q)) {
                                        int length3 = spannableStringBuilder6.length();
                                        spannableStringBuilder6.append((CharSequence) " ~").append(q);
                                        spannableStringBuilder6.setSpan(new kp4(brb.z6, this.J0), length3, spannableStringBuilder6.length(), 33);
                                    }
                                    hmbVar.g(nd6.M0(2131749467, null), spannableStringBuilder6, null, null);
                                }
                                boolean z11 = b10 == 9;
                                if ((b10 == 3 || z11) && j3 > 0) {
                                    r112 = 0;
                                    hmbVar.g(nd6.M0(z11 ? 2131749466 : 2131749464, null), nv7.j(j3), null, null);
                                } else {
                                    r112 = 0;
                                }
                                if (z11 && c.i > 0) {
                                    hmbVar.g(nd6.M0(2131749465, r112), nv7.k(c.i), r112, r112);
                                }
                                if (b10 == 5 && i9 > 0) {
                                    hmbVar.g(nd6.M0(2131749468, r112), p1(i9), r112, r112);
                                }
                                if (b10 == 6 && c.k) {
                                    hmbVar.g(nd6.M0(2131749470, r112), nv7.j(c.h), r112, r112);
                                }
                                final String str7 = c.l;
                                if (str7 != null && (i3 = c.m) != 0) {
                                    final byte b11 = 2;
                                    Z0(hmbVar, nd6.M0(i3, r112), str7, this.J0).setOnClickListener(new View.OnClickListener(this) { // from class: fua
                                        public final /* synthetic */ sxa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b82 = b11;
                                            String str62 = str7;
                                            sxa sxaVar = this.b;
                                            switch (b82) {
                                                case 0:
                                                    hm.g(str62);
                                                    sxaVar.j().Q(R.raw.copy, 36, nd6.M0(2131742821, null)).k(false);
                                                    break;
                                                case 1:
                                                    hm.g(str62);
                                                    sxaVar.j().Q(R.raw.copy, 36, nd6.M0(2131742821, null)).k(false);
                                                    break;
                                                default:
                                                    hm.g(str62);
                                                    sxaVar.j().Q(R.raw.copy, 36, nd6.M0(2131742821, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (this.d3.date != 0) {
                                    hmbVar.g(nd6.M0(2131742763, null), p1(this.d3.date), null, null);
                                }
                            } else {
                                oxaVar = oxaVar2;
                                cls = TL_stars.starGiftAttributePattern.class;
                                cls2 = TL_stars.starGiftAttributeBackdrop.class;
                                cls3 = TL_stars.starGiftAttributeModel.class;
                                long e = aec.h(this.a).e();
                                this.d2.o(nd6.M0(this.d3.incoming ? 2131742614 : 2131742639, null), this.a, e, new gua(this, e, (byte) 3));
                                long abs3 = Math.abs(this.d3.fee);
                                if (abs3 > 0) {
                                    TextView textView2 = new TextView(getContext());
                                    textView2.setGravity(16);
                                    textView2.setIncludeFontPadding(false);
                                    textView2.setTextSize(1, f);
                                    asb.X(textView2, brb.G6, this.J0);
                                    textView2.setText(ytc.p0(this.a, abs3, this.J0));
                                    r11 = 0;
                                    hmbVar.d(textView2, nd6.M0(2131742739, null));
                                } else {
                                    r11 = 0;
                                }
                                if (this.d3.date != 0) {
                                    hmbVar.g(nd6.M0(2131742763, r11), nd6.Q(this.d3.date), r11, r11);
                                }
                            }
                        } else {
                            oxaVar = oxaVar2;
                            cls = TL_stars.starGiftAttributePattern.class;
                            cls2 = TL_stars.starGiftAttributeBackdrop.class;
                            cls3 = TL_stars.starGiftAttributeModel.class;
                        }
                        exaVar = this.K2;
                        c61 c61Var = this.f2;
                        if (exaVar != null || !exaVar.o) {
                            if (this.d3 != null) {
                                c61Var.setFilled(true);
                                c61Var.i(nd6.M0(2131747526, null), !this.Z2, true);
                                c61Var.g(null, !this.Z2);
                                c61Var.setOnClickListener(new tva(this, (byte) 4));
                            } else {
                                if (!I1(tL_starGiftUnique) || !i1()) {
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    if (!G1(this.a, fh3.n(tL_starGiftUnique2.owner_id)) && tL_starGiftUnique2.resell_amount != null && !E1(this.a, tL_starGiftUnique2)) {
                                        c61Var.setFilled(true);
                                        q2(tL_starGiftUnique);
                                        c61Var.setOnClickListener(new cua(this, (byte) 0));
                                    } else if (!this.m2 || this.U1 == null || this.B2 == null || x1() < 0 || this.B2.b(x1()) < 0) {
                                        c61Var.setFilled(true);
                                        c61Var.i(nd6.M0(2131747526, null), !this.Z2, true);
                                        c61Var.g(null, !this.Z2);
                                        c61Var.setOnClickListener(new cua(this, (byte) 1));
                                    } else {
                                        c61Var.setFilled(false);
                                        int b12 = this.B2.b(x1());
                                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                        spannableStringBuilder7.append((CharSequence) nd6.M0(2131749769, null));
                                        Object obj3 = this.B2.get(b12);
                                        if (!(obj3 instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj3).gift) == null || (document = starGift.getDocument()) == null) {
                                            z2 = true;
                                        } else {
                                            spannableStringBuilder7.append((CharSequence) " e");
                                            z2 = true;
                                            spannableStringBuilder7.setSpan(new hn(document, c61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                        }
                                        c61Var.i(spannableStringBuilder7, this.Z2 ^ z2, z2);
                                        c61Var.g(null, this.Z2 ^ z2);
                                        c61Var.setOnClickListener(new dua(this, b12, (byte) 0));
                                    }
                                    this.o1.setTitle(this.Q2);
                                    exaVar2 = this.K2;
                                    if (exaVar2 == null) {
                                        boolean z12 = this.L2;
                                        eua euaVar = new eua(this, (byte) 0);
                                        eua euaVar2 = new eua(this, (byte) 1);
                                        ArrayList arrayList = exaVar2.f;
                                        oxa oxaVar3 = exaVar2.a;
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique4 = exaVar2.l;
                                        if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                            z3 = exaVar2.o;
                                        } else if (z12) {
                                            df0 upgradeImageView = oxaVar3.getUpgradeImageView();
                                            hxa hxaVar = oxaVar3.c;
                                            TL_stars.starGiftAttributeModel upgradeImageViewAttribute = oxaVar3.getUpgradeImageViewAttribute();
                                            TL_stars.starGiftAttributePattern upgradePatternAttribute = oxaVar3.getUpgradePatternAttribute();
                                            TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = oxaVar3.getUpgradeBackdropAttribute();
                                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) e0b.i(tL_starGiftUnique2.attributes, cls3);
                                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) e0b.i(tL_starGiftUnique2.attributes, cls);
                                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e0b.i(tL_starGiftUnique2.attributes, cls2);
                                            exaVar2.o = true;
                                            exaVar2.l = tL_starGiftUnique2;
                                            exaVar2.r = euaVar;
                                            exaVar2.s = euaVar2;
                                            exaVar2.t = (float) Math.random();
                                            exaVar2.m = System.currentTimeMillis();
                                            exaVar2.n = 0.0f;
                                            exaVar2.p = false;
                                            exaVar2.q = false;
                                            exaVar2.o = true;
                                            axa axaVar = exaVar2.h;
                                            if (axaVar != null) {
                                                axaVar.a();
                                            }
                                            cxa cxaVar = new cxa(hxaVar, stargiftattributemodel2);
                                            if (hxaVar.isAttachedToWindow() && cxaVar.c) {
                                                cxaVar.d.I();
                                            }
                                            exaVar2.h = new axa(new ywa(exaVar2, (byte) 0), exaVar2.e, new cxa(upgradeImageView, upgradeImageViewAttribute), cxaVar, 0.9f, exaVar2.t > 0.5f ? 3 : 2);
                                            axa axaVar2 = exaVar2.i;
                                            if (axaVar2 != null) {
                                                axaVar2.a();
                                            }
                                            exaVar2.i = new axa(new ywa(exaVar2, (byte) 0), exaVar2.g, new dxa(upgradePatternAttribute), new dxa(stargiftattributepattern), 1.0f, exaVar2.t > 0.5f ? 2 : 1);
                                            axa axaVar3 = exaVar2.j;
                                            if (axaVar3 != null) {
                                                axaVar3.a();
                                            }
                                            exaVar2.j = new axa(new ywa(exaVar2, (byte) 0), arrayList, new bxa(upgradeBackdropAttribute), new bxa(stargiftattributebackdrop), 0.5f, exaVar2.t > 0.5f ? 2 : 1);
                                            axa axaVar4 = exaVar2.k;
                                            if (axaVar4 != null) {
                                                axaVar4.a();
                                            }
                                            exaVar2.k = new axa(new ywa(exaVar2, (byte) 0), arrayList, new bxa(upgradeBackdropAttribute), new bxa(stargiftattributebackdrop), 1.25f, exaVar2.t > 0.5f ? 2 : 1);
                                            exaVar2.b();
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            oxa oxaVar4 = oxaVar;
                                            oxaVar4.b.setAlpha(0.0f);
                                            oxaVar4.c.setAlpha(1.0f);
                                            c61Var.i(nd6.M0(2131749364, null), true, true);
                                            c61Var.setFilled(true);
                                            byte b13 = 2;
                                            c61Var.setOnClickListener(new cua(this, b13));
                                            int length4 = ((sxa) this.O2.d).N2.length - 1;
                                            u99 u99Var = this.n1;
                                            u99Var.x0(length4);
                                            u99Var.post(new eua(this, b13));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                c61Var.setFilled(true);
                                c61Var.i(nd6.M0(2131750361, null), !this.Z2, true);
                                c61Var.g(null, !this.Z2);
                                c61Var.setOnClickListener(new tva(this, (byte) 5));
                            }
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.o1.setTitle(this.Q2);
                        exaVar2 = this.K2;
                        if (exaVar2 == null) {
                        }
                    } else {
                        charSequence2 = stargiftattributemodel.name;
                    }
                }
                charSequence = charSequence2;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                oxaVar2.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.h3 = null;
                hmb hmbVar2 = this.d2;
                hmbVar2.removeAllViews();
                if (z) {
                }
                b1(e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                b1(e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                b1(e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
                if (!z) {
                }
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails != null) {
                }
                if (this.d3 != null) {
                }
                exaVar = this.K2;
                c61 c61Var2 = this.f2;
                if (exaVar != null) {
                }
                if (this.d3 != null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.o1.setTitle(this.Q2);
                exaVar2 = this.K2;
                if (exaVar2 == null) {
                }
            }
        } else {
            M0 = ov7.c(this.d3).e();
        }
        charSequence = M0;
        b = 1;
        if (tL_textWithEntities != null) {
        }
        spannable = null;
        oxaVar2.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
        this.h3 = null;
        hmb hmbVar22 = this.d2;
        hmbVar22.removeAllViews();
        if (z) {
        }
        b1(e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
        b1(e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
        b1(e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
        if (!z) {
        }
        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
        if (stargiftattributeoriginaldetails != null) {
        }
        if (this.d3 != null) {
        }
        exaVar = this.K2;
        c61 c61Var22 = this.f2;
        if (exaVar != null) {
        }
        if (this.d3 != null) {
        }
        tL_starGiftUnique2 = tL_starGiftUnique;
        this.o1.setTitle(this.Q2);
        exaVar2 = this.K2;
        if (exaVar2 == null) {
        }
    }

    @Override // my0
    public final void q0() {
        super.q0();
        try {
            L(brb.h5);
            oxa oxaVar = this.a2;
            if (oxaVar != null) {
                oxaVar.l();
            }
            do2 do2Var = this.Y2;
            if (do2Var != null) {
                Drawable drawable = do2Var.c;
                if (drawable instanceof pxa) {
                    ((pxa) drawable).d.setColor(brb.v0(brb.Fi, this.J0));
                    c61 c61Var = this.f2;
                    if (c61Var != null) {
                        c61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final int q1() {
        if (this.W2.d(1)) {
            return this.n2.getMeasuredHeight();
        }
        if (this.W2.d(2)) {
            return this.w2.getMeasuredHeight();
        }
        if (this.W2.d(3)) {
            return this.y2.getMeasuredHeight();
        }
        if (this.W2.d(4)) {
            return 0;
        }
        return this.b2.getMeasuredHeight();
    }

    public final void q2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ok resellAmount = tL_starGiftUnique.getResellAmount(pk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        c61 c61Var = this.f2;
        if (z) {
            c61Var.i(h2b.t1(h2b.V0(nd6.a0(null, null, 2131745841, tL_starGiftUnique.getResellAmount(pk.b).d()), true), true), !this.Z2, true);
            c61Var.g(nv7.n(tL_starGiftUnique) ? null : h2b.T0(nd6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.Z2);
        } else {
            c61Var.i(h2b.T0(nd6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.Z2, true);
            c61Var.g(null, !this.Z2);
        }
    }

    public final long r1() {
        TLRPC.Peer peer;
        s67 s67Var = this.C2;
        if (s67Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? fh3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.S1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
            if (tL_starGiftUnique != null) {
                return fh3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = s67Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? fh3.n(peer2) : s67Var.O3() ? s67.B0(this.C2.k) : aec.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return fh3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return fh3.n(peer3);
        }
        return 0L;
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = aec.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= TLObject.FLAG_12;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.a2.setWalletDisplayed(z);
        E2();
    }

    public final TL_stars.StarGift s1() {
        s67 s67Var = this.C2;
        if (s67Var != null) {
            TLRPC.Message message = s67Var.k;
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
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                return savedStarGift.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void s2(boolean z) {
        int x1 = x1();
        if (x1 >= 0) {
            int i = (z ? 1 : -1) + x1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < x1 : i2 > x1)) {
                i = i2;
            }
            wza wzaVar = this.B2;
            Object obj = (wzaVar == null || i < 0 || i >= wzaVar.e()) ? null : this.B2.get(i);
            if (obj != null) {
                if ((z ? this.Y1 : this.X1) != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (n1((z ? this.Y1 : this.X1).A2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (o1((z ? this.Y1 : this.X1).E2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                fz4 fz4Var = new fz4(this, getContext(), this.a, this.S1, this.J0, this.T1.getRootView());
                if (obj instanceof TL_stars.SavedStarGift) {
                    fz4Var.o2((TL_stars.SavedStarGift) obj, this.B2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    fz4Var.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.B2);
                }
                hm.B2(fz4Var.b);
                if (z) {
                    this.Y1 = fz4Var;
                } else {
                    this.X1 = fz4Var;
                }
            }
        }
    }

    @Override // my0, android.app.Dialog
    public final void show() {
        s67 s67Var;
        TLRPC.Message message;
        String str;
        if (ye7.t1(this.a).y2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null && (str = this.D2) != null && this.E2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new dq8((Object) this, (Object) nftitem, (Object) str, (byte) 16));
        }
        if (this.D2 != null && this.E2 == null) {
            ie ieVar = new ie(3, null, getContext());
            ieVar.q(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.D2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new un7(this, ieVar, (byte) 28));
        } else if (this.A2 == null && (s67Var = this.C2) != null && (message = s67Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        ie ieVar2 = new ie(3, null, getContext());
                        ieVar2.q(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new dq8((Object) this, (Object) tL_messageActionStarGift, ieVar2, (byte) 14));
                        return;
                    }
                    if (v1() != null) {
                        ie ieVar3 = new ie(3, null, getContext());
                        ieVar3.q(500L);
                        e0b.v(this.a, false).J(v1(), new xt9(this, ieVar3, (byte) 8));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final String t1() {
        TL_stars.StarGift s1 = s1();
        if (!(s1 instanceof TL_stars.TL_starGiftUnique)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) s1).title);
        sb.append(" #");
        return ow6.m(r3.num, ',', sb);
    }

    public final void t2() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        TLRPC.Peer peer = B1.owner_id;
        if (peer == null) {
            peer = B1.host_id;
        }
        long n = fh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.x2.setText(nd6.a0(null, null, 2131749747, ow6.m(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131749749, null));
        if (n == aec.h(this.a).e() && !aec.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            do2 do2Var = this.S2;
            if (do2Var == null) {
                do2Var = new do2(R.drawable.msg_mini_lock3, 0);
                this.S2 = do2Var;
            }
            spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        c61 c61Var = this.f2;
        c61Var.i(spannableStringBuilder, true, true);
        c61Var.g(null, true);
        c61Var.setOnClickListener(new cua(this, (byte) 9));
        this.a2.setWearPreview(ye7.t1(this.a).c2(n));
        A2(2, false, null);
        this.v2 = true;
    }

    public final void u2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique B1 = B1();
        TL_stars.InputSavedStarGift v1 = v1();
        if (v1 == null || B1 == null) {
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
        tL_inputInvoiceStarGiftDropOriginalDetails.stargift = v1;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
        JSONObject u = wx0.u(this.J0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new av0((Object) this, (Object) charSequence, (Object) B1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 20));
    }

    public final TL_stars.InputSavedStarGift v1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.S1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = ye7.t1(this.a).k1(j);
            s67 s67Var = this.C2;
            if (s67Var == null || (message3 = s67Var.k) == null) {
                TL_stars.SavedStarGift savedStarGift = this.A2;
                if (savedStarGift != null) {
                    if ((savedStarGift.flags & 2048) == 0) {
                        return null;
                    }
                    tL_inputSavedStarGiftChat.saved_id = savedStarGift.saved_id;
                    return tL_inputSavedStarGiftChat;
                }
                if (this.E2 == null || TextUtils.isEmpty(this.D2)) {
                    return tL_inputSavedStarGiftChat;
                }
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = this.D2;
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
        s67 s67Var2 = this.C2;
        if (s67Var2 != null && (message2 = s67Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                ye7 t1 = ye7.t1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                tL_inputSavedStarGiftChat2.peer = t1.k1(peer != null ? fh3.n(peer) : s67.B0(this.C2.k));
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (s67Var2 != null && (message = s67Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                ye7 t12 = ye7.t1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                tL_inputSavedStarGiftChat3.peer = t12.k1(peer2 != null ? fh3.n(peer2) : s67.B0(this.C2.k));
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        s67 s67Var3 = this.C2;
        if (s67Var3 != null) {
            TLRPC.Message message4 = s67Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = s67Var3.e1();
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.A2;
        if (savedStarGift2 != null) {
            tL_inputSavedStarGiftUser.msg_id = savedStarGift2.msg_id;
            return tL_inputSavedStarGiftUser;
        }
        if (this.E2 == null || TextUtils.isEmpty(this.D2)) {
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug2 = new TL_stars.TL_inputSavedStarGiftSlug();
        tL_inputSavedStarGiftSlug2.slug = this.D2;
        return tL_inputSavedStarGiftSlug2;
    }

    public final void v2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        ei5 ei5Var = this.w3;
        if ((ei5Var != null && ei5Var.W && this.x3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof yoa)) {
                return;
            } else {
                layout = ((yoa) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            z51[] z51VarArr = (z51[]) spanned.getSpans(0, spanned.length(), z51.class);
            if (z51VarArr == null || z51VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(z51VarArr[z51VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof yoa)) {
                return;
            }
            yoa yoaVar = (yoa) view;
            primaryHorizontal = (yoaVar.getRightDrawableWidth() / 2.0f) + yoaVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        ewa ewaVar = this.T1;
        ewaVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        ei5 ei5Var2 = this.w3;
        if (ei5Var2 != null) {
            ei5Var2.f(true);
            this.w3 = null;
        }
        ei5 ei5Var3 = new ei5(getContext(), 3);
        ei5Var3.q(!z);
        ei5Var3.u(charSequence);
        ei5Var3.p(0.0f, (iArr[0] + primaryHorizontal) - (hm.L(16.0f) + this.u0));
        ei5Var3.setTranslationY(((iArr[1] - hm.L(100.0f)) - (view.getHeight() / 2.0f)) + hm.L((z ? 18 : 0) + 4.33f));
        ei5Var3.d = 3000L;
        ei5Var3.setPadding(hm.L(16.0f) + this.u0, 0, hm.L(16.0f) + this.u0, 0);
        ei5Var3.r0 = new uh(ei5Var3, (byte) 8);
        ei5Var3.w();
        ewaVar.addView(ei5Var3, dve.c(100.0f, -1));
        this.w3 = ei5Var3;
        this.x3 = view;
    }

    public final String w1() {
        TL_stars.StarGift s1 = s1();
        if (!(s1 instanceof TL_stars.TL_starGiftUnique) || s1.slug == null) {
            return null;
        }
        return ye7.t1(this.a).N2 + "/nft/" + s1.slug;
    }

    public final void w2(int i, Context context, boolean z) {
        LinearLayout j = mk9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int L = hm.L(64.0f);
        int i2 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i2, this.J0));
        wrb M = asb.M(i2);
        wqb wqbVar = this.J0;
        frameLayout.setBackground(K);
        asb.j(frameLayout, K, M, null, wqbVar);
        j.addView(frameLayout, dve.t(64, 64, 49, 0, 6, 0, 0));
        t49 t49Var = new t49(context);
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        t49Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(t49Var, dve.r(64, 64, 17));
        t49Var.d();
        TextView b = k3f.b(context, 20.0f, brb.G6, true, null);
        b.setGravity(17);
        b.setText(nd6.M0(z ? 2131749919 : 2131749825, null));
        j.addView(b, dve.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = k3f.b(context, 14.0f, brb.F6, false, null);
        b2.setGravity(17);
        b2.setText(nd6.a0(null, null, z ? 2131749920 : 2131749826, nd6.c0(Math.max(10, i))));
        j.addView(b2, dve.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
        alertDialog$Builder.o();
    }

    public final int x1() {
        int indexOf;
        wza wzaVar = this.B2;
        if (wzaVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.A2;
        if (savedStarGift != null) {
            indexOf = wzaVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = wzaVar.indexOf(tL_starGiftUnique);
        }
        if (indexOf >= 0) {
            return indexOf;
        }
        TL_stars.StarGift s1 = s1();
        for (int i = 0; i < this.B2.e(); i++) {
            Object obj = this.B2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift2 = this.A2;
                if (savedStarGift2 != null) {
                    if (n1(savedStarGift2, (TL_stars.SavedStarGift) obj)) {
                        return i;
                    }
                }
                if (s1 != null) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj).gift;
                    if (s1 != starGift) {
                        if ((s1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && s1.id == starGift.id) {
                        }
                    }
                    return i;
                }
                continue;
            } else {
                if ((obj instanceof TL_stars.TL_starGiftUnique) && o1(this.E2, (TL_stars.TL_starGiftUnique) obj)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final boolean x2() {
        if (!nv7.n(B1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = nd6.M0(2131749832, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131749444, null);
        if (i1()) {
            alertDialog$Builder.j(nd6.M0(2131750361, null), new tua(this, (byte) 2));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        } else {
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override // my0
    public final void y0(int i) {
        super.y0(i);
        hm.o3(this, 0, false, null);
    }

    public final TL_stars.SavedStarGift y1(boolean z) {
        int x1 = x1();
        if (x1 >= 0) {
            int i = (z ? 1 : -1) + x1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < x1 : i2 > x1)) {
                i = i2;
            }
            wza wzaVar = this.B2;
            Object obj = (wzaVar == null || i < 0 || i >= wzaVar.e()) ? null : this.B2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final boolean y2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!um8.A(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || nv7.n(tL_starGiftUnique)) {
            return false;
        }
        c C = c.C(this.a);
        return c.b(tL_starGiftUnique.owner_address, C.x()) || C.A().c(tL_starGiftUnique.gift_address);
    }

    public final TL_stars.TL_starGiftUnique z1(boolean z) {
        int x1 = x1();
        if (x1 >= 0) {
            int i = (z ? 1 : -1) + x1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < x1 : i2 > x1)) {
                i = i2;
            }
            wza wzaVar = this.B2;
            Object obj = (wzaVar == null || i < 0 || i >= wzaVar.e()) ? null : this.B2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void z2(boolean z, ie ieVar, l11 l11Var, Runnable runnable) {
        l11Var.d();
        aec h = aec.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            a2(z, l11Var, runnable);
        } else {
            D1(tmppassword2.tmp_password, null, z, new k65(this, z, l11Var, runnable, ieVar));
        }
    }
}
