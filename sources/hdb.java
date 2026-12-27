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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public class hdb extends e11 implements m28 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final nbb A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public TL_stars.SavedStarGift C2;
    public ls5 C3;
    public lfb D2;
    public View D3;
    public hh7 E2;
    public String F2;
    public TL_stars.TL_starGiftUnique G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public tcb M2;
    public boolean N2;
    public qbb O2;
    public boolean P2;
    public rs9 Q2;
    public final long R1;
    public final int[] R2;
    public final rbb S1;
    public zc S2;
    public final mbb T1;
    public int T2;
    public final gs4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public k85 W1;
    public final HashSet W2;
    public k85 X1;
    public tt9 X2;
    public final pbb Y1;
    public gr2 Y2;
    public final ddb Z1;
    public boolean Z2;
    public final nbb a2;
    public fbb a3;
    public final nj6 b2;
    public Float b3;
    public final nld c2;
    public jcb c3;
    public final nj6 d2;
    public ValueAnimator d3;
    public final y71 e2;
    public gr2 e3;
    public final y71 f2;
    public boolean f3;
    public boolean g2;
    public TL_wallet.nftItem g3;
    public a85 h2;
    public jve h3;
    public final FrameLayout i2;
    public kve i3;
    public final nj6 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public fdb n2;
    public View n3;
    public boolean o2;
    public ba9 o3;
    public final nbb p2;
    public boolean p3;
    public final ec[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final vk2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final vk2 w2;
    public TLRPC.PaymentForm w3;
    public boolean x2;
    public final gr2[] x3;
    public final nbb y2;
    public final n9b y3;
    public final TextView z2;
    public int z3;

    public hdb(Context context, int i, long j, bqd bqdVar, View view) {
        super(context, (e) null, false, false, bqdVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new jcb(0, 0);
        this.f3 = true;
        this.x3 = new gr2[1];
        this.y3 = new n9b(this, (byte) 15);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, an.M(82.0f) / (an.q.y + an.m));
        this.w = true;
        this.b = new ye6((byte) 26, context, this);
        rbb rbbVar = new rbb(this, context);
        this.S1 = rbbVar;
        mbb mbbVar = new mbb(this, context);
        this.T1 = mbbVar;
        mbbVar.setAdapter(new wp0((byte) 7, context, this));
        G2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = fqd.b5;
        hrd.h(i2, bqdVar, view2);
        FrameLayout.LayoutParams e = hyg.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(mbbVar, hyg.e(-1, -1, q28.D1));
        G(i2);
        an.F2(this.m1);
        rbbVar.addView(this.m1, hyg.e(-1, -1, q28.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        nbb nbbVar = new nbb(this, context, (byte) 0);
        this.a2 = nbbVar;
        nbbVar.setOrientation(1);
        nbbVar.setPadding(an.M(14.0f) + this.v0, an.M(16.0f), an.M(14.0f) + this.v0, an.M(68.0f));
        rbbVar.addView(nbbVar, hyg.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        rw2.t(textView, 1, 40.0f);
        int i4 = fqd.xi;
        hrd.X(textView, i4, bqdVar);
        linearLayout.addView(textView, hyg.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        hrd.X(textView2, fqd.t6, bqdVar);
        linearLayout.addView(textView2, hyg.t(-1, 20, 1, 0, 3, 0, 0));
        nbbVar.addView(linearLayout, hyg.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        nj6 nj6Var = new nj6(context, bqdVar);
        this.b2 = nj6Var;
        int i5 = fqd.k5;
        hrd.X(nj6Var, i5, bqdVar);
        nj6Var.setTextSize(1, 12.0f);
        nj6Var.setGravity(17);
        nj6Var.setLineSpacing(an.M(2.0f), 1.0f);
        hrd.G(nj6Var, fqd.Rc, bqdVar);
        nj6Var.setDisablePaddingsOffsetY(true);
        nbbVar.addView(nj6Var, hyg.t(-2, -2, 1, 4, -2, 4, 16));
        nj6Var.setVisibility(8);
        nld nldVar = new nld(context, bqdVar);
        this.c2 = nldVar;
        nbbVar.addView(nldVar, hyg.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        nj6 nj6Var2 = new nj6(context, bqdVar);
        this.d2 = nj6Var2;
        hrd.X(nj6Var2, i5, bqdVar);
        nj6Var2.setTextSize(1, 12.0f);
        nj6Var2.setGravity(17);
        nj6Var2.setLineSpacing(an.M(2.0f), 1.0f);
        hrd.G(nj6Var2, i4, bqdVar);
        nj6Var2.setDisablePaddingsOffsetY(true);
        nj6Var2.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        nbbVar.addView(nj6Var2, hyg.t(-2, -2, 1, 4, 2, 4, 8));
        nj6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = fqd.c6;
        f3a W = fqd.W(fqd.u0(i6, bqdVar), 21, 21);
        drd M = hrd.M(i6);
        linearLayout2.setBackground(W);
        hrd.j(linearLayout2, W, null, M, bqdVar);
        vk2 vk2Var = new vk2(24, bqdVar, context);
        this.w2 = vk2Var;
        int i7 = fqd.b7;
        int i8 = fqd.d7;
        int i9 = fqd.e7;
        vk2Var.b(i7, i8, i9);
        vk2Var.setDrawUnchecked(true);
        vk2Var.a(false, false);
        vk2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(vk2Var, hyg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = fqd.d5;
        hrd.X(textView3, i10, bqdVar);
        rw2.q(14.0f, 1, 2131750269, textView3, null);
        linearLayout2.addView(textView3, hyg.t(-2, -2, 16, 9, 0, 0, 0));
        nbbVar.addView(linearLayout2, hyg.t(-2, -2, 1, 0, -4, 0, 4));
        y4h.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new k9b(this, (byte) 26));
        linearLayout2.setVisibility(8);
        nbb nbbVar2 = new nbb(this, context, (byte) 1);
        this.p2 = nbbVar2;
        nbbVar2.setOrientation(1);
        nbbVar2.setPadding(an.M(4.0f) + this.v0, an.M(24.0f), an.M(4.0f) + this.v0, an.M(66.0f));
        rbbVar.addView(nbbVar2, hyg.e(-1, -1, 55));
        ec[] ecVarArr = {r8, r8, r8};
        this.q2 = ecVarArr;
        ec ecVar = new ec(bqdVar, context, false);
        ecVar.a(R.drawable.menu_feature_unique, oo6.M0(2131749731, null), oo6.M0(2131749234, null));
        nbbVar2.addView(ecVarArr[0], hyg.o(-1, -2));
        ec ecVar2 = new ec(bqdVar, context, false);
        ecVar2.a(R.drawable.menu_feature_tradable, oo6.M0(2131749725, null), oo6.M0(2131749232, null));
        nbbVar2.addView(ecVarArr[1], hyg.o(-1, -2));
        ec ecVar3 = new ec(bqdVar, context, false);
        ecVar3.a(R.drawable.menu_wear, oo6.M0(2131749229, null), oo6.M0(2131749230, null));
        nbbVar2.addView(ecVarArr[2], hyg.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = fqd.X6;
        hrd.h(i11, bqdVar, view3);
        nbbVar2.addView(view3, hyg.n(1.0f / an.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        linearLayout3.setOrientation(0);
        f3a W2 = fqd.W(fqd.u0(i6, bqdVar), 6, 6);
        drd M2 = hrd.M(i6);
        linearLayout3.setBackground(W2);
        hrd.j(linearLayout3, W2, null, M2, bqdVar);
        vk2 vk2Var2 = new vk2(24, bqdVar, context);
        this.t2 = vk2Var2;
        vk2Var2.b(i7, i8, i9);
        vk2Var2.setDrawUnchecked(true);
        vk2Var2.a(false, false);
        vk2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(vk2Var2, hyg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        hrd.X(textView4, i10, bqdVar);
        rw2.q(14.0f, 1, 2131750277, textView4, null);
        linearLayout3.addView(textView4, hyg.t(-2, -2, 16, 9, 0, 0, 0));
        nbbVar2.addView(linearLayout3, hyg.t(-2, -2, 1, 0, 0, 0, 4));
        y4h.b(linearLayout3, 0.025f, 1.5f);
        nbb nbbVar3 = new nbb(this, context, (byte) 2);
        this.y2 = nbbVar3;
        nbbVar3.setOrientation(1);
        nbbVar3.setPadding(an.M(4.0f) + this.v0, an.M(20.0f), an.M(4.0f) + this.v0, an.M(66.0f));
        rbbVar.addView(nbbVar3, hyg.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        hrd.X(textView5, i10, bqdVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(an.o());
        nbbVar3.addView(textView5, hyg.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        hrd.X(textView6, i10, bqdVar);
        textView6.setTextSize(1, 14.0f);
        dd9.p(textView6, 17, null, 2131749700);
        nbbVar3.addView(textView6, hyg.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(bqdVar, context, false);
        ecVar4.a(R.drawable.menu_feature_unique, oo6.M0(2131749706, null), oo6.M0(2131749707, null));
        nbbVar3.addView(r6[0], hyg.o(-1, -2));
        ec ecVar5 = new ec(bqdVar, context, false);
        ecVar5.a(R.drawable.menu_feature_cover, oo6.M0(2131749704, null), oo6.M0(2131749705, null));
        nbbVar3.addView(r6[1], hyg.o(-1, -2));
        ec ecVar6 = new ec(bqdVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(R.drawable.menu_verification, oo6.M0(2131749702, null), oo6.M0(2131749703, null));
        nbbVar3.addView(ecVarArr2[2], hyg.o(-1, -2));
        nbb nbbVar4 = new nbb(this, context, (byte) 3);
        this.A2 = nbbVar4;
        nbbVar4.setOrientation(1);
        nbbVar4.setPadding(an.M(4.0f) + this.v0, an.M(10.0f), an.M(4.0f) + this.v0, an.M(92.0f));
        rbbVar.addView(nbbVar4, hyg.e(-1, -1, 55));
        ec ecVar7 = new ec(bqdVar, context, false);
        ecVar7.a(R.drawable.menu_feature_unique, oo6.M0(2131749651, null), oo6.M0(2131749652, null));
        nbbVar4.addView(r7[0], hyg.o(-1, -2));
        ec ecVar8 = new ec(bqdVar, context, false);
        ecVar8.a(R.drawable.menu_random, oo6.M0(2131749649, null), oo6.M0(2131749650, null));
        nbbVar4.addView(r7[1], hyg.o(-1, -2));
        ec ecVar9 = new ec(bqdVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(R.drawable.menu_feature_affect, oo6.M0(2131749647, null), oo6.M0(2131749648, null));
        nbbVar4.addView(ecVarArr3[2], hyg.o(-1, -2));
        nbbVar.setAlpha(1.0f);
        nbbVar2.setAlpha(0.0f);
        nbbVar3.setAlpha(0.0f);
        nbbVar4.setAlpha(0.0f);
        ddb ddbVar = new ddb(context, bqdVar, new n9b(this, (byte) 16), new k9b(this, (byte) 27), new k9b(this, (byte) 28), new k9b(this, (byte) 29), new yab(this, (byte) 0), new yab(this, (byte) 1), new yab(this, (byte) 2), new yab(this, (byte) 3));
        this.Z1 = ddbVar;
        ddbVar.Q.c.setOnClickListener(new k9b(this, (byte) 23));
        int i12 = this.v0;
        ddbVar.setPadding(i12, 0, i12, 0);
        rbbVar.addView(ddbVar, hyg.e(-1, -2, 55));
        yt ytVar = this.l1;
        this.I1 = true;
        ytVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        hrd.h(i2, bqdVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        hrd.h(i11, bqdVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, hyg.a(-1.0f, 1.0f / an.p, 55));
        y71 g = uwb.g(24, bqdVar, context, true);
        this.e2 = g;
        g.i(oo6.M0(2131747396, null), false, true);
        g.g(null, false);
        FrameLayout.LayoutParams d = hyg.d(-1, 48.0f, q28.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = an.M(14.0f) + this.v0;
        d.rightMargin = an.M(14.0f) + this.v0;
        frameLayout.addView(g, d);
        rbbVar.addView(frameLayout, hyg.e(-1, 72, 87));
        y71 y71Var = new y71(bqdVar, context, true);
        y71Var.setRoundRadius(24);
        y71Var.e();
        this.f2 = y71Var;
        y71Var.i(oo6.M0(2131749601, null), false, true);
        y71Var.setVisibility(8);
        y71Var.setOnClickListener(new k9b(this, (byte) 24));
        FrameLayout.LayoutParams d2 = hyg.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(y71Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        hrd.h(i2, bqdVar, frameLayout2);
        nj6 nj6Var3 = new nj6(context, null);
        this.j2 = nj6Var3;
        nj6Var3.setTextSize(1, 12.0f);
        hrd.X(nj6Var3, i4, bqdVar);
        hrd.G(nj6Var3, i4, bqdVar);
        nj6Var3.setGravity(17);
        frameLayout2.addView(nj6Var3, hyg.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        rbbVar.addView(frameLayout2, hyg.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new obb(this, (byte) 0));
        linearLayout3.setOnClickListener(new k9b(this, (byte) 25));
        gs4 gs4Var = new gs4(context);
        this.U1 = gs4Var;
        rbbVar.addView(gs4Var, hyg.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(an.M(6.0f) + this.v0, 0, an.M(6.0f) + this.v0, 0);
        rbbVar.addView(frameLayout3, hyg.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        an.F2(this.n1);
        rbbVar.addView(this.n1, hyg.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        pbb pbbVar = new pbb(context);
        this.Y1 = pbbVar;
        rbbVar.addView(pbbVar, hyg.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        an.o2(new sw9(pbbVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean D1(int i, TL_stars.StarGift starGift) {
        if (!w88.p(starGift)) {
            return false;
        }
        ft ftVar = wp7.w1(i).r4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !ftVar.s.f;
    }

    public static boolean F1(int i, long j) {
        return j >= 0 ? aee.h(i).e() == j : xg2.w(5, wp7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            return aee.h(i).e() == j;
        }
        TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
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
        long n = cm3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(n));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-n));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(nld nldVar, String str, String str2, float f, float f2, bqd bqdVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return nldVar.g(str, str2, null, null);
        }
        float M = an.M(f);
        TextView ibbVar = new ibb(nldVar.getContext(), M);
        ibbVar.setTypeface(an.r1("fonts/rmono.ttf"));
        int i = 0;
        ibbVar.setTextSize(0, M);
        ibbVar.setLineSpacing(an.O(f2), 1.0f);
        hrd.X(ibbVar, fqd.A6, bqdVar);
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
                spannableStringBuilder.setSpan(new yw4(fqd.s6, bqdVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        ibbVar.setText(spannableStringBuilder);
        return nldVar.d(ibbVar, str);
    }

    public static void W0(nld nldVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = oo6.M0(2131750267, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = oo6.M0(2131750260, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = oo6.M0(2131750268, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        nldVar.f(str, starGiftAttribute.name, y1(starGiftAttribute.rarity, numArr), null, numArr[0]);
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
        spannableString.setSpan(new gr2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new gr2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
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
        oo6 D0 = oo6.D0();
        return oo6.a0(null, null, 2131742129, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String s1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? oo6.M0(2131750070, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return cz6.l(r3.num, ',', sb);
    }

    public static String y1(r7c r7cVar, Integer[] numArr) {
        if (r7cVar instanceof w7c) {
            numArr[0] = -12539616;
            return oo6.M0(2131749308, null);
        }
        if (r7cVar instanceof v7c) {
            numArr[0] = -15619394;
            return oo6.M0(2131749309, null);
        }
        if (r7cVar instanceof t7c) {
            numArr[0] = -6988581;
            return oo6.M0(2131749311, null);
        }
        if (r7cVar instanceof u7c) {
            numArr[0] = -4229632;
            return oo6.M0(2131749310, null);
        }
        if (!(r7cVar instanceof s7c)) {
            return "";
        }
        int i = ((s7c) r7cVar).permille;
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
        if (!w88.p(A1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = oo6.M0(2131749784, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131749376, null);
        if (f1()) {
            alertDialog$Builder.j(oo6.M0(2131750312, null), new dab(this, (byte) 2));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(oo6.M0(2131747396, null), null);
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
        if (!g09.B(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || w88.p(tL_starGiftUnique)) {
            return false;
        }
        c F = c.F(this.a);
        return c.b(tL_starGiftUnique.owner_address, F.A()) || F.D().c(tL_starGiftUnique.gift_address);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        zc zcVar = new zc(this, (byte) 13);
        this.S2 = zcVar;
        return zcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, ng5 ng5Var) {
        vcd vcdVar;
        m3c t1 = t1();
        if (t1 == null) {
            if (ng5Var != null) {
                ng5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            aed aedVar = new aed();
            aedVar.keep_on_profile = this.B3;
            aedVar.stargift = t1;
            aedVar.tmp_password = bArr;
            vcdVar = aedVar;
        } else {
            vcd vcdVar2 = new vcd();
            vcdVar2.stargift = t1;
            vcdVar2.tmp_password = bArr;
            vcdVar = vcdVar2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(vcdVar, new sl1(this, ng5Var, twoStepVerificationActivity, z));
    }

    public final void C2(boolean z, df dfVar, e31 e31Var, Runnable runnable) {
        e31Var.d();
        aee h = aee.h(this.a);
        ogc ogcVar = h.y;
        if (ogcVar != null && ogcVar.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        ogc ogcVar2 = h.y;
        if (ogcVar2 == null) {
            Z1(z, e31Var, runnable);
        } else {
            C1(ogcVar2.tmp_password, null, z, new ng5(this, z, e31Var, runnable, dfVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D2(int i, boolean z, hj8 hj8Var) {
        int i2;
        ls5 ls5Var;
        tcb tcbVar;
        ValueAnimator valueAnimator = this.d3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d3 = null;
        }
        ddb ddbVar = this.Z1;
        if (i != 1) {
            an.r(ddbVar.t0);
        }
        if (!this.f3) {
            this.b3 = Float.valueOf(this.S1.b());
        }
        jcb jcbVar = this.c3;
        this.c3 = new jcb(jcbVar == null ? (byte) 0 : jcbVar.b, i);
        zc zcVar = this.S2;
        int finalHeight = ddbVar.getFinalHeight();
        int o1 = o1();
        if (this.c3.d(1)) {
            FrameLayout frameLayout = this.k2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                zcVar.H(finalHeight, o1 + i2);
                if (this.c3.b == 0 && (tcbVar = this.M2) != null) {
                    tcbVar.c();
                }
                jcb jcbVar2 = this.c3;
                nbb nbbVar = this.A2;
                nbb nbbVar2 = this.y2;
                nbb nbbVar3 = this.p2;
                nbb nbbVar4 = this.a2;
                if (z) {
                    jcbVar2.c = 1.0f;
                    O1();
                    nbbVar4.setVisibility(i == 0 ? 0 : 8);
                    nbbVar3.setVisibility(i == 1 ? 0 : 8);
                    nbbVar2.setVisibility(i == 2 ? 0 : 8);
                    nbbVar.setVisibility(i != 3 ? 8 : 0);
                    F2();
                    if (hj8Var != null) {
                        hj8Var.run();
                    }
                } else {
                    nbbVar4.setVisibility(jcbVar2.b(0) ? 0 : 8);
                    nbbVar3.setVisibility(this.c3.b(1) ? 0 : 8);
                    nbbVar2.setVisibility(this.c3.b(2) ? 0 : 8);
                    nbbVar.setVisibility(this.c3.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.d3 = ofFloat;
                    ofFloat.addUpdateListener(new gfa(this, (byte) 16));
                    this.d3.addListener(new gbb(this, i, hj8Var));
                    this.d3.setInterpolator(c93.h);
                    this.d3.setDuration(320L);
                    this.d3.start();
                    jcb jcbVar3 = this.c3;
                    vg0[] vg0VarArr = ddbVar.d;
                    byte b = jcbVar3.a;
                    byte b2 = jcbVar3.b;
                    if (b != b2) {
                        qi9 x = vg0VarArr[b].getImageReceiver().x();
                        qi9 x2 = vg0VarArr[b2].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                    }
                }
                ls5Var = this.C3;
                if (ls5Var == null) {
                    ls5Var.f(true);
                    this.C3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        zcVar.H(finalHeight, o1 + i2);
        if (this.c3.b == 0) {
            tcbVar.c();
        }
        jcb jcbVar22 = this.c3;
        nbb nbbVar5 = this.A2;
        nbb nbbVar22 = this.y2;
        nbb nbbVar32 = this.p2;
        nbb nbbVar42 = this.a2;
        if (z) {
        }
        ls5Var = this.C3;
        if (ls5Var == null) {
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
                return peer != null && cm3.n(peer) == aee.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, A) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void E2(boolean z) {
        hdb hdbVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        wp7.g1().edit().putInt("statusgiftpage", 3).apply();
        boolean I1 = I1(this.a, A1());
        boolean z2 = !I1;
        boolean I12 = I1(this.a, A1());
        y71 y71Var = this.e2;
        if (I12) {
            wp7.w1(this.a).B5(p1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            hdbVar = this;
        } else {
            long p1 = p1();
            if (p1 >= 0) {
                if (!aee.h(this.a).p()) {
                    p51 P = j().P(R.raw.star_premium_2, an.S2(oo6.M0(2131750303, null), -1, 2, new n9b(this, (byte) 7), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                wp7 w1 = wp7.w1(this.a);
                y71Var.setLoading(true);
                wp7.w1(this.a).I0().a(p1, new n7e((Object) this, (Object) w1, p1, (byte) 8));
                return;
            }
            hdbVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = A1.id;
            wp7.w1(hdbVar.a).B5(hdbVar.p1(), tL_inputEmojiStatusCollectible, A1, null);
        }
        ye9 ye9Var = hdbVar.Z1.M[1];
        if (I1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750305;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750302;
        }
        ye9Var.a(i, oo6.M0(i2, null), true);
        if (hdbVar.x2) {
            hdbVar.dismiss();
            return;
        }
        hj8 hj8Var = new hj8((byte) 14, (Object) hdbVar, z2);
        if (hdbVar.c3.c(0)) {
            hj8Var.run();
        } else {
            hdbVar.D2(0, true, hj8Var);
        }
        y71Var.i(oo6.M0(2131747396, null), !hdbVar.f3, true);
        y71Var.g(null, !hdbVar.f3);
        y71Var.setOnClickListener(new k9b(hdbVar, (byte) 15));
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
        mbb mbbVar = this.T1;
        mbbVar.setPosition(B1 ? 1 : 0);
        mbbVar.D(false);
        if (this.D2 == null || B1(true) || this.D2.e() >= this.D2.c()) {
            return;
        }
        this.D2.a();
    }

    public final boolean H1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!g09.B(tL_starGiftUnique) || !w88.p(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.g3 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || cm3.n(peer) != aee.h(this.a).e()) {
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

    public final void K1(df dfVar, hh7 hh7Var) {
        dfVar.dismiss();
        this.J2 = true;
        l2(hh7Var, null);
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
            p51 Q = w51.b0(T).Q(R.raw.error, 36, oo6.M0(2131748191, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void M1(long j) {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (this.e2.U || A1 == null || D1(this.a, A1) || H1(A1)) {
            return;
        }
        if (w88.p(A1) && !wp7.w1(this.a).r4.C0.f) {
            e T = LaunchActivity.T();
            dismiss();
            if (T != null) {
                T.presentFragment(new zjd());
                return;
            }
            return;
        }
        if (w88.p(A1)) {
            if (this.G2 == null || !this.H2 || j == aee.h(this.a).e()) {
                a1(A1, j, null, true, null);
                return;
            }
            f75 f75Var = new f75(getContext(), this.K0, A1, j);
            f75Var.E1 = new oq1((Object) this, (Object) f75Var, (Object) A1, j, (byte) 9);
            f75Var.show();
            return;
        }
        il ilVar = A1.resale_ton_only ? il.b : il.a;
        if (this.G2 == null || !this.H2 || j == aee.h(this.a).e()) {
            this.e2.setLoading(true);
            tfb.u(this.a, ilVar).E(A1, j, null, true, new w9b(this, null, ilVar, A1, j, null, true));
        } else {
            f75 f75Var2 = new f75(getContext(), this.K0, A1, j);
            f75Var2.E1 = new kr1(this, f75Var2, A1, j, ilVar, (byte) 2);
            f75Var2.show();
        }
    }

    public final void N1() {
        fbb fbbVar = this.a3;
        if (fbbVar != null && !fbbVar.L) {
            fbbVar.dismiss();
        }
        String u1 = u1();
        fbb fbbVar2 = new fbb(this, getContext(), u1, u1, this.K0);
        this.a3 = fbbVar2;
        fbbVar2.m2 = new d79(this, (byte) 18);
        fbbVar2.show();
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
        pbb pbbVar = this.Y1;
        rbb rbbVar = this.S1;
        this.a2.setAlpha(this.c3.a(0));
        this.p2.setAlpha(this.c3.a(1));
        this.y2.setAlpha(this.c3.a(2));
        this.A2.setAlpha(this.c3.a(3));
        FrameLayout frameLayout = this.i2;
        frameLayout.setAlpha(1.0f - this.c3.a(4));
        ddb ddbVar = this.Z1;
        ddbVar.d(this.c3);
        ImageView imageView = ddbVar.V;
        if (this.c3.c(0) && (A1 = A1()) != null && !A1.crafted) {
            if (wp7.w1(this.a).r4.C0.f) {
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
            if (G1(this.a, cm3.n(A1.owner_id))) {
                hh7 hh7Var = this.E2;
                if (hh7Var != null) {
                    TLRPC.Message message = hh7Var.k;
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
                pbbVar.setAlpha(this.c3.a(0) * Utilities.l(an.B1(rbbVar.b() - pbbVar.getHeight(), 0.0f, an.M(32.0f))));
                rbbVar.c();
                rbbVar.invalidate();
                frameLayout.setVisibility(this.c3.c(4) ? 8 : 0);
                F2();
            }
        }
        int i = 8;
        imageView.setVisibility(i);
        pbbVar.setAlpha(this.c3.a(0) * Utilities.l(an.B1(rbbVar.b() - pbbVar.getHeight(), 0.0f, an.M(32.0f))));
        rbbVar.c();
        rbbVar.invalidate();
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
            w51.c0("NULL_ERROR");
            return;
        }
        byte b = 0;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new hrc(), new l9b(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                w88.v(getContext(), this.a, this.K0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                w51.e0(tL_error);
                return;
            } else {
                uwb.v(null, 2131750605, w51.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = oo6.M0(2131749766, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = fqd.d5;
        hrd.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((oo6.a0 ? 5 : 3) | 48);
        textView.setText(an.X2(oo6.M0(2131749770, null)));
        linearLayout.addView(textView, hyg.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(oo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), oo6.a0 ? 0 : an.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        hrd.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((oo6.a0 ? 5 : 3) | 48);
        textView2.setText(an.X2(oo6.M0(2131749769, null)));
        if (oo6.a0) {
            linearLayout2.addView(textView2, hyg.o(-1, -2));
            linearLayout2.addView(imageView, hyg.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, hyg.o(-2, -2));
            linearLayout2.addView(textView2, hyg.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(oo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), oo6.a0 ? 0 : an.M(11.0f), 0);
        hrd.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        hrd.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((oo6.a0 ? 5 : 3) | 48);
        textView3.setText(an.X2(oo6.M0(2131749768, null)));
        if (oo6.a0) {
            linearLayout3.addView(textView3, hyg.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, hyg.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, hyg.o(-2, -2));
            linearLayout3.addView(textView3, hyg.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(oo6.M0(2131749765, null), new pfa(this, (byte) 18));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            hrd.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            dd9.p(textView4, (oo6.a0 ? i : 3) | 48, null, 2131749767);
            linearLayout.addView(textView4, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(oo6.M0(2131747396, null), null);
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
        if (!w88.B(A1)) {
            xhb.r1(getContext(), this.a, A1, new cbb(this, A1, (byte) 2), this.K0);
        } else if (f1()) {
            V1();
        } else {
            w88.v(getContext(), this.a, this.K0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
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
        jve jveVar = this.h3;
        if (jveVar != null) {
            i = ((e) jveVar.c).currentAccount;
            if (!gye.G(i, jveVar.a.slug)) {
                jve jveVar2 = this.h3;
                gye gyeVar = jveVar2.c.s0;
                if (gyeVar == null || (nftitem = jveVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(gyeVar.T0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    w51 j3 = j();
                    bqd bqdVar = this.K0;
                    TL_stars.TL_starGiftUnique A1 = A1();
                    ArrayList arrayList2 = new ArrayList(wp7.w1(i2).r4.F0.f);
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
                            tfb v = tfb.v(i2, z);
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
                            spannableString.setSpan(new hbb(new boolean[1], i2, context, bqdVar, j, str9, str6), 0, spannableString.length(), 33);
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
                        spannableString2.setSpan(new hbb(new boolean[1], i2, context, bqdVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        A1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = oo6.V(null, null, 2131742549, objArr);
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
                        V = oo6.V(null, null, 2131742550, spannableStringBuilder, w50.g(1, arrayList3));
                    }
                    p51 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    t41 t41Var = M.e;
                    if (t41Var instanceof w41) {
                        TextView textView = ((w41) t41Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            jve jveVar3 = this.h3;
            dismiss();
            Objects.requireNonNull(jveVar3);
            an.i3(new xia(jveVar3, (byte) 28), 250L);
        }
    }

    public final void S1() {
        if (aee.h(this.a).p() && (I1(this.a, A1()) || this.Z2)) {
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
        long n = cm3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(oo6.a0(null, null, 2131749699, cz6.l(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131749701, null));
        if (!aee.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            gr2 gr2Var = this.Y2;
            if (gr2Var == null) {
                gr2Var = new gr2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = gr2Var;
            }
            spannableStringBuilder.setSpan(gr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        y71 y71Var = this.e2;
        y71Var.i(spannableStringBuilder, true, true);
        y71Var.g(null, true);
        y71Var.setOnClickListener(new k9b(this, (byte) 12));
        this.Z1.setWearPreview(wp7.w1(this.a).f2(n));
        D2(2, true, null);
    }

    public final void T1(boolean z) {
        int i;
        hh7 hh7Var = this.E2;
        int i2 = 0;
        if (hh7Var != null) {
            TLRPC.Message message = hh7Var.k;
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
            alertDialog$Builder.a.V = oo6.M0(2131749643, null);
            alertDialog$Builder.a.X = oo6.a0(null, null, 2131749644, oo6.x(i, true));
            w50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(A1.gift_address) && !wp7.w1(this.a).r4.z.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = oo6.M0(2131749658, null);
            alertDialog$Builder2.a.X = oo6.M0(2131749659, null);
            w50.v(null, 2131747396, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, A1.gift_id, A1.getDocument(), A1.title);
            if (c1()) {
                gcb gcbVar = this.Z1.Q;
                TL_stars.TL_starGiftUnique A12 = A1();
                if (A12 == null) {
                    gcbVar.getClass();
                } else {
                    while (true) {
                        ecb[] ecbVarArr = gcbVar.n;
                        if (i2 >= ecbVarArr.length) {
                            break;
                        }
                        ecb ecbVar = ecbVarArr[i2];
                        TL_stars.StarGift starGift = ecbVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            ecbVar.a(A12, true);
                            break;
                        }
                        i2++;
                    }
                    gcbVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new u9b(this, b));
        if (this.X2 == null) {
            tt9 tt9Var = new tt9(this.a, A1.gift_id);
            this.X2 = tt9Var;
            tt9Var.a();
        }
        this.Z1.Q.setOnAddGift(new cbb(this, A1, b));
        this.Z1.Q.setOnClose(new zab(this, b));
        this.Z1.Q.setOnPendingTap(new zab(this, (byte) 2));
        D2(4, true, null);
    }

    public final w51 U0() {
        uz0 uz0Var = this.c;
        p51.a(uz0Var, new lbb(this, uz0Var));
        return new w51(uz0Var, this.K0);
    }

    public final void U1(long j) {
        byte b = 0;
        if (j <= 0 || !nee.c(wp7.w1(this.a).c2(j))) {
            new w85(getContext(), this.a, j, null, new q9b(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, an.X2(oo6.a0(null, null, 2131743191, cm3.s(j)))).k(false);
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        byte b = 0;
        if (A1 == null || !A1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = oo6.M0(2131750142, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131749515, null);
            alertDialog$Builder.j(oo6.M0(2131750312, null), new dab(this, b));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (f1()) {
            c98 c98Var = new c98(this.a, this.K0, new x9b(this, r5, A1, (byte) 1), getContext());
            c98[] c98VarArr = {c98Var};
            il ilVar = il.b;
            long j = A1.getResellAmount(ilVar).b;
            c98Var.t1 = true;
            c98Var.u1 = j;
            c98Var.q1.setText(oo6.M0(2131750142, null));
            if (j > 0) {
                String b2 = hl.j(j, ilVar).b();
                EditTextBoldCursor editTextBoldCursor = c98Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                c98Var.v1 = true;
                editTextBoldCursor.setText(b2);
                c98Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            c98Var.z0(c98Var.r1);
            c98VarArr[0].show();
        }
    }

    public final void W1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            c98[] c98VarArr = new c98[1];
            c98VarArr[0] = new c98(this.a, this.K0, new x9b(this, c98VarArr, A1, (byte) 0), getContext());
            ft ftVar = wp7.w1(this.a).r4;
            c98 c98Var = c98VarArr[0];
            boolean z = (A1 == null || !A1.onchain_sale) ? ftVar.t.f : A1.fixed_sale;
            c98Var.w1 = z;
            if (!c98Var.t1) {
                c98Var.q1.setText(oo6.M0(z ? 2131749390 : 2131749377, null));
            }
            c98Var.z0(c98Var.r1);
            c98VarArr[0].show();
        }
    }

    public final void X0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        tcb tcbVar;
        Runnable runnable;
        Runnable m59Var;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = oo6.M0(2131750267, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = oo6.M0(2131750260, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = oo6.M0(2131750268, null);
            c = 0;
        }
        if (this.N2 || ((tcbVar = this.M2) != null && tcbVar.o)) {
            ycb ycbVar = new ycb(getContext(), this.K0, new u9b(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            nld nldVar = this.c2;
            tableRow.addView(new mld(nldVar, M0), layoutParams);
            tableRow.addView(new kld(nldVar, ycbVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            nldVar.addView(tableRow);
            tcb tcbVar2 = this.M2;
            if (tcbVar2 != null) {
                if (c == 0) {
                    tcbVar2.d = ycbVar;
                }
                if (c == 1) {
                    tcbVar2.c = ycbVar;
                }
                if (c == 2) {
                    tcbVar2.b = ycbVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        u71[] u71VarArr = new u71[1];
        Integer[] numArr = new Integer[1];
        String y1 = y1(starGiftAttribute.rarity, numArr);
        boolean z = this.Q2 != null && (q1() instanceof TL_stars.TL_starGiftUnique);
        if (z) {
            m59Var = new oma((Object) this, (Object) starGiftAttribute, (byte) 26);
        } else {
            if (!(starGiftAttribute.rarity instanceof s7c)) {
                runnable = null;
                TableRow f = this.c2.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
                u71VarArr[0] = (u71) ((kld) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof kld) {
                    kld kldVar = (kld) childAt;
                    if (kldVar.getChildCount() > 0 && (kldVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) kldVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (v71 v71Var : (v71[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), v71.class)) {
                                v71Var.n = an.M(1.0f);
                                int u0 = fqd.u0(fqd.C6, this.K0);
                                Integer num = v71Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(u0);
                                    v71Var.f = num;
                                }
                                v71Var.h = num.intValue() == u0 ? 0.12f : 0.14f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new oab(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), an.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    xa1 xa1Var = new xa1(getContext(), fqd.u0(fqd.C6, this.K0));
                    xa1Var.setContentDescription(oo6.M0(2131749611, null));
                    xa1Var.setOnClickListener(new nsa(f, (byte) 8));
                    y4h.b(xa1Var, 0.15f, 1.5f);
                    viewGroup.addView(xa1Var, hyg.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new ir3(runnable, (byte) 10));
                return;
            }
            m59Var = new m59((Object) this, (Object) zArr, (Object) starGiftAttribute, (Object) u71VarArr, (byte) 29);
        }
        runnable = m59Var;
        TableRow f2 = this.c2.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
        u71VarArr[0] = (u71) ((kld) f2.getChildAt(1)).getChildAt(0);
        if (z) {
        }
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            bqd bqdVar = this.K0;
            y71 y71Var = this.e2;
            Objects.requireNonNull(y71Var);
            byte b = 8;
            sh7 sh7Var = new sh7(y71Var, b);
            w51 j = j();
            n9b n9bVar = new n9b(this, b);
            HashMap hashMap = w88.a;
            if (A1 == null || TextUtils.isEmpty(A1.slug)) {
                return;
            }
            lbd lbdVar = new lbd();
            lbdVar.slug = A1.slug;
            w88.s(context, i, lbdVar, Boolean.valueOf(A1.fixed_sale), bqdVar, sh7Var, j, new vg5(A1, context, i, bqdVar, w88.j(A1), n9bVar), null);
        }
    }

    public final void Y0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        bqd bqdVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hrd.s(imageView, i3, bqdVar, mode);
        linearLayout.addView(imageView, hyg.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = fqd.l5;
        hrd.X(textView, i4, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, hyg.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            hrd.s(imageView2, i4, this.K0, mode);
            linearLayout.addView(imageView2, hyg.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1(long j) {
        ls5 ls5Var = this.C3;
        if (ls5Var != null) {
            ls5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T == null || nee.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == aee.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void Z0(m3c m3cVar, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            tfb.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        p8c p8cVar = updates.update;
        if (p8cVar instanceof wbc) {
            message = ((wbc) p8cVar).message;
        } else {
            if (updates.updates != null) {
                for (int i = 0; i < updates.updates.size(); i++) {
                    p8c p8cVar2 = updates.updates.get(i);
                    if (p8cVar2 instanceof wbc) {
                        message = ((wbc) p8cVar2).message;
                        break;
                    }
                }
            }
            message = null;
        }
        if (message == null) {
            tfb.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift != null && (!(m3cVar instanceof p3c) ? !(!(m3cVar instanceof n3c) ? !(m3cVar instanceof o3c) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((o3c) m3cVar).slug) : savedStarGift.saved_id != ((n3c) m3cVar).saved_id) : savedStarGift.msg_id == ((p3c) m3cVar).msg_id)) {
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
                lfb lfbVar = this.D2;
                if (lfbVar != null) {
                    lfbVar.d();
                } else {
                    tfb.v(this.a, false).M(this.R1);
                }
                an.h3(runnable);
                return;
            }
        }
        if (this.D2 == null) {
            tfb.v(this.a, false).M(p1());
        }
        this.N2 = true;
        this.C2 = null;
        this.B2 = false;
        hh7 hh7Var = new hh7(this.a, message, false, false);
        hh7Var.Z5();
        l2(hh7Var, this.D2);
        this.s3 = null;
        this.N2 = false;
        an.h3(runnable);
    }

    public final void Z1(boolean z, e31 e31Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        vi viVar = new vi((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = viVar;
        twoStepVerificationActivity.d0 = r1();
        twoStepVerificationActivity.F0(new hxa(this, runnable, e31Var, twoStepVerificationActivity));
    }

    public final void a1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, f75 f75Var) {
        w51 j2;
        lfb lfbVar = this.D2;
        if (f75Var != null) {
            uz0 uz0Var = f75Var.c;
            an.x1(uz0Var.findFocus());
            j2 = new w51(uz0Var, this.K0);
        } else {
            j2 = j();
        }
        byte b = 0;
        w88.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.K0, new aab(this, f75Var, b), j2, new bab(this, f75Var, b), new cab(lfbVar, tL_starGiftUnique, b), null, null);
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
        ls5 ls5Var = this.C3;
        if (ls5Var != null) {
            ls5Var.f(true);
            this.C3 = null;
        }
        if (A2()) {
            return;
        }
        hh7 hh7Var = this.E2;
        if (hh7Var != null && (message3 = hh7Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    hh7 hh7Var2 = this.E2;
                    if (hh7Var2 != null && (message2 = hh7Var2.k) != null) {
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
                        int e = currentTime <= i2 ? 0 : dd9.e(Math.max(0, i2 - currentTime), 86400.0f, 1);
                        y75 y75Var = new y75();
                        y75Var.a = oo6.M0(2131749780, null);
                        y75Var.c = true;
                        y75Var.d = e;
                        y75Var.e = new di(this, currentTime, i2, e, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        a85 a85Var = new a85(context2, i4, false, hm0.a(i4).b(), null, y75Var, this.K0);
                        a85[] a85VarArr = {a85Var};
                        a85Var.show();
                        return;
                    }
                }
                hh7 hh7Var3 = this.E2;
                if (hh7Var3 == null || (message = hh7Var3.k) == null) {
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
                        y75 y75Var2 = new y75();
                        y75Var2.a = oo6.M0(2131749780, null);
                        y75Var2.c = true;
                        y75Var2.d = e;
                        y75Var2.e = new di(this, currentTime2, i2, e, a85VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        a85 a85Var2 = new a85(context22, i42, false, hm0.a(i42).b(), null, y75Var2, this.K0);
                        a85[] a85VarArr2 = {a85Var2};
                        a85Var2.show();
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
        hh7 hh7Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (hh7Var != null) {
            TLRPC.MessageAction messageAction = hh7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!hh7Var.a4() || ((hh7.E0(this.E2.k) > aee.h(this.a).e() ? 1 : (hh7.E0(this.E2.k) == aee.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && G1(this.a, cm3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) wp7.w1(this.a).r4.L3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                int g = ((int) wp7.w1(this.a).r4.L3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
    public final void b2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, ege egeVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder X2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
            str = nee.l(b2);
            chat = b2;
        } else {
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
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
        linearLayout.addView(new icb(getContext(), A1, chat), hyg.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        hrd.X(textView, fqd.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            X2 = spannableStringBuilder;
        } else {
            X2 = an.X2(j2 > 0 ? oo6.K("Gift2TransferPriceText", (int) j2, ',', r1(), cm3.s(j)) : oo6.a0(null, null, 2131749779, r1(), str));
        }
        textView.setText(X2);
        linearLayout.addView(textView, hyg.t(-1, -2, 48, 24, 4, 24, 4));
        nld nldVar = new nld(getContext(), this.K0);
        W0(nldVar, tfb.i(A1.attributes, TL_stars.starGiftAttributeModel.class));
        W0(nldVar, tfb.i(A1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        W0(nldVar, tfb.i(A1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(A1.slug) && (A1.flags & 256) != 0) {
            vk0.h();
            nldVar.g(oo6.M0(2131749251, null), w50.i("~", vk0.f(A1.value_currency, vk0.h().g(A1.value_currency), A1.value_amount, true)), null, null);
        }
        linearLayout.addView(nldVar, hyg.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? xhb.b1(oo6.a0(null, null, 2131749786, Integer.valueOf((int) j2))) : oo6.M0(2131749787, null), new r92(egeVar, (byte) 3));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        df dfVar = alertDialog$Builder.a;
        dfVar.Y0 = z;
        dfVar.show();
    }

    public final boolean c1() {
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || A1.crafted || w88.p(A1)) {
            return false;
        }
        if (wp7.w1(this.a).r4.C0.f) {
            TL_wallet.nftItem I2 = I2();
            c[] cVarArr = c.U;
            if (I2 != null) {
                TL_stars.StarGift starGift = I2.gift;
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                    return true;
                }
            }
        }
        if (!G1(this.a, cm3.n(A1.owner_id))) {
            return false;
        }
        hh7 hh7Var = this.E2;
        if (hh7Var != null) {
            TLRPC.Message message = hh7Var.k;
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

    public final void c2(long j, ege egeVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            hh7 hh7Var = this.E2;
            if (hh7Var == null || (message = hh7Var.k) == null) {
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
        b2(j, j2, null, true, egeVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d1() {
        if (this.g3 == null && t1() != null) {
            hh7 hh7Var = this.E2;
            if (hh7Var != null) {
                TLRPC.Message message = hh7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean a4 = hh7Var.a4();
                            boolean z = hh7.E0(this.E2.k) == aee.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return G1(this.a, cm3.n(peer));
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
        m3c t1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        ls5 ls5Var = this.C3;
        if (ls5Var != null) {
            ls5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 != null || (t1 = t1()) == null) {
            return;
        }
        hh7 hh7Var = this.E2;
        long j4 = this.R1;
        if (hh7Var != null) {
            TLRPC.MessageAction messageAction = hh7Var.k.action;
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
            z4 = tL_messageActionStarGift.prepaid_upgrade ? cm3.n(tL_messageActionStarGift.from_id) != this.E2.d1() : tL_messageActionStarGift.upgrade_separate;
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
            textView.setText(oo6.M0(z3 ? 2131750278 : 2131750279, null));
        } else if (z2) {
            textView.setText(oo6.M0(2131750276, null));
        } else {
            textView.setText(oo6.M0(2131750277, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        vk2 vk2Var = this.t2;
        vk2Var.a(z5, false);
        if (this.s3 == null) {
            tfb.v(this.a, false).H(j2, new q9b(this, (byte) 2));
        } else if (j3 > j || this.w3 != null) {
            e2();
            return;
        }
        if (j3 > j || this.w3 != null) {
            return;
        }
        this.v3 = true;
        icd icdVar = new icd();
        if (TextUtils.isEmpty(str)) {
            TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = vk2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = t1;
            icdVar.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = wp7.w1(this.a).n1(j4);
            icdVar.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = nz0.u(this.K0, false);
        if (u != null) {
            e1c e1cVar = new e1c();
            icdVar.theme_params = e1cVar;
            e1cVar.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(icdVar, new ebb(this, (byte) 0));
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.M3;
        ddb ddbVar = this.Z1;
        if (i != i3) {
            if (i == q28.i4) {
                ddbVar.setInWallet(this.j3 == null && this.g3 == null && B2(A1()));
                return;
            }
            return;
        }
        if (this.D2 == ((kfb) objArr[1])) {
            gcb gcbVar = ddbVar.Q;
            if (gcbVar == null || !gcbVar.m0) {
                G2();
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        tt9 tt9Var = this.X2;
        if (tt9Var != null) {
            tt9Var.b();
            this.X2 = null;
        }
        p51.h(this.c);
        tcb tcbVar = this.M2;
        if (tcbVar != null) {
            tcbVar.a();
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
            boolean z = (this.g3 == null && !E1(A1()) && ((A1 = A1()) == null || (peer = A1.host_id) == null || cm3.n(peer) != aee.h(this.a).e())) ? false : true;
            HashMap hashMap = e88.a;
            if (A12 != null && !TextUtils.isEmpty(A12.gift_address) && !TextUtils.isEmpty(A12.owner_address) && !TextUtils.isEmpty(A12.slug) && !z && A12.offer_min_amount > 0 && (((arrayList = A12.resell_amount) == null || arrayList.isEmpty()) && wp7.w1(i).r4.C0.f)) {
                long n = cm3.n(A12.owner_id);
                if ((n == 0 || n != aee.h(i).e()) && (TextUtils.isEmpty(A12.owner_address) || (A = c.F(i).A()) == null || !c.b(A12.owner_address, A))) {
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
        y7c y7cVar;
        hh7 hh7Var = this.E2;
        if (hh7Var != null) {
            TLRPC.MessageAction messageAction = hh7Var.k.action;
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
                tcb tcbVar = this.M2;
                ddb ddbVar = this.Z1;
                if (tcbVar == null) {
                    tcbVar = new tcb(ddbVar);
                    this.M2 = tcbVar;
                }
                ArrayList arrayList = this.s3;
                ddb ddbVar2 = tcbVar.a;
                ArrayList arrayList2 = tcbVar.g;
                ArrayList arrayList3 = tcbVar.f;
                ArrayList arrayList4 = tcbVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((rcb) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = tfb.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    rcb rcbVar = new rcb(ddbVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (ddbVar2.isAttachedToWindow() && rcbVar.c) {
                        rcbVar.d.H();
                    }
                    arrayList4.add(rcbVar);
                }
                ArrayList j4 = tfb.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new qcb((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = tfb.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new scb((TL_stars.starGiftAttributePattern) obj4));
                }
                ddbVar.setPreviewingAttributes(this.s3);
                long j6 = this.R1;
                if (z) {
                    z2 = true;
                    ddbVar.i(1, oo6.M0(2131749939, null), oo6.a0(null, null, 2131749940, cm3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    ddbVar.i(1, oo6.M0(2131749717, null), oo6.M0(2131749718, null), null);
                }
                y71 y71Var = this.e2;
                y71Var.setFilled(z2);
                y71Var.g(null, z2);
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.u3 != null) {
                        for (int i7 = 0; i7 < this.u3.size(); i7++) {
                            y7cVar = (y7c) this.u3.get(i7);
                            if (y7cVar.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    y7cVar = null;
                    ArrayList arrayList5 = this.t3;
                    FrameLayout frameLayout = this.k2;
                    if (arrayList5 == null || y7cVar == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.j2.setText(an.J2(an.S2("**" + oo6.M0(2131749736, null) + "**", -1, 0, new n9b(this, (byte) 4), null), false, an.M(0.6666667f), an.M(0.66f)));
                    }
                    F2();
                    gr2[] gr2VarArr = this.x3;
                    if (z) {
                        y71Var.i(xhb.c1(oo6.a0(null, null, 2131749944, Long.valueOf(j2)), 1.13f, gr2VarArr), true, true);
                    } else {
                        y71Var.i(xhb.c1(oo6.a0(null, null, 2131749743, Long.valueOf(j2)), 1.13f, gr2VarArr), true, true);
                    }
                } else {
                    y71Var.i(oo6.M0(2131751740, null), true, true);
                }
                y71Var.setOnClickListener(new k9b(this, (byte) 14));
                View view = this.r2;
                ec[] ecVarArr = this.q2;
                LinearLayout linearLayout = this.s2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    ec ecVar = ecVarArr[0];
                    String M03 = oo6.M0(2131749731, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = oo6.a0(null, null, 2131749943, cm3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = oo6.M0(2131749733, null);
                    }
                    ecVar.a(R.drawable.menu_feature_unique, M03, M0);
                    ec ecVar2 = ecVarArr[i];
                    String M04 = oo6.M0(2131749728, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = cm3.r(this.a, j6);
                        M02 = oo6.a0(null, null, 2131749942, objArr);
                    } else {
                        M02 = oo6.M0(2131749730, null);
                    }
                    ecVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ecVarArr[b].a(R.drawable.menu_feature_tradable, oo6.M0(2131749725, null), z ? oo6.a0(null, null, 2131749941, cm3.r(this.a, j6)) : oo6.M0(2131749727, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ecVarArr[0].a(R.drawable.menu_feature_unique, oo6.M0(2131749731, null), oo6.M0(2131749234, null));
                    ecVarArr[1].a(R.drawable.menu_feature_tradable, oo6.M0(2131749725, null), oo6.M0(2131749232, null));
                    ecVarArr[2].a(R.drawable.menu_wear, oo6.M0(2131749229, null), oo6.M0(2131749230, null));
                }
                an.h3(new p9b(this, j2, b));
            }
        }
    }

    public final boolean f1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || TextUtils.isEmpty(A1.slug)) {
            return false;
        }
        if (this.g3 == null && !H1(A1) && !E1(A1) && (!w88.B(A1) || !F1(this.a, cm3.n(A1.owner_id)))) {
            return false;
        }
        ft ftVar = wp7.w1(this.a).r4;
        if (ftVar.C0.f) {
            return ftVar.s.f || ftVar.t.f || H1(A1);
        }
        return false;
    }

    public final void f2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A2() || I2() == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        y75 y75Var = new y75();
        y75Var.a = oo6.M0(2131749780, null);
        y75Var.b = true;
        y75Var.e = new abb(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        a85 a85Var = new a85(context, i, false, hm0.a(i).b(), null, y75Var, this.K0);
        a85[] a85VarArr = {a85Var};
        a85Var.show();
    }

    public final boolean g1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        return (!this.g2 || !this.H2 || this.G2 == null || A1 == null || A1.resell_amount == null || z1() != aee.h(this.a).e() || D1(this.a, A1) || H1(A1)) ? false : true;
    }

    public final void g2(ArrayList arrayList, int i, xm7 xm7Var) {
        if (i >= arrayList.size()) {
            return;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i);
        jt2 jt2Var = new jt2((d01) this, (Object) arrayList, i, (Object) xm7Var, (byte) 8);
        xm7 xm7Var2 = new xm7((Object) this, (Object) tL_starGiftUnique, (Object) xm7Var, (byte) 14);
        int i2 = this.a;
        c F = c.F(i2);
        long e = aee.h(i2).e();
        uab uabVar = new uab((Object) jt2Var, (Object) xm7Var2, (byte) 1);
        ybd ybdVar = new ybd();
        ybdVar.peer = wp7.w1(i2).n1(e);
        ybdVar.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(ybdVar, new oc((byte) 0), new lg5(this, uabVar, F, i2, e, tL_starGiftUnique, jt2Var, xm7Var2));
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = oo6.M0(2131750144, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131750145, null);
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            alertDialog$Builder.j(oo6.M0(2131747370, null), new bbb(this, A1, (byte) 1));
        }
        g09.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void i1(long j, inc incVar, long j2, e31 e31Var, a85 a85Var) {
        TL_wallet.nftItem I2 = I2();
        TL_stars.TL_starGiftUnique A1 = A1();
        if (I2 == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.g3 != null;
        String r1 = r1();
        e31Var.d();
        fab fabVar = new fab(this, j2, e31Var, j, A1, I2, a85Var, z, r1);
        if (incVar != null) {
            fabVar.a(incVar);
            return;
        }
        ybd ybdVar = new ybd();
        ybdVar.peer = wp7.w1(this.a).n1(j);
        ybdVar.slug = A1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(ybdVar, new oc(b), new ex0((Object) this, (Object) e31Var, (Object) a85Var, (Object) fabVar, (byte) 15));
    }

    public final SpannableStringBuilder i2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = cm3.q(wp7.w1(this.a).f2(cm3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return an.S2(oo6.a0(null, null, 2131749920, w50.i("@", q)), -1, 0, new gab(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    @Override // d01, si0
    public w51 j() {
        return new w51(this.m2, this.K0);
    }

    public final void j1(long j, ege egeVar) {
        TLRPC.Message message;
        long n;
        long j2;
        m3c t1 = t1();
        if (t1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                hh7 hh7Var = this.E2;
                if (hh7Var == null || (message = hh7Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = cm3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.R1;
            }
            long j3 = n;
            if (j2 <= 0) {
                udd uddVar = new udd();
                uddVar.stargift = t1;
                uddVar.to_id = wp7.w1(this.a).n1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(uddVar, new g27(this, egeVar, j, j3, (byte) 2));
                return;
            }
            tfb v = tfb.v(this.a, false);
            if (!v.e) {
                v.o(new oh9((Object) this, (Object) v, j, (Object) egeVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = t1;
            tL_inputInvoiceStarGiftTransfer.to_id = wp7.w1(this.a).n1(j);
            icd icdVar = new icd();
            icdVar.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = nz0.u(this.K0, false);
            if (u != null) {
                e1c e1cVar = new e1c();
                icdVar.theme_params = e1cVar;
                e1cVar.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(icdVar, new dm5(this, tL_inputInvoiceStarGiftTransfer, j, j3, egeVar));
        }
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return i2(starGift.released_by);
    }

    public final void k1() {
        m3c t1;
        long j;
        y71 y71Var = this.e2;
        if (y71Var.U || (t1 = t1()) == null) {
            return;
        }
        hh7 hh7Var = this.E2;
        String str = null;
        long j2 = 0;
        if (hh7Var != null) {
            TLRPC.MessageAction messageAction = hh7Var.k.action;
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
            y71Var.setLoading(true);
            vk2 vk2Var = this.t2;
            if (j > 0) {
                ydd yddVar = new ydd();
                yddVar.keep_original_details = vk2Var.a.q;
                yddVar.stargift = t1;
                ConnectionsManager.getInstance(this.a).sendRequest(yddVar, new z2b(this, t1, (byte) 3));
                return;
            }
            int i = 0;
            tfb v = tfb.v(this.a, false);
            if (!v.e) {
                v.o(new oma((Object) this, (Object) v, (byte) 29));
                return;
            }
            rdd rddVar = new rdd();
            rddVar.form_id = this.w3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = vk2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = t1;
                rddVar.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = wp7.w1(this.a).n1(this.R1);
                rddVar.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<n4c> arrayList = this.w3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                n4c n4cVar = arrayList.get(i);
                i++;
                j2 += n4cVar.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(rddVar, new wv0((Object) this, (Object) str, (Object) t1, j2, (byte) 5));
        }
    }

    @Override // d01
    public final void l0() {
        ls5 ls5Var = this.C3;
        if (ls5Var != null) {
            ls5Var.f(true);
            this.C3 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:323:0x0360, code lost:
    
        if (G1(r53.a, cm3.n(r3)) != false) goto L159;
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
        r2 = oo6.a0(null, null, 2131750043, r35);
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
    
        r2 = oo6.a0(null, null, 2131750021, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x03e4, code lost:
    
        if (r23 == false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x03e6, code lost:
    
        r2 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x03eb, code lost:
    
        r2 = oo6.K(r2, (int) r10, ',', r35);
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
    
        r2 = oo6.H(',', r2, (int) r10);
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
    /* JADX WARN: Type inference failed for: r14v5, types: [gr2[], mld[], u71[]] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l2(hh7 hh7Var, lfb lfbVar) {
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
        nld nldVar;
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
        tcb tcbVar;
        boolean z14;
        String str5;
        String str6;
        boolean z15;
        float f;
        String M05;
        nj6 nj6Var;
        int i7;
        int i8;
        TLObject f2;
        boolean z16;
        boolean z17;
        tcb tcbVar2;
        m3c t1;
        if (hh7Var == null || hh7Var.k == null) {
            return;
        }
        boolean z18 = false;
        this.B2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities3 = null;
        this.C2 = null;
        this.E2 = hh7Var;
        this.D2 = lfbVar;
        this.Y1.set(hh7Var);
        long e = aee.h(this.a).e();
        boolean z19 = hh7.E0(hh7Var.k) == e;
        TLRPC.MessageAction messageAction = hh7Var.k.action;
        boolean z20 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        ddb ddbVar = this.Z1;
        y71 y71Var = this.e2;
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
                        wp7 w1 = wp7.w1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        f2 = w1.f2(peer4 != null ? cm3.n(peer4) : hh7Var.d1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z21 = tL_messageActionStarGiftUnique.refunded;
                    o2(tL_starGiftUnique, z21, f2, tL_messageActionStarGiftUnique.message);
                    z12 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift4 = tL_messageActionStarGiftUnique.gift;
                    boolean z22 = (tL_messageActionStarGiftUnique.upgrade ^ true) == hh7Var.a4();
                    if (hh7.E0(hh7Var.k) == e) {
                        z22 = false;
                    }
                    if (!this.K2 && !this.L2 && this.E2 != null && (t1 = t1()) != null) {
                        this.K2 = true;
                        tfb.v(this.a, false).J(t1, new q9b(this, b));
                    }
                    if (this.N2 || (tcbVar2 = this.M2) == null || !tcbVar2.o || (r5 = tcbVar2.l) == null) {
                        z16 = z22;
                        z17 = z21;
                    } else {
                        z16 = z22;
                        if (starGift4 != null) {
                            z17 = z21;
                        } else {
                            z17 = z21;
                        }
                        tcbVar2.a();
                        this.M2 = null;
                        ddbVar.b.setAlpha(1.0f);
                        ddbVar.c.setAlpha(0.0f);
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
                        y71Var.setFilled(z9);
                        y71Var.i(oo6.M0(2131749660, str3), false, z9);
                        y71Var.setOnClickListener(new k9b(this, (byte) 21));
                    }
                    if (starGift2 != null) {
                        str5 = null;
                        str6 = null;
                    } else {
                        str5 = starGift2.owner_address;
                        str6 = starGift2.gift_address;
                    }
                    z15 = starGift2 == null && starGift2.host_id != null;
                    nj6 nj6Var2 = this.b2;
                    if (z11) {
                        f = 0.66f;
                        if (z15 && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                            nj6Var2.setVisibility(0);
                            nj6Var2.setText(an.J2(an.S2(oo6.M0(2131750059, null), -1, 0, new gab(this, str6, (byte) 2), null), true, an.M(2.6666667f), an.M(0.66f)));
                            hrd.X(nj6Var2, fqd.k5, this.K0);
                        } else if (TextUtils.isEmpty(str5) && TextUtils.isEmpty(str6) && z18 && !z14) {
                            nj6Var2.setVisibility(0);
                            if (z13) {
                                M05 = oo6.a0(null, null, (tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) ? 2131749965 : 2131749964, cm3.s(hh7.E0(hh7Var.k)));
                            } else {
                                M05 = oo6.M0((tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) ? 2131750058 : 2131750057, null);
                            }
                            nj6Var2.setText(M05);
                            hrd.X(nj6Var2, fqd.k5, this.K0);
                        } else {
                            nj6Var2.setVisibility(8);
                        }
                    } else {
                        f = 0.66f;
                        nj6Var2.setVisibility(0);
                        nj6Var2.setText(oo6.M0(2131749922, null));
                        hrd.X(nj6Var2, fqd.k7, this.K0);
                    }
                    nj6Var = this.d2;
                    if (z15 && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                        nj6Var.setVisibility(0);
                        nj6Var.setText(an.J2(an.S2(oo6.M0(2131750059, null), -1, 0, new gab(this, str6, (byte) 3), null), true, an.M(2.6666667f), an.M(f)));
                    } else if (z3 && !z11 && starGift2 != null && F1(this.a, p1()) && peer3 == null) {
                        nj6Var.setVisibility(0);
                        byte b2 = 12;
                        if (p1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z12) {
                                i7 = 0;
                                i8 = 2131749932;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i7 = 0;
                                spannableStringBuilder.setSpan(new gr2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i8 = 2131749935;
                            }
                            spannableStringBuilder.append((CharSequence) an.S2(oo6.M0(i8, null), -1, i7, new n9b(this, b2), null));
                            nj6Var.setText(an.J2(spannableStringBuilder, true, an.M(2.6666667f), an.M(f)));
                        } else {
                            nj6Var.setText(an.J2(an.S2(oo6.M0(z12 ? 2131750131 : 2131750132, null), -1, 0, new n9b(this, b2), null), true, an.M(2.6666667f), an.M(f)));
                        }
                    } else {
                        nj6Var.setVisibility(8);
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
        if (!this.N2 && (tcbVar = this.M2) != null && tcbVar.o && tcbVar.l != null) {
            tcbVar.a();
            this.M2 = null;
            ddbVar.b.setVisibility(0);
            ddbVar.c.setVisibility(4);
        }
        boolean a4 = z19 ? false : hh7Var.a4();
        TLRPC.Message message = hh7Var.k;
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
        String s = cm3.s(j5);
        boolean z30 = z19;
        boolean z31 = z6;
        boolean v = nee.v(wp7.w1(this.a).b2(Long.valueOf(j5)));
        boolean z32 = peer != null && cm3.n(peer) < 0;
        boolean I1 = I1(this.a, A1());
        u1();
        ddbVar.f(starGift, false, false, I1);
        ddbVar.setShowOptions(d1());
        if (z30) {
            if (i == 0 || starGift.title == null) {
                z7 = a4;
                tL_textWithEntities2 = tL_textWithEntities;
                str4 = null;
                M04 = oo6.M0(2131749806, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = a4;
                sb.append(starGift.title);
                sb.append(" #");
                tL_textWithEntities2 = tL_textWithEntities;
                M04 = cz6.l(i, ',', sb);
                str4 = null;
            }
            this.U2 = M04;
            CharSequence charSequence4 = str4;
            if (!z) {
                if (z4) {
                    charSequence4 = an.X2(oo6.M0(2131749863, str4));
                } else if (j > 0) {
                    charSequence4 = an.X2(oo6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = an.X2(oo6.M0(2131749870, null));
                }
            }
            ddbVar.i(0, M04, charSequence4, j2(starGift));
        } else {
            z7 = a4;
            tL_textWithEntities2 = tL_textWithEntities;
            if (!z32 || this.B2) {
                if ((z7 || z4) && j2 > 0) {
                    String str7 = null;
                    String M06 = oo6.M0(z7 ? 2131749803 : 2131749807, null);
                    this.U2 = M06;
                    if (z) {
                        starGift2 = starGift;
                    } else if (z7) {
                        starGift2 = starGift;
                        i2 = 0;
                        str7 = oo6.a0(null, null, 2131750027, s);
                        ddbVar.i(i2, M06, str7, j2(starGift2));
                    } else {
                        starGift2 = starGift;
                        str7 = oo6.M0(2131750026, null);
                    }
                    i2 = 0;
                    ddbVar.i(i2, M06, str7, j2(starGift2));
                } else {
                    starGift2 = starGift;
                    if (i == 0 || starGift2.title == null) {
                        M0 = oo6.M0(z7 ? 2131749803 : 2131749807, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift2.title);
                        sb2.append(" #");
                        M0 = cz6.l(i, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z) {
                        concat = null;
                        i3 = 0;
                    } else {
                        if (!v && t1() != null) {
                            hh7 hh7Var2 = this.E2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (hh7Var2 != null) {
                                TLRPC.MessageAction messageAction3 = hh7Var2.k.action;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z33 = tL_messageActionStarGift2.peer != null;
                                    hh7Var2.a4();
                                    hh7.E0(this.E2.k);
                                    aee.h(this.a).e();
                                    boolean z34 = z33;
                                    int g = ((int) wp7.w1(this.a).r4.L3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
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
                                    int g2 = ((int) wp7.w1(this.a).r4.L3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
                                charSequence = an.I2(an.U2(oo6.M0(2131749988, str2).replace(' ', (char) 160), new n9b(this, (byte) 10)), true);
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
                            M02 = oo6.a0(null, null, (!z4 || j2 <= 0) ? 2131750044 : 2131750043, s);
                        } else {
                            str2 = null;
                            M02 = oo6.M0(!z31 ? z32 ? 2131750051 : 2131750056 : z32 ? 2131750050 : 2131750055, null);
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
                    ddbVar.i(i3, M0, concat, j2(starGift2));
                }
                nldVar = this.c2;
                nldVar.removeAllViews();
                long n = peer2 == null ? cm3.n(peer2) : z7 ? e : j5;
                if (peer == null) {
                    j5 = cm3.n(peer);
                } else if (!z7) {
                    j5 = e;
                }
                TLRPC.User b22 = wp7.w1(this.a).b2(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = cm3.n(peer3);
                    this.c2.n(oo6.M0(2131749802, null), this.a, n2, new p9b(this, n2, (byte) 5), null, z32 ? null : new p9b(this, n2, (byte) 6));
                    j3 = j;
                } else {
                    if (n != e || z5 || z32) {
                        j3 = j;
                        this.c2.n(oo6.M0(2131750071, null), this.a, n, new p9b(this, n, (byte) 7), (n == e || n == 2666000 || nee.z(b22) || v || z32) ? null : oo6.M0(2131750162, null), z32 ? null : new p9b(this, n, (byte) 8));
                    } else {
                        j3 = j;
                    }
                    if (j5 != e || z32) {
                        this.c2.n(oo6.M0(2131749802, null), this.a, j5, new p9b(this, j5, (byte) 9), null, z32 ? null : new p9b(this, j5, (byte) 10));
                    }
                }
                nldVar.h(i9, oo6.M0(2131744413, null));
                if (starGift2.stars > 0) {
                    String M07 = oo6.M0(2131749713, null);
                    String concat2 = "⭐️ ".concat(oo6.E(starGift2.stars + j2, ','));
                    if (!b1() || z) {
                        r14 = 0;
                        charSequence3 = "";
                    } else {
                        r14 = 0;
                        charSequence3 = v71.b(oo6.H(',', "Gift2ButtonSell", (int) j3), new n9b(this, (byte) 14), this.K0, null);
                    }
                    nldVar.g(M07, xhb.j1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r14), r14, r14);
                }
                if (starGift2.limited && !z) {
                    xhb.K0(nldVar, this.a, starGift2, this.K0);
                }
                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text) && !z) {
                    nldVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
                }
                if (z7 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    gr2 gr2Var = this.e3;
                    if (gr2Var == null) {
                        i6 = 0;
                        gr2Var = new gr2(0, new edb(y71Var, fqd.u0(fqd.xi, this.K0)));
                        this.e3 = gr2Var;
                    } else {
                        i6 = 0;
                    }
                    spannableStringBuilder2.setSpan(gr2Var, i6, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M03 = oo6.M0(2131749741, null);
                    } else {
                        charSequence2 = null;
                        M03 = oo6.M0(2131749740, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M03);
                    y71Var.setFilled(true);
                    y71Var.i(spannableStringBuilder2, !this.f3, true);
                    y71Var.g(charSequence2, !this.f3);
                    y71Var.setOnClickListener(new k9b(this, (byte) 22));
                } else {
                    if (this.o2 || this.T1 == null || this.D2 == null || v1() < 0 || this.D2.b(v1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str3 = null;
                            z9 = true;
                            y71Var.setFilled(true);
                            y71Var.i(oo6.M0(2131747396, null), !this.f3, true);
                            y71Var.g(null, !this.f3);
                            y71Var.setOnClickListener(new k9b(this, (byte) 19));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            gr2 gr2Var2 = this.e3;
                            if (gr2Var2 == null) {
                                i5 = 0;
                                gr2Var2 = new gr2(0, new edb(y71Var, fqd.u0(fqd.xi, this.K0)));
                                this.e3 = gr2Var2;
                            } else {
                                i5 = 0;
                            }
                            z9 = true;
                            spannableStringBuilder3.setSpan(gr2Var2, i5, 1, 33);
                            str3 = null;
                            spannableStringBuilder3.append((CharSequence) oo6.M0(2131750069, null));
                            y71Var.setFilled(true);
                            y71Var.i(spannableStringBuilder3, !this.f3, true);
                            y71Var.g(null, !this.f3);
                            y71Var.setOnClickListener(new k9b(this, (byte) 18));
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
                        nj6 nj6Var22 = this.b2;
                        if (z11) {
                        }
                        nj6Var = this.d2;
                        if (z15) {
                        }
                        if (z3) {
                        }
                        nj6Var.setVisibility(8);
                        if (this.f3) {
                        }
                        this.n1.setTitle(this.U2);
                        G2();
                    }
                    y71Var.setFilled(false);
                    int b4 = this.D2.b(v1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) oo6.M0(2131749721, null));
                    Object obj = this.D2.get(b4);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                        z10 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z10 = true;
                        spannableStringBuilder4.setSpan(new ao(document, y71Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    y71Var.i(spannableStringBuilder4, this.f3 ^ z10, z10);
                    y71Var.g(null, this.f3 ^ z10);
                    y71Var.setOnClickListener(new m9b(this, b4, b3));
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
                nj6 nj6Var222 = this.b2;
                if (z11) {
                }
                nj6Var = this.d2;
                if (z15) {
                }
                if (z3) {
                }
                nj6Var.setVisibility(8);
                if (this.f3) {
                }
                this.n1.setTitle(this.U2);
                G2();
            }
            ddbVar.i(0, oo6.M0(2131749808, null), null, j2(starGift));
        }
        starGift2 = starGift;
        nldVar = this.c2;
        nldVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User b222 = wp7.w1(this.a).b2(Long.valueOf(n));
        if (peer3 == null) {
        }
        nldVar.h(i9, oo6.M0(2131744413, null));
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            xhb.K0(nldVar, this.a, starGift2, this.K0);
        }
        if (tL_textWithEntities2 != null) {
            nldVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
        }
        if (z7) {
        }
        if (this.o2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str3 = null;
        z9 = true;
        y71Var.setFilled(true);
        y71Var.i(oo6.M0(2131747396, null), !this.f3, true);
        y71Var.g(null, !this.f3);
        y71Var.setOnClickListener(new k9b(this, (byte) 19));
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
        nj6 nj6Var2222 = this.b2;
        if (z11) {
        }
        nj6Var = this.d2;
        if (z15) {
        }
        if (z3) {
        }
        nj6Var.setVisibility(8);
        if (this.f3) {
        }
        this.n1.setTitle(this.U2);
        G2();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            G(fqd.b5);
            ddb ddbVar = this.Z1;
            if (ddbVar != null) {
                ddbVar.l();
            }
            gr2 gr2Var = this.e3;
            if (gr2Var != null) {
                Drawable drawable = gr2Var.c;
                if (drawable instanceof edb) {
                    ((edb) drawable).d.setColor(fqd.u0(fqd.xi, this.K0));
                    y71 y71Var = this.e2;
                    if (y71Var != null) {
                        y71Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void m2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, lfb lfbVar) {
        float f;
        tcb tcbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.F2 = str;
        this.G2 = tL_starGiftUnique;
        this.D2 = lfbVar;
        byte b = 1;
        byte b2 = 0;
        this.H2 = (this.j3 != null || tL_starGiftUnique.resell_amount == null || F1(this.a, cm3.n(tL_starGiftUnique.owner_id)) || D1(this.a, tL_starGiftUnique) || H1(tL_starGiftUnique)) ? false : true;
        if (!this.N2 && (tcbVar = this.M2) != null && tcbVar.o && (tL_starGiftUnique2 = tcbVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            tcbVar.a();
            this.M2 = null;
            ddb ddbVar = this.Z1;
            ddbVar.b.setAlpha(1.0f);
            ddbVar.c.setAlpha(0.0f);
        }
        this.Y1.b(this.a, this.C2);
        o2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.j3;
        nj6 nj6Var = this.b2;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            nj6Var.setVisibility(8);
        } else {
            f = 0.66f;
            nj6Var.setText(an.J2(an.S2(oo6.M0(2131750059, null), -1, 0, new gab(this, str3, b2), null), true, an.M(2.6666667f), an.M(0.66f)));
            nj6Var.setVisibility(0);
            hrd.X(nj6Var, fqd.k5, this.K0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        nj6 nj6Var2 = this.d2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            nj6Var2.setVisibility(8);
        } else {
            nj6Var2.setText(an.J2(an.S2(oo6.M0(2131750059, null), -1, 0, new gab(this, str3, b), null), true, an.M(2.6666667f), an.M(f)));
            nj6Var2.setVisibility(0);
        }
        H2();
        if (this.H2) {
            p2(tL_starGiftUnique);
            this.e2.setOnClickListener(new k9b(this, (byte) 17));
        }
        boolean g1 = g1();
        y71 y71Var = this.f2;
        if ((y71Var.getVisibility() == 0) != g1) {
            y71Var.setVisibility(g1 ? 0 : 8);
            nbb nbbVar = this.a2;
            nbbVar.setPadding(nbbVar.getPaddingLeft(), nbbVar.getPaddingTop(), nbbVar.getPaddingRight(), an.M(g1 ? 124.0f : 68.0f));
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
    /* JADX WARN: Type inference failed for: r13v28, types: [gr2[], mld[], u71[]] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, nld] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [d01, e11, hdb] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, y71] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n2(TL_stars.SavedStarGift savedStarGift, lfb lfbVar) {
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
        tcb tcbVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.R1;
        this.B2 = F1(i6, j2);
        this.C2 = savedStarGift;
        this.D2 = lfbVar;
        this.E2 = null;
        boolean z6 = this.N2;
        ddb ddbVar = this.Z1;
        if (!z6 && (tcbVar = this.M2) != null && tcbVar.o && tcbVar.l != null) {
            tcbVar.a();
            this.M2 = null;
            ddbVar.b.setVisibility(0);
            ddbVar.c.setVisibility(4);
        }
        this.Y1.b(this.a, savedStarGift);
        String s = cm3.s(j2);
        long n = cm3.n(savedStarGift.from_id);
        boolean v = nee.v(wp7.w1(this.a).b2(Long.valueOf(n)));
        int g = ((int) wp7.w1(this.a).r4.L3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = aee.h(this.a).e();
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
            o2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? wp7.w1(this.a).f2(cm3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.B2 && e == n && i7 >= 0;
            boolean I1 = I1(this.a, A1());
            u1();
            ddbVar.f(starGift5, false, false, I1);
            ddbVar.setShowOptions(d1());
            ?? r2 = this.c2;
            r2.removeAllViews();
            ?? r34 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = oo6.M0(2131749806, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = cz6.l(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.U2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = an.X2(oo6.M0(2131749863, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? an.X2(oo6.H(',', "Gift2SelfInfoConvert", (int) j3)) : an.X2(oo6.M0(2131749870, null));
                    }
                }
                ddbVar.i(0, M03, charSequence3, j2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.B2) {
                    boolean z10 = this.B2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = oo6.M0(z10 ? 2131749807 : 2131749808, null);
                            this.U2 = M04;
                            ddbVar.i(0, M04, z8 ? null : this.B2 ? oo6.M0(2131750026, null) : null, j2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.c2.n(oo6.M0(2131750071, null), this.a, n, new p9b(this, n, (byte) 11), (n != j || n == 2666000 || v || nee.z(wp7.w1(this.a).b2(Long.valueOf(n))) || z7) ? null : oo6.M0(2131750162, null), new p9b(this, n, (byte) 12));
                            }
                            r2.g(oo6.M0(2131744413, null), oo6.a0(null, null, 2131742129, oo6.D0().r0().format(new Date(savedStarGift.date * 1000)), oo6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = oo6.M0(2131749713, null);
                            String concat = "⭐️ ".concat(oo6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (b1() || z8) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = v71.b(oo6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new n9b(this, (byte) 14), this.K0, null);
                            }
                            r2.g(M05, xhb.j1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                xhb.K0(r2, this.a, starGift2, this.K0);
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
                                gr2 gr2Var = this.e3;
                                if (gr2Var == null) {
                                    i5 = 0;
                                    gr2Var = new gr2(0, new edb(r7, fqd.u0(fqd.xi, this.K0)));
                                    this.e3 = gr2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(gr2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = oo6.M0(2131749741, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = oo6.M0(2131749740, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.f3, true);
                                r7.g(charSequence2, !this.f3);
                                r7.setOnClickListener(new yab(this, (byte) 5));
                            } else if (!this.o2 && z2 && this.T1 != null && this.D2 != null && v1() >= 0 && this.D2.b(v1()) >= 0) {
                                r7.setFilled(false);
                                int b = this.D2.b(v1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) oo6.M0(2131749721, null));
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
                                r7.setOnClickListener(new m9b(this, b, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(oo6.M0(2131747396, null), !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new yab(this, (byte) 7));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                gr2 gr2Var2 = this.e3;
                                if (gr2Var2 == null) {
                                    i4 = 0;
                                    gr2Var2 = new gr2(0, new edb(r7, fqd.u0(fqd.xi, this.K0)));
                                    this.e3 = gr2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(gr2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) oo6.M0(2131750069, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new yab(this, (byte) 6));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = oo6.M0(z10 ? 2131749807 : 2131749808, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = cz6.l(savedStarGift.gift_num, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z8 || !this.B2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && b1()) {
                            if (this.B2) {
                                a0 = oo6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = oo6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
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
                            a0 = oo6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = oo6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750044 : 2131750043, s);
                        }
                        SpannableStringBuilder X2 = an.X2(a0);
                        if (v || !b1()) {
                            z = true;
                            spannableStringBuilder = r34;
                        } else {
                            z = true;
                            spannableStringBuilder = an.I2(an.U2(oo6.M0(2131749988, str).replace(' ', (char) 160), new zab(this, (byte) 4)), true);
                        }
                        boolean z11 = z;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = X2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[2] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    ddbVar.i(i2, M0, charSequence, j2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.c2.n(oo6.M0(2131750071, null), this.a, n, new p9b(this, n, (byte) 11), (n != j || n == 2666000 || v || nee.z(wp7.w1(this.a).b2(Long.valueOf(n))) || z7) ? null : oo6.M0(2131750162, null), new p9b(this, n, (byte) 12));
                    r2.g(oo6.M0(2131744413, null), oo6.a0(null, null, 2131742129, oo6.D0().r0().format(new Date(savedStarGift.date * 1000)), oo6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = oo6.M0(2131749713, null);
                    String concat2 = "⭐️ ".concat(oo6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (b1()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, xhb.j1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        xhb.K0(r2, this.a, starGift2, this.K0);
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
                    r7.i(oo6.M0(2131747396, null), !this.f3, true);
                    r7.g(null, !this.f3);
                    r7.setOnClickListener(new yab(this, (byte) 7));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = oo6.M0(2131749808, null);
                    this.U2 = M06;
                    ddbVar.i(0, M06, null, i2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.c2.n(oo6.M0(2131750071, null), this.a, n, new p9b(this, n, (byte) 11), (n != j || n == 2666000 || v || nee.z(wp7.w1(this.a).b2(Long.valueOf(n))) || z7) ? null : oo6.M0(2131750162, null), new p9b(this, n, (byte) 12));
            r2.g(oo6.M0(2131744413, null), oo6.a0(null, null, 2131742129, oo6.D0().r0().format(new Date(savedStarGift.date * 1000)), oo6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = oo6.M0(2131749713, null);
            String concat22 = "⭐️ ".concat(oo6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (b1()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, xhb.j1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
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
            r7.i(oo6.M0(2131747396, null), !this.f3, true);
            r7.g(null, !this.f3);
            r7.setOnClickListener(new yab(this, (byte) 7));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b2 = 8;
        nj6 nj6Var = this.b2;
        if (z12) {
            nj6Var.setVisibility(0);
            nj6Var.setText(oo6.M0(2131749922, null));
            hrd.X(nj6Var, fqd.k7, this.K0);
            f = 0.66f;
            f2 = 2.6666667f;
        } else if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            f2 = 2.6666667f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.B2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                nj6Var.setVisibility(0);
                nj6Var.setText(oo6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750058 : 2131750057, null));
                hrd.X(nj6Var, fqd.k5, this.K0);
            } else {
                nj6Var.setVisibility(8);
            }
        } else {
            f = 0.66f;
            f2 = 2.6666667f;
            nj6Var.setText(an.J2(an.S2(oo6.M0(2131750059, null), -1, 0, new gab(this, str3, (byte) 7), null), true, an.M(2.6666667f), an.M(0.66f)));
            nj6Var.setVisibility(0);
            hrd.X(nj6Var, fqd.k5, this.K0);
        }
        nj6 nj6Var2 = this.d2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r14 = 0;
            nj6Var2.setText(an.J2(an.S2(oo6.M0(2131750059, null), -1, 0, new gab(this, str3, b2), null), true, an.M(f2), an.M(f)));
            nj6Var2.setVisibility(0);
        } else if (this.B2 && F1(this.a, j2)) {
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new gr2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) an.S2(oo6.M0(!savedStarGift.unsaved ? 2131749932 : 2131749935, null), -1, 0, new n9b(this, (byte) 12), null));
                nj6Var2.setText(an.J2(spannableStringBuilder5, true, an.M(f2), an.M(f)));
                z5 = false;
            } else {
                z5 = false;
                nj6Var2.setText(an.J2(an.S2(oo6.M0(!savedStarGift.unsaved ? 2131750131 : 2131750132, null), -1, 0, new n9b(this, (byte) 12), null), true, an.M(f2), an.M(f)));
            }
            nj6Var2.setVisibility(z5 ? 1 : 0);
            r14 = z5;
        } else {
            r14 = 0;
            nj6Var2.setVisibility(8);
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
    /* JADX WARN: Type inference failed for: r11v23, types: [java.lang.String, mld[], u71[]] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32, types: [java.lang.String, mld[], u71[]] */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v77 */
    /* JADX WARN: Type inference failed for: r13v79 */
    /* JADX WARN: Type inference failed for: r13v81 */
    /* JADX WARN: Type inference failed for: r13v82 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.String, mld[], u71[]] */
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
        ddb ddbVar;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        final byte b;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        nld nldVar;
        byte b2;
        byte b3;
        ?? r14;
        ?? r13;
        nld nldVar2;
        String str;
        TL_stars.starGiftAttributeOriginalDetails stargiftattributeoriginaldetails;
        float f;
        ddb ddbVar2;
        Class cls;
        Class cls2;
        Class<TL_stars.starGiftAttributeBackdrop> cls3;
        tcb tcbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        tcb tcbVar2;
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
        hh7 hh7Var;
        nld nldVar3;
        nld nldVar4;
        final byte b4;
        int i4;
        TL_wallet.nftItem nftitem;
        String str3;
        TL_wallet.nftItem nftitem2;
        String str4;
        fye fyeVar;
        tcb tcbVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = cm3.n(tL_starGiftUnique.owner_id);
        long n2 = cm3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.U2 = cz6.l(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.N2;
        ddb ddbVar3 = this.Z1;
        if (!z4 && (tcbVar3 = this.M2) != null && tcbVar3.o && (tL_starGiftUnique3 = tcbVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            tcbVar3.a();
            this.M2 = null;
            ddbVar3.b.setAlpha(1.0f);
            ddbVar3.c.setAlpha(0.0f);
        } else if (z4 && this.M2 == null) {
            this.M2 = new tcb(ddbVar3);
        }
        byte b5 = 0;
        boolean z5 = this.j3 == null;
        ddbVar3.setInWallet(z5 && this.g3 == null && B2(tL_starGiftUnique));
        TextPaint textPaint = ddbVar3.K;
        boolean z6 = z5 && G1(this.a, n);
        boolean z7 = z5 && G1(this.a, n2);
        boolean I1 = I1(this.a, A1());
        u1();
        ddbVar3.f(tL_starGiftUnique, z6, z7, I1);
        ddbVar3.setShowOptions(false);
        byte b6 = 10;
        byte b7 = 9;
        byte b8 = 8;
        byte b9 = 6;
        if (this.g3 != null) {
            if (this.i3 != null) {
                ddbVar3.j(new k9b(this, b5), this.h3 == null ? null : new k9b(this, b9), new k9b(this, b8), true);
                kve kveVar = this.i3;
                gye gyeVar = kveVar.b.s0;
                ddbVar3.setWalletCard((gyeVar == null || (nftitem2 = kveVar.a) == null || (str4 = nftitem2.address) == null || (fyeVar = (fye) gyeVar.f.get(str4)) == null || !fyeVar.b()) ? false : true);
            } else {
                ddbVar3.j(new k9b(this, b7), this.h3 == null ? null : new k9b(this, b6), new k9b(this, (byte) 11), tL_starGiftUnique.host_id != null);
            }
            jve jveVar = this.h3;
            if (jveVar != null) {
                i4 = ((e) jveVar.c).currentAccount;
                boolean G = gye.G(i4, jveVar.a.slug);
                jve jveVar2 = this.h3;
                gye gyeVar2 = jveVar2.c.s0;
                boolean z8 = (gyeVar2 == null || (nftitem = jveVar2.b) == null || (str3 = nftitem.address) == null || !str3.equals(gyeVar2.T0)) ? false : true;
                ye9 ye9Var = ddbVar3.N;
                i = 8;
                ye9Var.a(R.drawable.filled_card_color, oo6.M0(z8 ? 2131742545 : 2131742551, null), false);
                ye9Var.setAlpha((G || z8) ? 1.0f : 0.5f);
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
                spannableStringBuilder.append((CharSequence) " ");
                length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) "#".concat(oo6.E(tL_starGiftUnique.num, ',')));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                Class<TL_stars.starGiftAttributeBackdrop> cls4 = TL_stars.starGiftAttributeBackdrop.class;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) tfb.i(tL_starGiftUnique.attributes, cls4);
                if (ddbVar3.S || stargiftattributebackdrop == null) {
                    ddbVar = ddbVar3;
                    spannableStringBuilder.setSpan(new lm((byte) 2, q28.T2, false), length, spannableStringBuilder.length(), 33);
                } else {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(stargiftattributebackdrop.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
                    ddbVar = ddbVar3;
                }
                wallettransaction = this.j3;
                if (wallettransaction != null || x88.c(wallettransaction) == null) {
                    wallettransaction2 = this.j3;
                    if (wallettransaction2 == null) {
                        charSequence = oo6.M0(wallettransaction2.incoming ? 2131742517 : 2131742516, null);
                    } else {
                        if (tLObject != null) {
                            b = 1;
                            charSequence2 = an.X2(oo6.a0(null, null, 2131743331, cm3.t(tLObject)));
                        } else {
                            b = 1;
                            if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                                charSequence = null;
                                if (tL_textWithEntities != null || textPaint == null) {
                                    spannable = null;
                                } else {
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                                    hh7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                                    spannable = hh7.O5(o24.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                                }
                                ddb ddbVar4 = ddbVar;
                                ddbVar4.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                                this.n3 = null;
                                nld nldVar5 = this.c2;
                                nldVar5.removeAllViews();
                                if (z) {
                                    nldVar = nldVar5;
                                    b2 = b;
                                    b3 = 0;
                                } else {
                                    TLRPC.Peer peer = tL_starGiftUnique.host_id;
                                    String str5 = tL_starGiftUnique.owner_address;
                                    if (peer != null) {
                                        if (TextUtils.isEmpty(str5)) {
                                            nldVar4 = nldVar5;
                                            b4 = 0;
                                        } else {
                                            final String str6 = tL_starGiftUnique.owner_address;
                                            nldVar4 = nldVar5;
                                            b4 = 0;
                                            V0(nldVar4, oo6.M0(2131750060, null), str6, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: o9b
                                                public final /* synthetic */ hdb b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    byte b10 = b4;
                                                    String str7 = str6;
                                                    hdb hdbVar = this.b;
                                                    switch (b10) {
                                                        case 0:
                                                            an.g(str7);
                                                            hdbVar.j().Q(R.raw.copy, 36, oo6.M0(2131742646, null)).k(false);
                                                            break;
                                                        case 1:
                                                            an.g(str7);
                                                            hdbVar.j().Q(R.raw.copy, 36, oo6.M0(2131742646, null)).k(false);
                                                            break;
                                                        default:
                                                            an.g(str7);
                                                            hdbVar.j().Q(R.raw.copy, 36, oo6.M0(2131742646, null)).k(false);
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                        if (n2 != 0) {
                                            b3 = b4;
                                            this.n3 = ((kld) this.c2.p(oo6.M0(2131750061, null), this.a, n2, new p9b(this, n2, b4)).getChildAt(b)).getChildAt(b3);
                                            r14 = 0;
                                            r13 = b;
                                            cls4 = cls4;
                                            nldVar2 = nldVar4;
                                        } else {
                                            b3 = b4;
                                            b2 = b;
                                            nldVar = nldVar4;
                                        }
                                    } else {
                                        b3 = 0;
                                        if (TextUtils.isEmpty(str5)) {
                                            nld nldVar6 = nldVar5;
                                            if (n == 0) {
                                                nldVar3 = nldVar6;
                                                if (tL_starGiftUnique.owner_name != null) {
                                                    nldVar6.g(oo6.M0(2131749963, null), tL_starGiftUnique.owner_name, null, null);
                                                    nldVar3 = nldVar6;
                                                }
                                            } else {
                                                byte b10 = b;
                                                r14 = 0;
                                                this.n3 = ((kld) this.c2.p(oo6.M0(2131749963, null), this.a, n, new p9b(this, n, b)).getChildAt(b10 == true ? 1 : 0)).getChildAt(0);
                                                nldVar2 = nldVar6;
                                                r13 = b10;
                                            }
                                        } else {
                                            final String str7 = tL_starGiftUnique.owner_address;
                                            nldVar3 = nldVar5;
                                            V0(nldVar5, oo6.M0(2131749963, null), str7, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: o9b
                                                public final /* synthetic */ hdb b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    byte b102 = b;
                                                    String str72 = str7;
                                                    hdb hdbVar = this.b;
                                                    switch (b102) {
                                                        case 0:
                                                            an.g(str72);
                                                            hdbVar.j().Q(R.raw.copy, 36, oo6.M0(2131742646, null)).k(false);
                                                            break;
                                                        case 1:
                                                            an.g(str72);
                                                            hdbVar.j().Q(R.raw.copy, 36, oo6.M0(2131742646, null)).k(false);
                                                            break;
                                                        default:
                                                            an.g(str72);
                                                            hdbVar.j().Q(R.raw.copy, 36, oo6.M0(2131742646, null)).k(false);
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                        r14 = 0;
                                        r13 = b;
                                        nldVar2 = nldVar3;
                                    }
                                    X0(tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                                    X0(tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                                    X0(tfb.i(tL_starGiftUnique.attributes, cls4));
                                    String str8 = "+";
                                    if (!z) {
                                        if (this.E2 == null) {
                                            nldVar2.g(oo6.M0(2131749931, r14), oo6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(oo6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                                        } else if (this.J2) {
                                            nldVar2.g(oo6.M0(2131749931, r14), oo6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(oo6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                                        } else {
                                            TextView textView = (TextView) ((kld) nldVar2.g(oo6.M0(2131749931, r14), "", r14, r14).getChildAt(r13)).getChildAt(b3);
                                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                            xn6 xn6Var = new xn6(textView, an.M(90.0f), b3, this.K0);
                                            int i5 = fqd.A6;
                                            xn6Var.a(fqd.q1(0.21f, fqd.u0(i5, this.K0)), fqd.q1(0.08f, fqd.u0(i5, this.K0)));
                                            spannableStringBuilder3.setSpan(xn6Var, 0, r13, 33);
                                            textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                            if (!this.I2 && !this.J2 && (hh7Var = this.E2) != null) {
                                                this.I2 = r13;
                                                int i1 = hh7Var.i1();
                                                s5d s5dVar = new s5d();
                                                s5dVar.id.add(wp7.l1(i1));
                                                ConnectionsManager.getInstance(this.a).sendRequest(s5dVar, new f52(this, i1, (byte) 5));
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
                                                        SpannableString spannableString2 = new SpannableString(oo6.a0(null, null, 2131749236, str8 + oo6.E(Math.abs(round), ' ') + "%"));
                                                        spannableString2.setSpan(new ForegroundColorSpan(fqd.u0(round > 0 ? fqd.dk : fqd.k7, this.K0)), 0, spannableString2.length(), 33);
                                                        str2 = spannableString2;
                                                        String M0 = oo6.M0(2131749251, null);
                                                        if (str2 == null) {
                                                            str2 = w50.i("~", f2);
                                                        }
                                                        this.c2.f(M0, str2, oo6.M0(2131749250, null), new hxa((Object) this, (Object) tL_starGiftUnique, e, (byte) 10), null);
                                                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                                        if (stargiftattributeoriginaldetails == null) {
                                                            if ((stargiftattributeoriginaldetails.flags & 1) != 0) {
                                                                long n3 = cm3.n(stargiftattributeoriginaldetails.sender_id);
                                                                spannableString = new SpannableString(cm3.k(aee.w0, n3));
                                                                f = 14.0f;
                                                                spannableString.setSpan(new jbb(this, n3), 0, spannableString.length(), 33);
                                                            } else {
                                                                f = 14.0f;
                                                                spannableString = null;
                                                            }
                                                            long n4 = cm3.n(stargiftattributeoriginaldetails.recipient_id);
                                                            SpannableString spannableString3 = new SpannableString(cm3.k(aee.w0, n4));
                                                            spannableString3.setSpan(new kbb(this, n4), 0, spannableString3.length(), 33);
                                                            if (stargiftattributeoriginaldetails.message != null) {
                                                                TextPaint textPaint2 = new TextPaint(1);
                                                                textPaint2.setTextSize(an.M(f));
                                                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                                                hh7.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                                                spannable2 = hh7.O5(o24.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), false, null, 0), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), false);
                                                            } else {
                                                                spannable2 = null;
                                                            }
                                                            String replaceAll = oo6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                                                            if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                                                if (spannableString == null) {
                                                                    V = spannable2 == null ? oo6.V(null, null, 2131750264, spannableString3, replaceAll) : oo6.V(null, null, 2131750263, spannableString3, replaceAll, spannable2);
                                                                } else if (spannable2 == null) {
                                                                    V2 = oo6.V(null, null, 2131750266, spannableString, spannableString3, replaceAll);
                                                                    V = V2;
                                                                } else {
                                                                    V = oo6.V(null, null, 2131750265, spannableString, spannableString3, replaceAll, spannable2);
                                                                }
                                                                if (F1(this.a, cm3.n(tL_starGiftUnique.owner_id))) {
                                                                }
                                                                lld b11 = nldVar2.b(V);
                                                                b11.setFilled(true);
                                                                y7b y7bVar = (y7b) b11.getChildAt(0);
                                                                y7bVar.setTextSize(1, 12.0f);
                                                                y7bVar.setGravity(17);
                                                            } else if (spannable2 == null) {
                                                                V = oo6.V(null, null, 2131750262, spannableString, replaceAll);
                                                                if (F1(this.a, cm3.n(tL_starGiftUnique.owner_id))) {
                                                                    TL_stars.SavedStarGift savedStarGift = this.C2;
                                                                    if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                                                        hh7 hh7Var2 = this.E2;
                                                                        if (hh7Var2 != null && (message = hh7Var2.k) != null) {
                                                                            TLRPC.MessageAction messageAction = message.action;
                                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                            }
                                                                        }
                                                                    }
                                                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                                                    linearLayout.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
                                                                    linearLayout.setOrientation(0);
                                                                    y7b y7bVar2 = new y7b(getContext());
                                                                    hrd.X(y7bVar2, fqd.A6, this.K0);
                                                                    hrd.G(y7bVar2, fqd.Rc, this.K0);
                                                                    y7bVar2.setTextSize(1, 12.0f);
                                                                    y7bVar2.setGravity(3);
                                                                    y7bVar2.setText(V);
                                                                    linearLayout.addView(y7bVar2, hyg.p(-1, -2, 1.0f, 19));
                                                                    ImageView imageView = new ImageView(getContext());
                                                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                                                    int i6 = fqd.xi;
                                                                    f3a W = fqd.W(fqd.q1(0.1f, fqd.u0(i6, this.K0)), 6, 6);
                                                                    drd K = hrd.K(0.1f, i6);
                                                                    bqd bqdVar = this.K0;
                                                                    imageView.setBackground(W);
                                                                    hrd.j(imageView, W, null, K, bqdVar);
                                                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                                                    hrd.s(imageView, i6, this.K0, PorterDuff.Mode.SRC_IN);
                                                                    y4h.a(imageView);
                                                                    imageView.setOnClickListener(new o59(this, V, (byte) 20));
                                                                    linearLayout.addView(imageView, hyg.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                                                    TableRow tableRow = new TableRow(getContext());
                                                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                                                    layoutParams.span = 2;
                                                                    tableRow.addView(new lld(nldVar2, linearLayout, true), layoutParams);
                                                                    nldVar2.addView(tableRow);
                                                                }
                                                                lld b112 = nldVar2.b(V);
                                                                b112.setFilled(true);
                                                                y7b y7bVar3 = (y7b) b112.getChildAt(0);
                                                                y7bVar3.setTextSize(1, 12.0f);
                                                                y7bVar3.setGravity(17);
                                                            } else {
                                                                V2 = oo6.V(null, null, 2131750261, spannableString, replaceAll, spannable2);
                                                                V = V2;
                                                                if (F1(this.a, cm3.n(tL_starGiftUnique.owner_id))) {
                                                                }
                                                                lld b1122 = nldVar2.b(V);
                                                                b1122.setFilled(true);
                                                                y7b y7bVar32 = (y7b) b1122.getChildAt(0);
                                                                y7bVar32.setTextSize(1, 12.0f);
                                                                y7bVar32.setGravity(17);
                                                            }
                                                        } else {
                                                            f = 14.0f;
                                                        }
                                                        if (this.j3 == null) {
                                                            this.n3 = null;
                                                            nld nldVar7 = this.c2;
                                                            nldVar7.removeAllViews();
                                                            x88 c = x88.c(this.j3);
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
                                                                    ddbVar2 = ddbVar4;
                                                                    w.insert(0, (CharSequence) str9);
                                                                } else {
                                                                    ddbVar2 = ddbVar4;
                                                                }
                                                                w.setSpan(new ForegroundColorSpan(fqd.u0(j2 > 0 ? fqd.dk : fqd.A6, this.K0)), 0, w.length(), 33);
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
                                                                    nldVar7.g(oo6.M0(2131749394, null), w88.l(j4), null, null);
                                                                } else if (z9 && j4 > 0) {
                                                                    nldVar7.g(oo6.M0(2131749396, null), w88.l(j4), null, null);
                                                                }
                                                                if (z9 && j3 > 0) {
                                                                    CharSequence l = w88.l(j3);
                                                                    if (j4 > 0) {
                                                                        double d = (j3 * 100.0d) / j4;
                                                                        SpannableString spannableString4 = new SpannableString(cz6.n("(", w50.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                                                        spannableString4.setSpan(new yw4(fqd.t6, this.K0), 0, spannableString4.length(), 33);
                                                                        l = TextUtils.concat(l, " ", spannableString4);
                                                                    }
                                                                    nldVar7.g(oo6.M0(2131749436, null), l, null, null);
                                                                }
                                                                long j5 = this.j3.fee;
                                                                if (j5 != 0) {
                                                                    long abs2 = Math.abs(j5);
                                                                    StringBuilder sb2 = new StringBuilder("⭐️ ");
                                                                    BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                                                    sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(xhb.j1(true, sb2.toString(), 0.8f, null));
                                                                    CharSequence s = c.F(this.a).s(abs2, true);
                                                                    if (!TextUtils.isEmpty(s)) {
                                                                        int length3 = spannableStringBuilder6.length();
                                                                        spannableStringBuilder6.append((CharSequence) " ~").append(s);
                                                                        spannableStringBuilder6.setSpan(new yw4(fqd.t6, this.K0), length3, spannableStringBuilder6.length(), 33);
                                                                    }
                                                                    nldVar7.g(oo6.M0(2131749399, null), spannableStringBuilder6, null, null);
                                                                }
                                                                boolean z10 = b12 == 9;
                                                                if ((b12 == 3 || z10) && j4 > 0) {
                                                                    r132 = 0;
                                                                    nldVar7.g(oo6.M0(z10 ? 2131749398 : 2131749396, null), w88.l(j4), null, null);
                                                                } else {
                                                                    r132 = 0;
                                                                }
                                                                if (z10 && c.i > 0) {
                                                                    nldVar7.g(oo6.M0(2131749397, r132), w88.m(c.i), r132, r132);
                                                                }
                                                                if (b12 == 5 && i8 > 0) {
                                                                    nldVar7.g(oo6.M0(2131749400, r132), n1(i8), r132, r132);
                                                                }
                                                                if (b12 == 6 && c.k) {
                                                                    nldVar7.g(oo6.M0(2131749402, r132), w88.l(c.h), r132, r132);
                                                                }
                                                                final String str10 = c.l;
                                                                if (str10 != null && (i3 = c.m) != 0) {
                                                                    final byte b13 = 2;
                                                                    V0(nldVar7, oo6.M0(i3, r132), str10, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: o9b
                                                                        public final /* synthetic */ hdb b;

                                                                        {
                                                                            this.b = this;
                                                                        }

                                                                        @Override // android.view.View.OnClickListener
                                                                        public final void onClick(View view) {
                                                                            byte b102 = b13;
                                                                            String str72 = str10;
                                                                            hdb hdbVar = this.b;
                                                                            switch (b102) {
                                                                                case 0:
                                                                                    an.g(str72);
                                                                                    hdbVar.j().Q(R.raw.copy, 36, oo6.M0(2131742646, null)).k(false);
                                                                                    break;
                                                                                case 1:
                                                                                    an.g(str72);
                                                                                    hdbVar.j().Q(R.raw.copy, 36, oo6.M0(2131742646, null)).k(false);
                                                                                    break;
                                                                                default:
                                                                                    an.g(str72);
                                                                                    hdbVar.j().Q(R.raw.copy, 36, oo6.M0(2131742646, null)).k(false);
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                }
                                                                if (this.j3.date != 0) {
                                                                    nldVar7.g(oo6.M0(2131742587, null), n1(this.j3.date), null, null);
                                                                }
                                                            } else {
                                                                ddbVar2 = ddbVar4;
                                                                cls = TL_stars.starGiftAttributeModel.class;
                                                                cls2 = TL_stars.starGiftAttributePattern.class;
                                                                cls3 = cls4;
                                                                long e2 = aee.h(this.a).e();
                                                                this.c2.o(oo6.M0(this.j3.incoming ? 2131742437 : 2131742462, null), this.a, e2, new p9b(this, e2, (byte) 3));
                                                                long abs3 = Math.abs(this.j3.fee);
                                                                if (abs3 > 0) {
                                                                    TextView textView2 = new TextView(getContext());
                                                                    textView2.setGravity(16);
                                                                    textView2.setIncludeFontPadding(false);
                                                                    textView2.setTextSize(1, f);
                                                                    hrd.X(textView2, fqd.A6, this.K0);
                                                                    textView2.setText(bwe.x0(this.a, abs3, this.K0));
                                                                    r11 = 0;
                                                                    nldVar7.d(textView2, oo6.M0(2131742563, null));
                                                                } else {
                                                                    r11 = 0;
                                                                }
                                                                if (this.j3.date != 0) {
                                                                    nldVar7.g(oo6.M0(2131742587, r11), oo6.Q(this.j3.date), r11, r11);
                                                                }
                                                            }
                                                        } else {
                                                            ddbVar2 = ddbVar4;
                                                            cls = TL_stars.starGiftAttributeModel.class;
                                                            cls2 = TL_stars.starGiftAttributePattern.class;
                                                            cls3 = cls4;
                                                        }
                                                        tcbVar = this.M2;
                                                        y71 y71Var = this.e2;
                                                        if (tcbVar != null || !tcbVar.o) {
                                                            if (this.j3 == null) {
                                                                y71Var.setFilled(true);
                                                                y71Var.i(oo6.M0(2131747396, null), !this.f3, true);
                                                                y71Var.g(null, !this.f3);
                                                                y71Var.setOnClickListener(new k9b(this, (byte) 1));
                                                            } else {
                                                                if (!H1(tL_starGiftUnique) || !f1()) {
                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                    if (F1(this.a, cm3.n(tL_starGiftUnique2.owner_id)) || tL_starGiftUnique2.resell_amount == null || D1(this.a, tL_starGiftUnique2)) {
                                                                        if (this.P2) {
                                                                            if (!e1()) {
                                                                                HashMap hashMap = e88.a;
                                                                                if (TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                                                                    if (tL_starGiftUnique2.offer_min_stars > 0) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            y71Var.setFilled(true);
                                                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder("$ ");
                                                                            spannableStringBuilder7.setSpan(new gr2(R.drawable.settings_dollar_circle, 0), 0, 1, 33);
                                                                            spannableStringBuilder7.append((CharSequence) oo6.M0(2131749535, null));
                                                                            y71Var.i(spannableStringBuilder7, !this.f3, true);
                                                                            y71Var.g(null, !this.f3);
                                                                            y71Var.setOnClickListener(new k9b(this, (byte) 4));
                                                                        }
                                                                        if (!this.o2 || this.T1 == null || this.D2 == null || v1() < 0 || this.D2.b(v1()) < 0) {
                                                                            y71Var.setFilled(true);
                                                                            y71Var.i(oo6.M0(2131747396, null), !this.f3, true);
                                                                            y71Var.g(null, !this.f3);
                                                                            y71Var.setOnClickListener(new k9b(this, (byte) 5));
                                                                        } else {
                                                                            y71Var.setFilled(false);
                                                                            int b14 = this.D2.b(v1());
                                                                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                                            spannableStringBuilder8.append((CharSequence) oo6.M0(2131749721, null));
                                                                            Object obj = this.D2.get(b14);
                                                                            if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                                                                                z2 = true;
                                                                            } else {
                                                                                spannableStringBuilder8.append((CharSequence) " e");
                                                                                z2 = true;
                                                                                spannableStringBuilder8.setSpan(new ao(document, y71Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                                            }
                                                                            y71Var.i(spannableStringBuilder8, this.f3 ^ z2, z2);
                                                                            y71Var.g(null, this.f3 ^ z2);
                                                                            y71Var.setOnClickListener(new m9b(this, b14, (byte) 0));
                                                                        }
                                                                    } else {
                                                                        y71Var.setFilled(true);
                                                                        p2(tL_starGiftUnique);
                                                                        y71Var.setOnClickListener(new k9b(this, (byte) 3));
                                                                    }
                                                                    this.n1.setTitle(this.U2);
                                                                    tcbVar2 = this.M2;
                                                                    if (tcbVar2 != null) {
                                                                        boolean z11 = this.N2;
                                                                        n9b n9bVar = new n9b(this, (byte) 0);
                                                                        n9b n9bVar2 = new n9b(this, (byte) 1);
                                                                        ArrayList arrayList = tcbVar2.f;
                                                                        ddb ddbVar5 = tcbVar2.a;
                                                                        TL_stars.TL_starGiftUnique tL_starGiftUnique4 = tcbVar2.l;
                                                                        if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                                                            z3 = tcbVar2.o;
                                                                        } else if (z11) {
                                                                            vg0 upgradeImageView = ddbVar5.getUpgradeImageView();
                                                                            wcb wcbVar = ddbVar5.c;
                                                                            TL_stars.starGiftAttributeModel upgradeImageViewAttribute = ddbVar5.getUpgradeImageViewAttribute();
                                                                            TL_stars.starGiftAttributePattern upgradePatternAttribute = ddbVar5.getUpgradePatternAttribute();
                                                                            TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = ddbVar5.getUpgradeBackdropAttribute();
                                                                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) tfb.i(tL_starGiftUnique2.attributes, cls);
                                                                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) tfb.i(tL_starGiftUnique2.attributes, cls2);
                                                                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) tfb.i(tL_starGiftUnique2.attributes, cls3);
                                                                            tcbVar2.o = true;
                                                                            tcbVar2.l = tL_starGiftUnique2;
                                                                            tcbVar2.r = n9bVar;
                                                                            tcbVar2.s = n9bVar2;
                                                                            tcbVar2.t = (float) Math.random();
                                                                            tcbVar2.m = System.currentTimeMillis();
                                                                            tcbVar2.n = 0.0f;
                                                                            tcbVar2.p = false;
                                                                            tcbVar2.q = false;
                                                                            tcbVar2.o = true;
                                                                            pcb pcbVar = tcbVar2.h;
                                                                            if (pcbVar != null) {
                                                                                pcbVar.a();
                                                                            }
                                                                            rcb rcbVar = new rcb(wcbVar, stargiftattributemodel2);
                                                                            if (wcbVar.isAttachedToWindow() && rcbVar.c) {
                                                                                rcbVar.d.H();
                                                                            }
                                                                            tcbVar2.h = new pcb(new ncb(tcbVar2, (byte) 0), tcbVar2.e, new rcb(upgradeImageView, upgradeImageViewAttribute), rcbVar, 0.9f, tcbVar2.t > 0.5f ? 3 : 2);
                                                                            pcb pcbVar2 = tcbVar2.i;
                                                                            if (pcbVar2 != null) {
                                                                                pcbVar2.a();
                                                                            }
                                                                            tcbVar2.i = new pcb(new ncb(tcbVar2, (byte) 0), tcbVar2.g, new scb(upgradePatternAttribute), new scb(stargiftattributepattern), 1.0f, tcbVar2.t > 0.5f ? 2 : 1);
                                                                            pcb pcbVar3 = tcbVar2.j;
                                                                            if (pcbVar3 != null) {
                                                                                pcbVar3.a();
                                                                            }
                                                                            tcbVar2.j = new pcb(new ncb(tcbVar2, (byte) 0), arrayList, new qcb(upgradeBackdropAttribute), new qcb(stargiftattributebackdrop2), 0.5f, tcbVar2.t > 0.5f ? 2 : 1);
                                                                            pcb pcbVar4 = tcbVar2.k;
                                                                            if (pcbVar4 != null) {
                                                                                pcbVar4.a();
                                                                            }
                                                                            tcbVar2.k = new pcb(new ncb(tcbVar2, (byte) 0), arrayList, new qcb(upgradeBackdropAttribute), new qcb(stargiftattributebackdrop2), 1.25f, tcbVar2.t > 0.5f ? 2 : 1);
                                                                            tcbVar2.b();
                                                                            z3 = true;
                                                                        } else {
                                                                            z3 = false;
                                                                        }
                                                                        if (z3) {
                                                                            ddb ddbVar6 = ddbVar2;
                                                                            ddbVar6.b.setAlpha(0.0f);
                                                                            ddbVar6.c.setAlpha(1.0f);
                                                                            y71Var.i(oo6.M0(2131749296, null), true, true);
                                                                            y71Var.setFilled(true);
                                                                            y71Var.setOnClickListener(new k9b(this, (byte) 7));
                                                                            int length4 = ((hdb) this.S2.d).R2.length - 1;
                                                                            pn9 pn9Var = this.m1;
                                                                            pn9Var.B0(length4);
                                                                            pn9Var.post(new n9b(this, (byte) 2));
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                y71Var.setFilled(true);
                                                                y71Var.i(oo6.M0(2131750312, null), !this.f3, true);
                                                                y71Var.g(null, !this.f3);
                                                                y71Var.setOnClickListener(new k9b(this, (byte) 2));
                                                            }
                                                        }
                                                        tL_starGiftUnique2 = tL_starGiftUnique;
                                                        this.n1.setTitle(this.U2);
                                                        tcbVar2 = this.M2;
                                                        if (tcbVar2 != null) {
                                                        }
                                                    }
                                                }
                                            }
                                            str = "+";
                                            str2 = null;
                                            String M02 = oo6.M0(2131749251, null);
                                            if (str2 == null) {
                                            }
                                            this.c2.f(M02, str2, oo6.M0(2131749250, null), new hxa((Object) this, (Object) tL_starGiftUnique, e, (byte) 10), null);
                                            stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                            if (stargiftattributeoriginaldetails == null) {
                                            }
                                            if (this.j3 == null) {
                                            }
                                            tcbVar = this.M2;
                                            y71 y71Var2 = this.e2;
                                            if (tcbVar != null) {
                                            }
                                            if (this.j3 == null) {
                                            }
                                            tL_starGiftUnique2 = tL_starGiftUnique;
                                            this.n1.setTitle(this.U2);
                                            tcbVar2 = this.M2;
                                            if (tcbVar2 != null) {
                                            }
                                        }
                                    }
                                    str = "+";
                                    stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                    if (stargiftattributeoriginaldetails == null) {
                                    }
                                    if (this.j3 == null) {
                                    }
                                    tcbVar = this.M2;
                                    y71 y71Var22 = this.e2;
                                    if (tcbVar != null) {
                                    }
                                    if (this.j3 == null) {
                                    }
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    this.n1.setTitle(this.U2);
                                    tcbVar2 = this.M2;
                                    if (tcbVar2 != null) {
                                    }
                                }
                                r14 = 0;
                                nldVar2 = nldVar;
                                r13 = b2;
                                X0(tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                                X0(tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                                X0(tfb.i(tL_starGiftUnique.attributes, cls4));
                                String str82 = "+";
                                if (!z) {
                                }
                                str = "+";
                                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                if (stargiftattributeoriginaldetails == null) {
                                }
                                if (this.j3 == null) {
                                }
                                tcbVar = this.M2;
                                y71 y71Var222 = this.e2;
                                if (tcbVar != null) {
                                }
                                if (this.j3 == null) {
                                }
                                tL_starGiftUnique2 = tL_starGiftUnique;
                                this.n1.setTitle(this.U2);
                                tcbVar2 = this.M2;
                                if (tcbVar2 != null) {
                                }
                            } else {
                                charSequence2 = stargiftattributemodel.name;
                            }
                        }
                        charSequence = charSequence2;
                        if (tL_textWithEntities != null) {
                        }
                        spannable = null;
                        ddb ddbVar42 = ddbVar;
                        ddbVar42.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.n3 = null;
                        nld nldVar52 = this.c2;
                        nldVar52.removeAllViews();
                        if (z) {
                        }
                        r14 = 0;
                        nldVar2 = nldVar;
                        r13 = b2;
                        X0(tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        X0(tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        X0(tfb.i(tL_starGiftUnique.attributes, cls4));
                        String str822 = "+";
                        if (!z) {
                        }
                        str = "+";
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails == null) {
                        }
                        if (this.j3 == null) {
                        }
                        tcbVar = this.M2;
                        y71 y71Var2222 = this.e2;
                        if (tcbVar != null) {
                        }
                        if (this.j3 == null) {
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.n1.setTitle(this.U2);
                        tcbVar2 = this.M2;
                        if (tcbVar2 != null) {
                        }
                    }
                } else {
                    charSequence = x88.c(this.j3).e();
                }
                b = 1;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                ddb ddbVar422 = ddbVar;
                ddbVar422.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.n3 = null;
                nld nldVar522 = this.c2;
                nldVar522.removeAllViews();
                if (z) {
                }
                r14 = 0;
                nldVar2 = nldVar;
                r13 = b2;
                X0(tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                X0(tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                X0(tfb.i(tL_starGiftUnique.attributes, cls4));
                String str8222 = "+";
                if (!z) {
                }
                str = "+";
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails == null) {
                }
                if (this.j3 == null) {
                }
                tcbVar = this.M2;
                y71 y71Var22222 = this.e2;
                if (tcbVar != null) {
                }
                if (this.j3 == null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.n1.setTitle(this.U2);
                tcbVar2 = this.M2;
                if (tcbVar2 != null) {
                }
            }
        }
        i = 8;
        TL_stars.starGiftAttributeModel stargiftattributemodel3 = (TL_stars.starGiftAttributeModel) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(oo6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        Class<TL_stars.starGiftAttributeBackdrop> cls42 = TL_stars.starGiftAttributeBackdrop.class;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = (TL_stars.starGiftAttributeBackdrop) tfb.i(tL_starGiftUnique.attributes, cls42);
        if (ddbVar3.S) {
        }
        ddbVar = ddbVar3;
        spannableStringBuilder.setSpan(new lm((byte) 2, q28.T2, false), length, spannableStringBuilder.length(), 33);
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
        q28.f(this.a).b(this, q28.M3);
        q28.f(this.a).b(this, q28.i4);
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        ddb ddbVar;
        gcb gcbVar;
        if (this.c3.c(4) && (ddbVar = this.Z1) != null && (gcbVar = ddbVar.Q) != null) {
            if (gcbVar.m0) {
                return;
            }
            if (gcbVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.x2 || this.c3.b <= 0 || this.e2.U || this.r3) {
            super.onBackPressed();
            return;
        }
        hh7 hh7Var = this.E2;
        if (hh7Var != null) {
            l2(hh7Var, null);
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
        q28.f(this.a).n(this, q28.M3);
        q28.f(this.a).n(this, q28.i4);
    }

    public final long p1() {
        TLRPC.Peer peer;
        hh7 hh7Var = this.E2;
        if (hh7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? cm3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.R1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return cm3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = hh7Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? cm3.n(peer2) : hh7Var.a4() ? hh7.E0(this.E2.k) : aee.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return cm3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return cm3.n(peer3);
        }
        return 0L;
    }

    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        hl resellAmount = tL_starGiftUnique.getResellAmount(il.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        il ilVar = il.b;
        y71 y71Var = this.e2;
        if (z) {
            y71Var.i(xhb.B1(xhb.d1(oo6.a0(null, null, 2131745707, tL_starGiftUnique.getResellAmount(ilVar).d()), true), true), !this.f3, true);
            y71Var.g(w88.p(tL_starGiftUnique) ? null : xhb.b1(oo6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.f3);
            return;
        }
        y71Var.i(xhb.b1(oo6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.f3, true);
        hl resellAmount2 = tL_starGiftUnique.getResellAmount(ilVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && w88.g(this.a, tL_starGiftUnique, z1())) {
            r4 = xhb.B1(xhb.d1(oo6.a0(null, null, 2131745708, resellAmount2.d()), true), true);
        }
        y71Var.g(r4, !this.f3);
    }

    public final TL_stars.StarGift q1() {
        hh7 hh7Var = this.E2;
        if (hh7Var != null) {
            TLRPC.Message message = hh7Var.k;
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
        ddb ddbVar = this.Z1;
        ddbVar.S = true;
        nbb nbbVar = this.a2;
        nbbVar.setPadding(nbbVar.getPaddingLeft(), an.M(18.0f), nbbVar.getPaddingRight(), nbbVar.getPaddingBottom());
        nld nldVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nldVar.getLayoutParams();
        marginLayoutParams.bottomMargin = an.M(9.33f);
        nldVar.setLayoutParams(marginLayoutParams);
        ddbVar.d[0].setOnClickListener(new yab(this, (byte) 4));
        nj6 nj6Var = ddbVar.H[0];
        if (nj6Var != null) {
            nj6Var.setTypeface(Typeface.DEFAULT);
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
        return cz6.l(r3.num, ',', sb);
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = aee.h(this.a).e();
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
            lfb lfbVar = this.D2;
            Object obj = (lfbVar == null || i < 0 || i >= lfbVar.e()) ? null : this.D2.get(i);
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
                k85 k85Var = new k85(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    k85Var.q2();
                }
                rs9 rs9Var = this.Q2;
                if (rs9Var != null) {
                    k85Var.Q2 = rs9Var;
                }
                if (this.g2) {
                    k85Var.g2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    k85Var.n2((TL_stars.SavedStarGift) obj, this.D2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    k85Var.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.D2);
                }
                an.F2(k85Var.b);
                if (z) {
                    this.X1 = k85Var;
                } else {
                    this.W1 = k85Var;
                }
            }
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        hh7 hh7Var;
        TLRPC.Message message;
        String str;
        if (wp7.w1(this.a).B2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.g3;
        if (nftitem != null && (str = this.F2) != null && this.G2 != null) {
            hdd hddVar = new hdd();
            hddVar.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(hddVar, new l39(this, nftitem, str, (byte) 18));
        }
        if (this.F2 != null && this.G2 == null) {
            df dfVar = new df(3, null, getContext());
            dfVar.r(500L);
            hdd hddVar2 = new hdd();
            hddVar2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(hddVar2, new z2b(this, dfVar, (byte) 1));
        } else if (this.C2 == null && (hh7Var = this.E2) != null && (message = hh7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        df dfVar2 = new df(3, null, getContext());
                        dfVar2.r(500L);
                        s5d s5dVar = new s5d();
                        s5dVar.id.add(wp7.l1(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(s5dVar, new l39(this, tL_messageActionStarGift, dfVar2, (byte) 17));
                        return;
                    }
                    if (t1() != null) {
                        df dfVar3 = new df(3, null, getContext());
                        dfVar3.r(500L);
                        tfb.v(this.a, false).J(t1(), new qt9(this, dfVar3, (byte) 14));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final m3c t1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.R1;
        if (j < 0) {
            n3c n3cVar = new n3c();
            n3cVar.peer = wp7.w1(this.a).n1(j);
            hh7 hh7Var = this.E2;
            if (hh7Var == null || (message3 = hh7Var.k) == null) {
                TL_stars.SavedStarGift savedStarGift = this.C2;
                if (savedStarGift != null) {
                    if ((savedStarGift.flags & 2048) == 0) {
                        return null;
                    }
                    n3cVar.saved_id = savedStarGift.saved_id;
                    return n3cVar;
                }
                if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
                    return n3cVar;
                }
                o3c o3cVar = new o3c();
                o3cVar.slug = this.F2;
                return o3cVar;
            }
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if ((tL_messageActionStarGift.flags & TLObject.FLAG_12) == 0) {
                    return null;
                }
                n3cVar.saved_id = tL_messageActionStarGift.saved_id;
                return n3cVar;
            }
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return null;
            }
            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
            if ((tL_messageActionStarGiftUnique.flags & 128) == 0) {
                return null;
            }
            n3cVar.saved_id = tL_messageActionStarGiftUnique.saved_id;
            return n3cVar;
        }
        hh7 hh7Var2 = this.E2;
        if (hh7Var2 != null && (message2 = hh7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                n3c n3cVar2 = new n3c();
                wp7 w1 = wp7.w1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                n3cVar2.peer = w1.n1(peer != null ? cm3.n(peer) : hh7.E0(this.E2.k));
                n3cVar2.saved_id = tL_messageActionStarGift2.saved_id;
                return n3cVar2;
            }
        }
        if (hh7Var2 != null && (message = hh7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                n3c n3cVar3 = new n3c();
                wp7 w12 = wp7.w1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                n3cVar3.peer = w12.n1(peer2 != null ? cm3.n(peer2) : hh7.E0(this.E2.k));
                n3cVar3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return n3cVar3;
            }
        }
        p3c p3cVar = new p3c();
        hh7 hh7Var3 = this.E2;
        if (hh7Var3 != null) {
            TLRPC.Message message4 = hh7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    p3cVar.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return p3cVar;
                }
            }
            p3cVar.msg_id = hh7Var3.i1();
            return p3cVar;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.C2;
        if (savedStarGift2 != null) {
            p3cVar.msg_id = savedStarGift2.msg_id;
            return p3cVar;
        }
        if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
            return p3cVar;
        }
        o3c o3cVar2 = new o3c();
        o3cVar2.slug = this.F2;
        return o3cVar2;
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
        long n = cm3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(oo6.a0(null, null, 2131749699, cz6.l(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131749701, null));
        if (n == aee.h(this.a).e() && !aee.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            gr2 gr2Var = this.Y2;
            if (gr2Var == null) {
                gr2Var = new gr2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = gr2Var;
            }
            spannableStringBuilder.setSpan(gr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        y71 y71Var = this.e2;
        y71Var.i(spannableStringBuilder, true, true);
        y71Var.g(null, true);
        y71Var.setOnClickListener(new k9b(this, (byte) 13));
        this.Z1.setWearPreview(wp7.w1(this.a).f2(n));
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
        return wp7.w1(this.a).S2 + "/nft/" + q1.slug;
    }

    public final void u2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new ta3(), getContext());
        String M0 = oo6.M0(2131749618, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(oo6.M0(2131749620, null));
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final int v1() {
        int indexOf;
        lfb lfbVar = this.D2;
        if (lfbVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift != null) {
            indexOf = lfbVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = lfbVar.indexOf(tL_starGiftUnique);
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
        m3c t1 = t1();
        if (t1 == null || A1 == null) {
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
        tL_inputInvoiceStarGiftDropOriginalDetails.stargift = t1;
        icd icdVar = new icd();
        icdVar.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
        JSONObject u = nz0.u(this.K0, false);
        if (u != null) {
            e1c e1cVar = new e1c();
            icdVar.theme_params = e1cVar;
            e1cVar.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(icdVar, new rw0((Object) this, (Object) charSequence, (Object) A1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 20));
    }

    public final TL_stars.SavedStarGift w1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            lfb lfbVar = this.D2;
            Object obj = (lfbVar == null || i < 0 || i >= lfbVar.e()) ? null : this.D2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final void w2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new n75(this.a, cm3.n(A1.owner_id), new n9b(this, (byte) 6), this.K0, context, A1).show();
    }

    public final TL_stars.TL_starGiftUnique x1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            lfb lfbVar = this.D2;
            Object obj = (lfbVar == null || i < 0 || i >= lfbVar.e()) ? null : this.D2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void x2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        ls5 ls5Var = this.C3;
        if ((ls5Var != null && ls5Var.c0 && this.D3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof j4b)) {
                return;
            } else {
                layout = ((j4b) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            v71[] v71VarArr = (v71[]) spanned.getSpans(0, spanned.length(), v71.class);
            if (v71VarArr == null || v71VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(v71VarArr[v71VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof j4b)) {
                return;
            }
            j4b j4bVar = (j4b) view;
            primaryHorizontal = (j4bVar.getRightDrawableWidth() / 2.0f) + j4bVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        rbb rbbVar = this.S1;
        rbbVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        ls5 ls5Var2 = this.C3;
        if (ls5Var2 != null) {
            ls5Var2.f(true);
            this.C3 = null;
        }
        ls5 ls5Var3 = new ls5(getContext(), 3);
        ls5Var3.r(!z);
        ls5Var3.v(charSequence);
        ls5Var3.q(0.0f, (iArr[0] + primaryHorizontal) - (an.M(16.0f) + this.v0));
        ls5Var3.setTranslationY(((iArr[1] - an.M(100.0f)) - (view.getHeight() / 2.0f)) + an.M((z ? 18 : 0) + 4.33f));
        ls5Var3.d = 3000L;
        ls5Var3.setPadding(an.M(16.0f) + this.v0, 0, an.M(16.0f) + this.v0, 0);
        ls5Var3.u0 = new oi(ls5Var3, (byte) 8);
        ls5Var3.y();
        rbbVar.addView(ls5Var3, hyg.c(100.0f, -1));
        this.C3 = ls5Var3;
        this.D3 = view;
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new b98(this.a, cm3.n(A1.owner_id), new n9b(this, (byte) 3), this.K0, context, A1).show();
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
        return aee.h(this.a).e();
    }

    public final void z2(int i, Context context, boolean z) {
        LinearLayout j = dd9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = an.M(64.0f);
        int i2 = fqd.xi;
        ShapeDrawable I = fqd.I(M, fqd.u0(i2, this.K0));
        drd M2 = hrd.M(i2);
        bqd bqdVar = this.K0;
        frameLayout.setBackground(I);
        hrd.j(frameLayout, I, M2, null, bqdVar);
        j.addView(frameLayout, hyg.t(64, 64, 49, 0, 6, 0, 0));
        ti9 ti9Var = new ti9(context);
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        ti9Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(ti9Var, hyg.r(64, 64, 17));
        ti9Var.d();
        TextView b = q7h.b(context, 20.0f, fqd.A6, true, null);
        b.setGravity(17);
        b.setText(oo6.M0(z ? 2131749871 : 2131749777, null));
        j.addView(b, hyg.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = q7h.b(context, 14.0f, fqd.z6, false, null);
        b2.setGravity(17);
        b2.setText(oo6.a0(null, null, z ? 2131749872 : 2131749778, oo6.c0(Math.max(10, i))));
        j.addView(b2, hyg.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
        alertDialog$Builder.o();
    }
}
