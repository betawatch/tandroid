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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public class geb extends e11 implements a38 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final mcb A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public TL_stars.SavedStarGift C2;
    public ns5 C3;
    public kgb D2;
    public View D3;
    public vh7 E2;
    public String F2;
    public TL_stars.TL_starGiftUnique G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public sdb M2;
    public boolean N2;
    public pcb O2;
    public boolean P2;
    public qt9 Q2;
    public final long R1;
    public final int[] R2;
    public final qcb S1;
    public zc S2;
    public final lcb T1;
    public int T2;
    public final hs4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public l85 W1;
    public final HashSet W2;
    public l85 X1;
    public su9 X2;
    public final ocb Y1;
    public hr2 Y2;
    public final ceb Z1;
    public boolean Z2;
    public final mcb a2;
    public ecb a3;
    public final pj6 b2;
    public Float b3;
    public final wmd c2;
    public idb c3;
    public final pj6 d2;
    public ValueAnimator d3;
    public final z71 e2;
    public hr2 e3;
    public final z71 f2;
    public boolean f3;
    public boolean g2;
    public TL_wallet.nftItem g3;
    public b85 h2;
    public xwe h3;
    public final FrameLayout i2;
    public ywe i3;
    public final pj6 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public eeb n2;
    public View n3;
    public boolean o2;
    public ab9 o3;
    public final mcb p2;
    public boolean p3;
    public final ec[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final wk2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final wk2 w2;
    public TLRPC.PaymentForm w3;
    public boolean x2;
    public final hr2[] x3;
    public final mcb y2;
    public final mab y3;
    public final TextView z2;
    public int z3;

    public geb(Context context, int i, long j, krd krdVar, View view) {
        super(context, (e) null, false, false, krdVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new idb(0, 0);
        this.f3 = true;
        this.x3 = new hr2[1];
        this.y3 = new mab(this, (byte) 15);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, an.M(82.0f) / (an.q.y + an.m));
        this.w = true;
        this.b = new af6((byte) 26, context, this);
        qcb qcbVar = new qcb(this, context);
        this.S1 = qcbVar;
        lcb lcbVar = new lcb(this, context);
        this.T1 = lcbVar;
        lcbVar.setAdapter(new wp0((byte) 7, context, this));
        G2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = ord.b5;
        qsd.h(i2, krdVar, view2);
        FrameLayout.LayoutParams e = tzg.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(lcbVar, tzg.e(-1, -1, e38.D1));
        G(i2);
        an.F2(this.m1);
        qcbVar.addView(this.m1, tzg.e(-1, -1, e38.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        mcb mcbVar = new mcb(this, context, (byte) 0);
        this.a2 = mcbVar;
        mcbVar.setOrientation(1);
        mcbVar.setPadding(an.M(14.0f) + this.v0, an.M(16.0f), an.M(14.0f) + this.v0, an.M(68.0f));
        qcbVar.addView(mcbVar, tzg.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        sw2.t(textView, 1, 40.0f);
        int i4 = ord.xi;
        qsd.X(textView, i4, krdVar);
        linearLayout.addView(textView, tzg.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        qsd.X(textView2, ord.t6, krdVar);
        linearLayout.addView(textView2, tzg.t(-1, 20, 1, 0, 3, 0, 0));
        mcbVar.addView(linearLayout, tzg.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        pj6 pj6Var = new pj6(context, krdVar);
        this.b2 = pj6Var;
        int i5 = ord.k5;
        qsd.X(pj6Var, i5, krdVar);
        pj6Var.setTextSize(1, 12.0f);
        pj6Var.setGravity(17);
        pj6Var.setLineSpacing(an.M(2.0f), 1.0f);
        qsd.G(pj6Var, ord.Rc, krdVar);
        pj6Var.setDisablePaddingsOffsetY(true);
        mcbVar.addView(pj6Var, tzg.t(-2, -2, 1, 4, -2, 4, 16));
        pj6Var.setVisibility(8);
        wmd wmdVar = new wmd(context, krdVar);
        this.c2 = wmdVar;
        mcbVar.addView(wmdVar, tzg.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        pj6 pj6Var2 = new pj6(context, krdVar);
        this.d2 = pj6Var2;
        qsd.X(pj6Var2, i5, krdVar);
        pj6Var2.setTextSize(1, 12.0f);
        pj6Var2.setGravity(17);
        pj6Var2.setLineSpacing(an.M(2.0f), 1.0f);
        qsd.G(pj6Var2, i4, krdVar);
        pj6Var2.setDisablePaddingsOffsetY(true);
        pj6Var2.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        mcbVar.addView(pj6Var2, tzg.t(-2, -2, 1, 4, 2, 4, 8));
        pj6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = ord.c6;
        e4a W = ord.W(ord.u0(i6, krdVar), 21, 21);
        msd M = qsd.M(i6);
        linearLayout2.setBackground(W);
        qsd.j(linearLayout2, W, null, M, krdVar);
        wk2 wk2Var = new wk2(24, krdVar, context);
        this.w2 = wk2Var;
        int i7 = ord.b7;
        int i8 = ord.d7;
        int i9 = ord.e7;
        wk2Var.b(i7, i8, i9);
        wk2Var.setDrawUnchecked(true);
        wk2Var.a(false, false);
        wk2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(wk2Var, tzg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = ord.d5;
        qsd.X(textView3, i10, krdVar);
        sw2.q(14.0f, 1, 2131750269, textView3, null);
        linearLayout2.addView(textView3, tzg.t(-2, -2, 16, 9, 0, 0, 0));
        mcbVar.addView(linearLayout2, tzg.t(-2, -2, 1, 0, -4, 0, 4));
        m6h.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new jab(this, (byte) 26));
        linearLayout2.setVisibility(8);
        mcb mcbVar2 = new mcb(this, context, (byte) 1);
        this.p2 = mcbVar2;
        mcbVar2.setOrientation(1);
        mcbVar2.setPadding(an.M(4.0f) + this.v0, an.M(24.0f), an.M(4.0f) + this.v0, an.M(66.0f));
        qcbVar.addView(mcbVar2, tzg.e(-1, -1, 55));
        ec[] ecVarArr = {r8, r8, r8};
        this.q2 = ecVarArr;
        ec ecVar = new ec(krdVar, context, false);
        ecVar.a(R.drawable.menu_feature_unique, qo6.M0(2131749731, null), qo6.M0(2131749234, null));
        mcbVar2.addView(ecVarArr[0], tzg.o(-1, -2));
        ec ecVar2 = new ec(krdVar, context, false);
        ecVar2.a(R.drawable.menu_feature_tradable, qo6.M0(2131749725, null), qo6.M0(2131749232, null));
        mcbVar2.addView(ecVarArr[1], tzg.o(-1, -2));
        ec ecVar3 = new ec(krdVar, context, false);
        ecVar3.a(R.drawable.menu_wear, qo6.M0(2131749229, null), qo6.M0(2131749230, null));
        mcbVar2.addView(ecVarArr[2], tzg.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = ord.X6;
        qsd.h(i11, krdVar, view3);
        mcbVar2.addView(view3, tzg.n(1.0f / an.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        linearLayout3.setOrientation(0);
        e4a W2 = ord.W(ord.u0(i6, krdVar), 6, 6);
        msd M2 = qsd.M(i6);
        linearLayout3.setBackground(W2);
        qsd.j(linearLayout3, W2, null, M2, krdVar);
        wk2 wk2Var2 = new wk2(24, krdVar, context);
        this.t2 = wk2Var2;
        wk2Var2.b(i7, i8, i9);
        wk2Var2.setDrawUnchecked(true);
        wk2Var2.a(false, false);
        wk2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(wk2Var2, tzg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        qsd.X(textView4, i10, krdVar);
        sw2.q(14.0f, 1, 2131750277, textView4, null);
        linearLayout3.addView(textView4, tzg.t(-2, -2, 16, 9, 0, 0, 0));
        mcbVar2.addView(linearLayout3, tzg.t(-2, -2, 1, 0, 0, 0, 4));
        m6h.b(linearLayout3, 0.025f, 1.5f);
        mcb mcbVar3 = new mcb(this, context, (byte) 2);
        this.y2 = mcbVar3;
        mcbVar3.setOrientation(1);
        mcbVar3.setPadding(an.M(4.0f) + this.v0, an.M(20.0f), an.M(4.0f) + this.v0, an.M(66.0f));
        qcbVar.addView(mcbVar3, tzg.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        qsd.X(textView5, i10, krdVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(an.o());
        mcbVar3.addView(textView5, tzg.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        qsd.X(textView6, i10, krdVar);
        textView6.setTextSize(1, 14.0f);
        de9.p(textView6, 17, null, 2131749700);
        mcbVar3.addView(textView6, tzg.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(krdVar, context, false);
        ecVar4.a(R.drawable.menu_feature_unique, qo6.M0(2131749706, null), qo6.M0(2131749707, null));
        mcbVar3.addView(r6[0], tzg.o(-1, -2));
        ec ecVar5 = new ec(krdVar, context, false);
        ecVar5.a(R.drawable.menu_feature_cover, qo6.M0(2131749704, null), qo6.M0(2131749705, null));
        mcbVar3.addView(r6[1], tzg.o(-1, -2));
        ec ecVar6 = new ec(krdVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(R.drawable.menu_verification, qo6.M0(2131749702, null), qo6.M0(2131749703, null));
        mcbVar3.addView(ecVarArr2[2], tzg.o(-1, -2));
        mcb mcbVar4 = new mcb(this, context, (byte) 3);
        this.A2 = mcbVar4;
        mcbVar4.setOrientation(1);
        mcbVar4.setPadding(an.M(4.0f) + this.v0, an.M(10.0f), an.M(4.0f) + this.v0, an.M(92.0f));
        qcbVar.addView(mcbVar4, tzg.e(-1, -1, 55));
        ec ecVar7 = new ec(krdVar, context, false);
        ecVar7.a(R.drawable.menu_feature_unique, qo6.M0(2131749651, null), qo6.M0(2131749652, null));
        mcbVar4.addView(r7[0], tzg.o(-1, -2));
        ec ecVar8 = new ec(krdVar, context, false);
        ecVar8.a(R.drawable.menu_random, qo6.M0(2131749649, null), qo6.M0(2131749650, null));
        mcbVar4.addView(r7[1], tzg.o(-1, -2));
        ec ecVar9 = new ec(krdVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(R.drawable.menu_feature_affect, qo6.M0(2131749647, null), qo6.M0(2131749648, null));
        mcbVar4.addView(ecVarArr3[2], tzg.o(-1, -2));
        mcbVar.setAlpha(1.0f);
        mcbVar2.setAlpha(0.0f);
        mcbVar3.setAlpha(0.0f);
        mcbVar4.setAlpha(0.0f);
        ceb cebVar = new ceb(context, krdVar, new mab(this, (byte) 16), new jab(this, (byte) 27), new jab(this, (byte) 28), new jab(this, (byte) 29), new xbb(this, (byte) 0), new xbb(this, (byte) 1), new xbb(this, (byte) 2), new xbb(this, (byte) 3));
        this.Z1 = cebVar;
        cebVar.Q.c.setOnClickListener(new jab(this, (byte) 23));
        int i12 = this.v0;
        cebVar.setPadding(i12, 0, i12, 0);
        qcbVar.addView(cebVar, tzg.e(-1, -2, 55));
        yt ytVar = this.l1;
        this.I1 = true;
        ytVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        qsd.h(i2, krdVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        qsd.h(i11, krdVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, tzg.a(-1.0f, 1.0f / an.p, 55));
        z71 g = ayb.g(24, krdVar, context, true);
        this.e2 = g;
        g.i(qo6.M0(2131747396, null), false, true);
        g.g(null, false);
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, e38.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = an.M(14.0f) + this.v0;
        d.rightMargin = an.M(14.0f) + this.v0;
        frameLayout.addView(g, d);
        qcbVar.addView(frameLayout, tzg.e(-1, 72, 87));
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.setRoundRadius(24);
        z71Var.e();
        this.f2 = z71Var;
        z71Var.i(qo6.M0(2131749601, null), false, true);
        z71Var.setVisibility(8);
        z71Var.setOnClickListener(new jab(this, (byte) 24));
        FrameLayout.LayoutParams d2 = tzg.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(z71Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        qsd.h(i2, krdVar, frameLayout2);
        pj6 pj6Var3 = new pj6(context, null);
        this.j2 = pj6Var3;
        pj6Var3.setTextSize(1, 12.0f);
        qsd.X(pj6Var3, i4, krdVar);
        qsd.G(pj6Var3, i4, krdVar);
        pj6Var3.setGravity(17);
        frameLayout2.addView(pj6Var3, tzg.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        qcbVar.addView(frameLayout2, tzg.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new ncb(this, (byte) 0));
        linearLayout3.setOnClickListener(new jab(this, (byte) 25));
        hs4 hs4Var = new hs4(context);
        this.U1 = hs4Var;
        qcbVar.addView(hs4Var, tzg.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(an.M(6.0f) + this.v0, 0, an.M(6.0f) + this.v0, 0);
        qcbVar.addView(frameLayout3, tzg.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        an.F2(this.n1);
        qcbVar.addView(this.n1, tzg.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        ocb ocbVar = new ocb(context);
        this.Y1 = ocbVar;
        qcbVar.addView(ocbVar, tzg.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        an.o2(new rx9(ocbVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean D1(int i, TL_stars.StarGift starGift) {
        if (!u98.p(starGift)) {
            return false;
        }
        ft ftVar = kq7.w1(i).r4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !ftVar.s.f;
    }

    public static boolean F1(int i, long j) {
        return j >= 0 ? mfe.h(i).e() == j : yg2.w(5, kq7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            return mfe.h(i).e() == j;
        }
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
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
        long n = dm3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(n));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-n));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(wmd wmdVar, String str, String str2, float f, float f2, krd krdVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return wmdVar.g(str, str2, null, null);
        }
        float M = an.M(f);
        TextView hcbVar = new hcb(wmdVar.getContext(), M);
        hcbVar.setTypeface(an.r1("fonts/rmono.ttf"));
        int i = 0;
        hcbVar.setTextSize(0, M);
        hcbVar.setLineSpacing(an.O(f2), 1.0f);
        qsd.X(hcbVar, ord.A6, krdVar);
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
                spannableStringBuilder.setSpan(new zw4(ord.s6, krdVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        hcbVar.setText(spannableStringBuilder);
        return wmdVar.d(hcbVar, str);
    }

    public static void W0(wmd wmdVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = qo6.M0(2131750267, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = qo6.M0(2131750260, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = qo6.M0(2131750268, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        wmdVar.f(str, starGiftAttribute.name, y1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void h2(e eVar) {
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        ti0 ti0Var = new ti0();
        ti0Var.a = true;
        T.showAsSheet(eVar, ti0Var);
    }

    public static SpannableStringBuilder k2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new hr2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new hr2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        an.N2(spannableStringBuilder, spannableString, "👌");
        an.N2(spannableStringBuilder, spannableString2, "👍");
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
        qo6 D0 = qo6.D0();
        return qo6.a0(null, null, 2131742129, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String s1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? qo6.M0(2131750070, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return qz6.l(r3.num, ',', sb);
    }

    public static String y1(z8c z8cVar, Integer[] numArr) {
        if (z8cVar instanceof e9c) {
            numArr[0] = -12539616;
            return qo6.M0(2131749308, null);
        }
        if (z8cVar instanceof d9c) {
            numArr[0] = -15619394;
            return qo6.M0(2131749309, null);
        }
        if (z8cVar instanceof b9c) {
            numArr[0] = -6988581;
            return qo6.M0(2131749311, null);
        }
        if (z8cVar instanceof c9c) {
            numArr[0] = -4229632;
            return qo6.M0(2131749310, null);
        }
        if (!(z8cVar instanceof a9c)) {
            return "";
        }
        int i = ((a9c) z8cVar).permille;
        return i <= 0 ? "<0.1%" : fc.R0(i);
    }

    @Override // d01
    public final boolean A() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return false;
        }
        return this.f0;
    }

    public final TL_stars.TL_starGiftUnique A1() {
        TL_stars.StarGift q1 = q1();
        if (q1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) q1;
        }
        return null;
    }

    public final boolean A2() {
        if (!u98.p(A1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = qo6.M0(2131749784, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131749376, null);
        if (f1()) {
            alertDialog$Builder.j(qo6.M0(2131750312, null), new cbb(this, (byte) 2));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override // d01
    public final boolean B(MotionEvent motionEvent) {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    public final boolean B1(boolean z) {
        return (w1(z) == null && x1(z) == null) ? false : true;
    }

    public final boolean B2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!g19.B(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || u98.p(tL_starGiftUnique)) {
            return false;
        }
        c F = c.F(this.a);
        return c.b(tL_starGiftUnique.owner_address, F.A()) || F.D().c(tL_starGiftUnique.gift_address);
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        zc zcVar = new zc(this, (byte) 13);
        this.S2 = zcVar;
        return zcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, pg5 pg5Var) {
        fed fedVar;
        t4c t1 = t1();
        if (t1 == null) {
            if (pg5Var != null) {
                pg5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            kfd kfdVar = new kfd();
            kfdVar.keep_on_profile = this.B3;
            kfdVar.stargift = t1;
            kfdVar.tmp_password = bArr;
            fedVar = kfdVar;
        } else {
            fed fedVar2 = new fed();
            fedVar2.stargift = t1;
            fedVar2.tmp_password = bArr;
            fedVar = fedVar2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(fedVar, new tl1(this, pg5Var, twoStepVerificationActivity, z));
    }

    public final void C2(boolean z, df dfVar, f31 f31Var, Runnable runnable) {
        f31Var.d();
        mfe h = mfe.h(this.a);
        whc whcVar = h.y;
        if (whcVar != null && whcVar.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        whc whcVar2 = h.y;
        if (whcVar2 == null) {
            Z1(z, f31Var, runnable);
        } else {
            C1(whcVar2.tmp_password, null, z, new pg5(this, z, f31Var, runnable, dfVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D2(int i, boolean z, vc8 vc8Var) {
        int i2;
        ns5 ns5Var;
        sdb sdbVar;
        ValueAnimator valueAnimator = this.d3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d3 = null;
        }
        ceb cebVar = this.Z1;
        if (i != 1) {
            an.r(cebVar.t0);
        }
        if (!this.f3) {
            this.b3 = Float.valueOf(this.S1.b());
        }
        idb idbVar = this.c3;
        this.c3 = new idb(idbVar == null ? (byte) 0 : idbVar.b, i);
        zc zcVar = this.S2;
        int finalHeight = cebVar.getFinalHeight();
        int o1 = o1();
        if (this.c3.d(1)) {
            FrameLayout frameLayout = this.k2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                zcVar.H(finalHeight, o1 + i2);
                if (this.c3.b == 0 && (sdbVar = this.M2) != null) {
                    sdbVar.c();
                }
                idb idbVar2 = this.c3;
                mcb mcbVar = this.A2;
                mcb mcbVar2 = this.y2;
                mcb mcbVar3 = this.p2;
                mcb mcbVar4 = this.a2;
                if (z) {
                    idbVar2.c = 1.0f;
                    O1();
                    mcbVar4.setVisibility(i == 0 ? 0 : 8);
                    mcbVar3.setVisibility(i == 1 ? 0 : 8);
                    mcbVar2.setVisibility(i == 2 ? 0 : 8);
                    mcbVar.setVisibility(i != 3 ? 8 : 0);
                    F2();
                    if (vc8Var != null) {
                        vc8Var.run();
                    }
                } else {
                    mcbVar4.setVisibility(idbVar2.b(0) ? 0 : 8);
                    mcbVar3.setVisibility(this.c3.b(1) ? 0 : 8);
                    mcbVar2.setVisibility(this.c3.b(2) ? 0 : 8);
                    mcbVar.setVisibility(this.c3.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.d3 = ofFloat;
                    ofFloat.addUpdateListener(new fga(this, (byte) 16));
                    this.d3.addListener(new fcb(this, i, vc8Var));
                    this.d3.setInterpolator(d93.h);
                    this.d3.setDuration(320L);
                    this.d3.start();
                    idb idbVar3 = this.c3;
                    vg0[] vg0VarArr = cebVar.d;
                    byte b = idbVar3.a;
                    byte b2 = idbVar3.b;
                    if (b != b2) {
                        qj9 x = vg0VarArr[b].getImageReceiver().x();
                        qj9 x2 = vg0VarArr[b2].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                    }
                }
                ns5Var = this.C3;
                if (ns5Var == null) {
                    ns5Var.f(true);
                    this.C3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        zcVar.H(finalHeight, o1 + i2);
        if (this.c3.b == 0) {
            sdbVar.c();
        }
        idb idbVar22 = this.c3;
        mcb mcbVar5 = this.A2;
        mcb mcbVar22 = this.y2;
        mcb mcbVar32 = this.p2;
        mcb mcbVar42 = this.a2;
        if (z) {
        }
        ns5Var = this.C3;
        if (ns5Var == null) {
        }
    }

    @Override // e11
    public final int E0() {
        return an.M(12.0f);
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                return peer != null && dm3.n(peer) == mfe.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, A) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void E2(boolean z) {
        geb gebVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        kq7.g1().edit().putInt("statusgiftpage", 3).apply();
        boolean I1 = I1(this.a, A1());
        boolean z2 = !I1;
        boolean I12 = I1(this.a, A1());
        z71 z71Var = this.e2;
        if (I12) {
            kq7.w1(this.a).B5(p1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            gebVar = this;
        } else {
            long p1 = p1();
            if (p1 >= 0) {
                if (!mfe.h(this.a).p()) {
                    q51 P = j().P(R.raw.star_premium_2, an.S2(qo6.M0(2131750303, null), -1, 2, new mab(this, (byte) 7), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                kq7 w1 = kq7.w1(this.a);
                z71Var.setLoading(true);
                kq7.w1(this.a).I0().a(p1, new z8e((Object) this, (Object) w1, p1, (byte) 8));
                return;
            }
            gebVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = A1.id;
            kq7.w1(gebVar.a).B5(gebVar.p1(), tL_inputEmojiStatusCollectible, A1, null);
        }
        yf9 yf9Var = gebVar.Z1.M[1];
        if (I1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750305;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750302;
        }
        yf9Var.a(i, qo6.M0(i2, null), true);
        if (gebVar.x2) {
            gebVar.dismiss();
            return;
        }
        byte b = 15;
        vc8 vc8Var = new vc8(b, gebVar, z2);
        if (gebVar.c3.c(0)) {
            vc8Var.run();
        } else {
            gebVar.D2(0, true, vc8Var);
        }
        z71Var.i(qo6.M0(2131747396, null), !gebVar.f3, true);
        z71Var.g(null, !gebVar.f3);
        z71Var.setOnClickListener(new jab(gebVar, b));
    }

    @Override // e11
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
        lcb lcbVar = this.T1;
        lcbVar.setPosition(B1 ? 1 : 0);
        lcbVar.D(false);
        if (this.D2 == null || B1(true) || this.D2.e() >= this.D2.c()) {
            return;
        }
        this.D2.a();
    }

    public final boolean H1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!g19.B(tL_starGiftUnique) || !u98.p(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.g3 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || dm3.n(peer) != mfe.h(this.a).e()) {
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

    public final void K1(df dfVar, vh7 vh7Var) {
        dfVar.dismiss();
        this.J2 = true;
        l2(vh7Var, null);
        super.show();
    }

    public final void L1(df dfVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            dfVar.dismiss();
            this.L2 = true;
            n2(savedStarGift, null);
            super.show();
            return;
        }
        dfVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            q51 Q = x51.b0(T).Q(R.raw.error, 36, qo6.M0(2131748191, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void M1(long j) {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (this.e2.U || A1 == null || D1(this.a, A1) || H1(A1)) {
            return;
        }
        if (u98.p(A1) && !kq7.w1(this.a).r4.D0.f) {
            e T = LaunchActivity.T();
            dismiss();
            if (T != null) {
                T.presentFragment(new ild());
                return;
            }
            return;
        }
        if (u98.p(A1)) {
            if (this.G2 == null || !this.H2 || j == mfe.h(this.a).e()) {
                a1(A1, j, null, true, null);
                return;
            }
            g75 g75Var = new g75(getContext(), this.K0, A1, j);
            g75Var.E1 = new pq1((Object) this, (Object) g75Var, (Object) A1, j, (byte) 9);
            g75Var.show();
            return;
        }
        il ilVar = A1.resale_ton_only ? il.b : il.a;
        if (this.G2 == null || !this.H2 || j == mfe.h(this.a).e()) {
            this.e2.setLoading(true);
            sgb.u(this.a, ilVar).E(A1, j, null, true, new vab(this, null, ilVar, A1, j, null, true));
        } else {
            g75 g75Var2 = new g75(getContext(), this.K0, A1, j);
            g75Var2.E1 = new lr1(this, g75Var2, A1, j, ilVar, (byte) 2);
            g75Var2.show();
        }
    }

    public final void N1() {
        ecb ecbVar = this.a3;
        if (ecbVar != null && !ecbVar.L) {
            ecbVar.dismiss();
        }
        String u1 = u1();
        ecb ecbVar2 = new ecb(this, getContext(), u1, u1, this.K0);
        this.a3 = ecbVar2;
        ecbVar2.m2 = new c89(this, (byte) 18);
        ecbVar2.show();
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
        ocb ocbVar = this.Y1;
        qcb qcbVar = this.S1;
        this.a2.setAlpha(this.c3.a(0));
        this.p2.setAlpha(this.c3.a(1));
        this.y2.setAlpha(this.c3.a(2));
        this.A2.setAlpha(this.c3.a(3));
        FrameLayout frameLayout = this.i2;
        frameLayout.setAlpha(1.0f - this.c3.a(4));
        ceb cebVar = this.Z1;
        cebVar.d(this.c3);
        ImageView imageView = cebVar.V;
        if (this.c3.c(0) && (A1 = A1()) != null && !A1.crafted) {
            if (kq7.w1(this.a).r4.D0.f) {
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
            if (G1(this.a, dm3.n(A1.owner_id))) {
                vh7 vh7Var = this.E2;
                if (vh7Var != null) {
                    TLRPC.Message message = vh7Var.k;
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
                ocbVar.setAlpha(this.c3.a(0) * Utilities.l(an.B1(qcbVar.b() - ocbVar.getHeight(), 0.0f, an.M(32.0f))));
                qcbVar.c();
                qcbVar.invalidate();
                frameLayout.setVisibility(this.c3.c(4) ? 8 : 0);
                F2();
            }
        }
        int i = 8;
        imageView.setVisibility(i);
        ocbVar.setAlpha(this.c3.a(0) * Utilities.l(an.B1(qcbVar.b() - ocbVar.getHeight(), 0.0f, an.M(32.0f))));
        qcbVar.c();
        qcbVar.invalidate();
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
            x51.c0("NULL_ERROR");
            return;
        }
        byte b = 0;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new psc(), new kab(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                u98.v(getContext(), this.a, this.K0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                x51.e0(tL_error);
                return;
            } else {
                ayb.v(null, 2131750605, x51.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = qo6.M0(2131749766, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = ord.d5;
        qsd.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((qo6.a0 ? 5 : 3) | 48);
        textView.setText(an.X2(qo6.M0(2131749770, null)));
        linearLayout.addView(textView, tzg.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(qo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), qo6.a0 ? 0 : an.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        qsd.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((qo6.a0 ? 5 : 3) | 48);
        textView2.setText(an.X2(qo6.M0(2131749769, null)));
        if (qo6.a0) {
            linearLayout2.addView(textView2, tzg.o(-1, -2));
            linearLayout2.addView(imageView, tzg.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, tzg.o(-2, -2));
            linearLayout2.addView(textView2, tzg.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(qo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), qo6.a0 ? 0 : an.M(11.0f), 0);
        qsd.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        qsd.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((qo6.a0 ? 5 : 3) | 48);
        textView3.setText(an.X2(qo6.M0(2131749768, null)));
        if (qo6.a0) {
            linearLayout3.addView(textView3, tzg.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, tzg.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, tzg.o(-2, -2));
            linearLayout3.addView(textView3, tzg.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(qo6.M0(2131749765, null), new oga(this, (byte) 18));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            qsd.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            de9.p(textView4, (qo6.a0 ? i : 3) | 48, null, 2131749767);
            linearLayout.addView(textView4, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(qo6.M0(2131747396, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(dfVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // e11
    public final boolean Q0() {
        return false;
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!u98.B(A1)) {
            wib.r1(getContext(), this.a, A1, new bcb(this, A1, (byte) 2), this.K0);
        } else if (f1()) {
            V1();
        } else {
            u98.v(getContext(), this.a, this.K0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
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
        xwe xweVar = this.h3;
        if (xweVar != null) {
            i = ((e) xweVar.c).currentAccount;
            if (!uze.G(i, xweVar.a.slug)) {
                xwe xweVar2 = this.h3;
                uze uzeVar = xweVar2.c.s0;
                if (uzeVar == null || (nftitem = xweVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(uzeVar.T0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    x51 j3 = j();
                    krd krdVar = this.K0;
                    TL_stars.TL_starGiftUnique A1 = A1();
                    ArrayList arrayList2 = new ArrayList(kq7.w1(i2).r4.G0.f);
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
                            sgb v = sgb.v(i2, z);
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
                            spannableString.setSpan(new gcb(new boolean[1], i2, context, krdVar, j, str9, str6), 0, spannableString.length(), 33);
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
                        spannableString2.setSpan(new gcb(new boolean[1], i2, context, krdVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        A1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = qo6.V(null, null, 2131742549, objArr);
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
                        V = qo6.V(null, null, 2131742550, spannableStringBuilder, w50.g(1, arrayList3));
                    }
                    q51 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    u41 u41Var = M.e;
                    if (u41Var instanceof x41) {
                        TextView textView = ((x41) u41Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            xwe xweVar3 = this.h3;
            dismiss();
            Objects.requireNonNull(xweVar3);
            an.i3(new yja(xweVar3, (byte) 28), 250L);
        }
    }

    public final void S1() {
        if (mfe.h(this.a).p() && (I1(this.a, A1()) || this.Z2)) {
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
        long n = dm3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(qo6.a0(null, null, 2131749699, qz6.l(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131749701, null));
        if (!mfe.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            hr2 hr2Var = this.Y2;
            if (hr2Var == null) {
                hr2Var = new hr2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = hr2Var;
            }
            spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        z71 z71Var = this.e2;
        z71Var.i(spannableStringBuilder, true, true);
        z71Var.g(null, true);
        z71Var.setOnClickListener(new jab(this, (byte) 12));
        this.Z1.setWearPreview(kq7.w1(this.a).f2(n));
        D2(2, true, null);
    }

    public final void T1(boolean z) {
        int i;
        vh7 vh7Var = this.E2;
        int i2 = 0;
        if (vh7Var != null) {
            TLRPC.Message message = vh7Var.k;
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
            alertDialog$Builder.a.V = qo6.M0(2131749643, null);
            alertDialog$Builder.a.X = qo6.a0(null, null, 2131749644, qo6.x(i, true));
            w50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(A1.gift_address) && !kq7.w1(this.a).r4.z.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = qo6.M0(2131749658, null);
            alertDialog$Builder2.a.X = qo6.M0(2131749659, null);
            w50.v(null, 2131747396, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, A1.gift_id, A1.getDocument(), A1.title);
            if (c1()) {
                fdb fdbVar = this.Z1.Q;
                TL_stars.TL_starGiftUnique A12 = A1();
                if (A12 == null) {
                    fdbVar.getClass();
                } else {
                    while (true) {
                        ddb[] ddbVarArr = fdbVar.n;
                        if (i2 >= ddbVarArr.length) {
                            break;
                        }
                        ddb ddbVar = ddbVarArr[i2];
                        TL_stars.StarGift starGift = ddbVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            ddbVar.a(A12, true);
                            break;
                        }
                        i2++;
                    }
                    fdbVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new tab(this, b));
        if (this.X2 == null) {
            su9 su9Var = new su9(this.a, A1.gift_id);
            this.X2 = su9Var;
            su9Var.a();
        }
        this.Z1.Q.setOnAddGift(new bcb(this, A1, b));
        this.Z1.Q.setOnClose(new ybb(this, b));
        this.Z1.Q.setOnPendingTap(new ybb(this, (byte) 2));
        D2(4, true, null);
    }

    public final x51 U0() {
        uz0 uz0Var = this.c;
        q51.a(uz0Var, new kcb(this, uz0Var));
        return new x51(uz0Var, this.K0);
    }

    public final void U1(long j) {
        byte b = 0;
        if (j <= 0 || !zfe.c(kq7.w1(this.a).c2(j))) {
            new x85(getContext(), this.a, j, null, new pab(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, an.X2(qo6.a0(null, null, 2131743191, dm3.s(j)))).k(false);
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        byte b = 0;
        if (A1 == null || !A1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = qo6.M0(2131750142, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131749515, null);
            alertDialog$Builder.j(qo6.M0(2131750312, null), new cbb(this, b));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (f1()) {
            aa8 aa8Var = new aa8(this.a, this.K0, new wab(this, r5, A1, (byte) 1), getContext());
            aa8[] aa8VarArr = {aa8Var};
            il ilVar = il.b;
            long j = A1.getResellAmount(ilVar).b;
            aa8Var.t1 = true;
            aa8Var.u1 = j;
            aa8Var.q1.setText(qo6.M0(2131750142, null));
            if (j > 0) {
                String b2 = hl.j(j, ilVar).b();
                EditTextBoldCursor editTextBoldCursor = aa8Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                aa8Var.v1 = true;
                editTextBoldCursor.setText(b2);
                aa8Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            aa8Var.z0(aa8Var.r1);
            aa8VarArr[0].show();
        }
    }

    public final void W1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            aa8[] aa8VarArr = new aa8[1];
            aa8VarArr[0] = new aa8(this.a, this.K0, new wab(this, aa8VarArr, A1, (byte) 0), getContext());
            ft ftVar = kq7.w1(this.a).r4;
            aa8 aa8Var = aa8VarArr[0];
            boolean z = (A1 == null || !A1.onchain_sale) ? ftVar.t.f : A1.fixed_sale;
            aa8Var.w1 = z;
            if (!aa8Var.t1) {
                aa8Var.q1.setText(qo6.M0(z ? 2131749390 : 2131749377, null));
            }
            aa8Var.z0(aa8Var.r1);
            aa8VarArr[0].show();
        }
    }

    public final void X0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        sdb sdbVar;
        Runnable runnable;
        Runnable l69Var;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = qo6.M0(2131750267, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = qo6.M0(2131750260, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = qo6.M0(2131750268, null);
            c = 0;
        }
        if (this.N2 || ((sdbVar = this.M2) != null && sdbVar.o)) {
            xdb xdbVar = new xdb(getContext(), this.K0, new tab(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            wmd wmdVar = this.c2;
            tableRow.addView(new vmd(wmdVar, M0), layoutParams);
            tableRow.addView(new tmd(wmdVar, xdbVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            wmdVar.addView(tableRow);
            sdb sdbVar2 = this.M2;
            if (sdbVar2 != null) {
                if (c == 0) {
                    sdbVar2.d = xdbVar;
                }
                if (c == 1) {
                    sdbVar2.c = xdbVar;
                }
                if (c == 2) {
                    sdbVar2.b = xdbVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        v71[] v71VarArr = new v71[1];
        Integer[] numArr = new Integer[1];
        String y1 = y1(starGiftAttribute.rarity, numArr);
        boolean z = this.Q2 != null && (q1() instanceof TL_stars.TL_starGiftUnique);
        if (z) {
            l69Var = new tja((Object) this, (Object) starGiftAttribute, (byte) 29);
        } else {
            if (!(starGiftAttribute.rarity instanceof a9c)) {
                runnable = null;
                TableRow f = this.c2.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
                v71VarArr[0] = (v71) ((tmd) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof tmd) {
                    tmd tmdVar = (tmd) childAt;
                    if (tmdVar.getChildCount() > 0 && (tmdVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) tmdVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (w71 w71Var : (w71[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), w71.class)) {
                                w71Var.n = an.M(1.0f);
                                int u0 = ord.u0(ord.C6, this.K0);
                                Integer num = w71Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(u0);
                                    w71Var.f = num;
                                }
                                w71Var.h = num.intValue() == u0 ? 0.12f : 0.14f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new obb(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), an.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    ya1 ya1Var = new ya1(getContext(), ord.u0(ord.C6, this.K0));
                    ya1Var.setContentDescription(qo6.M0(2131749611, null));
                    ya1Var.setOnClickListener(new nta(f, (byte) 8));
                    m6h.b(ya1Var, 0.15f, 1.5f);
                    viewGroup.addView(ya1Var, tzg.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new jr3(runnable, (byte) 10));
                return;
            }
            l69Var = new l69((Object) this, (Object) zArr, (Object) starGiftAttribute, (Object) v71VarArr, (byte) 29);
        }
        runnable = l69Var;
        TableRow f2 = this.c2.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
        v71VarArr[0] = (v71) ((tmd) f2.getChildAt(1)).getChildAt(0);
        if (z) {
        }
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            krd krdVar = this.K0;
            z71 z71Var = this.e2;
            Objects.requireNonNull(z71Var);
            byte b = 8;
            gi7 gi7Var = new gi7(z71Var, b);
            x51 j = j();
            mab mabVar = new mab(this, b);
            HashMap hashMap = u98.a;
            if (A1 == null || TextUtils.isEmpty(A1.slug)) {
                return;
            }
            vcd vcdVar = new vcd();
            vcdVar.slug = A1.slug;
            u98.s(context, i, vcdVar, Boolean.valueOf(A1.fixed_sale), krdVar, gi7Var, j, new xg5(A1, context, i, krdVar, u98.j(A1), mabVar), null);
        }
    }

    public final void Y0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        krd krdVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView, i3, krdVar, mode);
        linearLayout.addView(imageView, tzg.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = ord.l5;
        qsd.X(textView, i4, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, tzg.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            qsd.s(imageView2, i4, this.K0, mode);
            linearLayout.addView(imageView2, tzg.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1(long j) {
        ns5 ns5Var = this.C3;
        if (ns5Var != null) {
            ns5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T == null || zfe.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == mfe.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void Z0(t4c t4cVar, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            sgb.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        x9c x9cVar = updates.update;
        if (x9cVar instanceof edc) {
            message = ((edc) x9cVar).message;
        } else {
            if (updates.updates != null) {
                for (int i = 0; i < updates.updates.size(); i++) {
                    x9c x9cVar2 = updates.updates.get(i);
                    if (x9cVar2 instanceof edc) {
                        message = ((edc) x9cVar2).message;
                        break;
                    }
                }
            }
            message = null;
        }
        if (message == null) {
            sgb.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift != null && (!(t4cVar instanceof w4c) ? !(!(t4cVar instanceof u4c) ? !(t4cVar instanceof v4c) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((v4c) t4cVar).slug) : savedStarGift.saved_id != ((u4c) t4cVar).saved_id) : savedStarGift.msg_id == ((w4c) t4cVar).msg_id)) {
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
                kgb kgbVar = this.D2;
                if (kgbVar != null) {
                    kgbVar.d();
                } else {
                    sgb.v(this.a, false).M(this.R1);
                }
                an.h3(runnable);
                return;
            }
        }
        if (this.D2 == null) {
            sgb.v(this.a, false).M(p1());
        }
        this.N2 = true;
        this.C2 = null;
        this.B2 = false;
        vh7 vh7Var = new vh7(this.a, message, false, false);
        vh7Var.Z5();
        l2(vh7Var, this.D2);
        this.s3 = null;
        this.N2 = false;
        an.h3(runnable);
    }

    public final void Z1(boolean z, f31 f31Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        vi viVar = new vi((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = viVar;
        twoStepVerificationActivity.d0 = r1();
        twoStepVerificationActivity.F0(new kta(this, runnable, f31Var, twoStepVerificationActivity));
    }

    public final void a1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, g75 g75Var) {
        x51 j2;
        kgb kgbVar = this.D2;
        if (g75Var != null) {
            uz0 uz0Var = g75Var.c;
            an.x1(uz0Var.findFocus());
            j2 = new x51(uz0Var, this.K0);
        } else {
            j2 = j();
        }
        byte b = 0;
        u98.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.K0, new zab(this, g75Var, b), j2, new abb(this, g75Var, b), new bbb(kgbVar, tL_starGiftUnique, b), null, null);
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
        ns5 ns5Var = this.C3;
        if (ns5Var != null) {
            ns5Var.f(true);
            this.C3 = null;
        }
        if (A2()) {
            return;
        }
        vh7 vh7Var = this.E2;
        if (vh7Var != null && (message3 = vh7Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    vh7 vh7Var2 = this.E2;
                    if (vh7Var2 != null && (message2 = vh7Var2.k) != null) {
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
                        int e = currentTime <= i2 ? 0 : de9.e(Math.max(0, i2 - currentTime), 86400.0f, 1);
                        z75 z75Var = new z75();
                        z75Var.a = qo6.M0(2131749780, null);
                        z75Var.c = true;
                        z75Var.d = e;
                        z75Var.e = new di(this, currentTime, i2, e, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        b85 b85Var = new b85(context2, i4, false, hm0.a(i4).b(), null, z75Var, this.K0);
                        b85[] b85VarArr = {b85Var};
                        b85Var.show();
                        return;
                    }
                }
                vh7 vh7Var3 = this.E2;
                if (vh7Var3 == null || (message = vh7Var3.k) == null) {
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
                        z75 z75Var2 = new z75();
                        z75Var2.a = qo6.M0(2131749780, null);
                        z75Var2.c = true;
                        z75Var2.d = e;
                        z75Var2.e = new di(this, currentTime2, i2, e, b85VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        b85 b85Var2 = new b85(context22, i42, false, hm0.a(i42).b(), null, z75Var2, this.K0);
                        b85[] b85VarArr2 = {b85Var2};
                        b85Var2.show();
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
        vh7 vh7Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (vh7Var != null) {
            TLRPC.MessageAction messageAction = vh7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!vh7Var.a4() || ((vh7.E0(this.E2.k) > mfe.h(this.a).e() ? 1 : (vh7.E0(this.E2.k) == mfe.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && G1(this.a, dm3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) kq7.w1(this.a).r4.M3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                int g = ((int) kq7.w1(this.a).r4.M3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
    public final void b2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, qhe qheVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder X2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
            str = zfe.l(b2);
            chat = b2;
        } else {
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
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
        linearLayout.addView(new hdb(getContext(), A1, chat), tzg.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        qsd.X(textView, ord.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            X2 = spannableStringBuilder;
        } else {
            X2 = an.X2(j2 > 0 ? qo6.K("Gift2TransferPriceText", (int) j2, ',', r1(), dm3.s(j)) : qo6.a0(null, null, 2131749779, r1(), str));
        }
        textView.setText(X2);
        linearLayout.addView(textView, tzg.t(-1, -2, 48, 24, 4, 24, 4));
        wmd wmdVar = new wmd(getContext(), this.K0);
        W0(wmdVar, sgb.i(A1.attributes, TL_stars.starGiftAttributeModel.class));
        W0(wmdVar, sgb.i(A1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        W0(wmdVar, sgb.i(A1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(A1.slug) && (A1.flags & 256) != 0) {
            vk0.h();
            wmdVar.g(qo6.M0(2131749251, null), w50.i("~", vk0.f(A1.value_currency, vk0.h().g(A1.value_currency), A1.value_amount, true)), null, null);
        }
        linearLayout.addView(wmdVar, tzg.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? wib.b1(qo6.a0(null, null, 2131749786, Integer.valueOf((int) j2))) : qo6.M0(2131749787, null), new s92(qheVar, (byte) 3));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        df dfVar = alertDialog$Builder.a;
        dfVar.Y0 = z;
        dfVar.show();
    }

    public final boolean c1() {
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || A1.crafted || u98.p(A1)) {
            return false;
        }
        if (kq7.w1(this.a).r4.D0.f) {
            TL_wallet.nftItem I2 = I2();
            c[] cVarArr = c.U;
            if (I2 != null) {
                TL_stars.StarGift starGift = I2.gift;
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                    return true;
                }
            }
        }
        if (!G1(this.a, dm3.n(A1.owner_id))) {
            return false;
        }
        vh7 vh7Var = this.E2;
        if (vh7Var != null) {
            TLRPC.Message message = vh7Var.k;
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

    public final void c2(long j, qhe qheVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            vh7 vh7Var = this.E2;
            if (vh7Var == null || (message = vh7Var.k) == null) {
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
        b2(j, j2, null, true, qheVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d1() {
        if (this.g3 == null && t1() != null) {
            vh7 vh7Var = this.E2;
            if (vh7Var != null) {
                TLRPC.Message message = vh7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean a4 = vh7Var.a4();
                            boolean z = vh7.E0(this.E2.k) == mfe.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return G1(this.a, dm3.n(peer));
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
        t4c t1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        ns5 ns5Var = this.C3;
        if (ns5Var != null) {
            ns5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 != null || (t1 = t1()) == null) {
            return;
        }
        vh7 vh7Var = this.E2;
        long j4 = this.R1;
        if (vh7Var != null) {
            TLRPC.MessageAction messageAction = vh7Var.k.action;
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
            z4 = tL_messageActionStarGift.prepaid_upgrade ? dm3.n(tL_messageActionStarGift.from_id) != this.E2.d1() : tL_messageActionStarGift.upgrade_separate;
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
            textView.setText(qo6.M0(z3 ? 2131750278 : 2131750279, null));
        } else if (z2) {
            textView.setText(qo6.M0(2131750276, null));
        } else {
            textView.setText(qo6.M0(2131750277, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        wk2 wk2Var = this.t2;
        wk2Var.a(z5, false);
        if (this.s3 == null) {
            sgb.v(this.a, false).H(j2, new pab(this, (byte) 2));
        } else if (j3 > j || this.w3 != null) {
            e2();
            return;
        }
        if (j3 > j || this.w3 != null) {
            return;
        }
        this.v3 = true;
        sdd sddVar = new sdd();
        if (TextUtils.isEmpty(str)) {
            TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = wk2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = t1;
            sddVar.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = kq7.w1(this.a).n1(j4);
            sddVar.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = nz0.u(this.K0, false);
        if (u != null) {
            l2c l2cVar = new l2c();
            sddVar.theme_params = l2cVar;
            l2cVar.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(sddVar, new dcb(this, (byte) 0));
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.M3;
        ceb cebVar = this.Z1;
        if (i != i3) {
            if (i == e38.i4) {
                cebVar.setInWallet(this.j3 == null && this.g3 == null && B2(A1()));
                return;
            }
            return;
        }
        if (this.D2 == ((jgb) objArr[1])) {
            fdb fdbVar = cebVar.Q;
            if (fdbVar == null || !fdbVar.m0) {
                G2();
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        su9 su9Var = this.X2;
        if (su9Var != null) {
            su9Var.b();
            this.X2 = null;
        }
        q51.h(this.c);
        sdb sdbVar = this.M2;
        if (sdbVar != null) {
            sdbVar.a();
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
            boolean z = (this.g3 == null && !E1(A1()) && ((A1 = A1()) == null || (peer = A1.host_id) == null || dm3.n(peer) != mfe.h(this.a).e())) ? false : true;
            HashMap hashMap = b98.a;
            if (A12 != null && !TextUtils.isEmpty(A12.gift_address) && !TextUtils.isEmpty(A12.owner_address) && !TextUtils.isEmpty(A12.slug) && !z && A12.offer_min_amount > 0 && (((arrayList = A12.resell_amount) == null || arrayList.isEmpty()) && kq7.w1(i).r4.D0.f)) {
                long n = dm3.n(A12.owner_id);
                if ((n == 0 || n != mfe.h(i).e()) && (TextUtils.isEmpty(A12.owner_address) || (A = c.F(i).A()) == null || !c.b(A12.owner_address, A))) {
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
        g9c g9cVar;
        vh7 vh7Var = this.E2;
        if (vh7Var != null) {
            TLRPC.MessageAction messageAction = vh7Var.k.action;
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
                sdb sdbVar = this.M2;
                ceb cebVar = this.Z1;
                if (sdbVar == null) {
                    sdbVar = new sdb(cebVar);
                    this.M2 = sdbVar;
                }
                ArrayList arrayList = this.s3;
                ceb cebVar2 = sdbVar.a;
                ArrayList arrayList2 = sdbVar.g;
                ArrayList arrayList3 = sdbVar.f;
                ArrayList arrayList4 = sdbVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((qdb) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = sgb.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    qdb qdbVar = new qdb(cebVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (cebVar2.isAttachedToWindow() && qdbVar.c) {
                        qdbVar.d.H();
                    }
                    arrayList4.add(qdbVar);
                }
                ArrayList j4 = sgb.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new pdb((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = sgb.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new rdb((TL_stars.starGiftAttributePattern) obj4));
                }
                cebVar.setPreviewingAttributes(this.s3);
                long j6 = this.R1;
                if (z) {
                    z2 = true;
                    cebVar.i(1, qo6.M0(2131749939, null), qo6.a0(null, null, 2131749940, dm3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    cebVar.i(1, qo6.M0(2131749717, null), qo6.M0(2131749718, null), null);
                }
                z71 z71Var = this.e2;
                z71Var.setFilled(z2);
                z71Var.g(null, z2);
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.u3 != null) {
                        for (int i7 = 0; i7 < this.u3.size(); i7++) {
                            g9cVar = (g9c) this.u3.get(i7);
                            if (g9cVar.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    g9cVar = null;
                    ArrayList arrayList5 = this.t3;
                    FrameLayout frameLayout = this.k2;
                    if (arrayList5 == null || g9cVar == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.j2.setText(an.J2(an.S2("**" + qo6.M0(2131749736, null) + "**", -1, 0, new mab(this, (byte) 4), null), false, an.M(0.6666667f), an.M(0.66f)));
                    }
                    F2();
                    hr2[] hr2VarArr = this.x3;
                    if (z) {
                        z71Var.i(wib.c1(qo6.a0(null, null, 2131749944, Long.valueOf(j2)), 1.13f, hr2VarArr), true, true);
                    } else {
                        z71Var.i(wib.c1(qo6.a0(null, null, 2131749743, Long.valueOf(j2)), 1.13f, hr2VarArr), true, true);
                    }
                } else {
                    z71Var.i(qo6.M0(2131751740, null), true, true);
                }
                z71Var.setOnClickListener(new jab(this, (byte) 14));
                View view = this.r2;
                ec[] ecVarArr = this.q2;
                LinearLayout linearLayout = this.s2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    ec ecVar = ecVarArr[0];
                    String M03 = qo6.M0(2131749731, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = qo6.a0(null, null, 2131749943, dm3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = qo6.M0(2131749733, null);
                    }
                    ecVar.a(R.drawable.menu_feature_unique, M03, M0);
                    ec ecVar2 = ecVarArr[i];
                    String M04 = qo6.M0(2131749728, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = dm3.r(this.a, j6);
                        M02 = qo6.a0(null, null, 2131749942, objArr);
                    } else {
                        M02 = qo6.M0(2131749730, null);
                    }
                    ecVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ecVarArr[b].a(R.drawable.menu_feature_tradable, qo6.M0(2131749725, null), z ? qo6.a0(null, null, 2131749941, dm3.r(this.a, j6)) : qo6.M0(2131749727, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ecVarArr[0].a(R.drawable.menu_feature_unique, qo6.M0(2131749731, null), qo6.M0(2131749234, null));
                    ecVarArr[1].a(R.drawable.menu_feature_tradable, qo6.M0(2131749725, null), qo6.M0(2131749232, null));
                    ecVarArr[2].a(R.drawable.menu_wear, qo6.M0(2131749229, null), qo6.M0(2131749230, null));
                }
                an.h3(new oab(this, j2, b));
            }
        }
    }

    public final boolean f1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || TextUtils.isEmpty(A1.slug)) {
            return false;
        }
        if (this.g3 == null && !H1(A1) && !E1(A1) && (!u98.B(A1) || !F1(this.a, dm3.n(A1.owner_id)))) {
            return false;
        }
        ft ftVar = kq7.w1(this.a).r4;
        if (ftVar.D0.f) {
            return ftVar.s.f || ftVar.t.f || H1(A1);
        }
        return false;
    }

    public final void f2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A2() || I2() == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        z75 z75Var = new z75();
        z75Var.a = qo6.M0(2131749780, null);
        z75Var.b = true;
        z75Var.e = new zbb(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        b85 b85Var = new b85(context, i, false, hm0.a(i).b(), null, z75Var, this.K0);
        b85[] b85VarArr = {b85Var};
        b85Var.show();
    }

    public final boolean g1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        return (!this.g2 || !this.H2 || this.G2 == null || A1 == null || A1.resell_amount == null || z1() != mfe.h(this.a).e() || D1(this.a, A1) || H1(A1)) ? false : true;
    }

    public final void g2(ArrayList arrayList, int i, mn7 mn7Var) {
        if (i >= arrayList.size()) {
            return;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i);
        kt2 kt2Var = new kt2((d01) this, (Object) arrayList, i, (Object) mn7Var, (byte) 8);
        mn7 mn7Var2 = new mn7((Object) this, (Object) tL_starGiftUnique, (Object) mn7Var, (byte) 14);
        int i2 = this.a;
        c F = c.F(i2);
        long e = mfe.h(i2).e();
        jbb jbbVar = new jbb((Object) kt2Var, (Object) mn7Var2, (byte) 4);
        idd iddVar = new idd();
        iddVar.peer = kq7.w1(i2).n1(e);
        iddVar.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(iddVar, new oc((byte) 0), new ng5(this, jbbVar, F, i2, e, tL_starGiftUnique, kt2Var, mn7Var2));
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = qo6.M0(2131750144, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131750145, null);
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            alertDialog$Builder.j(qo6.M0(2131747370, null), new acb(this, A1, (byte) 1));
        }
        g19.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void i1(long j, qoc qocVar, long j2, f31 f31Var, b85 b85Var) {
        TL_wallet.nftItem I2 = I2();
        TL_stars.TL_starGiftUnique A1 = A1();
        if (I2 == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.g3 != null;
        String r1 = r1();
        f31Var.d();
        ebb ebbVar = new ebb(this, j2, f31Var, j, A1, I2, b85Var, z, r1);
        if (qocVar != null) {
            ebbVar.a(qocVar);
            return;
        }
        idd iddVar = new idd();
        iddVar.peer = kq7.w1(this.a).n1(j);
        iddVar.slug = A1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(iddVar, new oc(b), new ex0((Object) this, (Object) f31Var, (Object) b85Var, (Object) ebbVar, (byte) 15));
    }

    public final SpannableStringBuilder i2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = dm3.q(kq7.w1(this.a).f2(dm3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return an.S2(qo6.a0(null, null, 2131749920, w50.i("@", q)), -1, 0, new fbb(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    @Override // d01, si0
    public x51 j() {
        return new x51(this.m2, this.K0);
    }

    public final void j1(long j, qhe qheVar) {
        TLRPC.Message message;
        long n;
        long j2;
        t4c t1 = t1();
        if (t1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                vh7 vh7Var = this.E2;
                if (vh7Var == null || (message = vh7Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = dm3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.R1;
            }
            long j3 = n;
            if (j2 <= 0) {
                efd efdVar = new efd();
                efdVar.stargift = t1;
                efdVar.to_id = kq7.w1(this.a).n1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(efdVar, new u27(this, qheVar, j, j3, (byte) 2));
                return;
            }
            sgb v = sgb.v(this.a, false);
            if (!v.e) {
                v.o(new ni9((Object) this, (Object) v, j, (Object) qheVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = t1;
            tL_inputInvoiceStarGiftTransfer.to_id = kq7.w1(this.a).n1(j);
            sdd sddVar = new sdd();
            sddVar.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = nz0.u(this.K0, false);
            if (u != null) {
                l2c l2cVar = new l2c();
                sddVar.theme_params = l2cVar;
                l2cVar.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(sddVar, new fm5(this, tL_inputInvoiceStarGiftTransfer, j, j3, qheVar));
        }
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return i2(starGift.released_by);
    }

    public final void k1() {
        t4c t1;
        long j;
        z71 z71Var = this.e2;
        if (z71Var.U || (t1 = t1()) == null) {
            return;
        }
        vh7 vh7Var = this.E2;
        String str = null;
        long j2 = 0;
        if (vh7Var != null) {
            TLRPC.MessageAction messageAction = vh7Var.k.action;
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
            z71Var.setLoading(true);
            wk2 wk2Var = this.t2;
            if (j > 0) {
                ifd ifdVar = new ifd();
                ifdVar.keep_original_details = wk2Var.a.q;
                ifdVar.stargift = t1;
                ConnectionsManager.getInstance(this.a).sendRequest(ifdVar, new x3b(this, t1, (byte) 4));
                return;
            }
            int i = 0;
            sgb v = sgb.v(this.a, false);
            if (!v.e) {
                v.o(new jbb((Object) this, (Object) v, (byte) 2));
                return;
            }
            bfd bfdVar = new bfd();
            bfdVar.form_id = this.w3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = wk2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = t1;
                bfdVar.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = kq7.w1(this.a).n1(this.R1);
                bfdVar.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<u5c> arrayList = this.w3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                u5c u5cVar = arrayList.get(i);
                i++;
                j2 += u5cVar.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(bfdVar, new wv0((Object) this, (Object) str, (Object) t1, j2, (byte) 6));
        }
    }

    @Override // d01
    public final void l0() {
        ns5 ns5Var = this.C3;
        if (ns5Var != null) {
            ns5Var.f(true);
            this.C3 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:323:0x0360, code lost:
    
        if (G1(r53.a, dm3.n(r3)) != false) goto L159;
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
        r2 = qo6.a0(null, null, 2131750043, r35);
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
    
        r2 = qo6.a0(null, null, 2131750021, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x03e4, code lost:
    
        if (r23 == false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x03e6, code lost:
    
        r2 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x03eb, code lost:
    
        r2 = qo6.K(r2, (int) r10, ',', r35);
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
    
        r2 = qo6.H(',', r2, (int) r10);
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
    /* JADX WARN: Type inference failed for: r14v5, types: [hr2[], v71[], vmd[]] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l2(vh7 vh7Var, kgb kgbVar) {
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
        wmd wmdVar;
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
        sdb sdbVar;
        boolean z14;
        String str5;
        String str6;
        boolean z15;
        float f;
        String M05;
        pj6 pj6Var;
        int i7;
        int i8;
        TLObject f2;
        boolean z16;
        boolean z17;
        sdb sdbVar2;
        t4c t1;
        if (vh7Var == null || vh7Var.k == null) {
            return;
        }
        boolean z18 = false;
        this.B2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities3 = null;
        this.C2 = null;
        this.E2 = vh7Var;
        this.D2 = kgbVar;
        this.Y1.set(vh7Var);
        long e = mfe.h(this.a).e();
        boolean z19 = vh7.E0(vh7Var.k) == e;
        TLRPC.MessageAction messageAction = vh7Var.k.action;
        boolean z20 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        ceb cebVar = this.Z1;
        z71 z71Var = this.e2;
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
                        kq7 w1 = kq7.w1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        f2 = w1.f2(peer4 != null ? dm3.n(peer4) : vh7Var.d1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z21 = tL_messageActionStarGiftUnique.refunded;
                    o2(tL_starGiftUnique, z21, f2, tL_messageActionStarGiftUnique.message);
                    z12 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift4 = tL_messageActionStarGiftUnique.gift;
                    boolean z22 = (tL_messageActionStarGiftUnique.upgrade ^ true) == vh7Var.a4();
                    if (vh7.E0(vh7Var.k) == e) {
                        z22 = false;
                    }
                    if (!this.K2 && !this.L2 && this.E2 != null && (t1 = t1()) != null) {
                        this.K2 = true;
                        sgb.v(this.a, false).J(t1, new pab(this, b));
                    }
                    if (this.N2 || (sdbVar2 = this.M2) == null || !sdbVar2.o || (r5 = sdbVar2.l) == null) {
                        z16 = z22;
                        z17 = z21;
                    } else {
                        z16 = z22;
                        if (starGift4 != null) {
                            z17 = z21;
                        } else {
                            z17 = z21;
                        }
                        sdbVar2.a();
                        this.M2 = null;
                        cebVar.b.setAlpha(1.0f);
                        cebVar.c.setAlpha(0.0f);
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
                        z71Var.setFilled(z9);
                        z71Var.i(qo6.M0(2131749660, str3), false, z9);
                        z71Var.setOnClickListener(new jab(this, (byte) 21));
                    }
                    if (starGift2 != null) {
                        str5 = null;
                        str6 = null;
                    } else {
                        str5 = starGift2.owner_address;
                        str6 = starGift2.gift_address;
                    }
                    z15 = starGift2 == null && starGift2.host_id != null;
                    pj6 pj6Var2 = this.b2;
                    if (z11) {
                        f = 0.66f;
                        if (z15 && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                            pj6Var2.setVisibility(0);
                            pj6Var2.setText(an.J2(an.S2(qo6.M0(2131750059, null), -1, 0, new fbb(this, str6, (byte) 2), null), true, an.M(2.6666667f), an.M(0.66f)));
                            qsd.X(pj6Var2, ord.k5, this.K0);
                        } else if (TextUtils.isEmpty(str5) && TextUtils.isEmpty(str6) && z18 && !z14) {
                            pj6Var2.setVisibility(0);
                            if (z13) {
                                M05 = qo6.a0(null, null, (tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) ? 2131749965 : 2131749964, dm3.s(vh7.E0(vh7Var.k)));
                            } else {
                                M05 = qo6.M0((tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) ? 2131750058 : 2131750057, null);
                            }
                            pj6Var2.setText(M05);
                            qsd.X(pj6Var2, ord.k5, this.K0);
                        } else {
                            pj6Var2.setVisibility(8);
                        }
                    } else {
                        f = 0.66f;
                        pj6Var2.setVisibility(0);
                        pj6Var2.setText(qo6.M0(2131749922, null));
                        qsd.X(pj6Var2, ord.k7, this.K0);
                    }
                    pj6Var = this.d2;
                    if (z15 && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                        pj6Var.setVisibility(0);
                        pj6Var.setText(an.J2(an.S2(qo6.M0(2131750059, null), -1, 0, new fbb(this, str6, (byte) 3), null), true, an.M(2.6666667f), an.M(f)));
                    } else if (z3 && !z11 && starGift2 != null && F1(this.a, p1()) && peer3 == null) {
                        pj6Var.setVisibility(0);
                        byte b2 = 12;
                        if (p1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z12) {
                                i7 = 0;
                                i8 = 2131749932;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i7 = 0;
                                spannableStringBuilder.setSpan(new hr2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i8 = 2131749935;
                            }
                            spannableStringBuilder.append((CharSequence) an.S2(qo6.M0(i8, null), -1, i7, new mab(this, b2), null));
                            pj6Var.setText(an.J2(spannableStringBuilder, true, an.M(2.6666667f), an.M(f)));
                        } else {
                            pj6Var.setText(an.J2(an.S2(qo6.M0(z12 ? 2131750131 : 2131750132, null), -1, 0, new mab(this, b2), null), true, an.M(2.6666667f), an.M(f)));
                        }
                    } else {
                        pj6Var.setVisibility(8);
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
        if (!this.N2 && (sdbVar = this.M2) != null && sdbVar.o && sdbVar.l != null) {
            sdbVar.a();
            this.M2 = null;
            cebVar.b.setVisibility(0);
            cebVar.c.setVisibility(4);
        }
        boolean a4 = z19 ? false : vh7Var.a4();
        TLRPC.Message message = vh7Var.k;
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
        String s = dm3.s(j5);
        boolean z30 = z19;
        boolean z31 = z6;
        boolean v = zfe.v(kq7.w1(this.a).b2(Long.valueOf(j5)));
        boolean z32 = peer != null && dm3.n(peer) < 0;
        boolean I1 = I1(this.a, A1());
        u1();
        cebVar.f(starGift, false, false, I1);
        cebVar.setShowOptions(d1());
        if (z30) {
            if (i == 0 || starGift.title == null) {
                z7 = a4;
                tL_textWithEntities2 = tL_textWithEntities;
                str4 = null;
                M04 = qo6.M0(2131749806, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = a4;
                sb.append(starGift.title);
                sb.append(" #");
                tL_textWithEntities2 = tL_textWithEntities;
                M04 = qz6.l(i, ',', sb);
                str4 = null;
            }
            this.U2 = M04;
            CharSequence charSequence4 = str4;
            if (!z) {
                if (z4) {
                    charSequence4 = an.X2(qo6.M0(2131749863, str4));
                } else if (j > 0) {
                    charSequence4 = an.X2(qo6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = an.X2(qo6.M0(2131749870, null));
                }
            }
            cebVar.i(0, M04, charSequence4, j2(starGift));
        } else {
            z7 = a4;
            tL_textWithEntities2 = tL_textWithEntities;
            if (!z32 || this.B2) {
                if ((z7 || z4) && j2 > 0) {
                    String str7 = null;
                    String M06 = qo6.M0(z7 ? 2131749803 : 2131749807, null);
                    this.U2 = M06;
                    if (z) {
                        starGift2 = starGift;
                    } else if (z7) {
                        starGift2 = starGift;
                        i2 = 0;
                        str7 = qo6.a0(null, null, 2131750027, s);
                        cebVar.i(i2, M06, str7, j2(starGift2));
                    } else {
                        starGift2 = starGift;
                        str7 = qo6.M0(2131750026, null);
                    }
                    i2 = 0;
                    cebVar.i(i2, M06, str7, j2(starGift2));
                } else {
                    starGift2 = starGift;
                    if (i == 0 || starGift2.title == null) {
                        M0 = qo6.M0(z7 ? 2131749803 : 2131749807, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift2.title);
                        sb2.append(" #");
                        M0 = qz6.l(i, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z) {
                        concat = null;
                        i3 = 0;
                    } else {
                        if (!v && t1() != null) {
                            vh7 vh7Var2 = this.E2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (vh7Var2 != null) {
                                TLRPC.MessageAction messageAction3 = vh7Var2.k.action;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z33 = tL_messageActionStarGift2.peer != null;
                                    vh7Var2.a4();
                                    vh7.E0(this.E2.k);
                                    mfe.h(this.a).e();
                                    boolean z34 = z33;
                                    int g = ((int) kq7.w1(this.a).r4.M3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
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
                                    int g2 = ((int) kq7.w1(this.a).r4.M3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
                            SpannableStringBuilder X2 = an.X2(M02);
                            if (v && b1()) {
                                z8 = true;
                                charSequence = an.I2(an.U2(qo6.M0(2131749988, str2).replace(' ', (char) 160), new mab(this, (byte) 10)), true);
                            } else {
                                z8 = true;
                                charSequence = "";
                            }
                            boolean z35 = z8;
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            i3 = 0;
                            charSequenceArr[0] = X2;
                            charSequenceArr[z35 ? 1 : 0] = " ";
                            charSequenceArr[2] = charSequence;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        if (z7) {
                            str2 = null;
                            M02 = qo6.a0(null, null, (!z4 || j2 <= 0) ? 2131750044 : 2131750043, s);
                        } else {
                            str2 = null;
                            M02 = qo6.M0(!z31 ? z32 ? 2131750051 : 2131750056 : z32 ? 2131750050 : 2131750055, null);
                        }
                        SpannableStringBuilder X22 = an.X2(M02);
                        if (v) {
                        }
                        z8 = true;
                        charSequence = "";
                        boolean z352 = z8;
                        CharSequence[] charSequenceArr2 = new CharSequence[3];
                        i3 = 0;
                        charSequenceArr2[0] = X22;
                        charSequenceArr2[z352 ? 1 : 0] = " ";
                        charSequenceArr2[2] = charSequence;
                        concat = TextUtils.concat(charSequenceArr2);
                    }
                    cebVar.i(i3, M0, concat, j2(starGift2));
                }
                wmdVar = this.c2;
                wmdVar.removeAllViews();
                long n = peer2 == null ? dm3.n(peer2) : z7 ? e : j5;
                if (peer == null) {
                    j5 = dm3.n(peer);
                } else if (!z7) {
                    j5 = e;
                }
                TLRPC.User b22 = kq7.w1(this.a).b2(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = dm3.n(peer3);
                    this.c2.n(qo6.M0(2131749802, null), this.a, n2, new oab(this, n2, (byte) 5), null, z32 ? null : new oab(this, n2, (byte) 6));
                    j3 = j;
                } else {
                    if (n != e || z5 || z32) {
                        j3 = j;
                        this.c2.n(qo6.M0(2131750071, null), this.a, n, new oab(this, n, (byte) 7), (n == e || n == 2666000 || zfe.z(b22) || v || z32) ? null : qo6.M0(2131750162, null), z32 ? null : new oab(this, n, (byte) 8));
                    } else {
                        j3 = j;
                    }
                    if (j5 != e || z32) {
                        this.c2.n(qo6.M0(2131749802, null), this.a, j5, new oab(this, j5, (byte) 9), null, z32 ? null : new oab(this, j5, (byte) 10));
                    }
                }
                wmdVar.h(i9, qo6.M0(2131744413, null));
                if (starGift2.stars > 0) {
                    String M07 = qo6.M0(2131749713, null);
                    String concat2 = "⭐️ ".concat(qo6.E(starGift2.stars + j2, ','));
                    if (!b1() || z) {
                        r14 = 0;
                        charSequence3 = "";
                    } else {
                        r14 = 0;
                        charSequence3 = w71.b(qo6.H(',', "Gift2ButtonSell", (int) j3), new mab(this, (byte) 14), this.K0, null);
                    }
                    wmdVar.g(M07, wib.j1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r14), r14, r14);
                }
                if (starGift2.limited && !z) {
                    wib.K0(wmdVar, this.a, starGift2, this.K0);
                }
                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text) && !z) {
                    wmdVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
                }
                if (z7 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    hr2 hr2Var = this.e3;
                    if (hr2Var == null) {
                        i6 = 0;
                        hr2Var = new hr2(0, new deb(z71Var, ord.u0(ord.xi, this.K0)));
                        this.e3 = hr2Var;
                    } else {
                        i6 = 0;
                    }
                    spannableStringBuilder2.setSpan(hr2Var, i6, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M03 = qo6.M0(2131749741, null);
                    } else {
                        charSequence2 = null;
                        M03 = qo6.M0(2131749740, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M03);
                    z71Var.setFilled(true);
                    z71Var.i(spannableStringBuilder2, !this.f3, true);
                    z71Var.g(charSequence2, !this.f3);
                    z71Var.setOnClickListener(new jab(this, (byte) 22));
                } else {
                    if (this.o2 || this.T1 == null || this.D2 == null || v1() < 0 || this.D2.b(v1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str3 = null;
                            z9 = true;
                            z71Var.setFilled(true);
                            z71Var.i(qo6.M0(2131747396, null), !this.f3, true);
                            z71Var.g(null, !this.f3);
                            z71Var.setOnClickListener(new jab(this, (byte) 19));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            hr2 hr2Var2 = this.e3;
                            if (hr2Var2 == null) {
                                i5 = 0;
                                hr2Var2 = new hr2(0, new deb(z71Var, ord.u0(ord.xi, this.K0)));
                                this.e3 = hr2Var2;
                            } else {
                                i5 = 0;
                            }
                            z9 = true;
                            spannableStringBuilder3.setSpan(hr2Var2, i5, 1, 33);
                            str3 = null;
                            spannableStringBuilder3.append((CharSequence) qo6.M0(2131750069, null));
                            z71Var.setFilled(true);
                            z71Var.i(spannableStringBuilder3, !this.f3, true);
                            z71Var.g(null, !this.f3);
                            z71Var.setOnClickListener(new jab(this, (byte) 18));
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
                        pj6 pj6Var22 = this.b2;
                        if (z11) {
                        }
                        pj6Var = this.d2;
                        if (z15) {
                        }
                        if (z3) {
                        }
                        pj6Var.setVisibility(8);
                        if (this.f3) {
                        }
                        this.n1.setTitle(this.U2);
                        G2();
                    }
                    z71Var.setFilled(false);
                    int b4 = this.D2.b(v1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) qo6.M0(2131749721, null));
                    Object obj = this.D2.get(b4);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                        z10 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z10 = true;
                        spannableStringBuilder4.setSpan(new ao(document, z71Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    z71Var.i(spannableStringBuilder4, this.f3 ^ z10, z10);
                    z71Var.g(null, this.f3 ^ z10);
                    z71Var.setOnClickListener(new lab(this, b4, b3));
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
                pj6 pj6Var222 = this.b2;
                if (z11) {
                }
                pj6Var = this.d2;
                if (z15) {
                }
                if (z3) {
                }
                pj6Var.setVisibility(8);
                if (this.f3) {
                }
                this.n1.setTitle(this.U2);
                G2();
            }
            cebVar.i(0, qo6.M0(2131749808, null), null, j2(starGift));
        }
        starGift2 = starGift;
        wmdVar = this.c2;
        wmdVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User b222 = kq7.w1(this.a).b2(Long.valueOf(n));
        if (peer3 == null) {
        }
        wmdVar.h(i9, qo6.M0(2131744413, null));
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            wib.K0(wmdVar, this.a, starGift2, this.K0);
        }
        if (tL_textWithEntities2 != null) {
            wmdVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
        }
        if (z7) {
        }
        if (this.o2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str3 = null;
        z9 = true;
        z71Var.setFilled(true);
        z71Var.i(qo6.M0(2131747396, null), !this.f3, true);
        z71Var.g(null, !this.f3);
        z71Var.setOnClickListener(new jab(this, (byte) 19));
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
        pj6 pj6Var2222 = this.b2;
        if (z11) {
        }
        pj6Var = this.d2;
        if (z15) {
        }
        if (z3) {
        }
        pj6Var.setVisibility(8);
        if (this.f3) {
        }
        this.n1.setTitle(this.U2);
        G2();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            G(ord.b5);
            ceb cebVar = this.Z1;
            if (cebVar != null) {
                cebVar.l();
            }
            hr2 hr2Var = this.e3;
            if (hr2Var != null) {
                Drawable drawable = hr2Var.c;
                if (drawable instanceof deb) {
                    ((deb) drawable).d.setColor(ord.u0(ord.xi, this.K0));
                    z71 z71Var = this.e2;
                    if (z71Var != null) {
                        z71Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void m2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, kgb kgbVar) {
        float f;
        sdb sdbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.F2 = str;
        this.G2 = tL_starGiftUnique;
        this.D2 = kgbVar;
        byte b = 1;
        byte b2 = 0;
        this.H2 = (this.j3 != null || tL_starGiftUnique.resell_amount == null || F1(this.a, dm3.n(tL_starGiftUnique.owner_id)) || D1(this.a, tL_starGiftUnique) || H1(tL_starGiftUnique)) ? false : true;
        if (!this.N2 && (sdbVar = this.M2) != null && sdbVar.o && (tL_starGiftUnique2 = sdbVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            sdbVar.a();
            this.M2 = null;
            ceb cebVar = this.Z1;
            cebVar.b.setAlpha(1.0f);
            cebVar.c.setAlpha(0.0f);
        }
        this.Y1.b(this.a, this.C2);
        o2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.j3;
        pj6 pj6Var = this.b2;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            pj6Var.setVisibility(8);
        } else {
            f = 0.66f;
            pj6Var.setText(an.J2(an.S2(qo6.M0(2131750059, null), -1, 0, new fbb(this, str3, b2), null), true, an.M(2.6666667f), an.M(0.66f)));
            pj6Var.setVisibility(0);
            qsd.X(pj6Var, ord.k5, this.K0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        pj6 pj6Var2 = this.d2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            pj6Var2.setVisibility(8);
        } else {
            pj6Var2.setText(an.J2(an.S2(qo6.M0(2131750059, null), -1, 0, new fbb(this, str3, b), null), true, an.M(2.6666667f), an.M(f)));
            pj6Var2.setVisibility(0);
        }
        H2();
        if (this.H2) {
            p2(tL_starGiftUnique);
            this.e2.setOnClickListener(new jab(this, (byte) 17));
        }
        boolean g1 = g1();
        z71 z71Var = this.f2;
        if ((z71Var.getVisibility() == 0) != g1) {
            z71Var.setVisibility(g1 ? 0 : 8);
            mcb mcbVar = this.a2;
            mcbVar.setPadding(mcbVar.getPaddingLeft(), mcbVar.getPaddingTop(), mcbVar.getPaddingRight(), an.M(g1 ? 124.0f : 68.0f));
        }
        if (this.f3) {
            D2(0, false, null);
            this.l1.m0(1);
            this.f3 = false;
        }
        G2();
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
    /* JADX WARN: Type inference failed for: r13v28, types: [hr2[], v71[], vmd[]] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, wmd] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [d01, e11, geb] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, z71] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n2(TL_stars.SavedStarGift savedStarGift, kgb kgbVar) {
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
        sdb sdbVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.R1;
        this.B2 = F1(i6, j2);
        this.C2 = savedStarGift;
        this.D2 = kgbVar;
        this.E2 = null;
        boolean z6 = this.N2;
        ceb cebVar = this.Z1;
        if (!z6 && (sdbVar = this.M2) != null && sdbVar.o && sdbVar.l != null) {
            sdbVar.a();
            this.M2 = null;
            cebVar.b.setVisibility(0);
            cebVar.c.setVisibility(4);
        }
        this.Y1.b(this.a, savedStarGift);
        String s = dm3.s(j2);
        long n = dm3.n(savedStarGift.from_id);
        boolean v = zfe.v(kq7.w1(this.a).b2(Long.valueOf(n)));
        int g = ((int) kq7.w1(this.a).r4.M3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = mfe.h(this.a).e();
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
            o2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? kq7.w1(this.a).f2(dm3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.B2 && e == n && i7 >= 0;
            boolean I1 = I1(this.a, A1());
            u1();
            cebVar.f(starGift5, false, false, I1);
            cebVar.setShowOptions(d1());
            ?? r2 = this.c2;
            r2.removeAllViews();
            ?? r34 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = qo6.M0(2131749806, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = qz6.l(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.U2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = an.X2(qo6.M0(2131749863, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? an.X2(qo6.H(',', "Gift2SelfInfoConvert", (int) j3)) : an.X2(qo6.M0(2131749870, null));
                    }
                }
                cebVar.i(0, M03, charSequence3, j2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.B2) {
                    boolean z10 = this.B2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = qo6.M0(z10 ? 2131749807 : 2131749808, null);
                            this.U2 = M04;
                            cebVar.i(0, M04, z8 ? null : this.B2 ? qo6.M0(2131750026, null) : null, j2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.c2.n(qo6.M0(2131750071, null), this.a, n, new oab(this, n, (byte) 11), (n != j || n == 2666000 || v || zfe.z(kq7.w1(this.a).b2(Long.valueOf(n))) || z7) ? null : qo6.M0(2131750162, null), new oab(this, n, (byte) 12));
                            }
                            r2.g(qo6.M0(2131744413, null), qo6.a0(null, null, 2131742129, qo6.D0().r0().format(new Date(savedStarGift.date * 1000)), qo6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = qo6.M0(2131749713, null);
                            String concat = "⭐️ ".concat(qo6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (b1() || z8) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = w71.b(qo6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new mab(this, (byte) 14), this.K0, null);
                            }
                            r2.g(M05, wib.j1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                wib.K0(r2, this.a, starGift2, this.K0);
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
                                hr2 hr2Var = this.e3;
                                if (hr2Var == null) {
                                    i5 = 0;
                                    hr2Var = new hr2(0, new deb(r7, ord.u0(ord.xi, this.K0)));
                                    this.e3 = hr2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(hr2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = qo6.M0(2131749741, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = qo6.M0(2131749740, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.f3, true);
                                r7.g(charSequence2, !this.f3);
                                r7.setOnClickListener(new xbb(this, (byte) 5));
                            } else if (!this.o2 && z2 && this.T1 != null && this.D2 != null && v1() >= 0 && this.D2.b(v1()) >= 0) {
                                r7.setFilled(false);
                                int b = this.D2.b(v1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) qo6.M0(2131749721, null));
                                Object obj = this.D2.get(b);
                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new ao(document, r7.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r7.i(spannableStringBuilder3, this.f3 ^ z3, z3);
                                r7.g(null, this.f3 ^ z3);
                                r7.setOnClickListener(new lab(this, b, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(qo6.M0(2131747396, null), !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new xbb(this, (byte) 7));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                hr2 hr2Var2 = this.e3;
                                if (hr2Var2 == null) {
                                    i4 = 0;
                                    hr2Var2 = new hr2(0, new deb(r7, ord.u0(ord.xi, this.K0)));
                                    this.e3 = hr2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(hr2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) qo6.M0(2131750069, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new xbb(this, (byte) 6));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = qo6.M0(z10 ? 2131749807 : 2131749808, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = qz6.l(savedStarGift.gift_num, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z8 || !this.B2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && b1()) {
                            if (this.B2) {
                                a0 = qo6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = qo6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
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
                            a0 = qo6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = qo6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750044 : 2131750043, s);
                        }
                        SpannableStringBuilder X2 = an.X2(a0);
                        if (v || !b1()) {
                            z = true;
                            spannableStringBuilder = r34;
                        } else {
                            z = true;
                            spannableStringBuilder = an.I2(an.U2(qo6.M0(2131749988, str).replace(' ', (char) 160), new ybb(this, (byte) 4)), true);
                        }
                        boolean z11 = z;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = X2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[2] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    cebVar.i(i2, M0, charSequence, j2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.c2.n(qo6.M0(2131750071, null), this.a, n, new oab(this, n, (byte) 11), (n != j || n == 2666000 || v || zfe.z(kq7.w1(this.a).b2(Long.valueOf(n))) || z7) ? null : qo6.M0(2131750162, null), new oab(this, n, (byte) 12));
                    r2.g(qo6.M0(2131744413, null), qo6.a0(null, null, 2131742129, qo6.D0().r0().format(new Date(savedStarGift.date * 1000)), qo6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = qo6.M0(2131749713, null);
                    String concat2 = "⭐️ ".concat(qo6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (b1()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, wib.j1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        wib.K0(r2, this.a, starGift2, this.K0);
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
                    r7.i(qo6.M0(2131747396, null), !this.f3, true);
                    r7.g(null, !this.f3);
                    r7.setOnClickListener(new xbb(this, (byte) 7));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = qo6.M0(2131749808, null);
                    this.U2 = M06;
                    cebVar.i(0, M06, null, i2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.c2.n(qo6.M0(2131750071, null), this.a, n, new oab(this, n, (byte) 11), (n != j || n == 2666000 || v || zfe.z(kq7.w1(this.a).b2(Long.valueOf(n))) || z7) ? null : qo6.M0(2131750162, null), new oab(this, n, (byte) 12));
            r2.g(qo6.M0(2131744413, null), qo6.a0(null, null, 2131742129, qo6.D0().r0().format(new Date(savedStarGift.date * 1000)), qo6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = qo6.M0(2131749713, null);
            String concat22 = "⭐️ ".concat(qo6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (b1()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, wib.j1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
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
            r7.i(qo6.M0(2131747396, null), !this.f3, true);
            r7.g(null, !this.f3);
            r7.setOnClickListener(new xbb(this, (byte) 7));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b2 = 8;
        pj6 pj6Var = this.b2;
        if (z12) {
            pj6Var.setVisibility(0);
            pj6Var.setText(qo6.M0(2131749922, null));
            qsd.X(pj6Var, ord.k7, this.K0);
            f = 0.66f;
            f2 = 2.6666667f;
        } else if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            f2 = 2.6666667f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.B2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                pj6Var.setVisibility(0);
                pj6Var.setText(qo6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750058 : 2131750057, null));
                qsd.X(pj6Var, ord.k5, this.K0);
            } else {
                pj6Var.setVisibility(8);
            }
        } else {
            f = 0.66f;
            f2 = 2.6666667f;
            pj6Var.setText(an.J2(an.S2(qo6.M0(2131750059, null), -1, 0, new fbb(this, str3, (byte) 7), null), true, an.M(2.6666667f), an.M(0.66f)));
            pj6Var.setVisibility(0);
            qsd.X(pj6Var, ord.k5, this.K0);
        }
        pj6 pj6Var2 = this.d2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r14 = 0;
            pj6Var2.setText(an.J2(an.S2(qo6.M0(2131750059, null), -1, 0, new fbb(this, str3, b2), null), true, an.M(f2), an.M(f)));
            pj6Var2.setVisibility(0);
        } else if (this.B2 && F1(this.a, j2)) {
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new hr2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) an.S2(qo6.M0(!savedStarGift.unsaved ? 2131749932 : 2131749935, null), -1, 0, new mab(this, (byte) 12), null));
                pj6Var2.setText(an.J2(spannableStringBuilder5, true, an.M(f2), an.M(f)));
                z5 = false;
            } else {
                z5 = false;
                pj6Var2.setText(an.J2(an.S2(qo6.M0(!savedStarGift.unsaved ? 2131750131 : 2131750132, null), -1, 0, new mab(this, (byte) 12), null), true, an.M(f2), an.M(f)));
            }
            pj6Var2.setVisibility(z5 ? 1 : 0);
            r14 = z5;
        } else {
            r14 = 0;
            pj6Var2.setVisibility(8);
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
    /* JADX WARN: Type inference failed for: r11v23, types: [java.lang.String, v71[], vmd[]] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32, types: [java.lang.String, v71[], vmd[]] */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v77 */
    /* JADX WARN: Type inference failed for: r13v79 */
    /* JADX WARN: Type inference failed for: r13v81 */
    /* JADX WARN: Type inference failed for: r13v82 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.String, v71[], vmd[]] */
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
        ceb cebVar;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        final byte b;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        wmd wmdVar;
        byte b2;
        byte b3;
        ?? r14;
        ?? r13;
        wmd wmdVar2;
        String str;
        TL_stars.starGiftAttributeOriginalDetails stargiftattributeoriginaldetails;
        float f;
        ceb cebVar2;
        Class cls;
        Class cls2;
        Class<TL_stars.starGiftAttributeBackdrop> cls3;
        sdb sdbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        sdb sdbVar2;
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
        vh7 vh7Var;
        wmd wmdVar3;
        wmd wmdVar4;
        final byte b4;
        int i4;
        TL_wallet.nftItem nftitem;
        String str3;
        TL_wallet.nftItem nftitem2;
        String str4;
        tze tzeVar;
        sdb sdbVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = dm3.n(tL_starGiftUnique.owner_id);
        long n2 = dm3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.U2 = qz6.l(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.N2;
        ceb cebVar3 = this.Z1;
        if (!z4 && (sdbVar3 = this.M2) != null && sdbVar3.o && (tL_starGiftUnique3 = sdbVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            sdbVar3.a();
            this.M2 = null;
            cebVar3.b.setAlpha(1.0f);
            cebVar3.c.setAlpha(0.0f);
        } else if (z4 && this.M2 == null) {
            this.M2 = new sdb(cebVar3);
        }
        byte b5 = 0;
        boolean z5 = this.j3 == null;
        cebVar3.setInWallet(z5 && this.g3 == null && B2(tL_starGiftUnique));
        TextPaint textPaint = cebVar3.K;
        boolean z6 = z5 && G1(this.a, n);
        boolean z7 = z5 && G1(this.a, n2);
        boolean I1 = I1(this.a, A1());
        u1();
        cebVar3.f(tL_starGiftUnique, z6, z7, I1);
        cebVar3.setShowOptions(false);
        byte b6 = 11;
        byte b7 = 9;
        byte b8 = 8;
        byte b9 = 6;
        if (this.g3 != null) {
            if (this.i3 != null) {
                cebVar3.j(new jab(this, b5), this.h3 == null ? null : new jab(this, b9), new jab(this, b8), true);
                ywe yweVar = this.i3;
                uze uzeVar = yweVar.b.s0;
                cebVar3.setWalletCard((uzeVar == null || (nftitem2 = yweVar.a) == null || (str4 = nftitem2.address) == null || (tzeVar = (tze) uzeVar.f.get(str4)) == null || !tzeVar.b()) ? false : true);
            } else {
                cebVar3.j(new jab(this, b7), this.h3 == null ? null : new jab(this, (byte) 10), new jab(this, b6), tL_starGiftUnique.host_id != null);
            }
            xwe xweVar = this.h3;
            if (xweVar != null) {
                i4 = ((e) xweVar.c).currentAccount;
                boolean G = uze.G(i4, xweVar.a.slug);
                xwe xweVar2 = this.h3;
                uze uzeVar2 = xweVar2.c.s0;
                boolean z8 = (uzeVar2 == null || (nftitem = xweVar2.b) == null || (str3 = nftitem.address) == null || !str3.equals(uzeVar2.T0)) ? false : true;
                yf9 yf9Var = cebVar3.N;
                i = 8;
                yf9Var.a(R.drawable.filled_card_color, qo6.M0(z8 ? 2131742545 : 2131742551, null), false);
                yf9Var.setAlpha((G || z8) ? 1.0f : 0.5f);
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
                spannableStringBuilder.append((CharSequence) " ");
                length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) "#".concat(qo6.E(tL_starGiftUnique.num, ',')));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                Class<TL_stars.starGiftAttributeBackdrop> cls4 = TL_stars.starGiftAttributeBackdrop.class;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) sgb.i(tL_starGiftUnique.attributes, cls4);
                if (cebVar3.S || stargiftattributebackdrop == null) {
                    cebVar = cebVar3;
                    spannableStringBuilder.setSpan(new lm((byte) 2, e38.T2, false), length, spannableStringBuilder.length(), 33);
                } else {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(stargiftattributebackdrop.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
                    cebVar = cebVar3;
                }
                wallettransaction = this.j3;
                if (wallettransaction != null || v98.c(wallettransaction) == null) {
                    wallettransaction2 = this.j3;
                    if (wallettransaction2 == null) {
                        charSequence = qo6.M0(wallettransaction2.incoming ? 2131742517 : 2131742516, null);
                    } else {
                        if (tLObject != null) {
                            b = 1;
                            charSequence2 = an.X2(qo6.a0(null, null, 2131743331, dm3.t(tLObject)));
                        } else {
                            b = 1;
                            if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                                charSequence = null;
                                if (tL_textWithEntities != null || textPaint == null) {
                                    spannable = null;
                                } else {
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                                    vh7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                                    spannable = vh7.O5(p24.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                                }
                                ceb cebVar4 = cebVar;
                                cebVar4.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                                this.n3 = null;
                                wmd wmdVar5 = this.c2;
                                wmdVar5.removeAllViews();
                                if (z) {
                                    wmdVar = wmdVar5;
                                    b2 = b;
                                    b3 = 0;
                                } else {
                                    TLRPC.Peer peer = tL_starGiftUnique.host_id;
                                    String str5 = tL_starGiftUnique.owner_address;
                                    if (peer != null) {
                                        if (TextUtils.isEmpty(str5)) {
                                            wmdVar4 = wmdVar5;
                                            b4 = 0;
                                        } else {
                                            final String str6 = tL_starGiftUnique.owner_address;
                                            wmdVar4 = wmdVar5;
                                            b4 = 0;
                                            V0(wmdVar4, qo6.M0(2131750060, null), str6, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: nab
                                                public final /* synthetic */ geb b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    byte b10 = b4;
                                                    String str7 = str6;
                                                    geb gebVar = this.b;
                                                    switch (b10) {
                                                        case 0:
                                                            an.g(str7);
                                                            gebVar.j().Q(R.raw.copy, 36, qo6.M0(2131742646, null)).k(false);
                                                            break;
                                                        case 1:
                                                            an.g(str7);
                                                            gebVar.j().Q(R.raw.copy, 36, qo6.M0(2131742646, null)).k(false);
                                                            break;
                                                        default:
                                                            an.g(str7);
                                                            gebVar.j().Q(R.raw.copy, 36, qo6.M0(2131742646, null)).k(false);
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                        if (n2 != 0) {
                                            b3 = b4;
                                            this.n3 = ((tmd) this.c2.p(qo6.M0(2131750061, null), this.a, n2, new oab(this, n2, b4)).getChildAt(b)).getChildAt(b3);
                                            r14 = 0;
                                            r13 = b;
                                            cls4 = cls4;
                                            wmdVar2 = wmdVar4;
                                        } else {
                                            b3 = b4;
                                            b2 = b;
                                            wmdVar = wmdVar4;
                                        }
                                    } else {
                                        b3 = 0;
                                        if (TextUtils.isEmpty(str5)) {
                                            wmd wmdVar6 = wmdVar5;
                                            if (n == 0) {
                                                wmdVar3 = wmdVar6;
                                                if (tL_starGiftUnique.owner_name != null) {
                                                    wmdVar6.g(qo6.M0(2131749963, null), tL_starGiftUnique.owner_name, null, null);
                                                    wmdVar3 = wmdVar6;
                                                }
                                            } else {
                                                byte b10 = b;
                                                r14 = 0;
                                                this.n3 = ((tmd) this.c2.p(qo6.M0(2131749963, null), this.a, n, new oab(this, n, b)).getChildAt(b10 == true ? 1 : 0)).getChildAt(0);
                                                wmdVar2 = wmdVar6;
                                                r13 = b10;
                                            }
                                        } else {
                                            final String str7 = tL_starGiftUnique.owner_address;
                                            wmdVar3 = wmdVar5;
                                            V0(wmdVar5, qo6.M0(2131749963, null), str7, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: nab
                                                public final /* synthetic */ geb b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    byte b102 = b;
                                                    String str72 = str7;
                                                    geb gebVar = this.b;
                                                    switch (b102) {
                                                        case 0:
                                                            an.g(str72);
                                                            gebVar.j().Q(R.raw.copy, 36, qo6.M0(2131742646, null)).k(false);
                                                            break;
                                                        case 1:
                                                            an.g(str72);
                                                            gebVar.j().Q(R.raw.copy, 36, qo6.M0(2131742646, null)).k(false);
                                                            break;
                                                        default:
                                                            an.g(str72);
                                                            gebVar.j().Q(R.raw.copy, 36, qo6.M0(2131742646, null)).k(false);
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                        r14 = 0;
                                        r13 = b;
                                        wmdVar2 = wmdVar3;
                                    }
                                    X0(sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                                    X0(sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                                    X0(sgb.i(tL_starGiftUnique.attributes, cls4));
                                    String str8 = "+";
                                    if (!z) {
                                        if (this.E2 == null) {
                                            wmdVar2.g(qo6.M0(2131749931, r14), qo6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(qo6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                                        } else if (this.J2) {
                                            wmdVar2.g(qo6.M0(2131749931, r14), qo6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(qo6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                                        } else {
                                            TextView textView = (TextView) ((tmd) wmdVar2.g(qo6.M0(2131749931, r14), "", r14, r14).getChildAt(r13)).getChildAt(b3);
                                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                            zn6 zn6Var = new zn6(textView, an.M(90.0f), b3, this.K0);
                                            int i5 = ord.A6;
                                            zn6Var.a(ord.q1(0.21f, ord.u0(i5, this.K0)), ord.q1(0.08f, ord.u0(i5, this.K0)));
                                            spannableStringBuilder3.setSpan(zn6Var, 0, r13, 33);
                                            textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                            if (!this.I2 && !this.J2 && (vh7Var = this.E2) != null) {
                                                this.I2 = r13;
                                                int i1 = vh7Var.i1();
                                                c7d c7dVar = new c7d();
                                                c7dVar.id.add(kq7.l1(i1));
                                                ConnectionsManager.getInstance(this.a).sendRequest(c7dVar, new g52(this, i1, (byte) 5));
                                            }
                                        }
                                        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                                            vk0.h();
                                            String f2 = vk0.f(tL_starGiftUnique.value_currency, vk0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r13);
                                            String e = vk0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency);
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
                                                        SpannableString spannableString2 = new SpannableString(qo6.a0(null, null, 2131749236, str8 + qo6.E(Math.abs(round), ' ') + "%"));
                                                        spannableString2.setSpan(new ForegroundColorSpan(ord.u0(round > 0 ? ord.dk : ord.k7, this.K0)), 0, spannableString2.length(), 33);
                                                        str2 = spannableString2;
                                                        String M0 = qo6.M0(2131749251, null);
                                                        if (str2 == null) {
                                                            str2 = w50.i("~", f2);
                                                        }
                                                        this.c2.f(M0, str2, qo6.M0(2131749250, null), new kta((byte) 11, (Object) this, (Object) tL_starGiftUnique, e), null);
                                                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                                        if (stargiftattributeoriginaldetails == null) {
                                                            if ((stargiftattributeoriginaldetails.flags & 1) != 0) {
                                                                long n3 = dm3.n(stargiftattributeoriginaldetails.sender_id);
                                                                spannableString = new SpannableString(dm3.k(mfe.w0, n3));
                                                                f = 14.0f;
                                                                spannableString.setSpan(new icb(this, n3), 0, spannableString.length(), 33);
                                                            } else {
                                                                f = 14.0f;
                                                                spannableString = null;
                                                            }
                                                            long n4 = dm3.n(stargiftattributeoriginaldetails.recipient_id);
                                                            SpannableString spannableString3 = new SpannableString(dm3.k(mfe.w0, n4));
                                                            spannableString3.setSpan(new jcb(this, n4), 0, spannableString3.length(), 33);
                                                            if (stargiftattributeoriginaldetails.message != null) {
                                                                TextPaint textPaint2 = new TextPaint(1);
                                                                textPaint2.setTextSize(an.M(f));
                                                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                                                vh7.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                                                spannable2 = vh7.O5(p24.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), false, null, 0), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), false);
                                                            } else {
                                                                spannable2 = null;
                                                            }
                                                            String replaceAll = qo6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                                                            if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                                                if (spannableString == null) {
                                                                    V = spannable2 == null ? qo6.V(null, null, 2131750264, spannableString3, replaceAll) : qo6.V(null, null, 2131750263, spannableString3, replaceAll, spannable2);
                                                                } else if (spannable2 == null) {
                                                                    V2 = qo6.V(null, null, 2131750266, spannableString, spannableString3, replaceAll);
                                                                    V = V2;
                                                                } else {
                                                                    V = qo6.V(null, null, 2131750265, spannableString, spannableString3, replaceAll, spannable2);
                                                                }
                                                                if (F1(this.a, dm3.n(tL_starGiftUnique.owner_id))) {
                                                                }
                                                                umd b11 = wmdVar2.b(V);
                                                                b11.setFilled(true);
                                                                x8b x8bVar = (x8b) b11.getChildAt(0);
                                                                x8bVar.setTextSize(1, 12.0f);
                                                                x8bVar.setGravity(17);
                                                            } else if (spannable2 == null) {
                                                                V = qo6.V(null, null, 2131750262, spannableString, replaceAll);
                                                                if (F1(this.a, dm3.n(tL_starGiftUnique.owner_id))) {
                                                                    TL_stars.SavedStarGift savedStarGift = this.C2;
                                                                    if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                                                        vh7 vh7Var2 = this.E2;
                                                                        if (vh7Var2 != null && (message = vh7Var2.k) != null) {
                                                                            TLRPC.MessageAction messageAction = message.action;
                                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                            }
                                                                        }
                                                                    }
                                                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                                                    linearLayout.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
                                                                    linearLayout.setOrientation(0);
                                                                    x8b x8bVar2 = new x8b(getContext());
                                                                    qsd.X(x8bVar2, ord.A6, this.K0);
                                                                    qsd.G(x8bVar2, ord.Rc, this.K0);
                                                                    x8bVar2.setTextSize(1, 12.0f);
                                                                    x8bVar2.setGravity(3);
                                                                    x8bVar2.setText(V);
                                                                    linearLayout.addView(x8bVar2, tzg.p(-1, -2, 1.0f, 19));
                                                                    ImageView imageView = new ImageView(getContext());
                                                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                                                    int i6 = ord.xi;
                                                                    e4a W = ord.W(ord.q1(0.1f, ord.u0(i6, this.K0)), 6, 6);
                                                                    msd K = qsd.K(0.1f, i6);
                                                                    krd krdVar = this.K0;
                                                                    imageView.setBackground(W);
                                                                    qsd.j(imageView, W, null, K, krdVar);
                                                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                                                    qsd.s(imageView, i6, this.K0, PorterDuff.Mode.SRC_IN);
                                                                    m6h.a(imageView);
                                                                    imageView.setOnClickListener(new n69(this, V, (byte) 20));
                                                                    linearLayout.addView(imageView, tzg.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                                                    TableRow tableRow = new TableRow(getContext());
                                                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                                                    layoutParams.span = 2;
                                                                    tableRow.addView(new umd(wmdVar2, linearLayout, true), layoutParams);
                                                                    wmdVar2.addView(tableRow);
                                                                }
                                                                umd b112 = wmdVar2.b(V);
                                                                b112.setFilled(true);
                                                                x8b x8bVar3 = (x8b) b112.getChildAt(0);
                                                                x8bVar3.setTextSize(1, 12.0f);
                                                                x8bVar3.setGravity(17);
                                                            } else {
                                                                V2 = qo6.V(null, null, 2131750261, spannableString, replaceAll, spannable2);
                                                                V = V2;
                                                                if (F1(this.a, dm3.n(tL_starGiftUnique.owner_id))) {
                                                                }
                                                                umd b1122 = wmdVar2.b(V);
                                                                b1122.setFilled(true);
                                                                x8b x8bVar32 = (x8b) b1122.getChildAt(0);
                                                                x8bVar32.setTextSize(1, 12.0f);
                                                                x8bVar32.setGravity(17);
                                                            }
                                                        } else {
                                                            f = 14.0f;
                                                        }
                                                        if (this.j3 == null) {
                                                            this.n3 = null;
                                                            wmd wmdVar7 = this.c2;
                                                            wmdVar7.removeAllViews();
                                                            v98 c = v98.c(this.j3);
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
                                                                    cebVar2 = cebVar4;
                                                                    w.insert(0, (CharSequence) str9);
                                                                } else {
                                                                    cebVar2 = cebVar4;
                                                                }
                                                                w.setSpan(new ForegroundColorSpan(ord.u0(j2 > 0 ? ord.dk : ord.A6, this.K0)), 0, w.length(), 33);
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
                                                                    wmdVar7.g(qo6.M0(2131749394, null), u98.l(j4), null, null);
                                                                } else if (z9 && j4 > 0) {
                                                                    wmdVar7.g(qo6.M0(2131749396, null), u98.l(j4), null, null);
                                                                }
                                                                if (z9 && j3 > 0) {
                                                                    CharSequence l = u98.l(j3);
                                                                    if (j4 > 0) {
                                                                        double d = (j3 * 100.0d) / j4;
                                                                        SpannableString spannableString4 = new SpannableString(qz6.n("(", w50.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                                                        spannableString4.setSpan(new zw4(ord.t6, this.K0), 0, spannableString4.length(), 33);
                                                                        l = TextUtils.concat(l, " ", spannableString4);
                                                                    }
                                                                    wmdVar7.g(qo6.M0(2131749436, null), l, null, null);
                                                                }
                                                                long j5 = this.j3.fee;
                                                                if (j5 != 0) {
                                                                    long abs2 = Math.abs(j5);
                                                                    StringBuilder sb2 = new StringBuilder("⭐️ ");
                                                                    BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                                                    sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(wib.j1(true, sb2.toString(), 0.8f, null));
                                                                    CharSequence s = c.F(this.a).s(abs2, true);
                                                                    if (!TextUtils.isEmpty(s)) {
                                                                        int length3 = spannableStringBuilder6.length();
                                                                        spannableStringBuilder6.append((CharSequence) " ~").append(s);
                                                                        spannableStringBuilder6.setSpan(new zw4(ord.t6, this.K0), length3, spannableStringBuilder6.length(), 33);
                                                                    }
                                                                    wmdVar7.g(qo6.M0(2131749399, null), spannableStringBuilder6, null, null);
                                                                }
                                                                boolean z10 = b12 == 9;
                                                                if ((b12 == 3 || z10) && j4 > 0) {
                                                                    r132 = 0;
                                                                    wmdVar7.g(qo6.M0(z10 ? 2131749398 : 2131749396, null), u98.l(j4), null, null);
                                                                } else {
                                                                    r132 = 0;
                                                                }
                                                                if (z10 && c.i > 0) {
                                                                    wmdVar7.g(qo6.M0(2131749397, r132), u98.m(c.i), r132, r132);
                                                                }
                                                                if (b12 == 5 && i8 > 0) {
                                                                    wmdVar7.g(qo6.M0(2131749400, r132), n1(i8), r132, r132);
                                                                }
                                                                if (b12 == 6 && c.k) {
                                                                    wmdVar7.g(qo6.M0(2131749402, r132), u98.l(c.h), r132, r132);
                                                                }
                                                                final String str10 = c.l;
                                                                if (str10 != null && (i3 = c.m) != 0) {
                                                                    final byte b13 = 2;
                                                                    V0(wmdVar7, qo6.M0(i3, r132), str10, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: nab
                                                                        public final /* synthetic */ geb b;

                                                                        {
                                                                            this.b = this;
                                                                        }

                                                                        @Override // android.view.View.OnClickListener
                                                                        public final void onClick(View view) {
                                                                            byte b102 = b13;
                                                                            String str72 = str10;
                                                                            geb gebVar = this.b;
                                                                            switch (b102) {
                                                                                case 0:
                                                                                    an.g(str72);
                                                                                    gebVar.j().Q(R.raw.copy, 36, qo6.M0(2131742646, null)).k(false);
                                                                                    break;
                                                                                case 1:
                                                                                    an.g(str72);
                                                                                    gebVar.j().Q(R.raw.copy, 36, qo6.M0(2131742646, null)).k(false);
                                                                                    break;
                                                                                default:
                                                                                    an.g(str72);
                                                                                    gebVar.j().Q(R.raw.copy, 36, qo6.M0(2131742646, null)).k(false);
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                }
                                                                if (this.j3.date != 0) {
                                                                    wmdVar7.g(qo6.M0(2131742587, null), n1(this.j3.date), null, null);
                                                                }
                                                            } else {
                                                                cebVar2 = cebVar4;
                                                                cls = TL_stars.starGiftAttributeModel.class;
                                                                cls2 = TL_stars.starGiftAttributePattern.class;
                                                                cls3 = cls4;
                                                                long e2 = mfe.h(this.a).e();
                                                                this.c2.o(qo6.M0(this.j3.incoming ? 2131742437 : 2131742462, null), this.a, e2, new oab(this, e2, (byte) 3));
                                                                long abs3 = Math.abs(this.j3.fee);
                                                                if (abs3 > 0) {
                                                                    TextView textView2 = new TextView(getContext());
                                                                    textView2.setGravity(16);
                                                                    textView2.setIncludeFontPadding(false);
                                                                    textView2.setTextSize(1, f);
                                                                    qsd.X(textView2, ord.A6, this.K0);
                                                                    textView2.setText(pxe.x0(this.a, abs3, this.K0));
                                                                    r11 = 0;
                                                                    wmdVar7.d(textView2, qo6.M0(2131742563, null));
                                                                } else {
                                                                    r11 = 0;
                                                                }
                                                                if (this.j3.date != 0) {
                                                                    wmdVar7.g(qo6.M0(2131742587, r11), qo6.Q(this.j3.date), r11, r11);
                                                                }
                                                            }
                                                        } else {
                                                            cebVar2 = cebVar4;
                                                            cls = TL_stars.starGiftAttributeModel.class;
                                                            cls2 = TL_stars.starGiftAttributePattern.class;
                                                            cls3 = cls4;
                                                        }
                                                        sdbVar = this.M2;
                                                        z71 z71Var = this.e2;
                                                        if (sdbVar != null || !sdbVar.o) {
                                                            if (this.j3 == null) {
                                                                z71Var.setFilled(true);
                                                                z71Var.i(qo6.M0(2131747396, null), !this.f3, true);
                                                                z71Var.g(null, !this.f3);
                                                                z71Var.setOnClickListener(new jab(this, (byte) 1));
                                                            } else {
                                                                if (!H1(tL_starGiftUnique) || !f1()) {
                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                    if (F1(this.a, dm3.n(tL_starGiftUnique2.owner_id)) || tL_starGiftUnique2.resell_amount == null || D1(this.a, tL_starGiftUnique2)) {
                                                                        if (this.P2) {
                                                                            if (!e1()) {
                                                                                HashMap hashMap = b98.a;
                                                                                if (TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                                                                    if (tL_starGiftUnique2.offer_min_stars > 0) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            z71Var.setFilled(true);
                                                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder("$ ");
                                                                            spannableStringBuilder7.setSpan(new hr2(R.drawable.settings_dollar_circle, 0), 0, 1, 33);
                                                                            spannableStringBuilder7.append((CharSequence) qo6.M0(2131749535, null));
                                                                            z71Var.i(spannableStringBuilder7, !this.f3, true);
                                                                            z71Var.g(null, !this.f3);
                                                                            z71Var.setOnClickListener(new jab(this, (byte) 4));
                                                                        }
                                                                        if (!this.o2 || this.T1 == null || this.D2 == null || v1() < 0 || this.D2.b(v1()) < 0) {
                                                                            z71Var.setFilled(true);
                                                                            z71Var.i(qo6.M0(2131747396, null), !this.f3, true);
                                                                            z71Var.g(null, !this.f3);
                                                                            z71Var.setOnClickListener(new jab(this, (byte) 5));
                                                                        } else {
                                                                            z71Var.setFilled(false);
                                                                            int b14 = this.D2.b(v1());
                                                                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                                            spannableStringBuilder8.append((CharSequence) qo6.M0(2131749721, null));
                                                                            Object obj = this.D2.get(b14);
                                                                            if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                                                                                z2 = true;
                                                                            } else {
                                                                                spannableStringBuilder8.append((CharSequence) " e");
                                                                                z2 = true;
                                                                                spannableStringBuilder8.setSpan(new ao(document, z71Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                                            }
                                                                            z71Var.i(spannableStringBuilder8, this.f3 ^ z2, z2);
                                                                            z71Var.g(null, this.f3 ^ z2);
                                                                            z71Var.setOnClickListener(new lab(this, b14, (byte) 0));
                                                                        }
                                                                    } else {
                                                                        z71Var.setFilled(true);
                                                                        p2(tL_starGiftUnique);
                                                                        z71Var.setOnClickListener(new jab(this, (byte) 3));
                                                                    }
                                                                    this.n1.setTitle(this.U2);
                                                                    sdbVar2 = this.M2;
                                                                    if (sdbVar2 != null) {
                                                                        boolean z11 = this.N2;
                                                                        mab mabVar = new mab(this, (byte) 0);
                                                                        mab mabVar2 = new mab(this, (byte) 1);
                                                                        ArrayList arrayList = sdbVar2.f;
                                                                        ceb cebVar5 = sdbVar2.a;
                                                                        TL_stars.TL_starGiftUnique tL_starGiftUnique4 = sdbVar2.l;
                                                                        if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                                                            z3 = sdbVar2.o;
                                                                        } else if (z11) {
                                                                            vg0 upgradeImageView = cebVar5.getUpgradeImageView();
                                                                            vdb vdbVar = cebVar5.c;
                                                                            TL_stars.starGiftAttributeModel upgradeImageViewAttribute = cebVar5.getUpgradeImageViewAttribute();
                                                                            TL_stars.starGiftAttributePattern upgradePatternAttribute = cebVar5.getUpgradePatternAttribute();
                                                                            TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = cebVar5.getUpgradeBackdropAttribute();
                                                                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) sgb.i(tL_starGiftUnique2.attributes, cls);
                                                                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) sgb.i(tL_starGiftUnique2.attributes, cls2);
                                                                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) sgb.i(tL_starGiftUnique2.attributes, cls3);
                                                                            sdbVar2.o = true;
                                                                            sdbVar2.l = tL_starGiftUnique2;
                                                                            sdbVar2.r = mabVar;
                                                                            sdbVar2.s = mabVar2;
                                                                            sdbVar2.t = (float) Math.random();
                                                                            sdbVar2.m = System.currentTimeMillis();
                                                                            sdbVar2.n = 0.0f;
                                                                            sdbVar2.p = false;
                                                                            sdbVar2.q = false;
                                                                            sdbVar2.o = true;
                                                                            odb odbVar = sdbVar2.h;
                                                                            if (odbVar != null) {
                                                                                odbVar.a();
                                                                            }
                                                                            qdb qdbVar = new qdb(vdbVar, stargiftattributemodel2);
                                                                            if (vdbVar.isAttachedToWindow() && qdbVar.c) {
                                                                                qdbVar.d.H();
                                                                            }
                                                                            sdbVar2.h = new odb(new mdb(sdbVar2, (byte) 0), sdbVar2.e, new qdb(upgradeImageView, upgradeImageViewAttribute), qdbVar, 0.9f, sdbVar2.t > 0.5f ? 3 : 2);
                                                                            odb odbVar2 = sdbVar2.i;
                                                                            if (odbVar2 != null) {
                                                                                odbVar2.a();
                                                                            }
                                                                            sdbVar2.i = new odb(new mdb(sdbVar2, (byte) 0), sdbVar2.g, new rdb(upgradePatternAttribute), new rdb(stargiftattributepattern), 1.0f, sdbVar2.t > 0.5f ? 2 : 1);
                                                                            odb odbVar3 = sdbVar2.j;
                                                                            if (odbVar3 != null) {
                                                                                odbVar3.a();
                                                                            }
                                                                            sdbVar2.j = new odb(new mdb(sdbVar2, (byte) 0), arrayList, new pdb(upgradeBackdropAttribute), new pdb(stargiftattributebackdrop2), 0.5f, sdbVar2.t > 0.5f ? 2 : 1);
                                                                            odb odbVar4 = sdbVar2.k;
                                                                            if (odbVar4 != null) {
                                                                                odbVar4.a();
                                                                            }
                                                                            sdbVar2.k = new odb(new mdb(sdbVar2, (byte) 0), arrayList, new pdb(upgradeBackdropAttribute), new pdb(stargiftattributebackdrop2), 1.25f, sdbVar2.t > 0.5f ? 2 : 1);
                                                                            sdbVar2.b();
                                                                            z3 = true;
                                                                        } else {
                                                                            z3 = false;
                                                                        }
                                                                        if (z3) {
                                                                            ceb cebVar6 = cebVar2;
                                                                            cebVar6.b.setAlpha(0.0f);
                                                                            cebVar6.c.setAlpha(1.0f);
                                                                            z71Var.i(qo6.M0(2131749296, null), true, true);
                                                                            z71Var.setFilled(true);
                                                                            z71Var.setOnClickListener(new jab(this, (byte) 7));
                                                                            int length4 = ((geb) this.S2.d).R2.length - 1;
                                                                            oo9 oo9Var = this.m1;
                                                                            oo9Var.B0(length4);
                                                                            oo9Var.post(new mab(this, (byte) 2));
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                z71Var.setFilled(true);
                                                                z71Var.i(qo6.M0(2131750312, null), !this.f3, true);
                                                                z71Var.g(null, !this.f3);
                                                                z71Var.setOnClickListener(new jab(this, (byte) 2));
                                                            }
                                                        }
                                                        tL_starGiftUnique2 = tL_starGiftUnique;
                                                        this.n1.setTitle(this.U2);
                                                        sdbVar2 = this.M2;
                                                        if (sdbVar2 != null) {
                                                        }
                                                    }
                                                }
                                            }
                                            str = "+";
                                            str2 = null;
                                            String M02 = qo6.M0(2131749251, null);
                                            if (str2 == null) {
                                            }
                                            this.c2.f(M02, str2, qo6.M0(2131749250, null), new kta((byte) 11, (Object) this, (Object) tL_starGiftUnique, e), null);
                                            stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                            if (stargiftattributeoriginaldetails == null) {
                                            }
                                            if (this.j3 == null) {
                                            }
                                            sdbVar = this.M2;
                                            z71 z71Var2 = this.e2;
                                            if (sdbVar != null) {
                                            }
                                            if (this.j3 == null) {
                                            }
                                            tL_starGiftUnique2 = tL_starGiftUnique;
                                            this.n1.setTitle(this.U2);
                                            sdbVar2 = this.M2;
                                            if (sdbVar2 != null) {
                                            }
                                        }
                                    }
                                    str = "+";
                                    stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                    if (stargiftattributeoriginaldetails == null) {
                                    }
                                    if (this.j3 == null) {
                                    }
                                    sdbVar = this.M2;
                                    z71 z71Var22 = this.e2;
                                    if (sdbVar != null) {
                                    }
                                    if (this.j3 == null) {
                                    }
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    this.n1.setTitle(this.U2);
                                    sdbVar2 = this.M2;
                                    if (sdbVar2 != null) {
                                    }
                                }
                                r14 = 0;
                                wmdVar2 = wmdVar;
                                r13 = b2;
                                X0(sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                                X0(sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                                X0(sgb.i(tL_starGiftUnique.attributes, cls4));
                                String str82 = "+";
                                if (!z) {
                                }
                                str = "+";
                                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                if (stargiftattributeoriginaldetails == null) {
                                }
                                if (this.j3 == null) {
                                }
                                sdbVar = this.M2;
                                z71 z71Var222 = this.e2;
                                if (sdbVar != null) {
                                }
                                if (this.j3 == null) {
                                }
                                tL_starGiftUnique2 = tL_starGiftUnique;
                                this.n1.setTitle(this.U2);
                                sdbVar2 = this.M2;
                                if (sdbVar2 != null) {
                                }
                            } else {
                                charSequence2 = stargiftattributemodel.name;
                            }
                        }
                        charSequence = charSequence2;
                        if (tL_textWithEntities != null) {
                        }
                        spannable = null;
                        ceb cebVar42 = cebVar;
                        cebVar42.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.n3 = null;
                        wmd wmdVar52 = this.c2;
                        wmdVar52.removeAllViews();
                        if (z) {
                        }
                        r14 = 0;
                        wmdVar2 = wmdVar;
                        r13 = b2;
                        X0(sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        X0(sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        X0(sgb.i(tL_starGiftUnique.attributes, cls4));
                        String str822 = "+";
                        if (!z) {
                        }
                        str = "+";
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails == null) {
                        }
                        if (this.j3 == null) {
                        }
                        sdbVar = this.M2;
                        z71 z71Var2222 = this.e2;
                        if (sdbVar != null) {
                        }
                        if (this.j3 == null) {
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.n1.setTitle(this.U2);
                        sdbVar2 = this.M2;
                        if (sdbVar2 != null) {
                        }
                    }
                } else {
                    charSequence = v98.c(this.j3).e();
                }
                b = 1;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                ceb cebVar422 = cebVar;
                cebVar422.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.n3 = null;
                wmd wmdVar522 = this.c2;
                wmdVar522.removeAllViews();
                if (z) {
                }
                r14 = 0;
                wmdVar2 = wmdVar;
                r13 = b2;
                X0(sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                X0(sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                X0(sgb.i(tL_starGiftUnique.attributes, cls4));
                String str8222 = "+";
                if (!z) {
                }
                str = "+";
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails == null) {
                }
                if (this.j3 == null) {
                }
                sdbVar = this.M2;
                z71 z71Var22222 = this.e2;
                if (sdbVar != null) {
                }
                if (this.j3 == null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.n1.setTitle(this.U2);
                sdbVar2 = this.M2;
                if (sdbVar2 != null) {
                }
            }
        }
        i = 8;
        TL_stars.starGiftAttributeModel stargiftattributemodel3 = (TL_stars.starGiftAttributeModel) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(qo6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        Class<TL_stars.starGiftAttributeBackdrop> cls42 = TL_stars.starGiftAttributeBackdrop.class;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = (TL_stars.starGiftAttributeBackdrop) sgb.i(tL_starGiftUnique.attributes, cls42);
        if (cebVar3.S) {
        }
        cebVar = cebVar3;
        spannableStringBuilder.setSpan(new lm((byte) 2, e38.T2, false), length, spannableStringBuilder.length(), 33);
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
        e38.f(this.a).b(this, e38.M3);
        e38.f(this.a).b(this, e38.i4);
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        ceb cebVar;
        fdb fdbVar;
        if (this.c3.c(4) && (cebVar = this.Z1) != null && (fdbVar = cebVar.Q) != null) {
            if (fdbVar.m0) {
                return;
            }
            if (fdbVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.x2 || this.c3.b <= 0 || this.e2.U || this.r3) {
            super.onBackPressed();
            return;
        }
        vh7 vh7Var = this.E2;
        if (vh7Var != null) {
            l2(vh7Var, null);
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
        e38.f(this.a).n(this, e38.M3);
        e38.f(this.a).n(this, e38.i4);
    }

    public final long p1() {
        TLRPC.Peer peer;
        vh7 vh7Var = this.E2;
        if (vh7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? dm3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.R1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return dm3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = vh7Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? dm3.n(peer2) : vh7Var.a4() ? vh7.E0(this.E2.k) : mfe.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return dm3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return dm3.n(peer3);
        }
        return 0L;
    }

    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        hl resellAmount = tL_starGiftUnique.getResellAmount(il.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        il ilVar = il.b;
        z71 z71Var = this.e2;
        if (z) {
            z71Var.i(wib.B1(wib.d1(qo6.a0(null, null, 2131745707, tL_starGiftUnique.getResellAmount(ilVar).d()), true), true), !this.f3, true);
            z71Var.g(u98.p(tL_starGiftUnique) ? null : wib.b1(qo6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.f3);
            return;
        }
        z71Var.i(wib.b1(qo6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.f3, true);
        hl resellAmount2 = tL_starGiftUnique.getResellAmount(ilVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && u98.g(this.a, tL_starGiftUnique, z1())) {
            r4 = wib.B1(wib.d1(qo6.a0(null, null, 2131745708, resellAmount2.d()), true), true);
        }
        z71Var.g(r4, !this.f3);
    }

    public final TL_stars.StarGift q1() {
        vh7 vh7Var = this.E2;
        if (vh7Var != null) {
            TLRPC.Message message = vh7Var.k;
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
        ceb cebVar = this.Z1;
        cebVar.S = true;
        mcb mcbVar = this.a2;
        mcbVar.setPadding(mcbVar.getPaddingLeft(), an.M(18.0f), mcbVar.getPaddingRight(), mcbVar.getPaddingBottom());
        wmd wmdVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wmdVar.getLayoutParams();
        marginLayoutParams.bottomMargin = an.M(9.33f);
        wmdVar.setLayoutParams(marginLayoutParams);
        cebVar.d[0].setOnClickListener(new xbb(this, (byte) 4));
        pj6 pj6Var = cebVar.H[0];
        if (pj6Var != null) {
            pj6Var.setTypeface(Typeface.DEFAULT);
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
        return qz6.l(r3.num, ',', sb);
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = mfe.h(this.a).e();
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
            kgb kgbVar = this.D2;
            Object obj = (kgbVar == null || i < 0 || i >= kgbVar.e()) ? null : this.D2.get(i);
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
                l85 l85Var = new l85(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    l85Var.q2();
                }
                qt9 qt9Var = this.Q2;
                if (qt9Var != null) {
                    l85Var.Q2 = qt9Var;
                }
                if (this.g2) {
                    l85Var.g2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    l85Var.n2((TL_stars.SavedStarGift) obj, this.D2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    l85Var.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.D2);
                }
                an.F2(l85Var.b);
                if (z) {
                    this.X1 = l85Var;
                } else {
                    this.W1 = l85Var;
                }
            }
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        vh7 vh7Var;
        TLRPC.Message message;
        String str;
        if (kq7.w1(this.a).B2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.g3;
        if (nftitem != null && (str = this.F2) != null && this.G2 != null) {
            red redVar = new red();
            redVar.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(redVar, new ui8((a38) this, (Object) nftitem, str, (byte) 21));
        }
        if (this.F2 != null && this.G2 == null) {
            df dfVar = new df(3, null, getContext());
            dfVar.r(500L);
            red redVar2 = new red();
            redVar2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(redVar2, new x3b(this, dfVar, (byte) 2));
        } else if (this.C2 == null && (vh7Var = this.E2) != null && (message = vh7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        df dfVar2 = new df(3, null, getContext());
                        dfVar2.r(500L);
                        c7d c7dVar = new c7d();
                        c7dVar.id.add(kq7.l1(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(c7dVar, new ui8((Object) this, (Object) tL_messageActionStarGift, (Object) dfVar2, (byte) 20));
                        return;
                    }
                    if (t1() != null) {
                        df dfVar3 = new df(3, null, getContext());
                        dfVar3.r(500L);
                        sgb.v(this.a, false).J(t1(), new pu9(this, dfVar3, (byte) 14));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final t4c t1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.R1;
        if (j < 0) {
            u4c u4cVar = new u4c();
            u4cVar.peer = kq7.w1(this.a).n1(j);
            vh7 vh7Var = this.E2;
            if (vh7Var == null || (message3 = vh7Var.k) == null) {
                TL_stars.SavedStarGift savedStarGift = this.C2;
                if (savedStarGift != null) {
                    if ((savedStarGift.flags & 2048) == 0) {
                        return null;
                    }
                    u4cVar.saved_id = savedStarGift.saved_id;
                    return u4cVar;
                }
                if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
                    return u4cVar;
                }
                v4c v4cVar = new v4c();
                v4cVar.slug = this.F2;
                return v4cVar;
            }
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if ((tL_messageActionStarGift.flags & TLObject.FLAG_12) == 0) {
                    return null;
                }
                u4cVar.saved_id = tL_messageActionStarGift.saved_id;
                return u4cVar;
            }
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return null;
            }
            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
            if ((tL_messageActionStarGiftUnique.flags & 128) == 0) {
                return null;
            }
            u4cVar.saved_id = tL_messageActionStarGiftUnique.saved_id;
            return u4cVar;
        }
        vh7 vh7Var2 = this.E2;
        if (vh7Var2 != null && (message2 = vh7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                u4c u4cVar2 = new u4c();
                kq7 w1 = kq7.w1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                u4cVar2.peer = w1.n1(peer != null ? dm3.n(peer) : vh7.E0(this.E2.k));
                u4cVar2.saved_id = tL_messageActionStarGift2.saved_id;
                return u4cVar2;
            }
        }
        if (vh7Var2 != null && (message = vh7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                u4c u4cVar3 = new u4c();
                kq7 w12 = kq7.w1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                u4cVar3.peer = w12.n1(peer2 != null ? dm3.n(peer2) : vh7.E0(this.E2.k));
                u4cVar3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return u4cVar3;
            }
        }
        w4c w4cVar = new w4c();
        vh7 vh7Var3 = this.E2;
        if (vh7Var3 != null) {
            TLRPC.Message message4 = vh7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    w4cVar.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return w4cVar;
                }
            }
            w4cVar.msg_id = vh7Var3.i1();
            return w4cVar;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.C2;
        if (savedStarGift2 != null) {
            w4cVar.msg_id = savedStarGift2.msg_id;
            return w4cVar;
        }
        if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
            return w4cVar;
        }
        v4c v4cVar2 = new v4c();
        v4cVar2.slug = this.F2;
        return v4cVar2;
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
        long n = dm3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(qo6.a0(null, null, 2131749699, qz6.l(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131749701, null));
        if (n == mfe.h(this.a).e() && !mfe.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            hr2 hr2Var = this.Y2;
            if (hr2Var == null) {
                hr2Var = new hr2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = hr2Var;
            }
            spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        z71 z71Var = this.e2;
        z71Var.i(spannableStringBuilder, true, true);
        z71Var.g(null, true);
        z71Var.setOnClickListener(new jab(this, (byte) 13));
        this.Z1.setWearPreview(kq7.w1(this.a).f2(n));
        D2(2, false, null);
        this.x2 = true;
    }

    @Override // d01
    public final void u0(int i) {
        super.u0(i);
        an.t3(this, 0, false, null);
    }

    public final String u1() {
        TL_stars.StarGift q1 = q1();
        if (!(q1 instanceof TL_stars.TL_starGiftUnique) || q1.slug == null) {
            return null;
        }
        return kq7.w1(this.a).S2 + "/nft/" + q1.slug;
    }

    public final void u2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new ua3(), getContext());
        String M0 = qo6.M0(2131749618, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(qo6.M0(2131749620, null));
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final int v1() {
        int indexOf;
        kgb kgbVar = this.D2;
        if (kgbVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift != null) {
            indexOf = kgbVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = kgbVar.indexOf(tL_starGiftUnique);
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
        t4c t1 = t1();
        if (t1 == null || A1 == null) {
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
        tL_inputInvoiceStarGiftDropOriginalDetails.stargift = t1;
        sdd sddVar = new sdd();
        sddVar.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
        JSONObject u = nz0.u(this.K0, false);
        if (u != null) {
            l2c l2cVar = new l2c();
            sddVar.theme_params = l2cVar;
            l2cVar.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(sddVar, new rw0((Object) this, (Object) charSequence, (Object) A1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 20));
    }

    public final TL_stars.SavedStarGift w1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            kgb kgbVar = this.D2;
            Object obj = (kgbVar == null || i < 0 || i >= kgbVar.e()) ? null : this.D2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final void w2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new o75(this.a, dm3.n(A1.owner_id), new mab(this, (byte) 6), this.K0, context, A1).show();
    }

    public final TL_stars.TL_starGiftUnique x1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            kgb kgbVar = this.D2;
            Object obj = (kgbVar == null || i < 0 || i >= kgbVar.e()) ? null : this.D2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void x2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        ns5 ns5Var = this.C3;
        if ((ns5Var != null && ns5Var.c0 && this.D3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof i5b)) {
                return;
            } else {
                layout = ((i5b) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            w71[] w71VarArr = (w71[]) spanned.getSpans(0, spanned.length(), w71.class);
            if (w71VarArr == null || w71VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(w71VarArr[w71VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof i5b)) {
                return;
            }
            i5b i5bVar = (i5b) view;
            primaryHorizontal = (i5bVar.getRightDrawableWidth() / 2.0f) + i5bVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        qcb qcbVar = this.S1;
        qcbVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        ns5 ns5Var2 = this.C3;
        if (ns5Var2 != null) {
            ns5Var2.f(true);
            this.C3 = null;
        }
        ns5 ns5Var3 = new ns5(getContext(), 3);
        ns5Var3.r(!z);
        ns5Var3.v(charSequence);
        ns5Var3.q(0.0f, (iArr[0] + primaryHorizontal) - (an.M(16.0f) + this.v0));
        ns5Var3.setTranslationY(((iArr[1] - an.M(100.0f)) - (view.getHeight() / 2.0f)) + an.M((z ? 18 : 0) + 4.33f));
        ns5Var3.d = 3000L;
        ns5Var3.setPadding(an.M(16.0f) + this.v0, 0, an.M(16.0f) + this.v0, 0);
        ns5Var3.u0 = new oi(ns5Var3, (byte) 8);
        ns5Var3.y();
        qcbVar.addView(ns5Var3, tzg.c(100.0f, -1));
        this.C3 = ns5Var3;
        this.D3 = view;
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new z98(this.a, dm3.n(A1.owner_id), new mab(this, (byte) 3), this.K0, context, A1).show();
    }

    @Override // e11, d01
    public final boolean z() {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    public final long z1() {
        if (this.G2 != null && this.H2) {
            long j = this.R1;
            if (j != 0) {
                return j;
            }
        }
        return mfe.h(this.a).e();
    }

    public final void z2(int i, Context context, boolean z) {
        LinearLayout j = de9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = an.M(64.0f);
        int i2 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.u0(i2, this.K0));
        msd M2 = qsd.M(i2);
        krd krdVar = this.K0;
        frameLayout.setBackground(I);
        qsd.j(frameLayout, I, M2, null, krdVar);
        j.addView(frameLayout, tzg.t(64, 64, 49, 0, 6, 0, 0));
        tj9 tj9Var = new tj9(context);
        tj9Var.setScaleType(ImageView.ScaleType.CENTER);
        tj9Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(tj9Var, tzg.r(64, 64, 17));
        tj9Var.d();
        TextView b = c9h.b(context, 20.0f, ord.A6, true, null);
        b.setGravity(17);
        b.setText(qo6.M0(z ? 2131749871 : 2131749777, null));
        j.addView(b, tzg.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = c9h.b(context, 14.0f, ord.z6, false, null);
        b2.setGravity(17);
        b2.setText(qo6.a0(null, null, z ? 2131749872 : 2131749778, qo6.c0(Math.max(10, i))));
        j.addView(b2, tzg.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        alertDialog$Builder.o();
    }
}
