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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class kxa extends oy0 implements ap7 {
    public TL_stars.SavedStarGift A2;
    public oza B2;
    public y57 C2;
    public String D2;
    public TL_stars.TL_starGiftUnique E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public wwa K2;
    public boolean L2;
    public wva M2;
    public final int[] N2;
    public ox0 O2;
    public int P2;
    public String Q2;
    public vf9 R2;
    public final long S1;
    public fn2 S2;
    public final xva T1;
    public boolean T2;
    public final tva U1;
    public nva U2;
    public final pk4 V1;
    public Float V2;
    public final View W1;
    public mwa W2;
    public jy4 X1;
    public ValueAnimator X2;
    public jy4 Y1;
    public fn2 Y2;
    public final vva Z1;
    public boolean Z2;
    public final gxa a2;
    public TL_wallet.nftItem a3;
    public final uva b2;
    public xsc b3;
    public final s76 c2;
    public ysc c3;
    public final xlb d2;
    public TL_wallet.walletTransaction d3;
    public final s76 e2;
    public final LinearLayout e3;
    public final d51 f2;
    public final TextView f3;
    public final FrameLayout g2;
    public final TextView g3;
    public final s76 h2;
    public View h3;
    public final FrameLayout i2;
    public wv8 i3;
    public final View j2;
    public boolean j3;
    public final FrameLayout k2;
    public Boolean k3;
    public ixa l2;
    public boolean l3;
    public boolean m2;
    public ArrayList m3;
    public final uva n2;
    public ArrayList n3;
    public final ac[] o2;
    public ArrayList o3;
    public final View p2;
    public boolean p3;
    public final LinearLayout q2;
    public TLRPC.PaymentForm q3;
    public final xg2 r2;
    public final fn2[] r3;
    public final TextView s2;
    public final vta s3;
    public final LinearLayout t2;
    public int t3;
    public final xg2 u2;
    public Boolean u3;
    public boolean v2;
    public boolean v3;
    public final uva w2;
    public jh5 w3;
    public final TextView x2;
    public View x3;
    public final uva y2;
    public boolean z2;

    public kxa(Context context, int i, long j, kqb kqbVar, View view) {
        super(context, null, false, false, kqbVar);
        this.m2 = false;
        this.N2 = new int[2];
        this.P2 = -1;
        this.Q2 = "";
        this.W2 = new mwa(0, 0);
        this.Z2 = true;
        this.r3 = new fn2[1];
        this.s3 = new vta(this, (byte) 15);
        this.v3 = true;
        this.a = i;
        this.S1 = j;
        this.u1 = Math.max(0.05f, gl.M(82.0f) / (gl.q.y + gl.m));
        this.x = true;
        this.b = new f36((byte) 26, context, this);
        xva xvaVar = new xva(this, context);
        this.T1 = xvaVar;
        tva tvaVar = new tva(this, context);
        this.U1 = tvaVar;
        tvaVar.setAdapter(new bn0((byte) 7, context, this));
        D2();
        View view2 = new View(context);
        this.W1 = view2;
        int i2 = pqb.h5;
        nrb.h(i2, kqbVar, view2);
        FrameLayout.LayoutParams e = que.e(-1, 50, 80);
        int i3 = this.u0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(tvaVar, que.e(-1, -1, ep7.D1));
        L(i2);
        gl.C2(this.n1);
        xvaVar.addView(this.n1, que.e(-1, -1, ep7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.n1.setDefaultFocusHighlightEnabled(false);
        }
        uva uvaVar = new uva(this, context, (byte) 0);
        this.b2 = uvaVar;
        uvaVar.setOrientation(1);
        uvaVar.setPadding(gl.M(14.0f) + this.u0, gl.M(16.0f), gl.M(14.0f) + this.u0, gl.M(68.0f));
        xvaVar.addView(uvaVar, que.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.e3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.f3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        ks2.t(textView, 1, 40.0f);
        int i4 = pqb.Fi;
        nrb.X(textView, i4, kqbVar);
        linearLayout.addView(textView, que.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.g3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, pqb.z6, kqbVar);
        linearLayout.addView(textView2, que.t(-1, 20, 1, 0, 3, 0, 0));
        uvaVar.addView(linearLayout, que.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        s76 s76Var = new s76(context, kqbVar);
        this.c2 = s76Var;
        int i5 = pqb.q5;
        nrb.X(s76Var, i5, kqbVar);
        s76Var.setTextSize(1, 12.0f);
        s76Var.setGravity(17);
        s76Var.setLineSpacing(gl.M(2.0f), 1.0f);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        s76Var.setDisablePaddingsOffsetY(true);
        uvaVar.addView(s76Var, que.t(-2, -2, 1, 4, -2, 4, 16));
        s76Var.setVisibility(8);
        xlb xlbVar = new xlb(context, kqbVar);
        this.d2 = xlbVar;
        uvaVar.addView(xlbVar, que.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        s76 s76Var2 = new s76(context, kqbVar);
        this.e2 = s76Var2;
        nrb.X(s76Var2, i5, kqbVar);
        s76Var2.setTextSize(1, 12.0f);
        s76Var2.setGravity(17);
        s76Var2.setLineSpacing(gl.M(2.0f), 1.0f);
        nrb.G(s76Var2, i4, kqbVar);
        s76Var2.setDisablePaddingsOffsetY(true);
        s76Var2.setPadding(gl.M(5.0f), 0, gl.M(5.0f), 0);
        uvaVar.addView(s76Var2, que.t(-2, -2, 1, 4, 2, 4, 8));
        s76Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.t2 = linearLayout2;
        linearLayout2.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = pqb.i6;
        hf0 Y = pqb.Y(pqb.v0(i6, kqbVar), 21, 21);
        jrb M = nrb.M(i6);
        linearLayout2.setBackground(Y);
        nrb.j(linearLayout2, Y, null, M, kqbVar);
        xg2 xg2Var = new xg2(24, kqbVar, context);
        this.u2 = xg2Var;
        int i7 = pqb.h7;
        int i8 = pqb.j7;
        int i9 = pqb.k7;
        xg2Var.b(i7, i8, i9);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(xg2Var, que.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = pqb.j5;
        nrb.X(textView3, i10, kqbVar);
        ks2.r(14.0f, 1, 2131750342, textView3, null);
        linearLayout2.addView(textView3, que.t(-2, -2, 16, 9, 0, 0, 0));
        uvaVar.addView(linearLayout2, que.t(-2, -2, 1, 0, -4, 0, 4));
        g1f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new tta(this, (byte) 21));
        linearLayout2.setVisibility(8);
        uva uvaVar2 = new uva(this, context, (byte) 1);
        this.n2 = uvaVar2;
        uvaVar2.setOrientation(1);
        uvaVar2.setPadding(gl.M(4.0f) + this.u0, gl.M(24.0f), gl.M(4.0f) + this.u0, gl.M(66.0f));
        xvaVar.addView(uvaVar2, que.e(-1, -1, 55));
        ac[] acVarArr = {r7, r7, r7};
        this.o2 = acVarArr;
        ac acVar = new ac(kqbVar, context, false);
        acVar.a(R.drawable.menu_feature_unique, sc6.M0(2131749803, null), sc6.M0(2131749338, null));
        uvaVar2.addView(acVarArr[0], que.o(-1, -2));
        ac acVar2 = new ac(kqbVar, context, false);
        acVar2.a(R.drawable.menu_feature_tradable, sc6.M0(2131749797, null), sc6.M0(2131749336, null));
        uvaVar2.addView(acVarArr[1], que.o(-1, -2));
        ac acVar3 = new ac(kqbVar, context, false);
        acVar3.a(R.drawable.menu_wear, sc6.M0(2131749333, null), sc6.M0(2131749334, null));
        uvaVar2.addView(acVarArr[2], que.o(-1, -2));
        View view3 = new View(context);
        this.p2 = view3;
        int i11 = pqb.d7;
        nrb.h(i11, kqbVar, view3);
        uvaVar2.addView(view3, que.n(1.0f / gl.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.q2 = linearLayout3;
        linearLayout3.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        linearLayout3.setOrientation(0);
        hf0 Y2 = pqb.Y(pqb.v0(i6, kqbVar), 6, 6);
        jrb M2 = nrb.M(i6);
        linearLayout3.setBackground(Y2);
        nrb.j(linearLayout3, Y2, null, M2, kqbVar);
        xg2 xg2Var2 = new xg2(24, kqbVar, context);
        this.r2 = xg2Var2;
        xg2Var2.b(i7, i8, i9);
        xg2Var2.setDrawUnchecked(true);
        xg2Var2.a(false, false);
        xg2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(xg2Var2, que.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.s2 = textView4;
        nrb.X(textView4, i10, kqbVar);
        ks2.r(14.0f, 1, 2131750350, textView4, null);
        linearLayout3.addView(textView4, que.t(-2, -2, 16, 9, 0, 0, 0));
        uvaVar2.addView(linearLayout3, que.t(-2, -2, 1, 0, 0, 0, 4));
        g1f.b(linearLayout3, 0.025f, 1.5f);
        uva uvaVar3 = new uva(this, context, (byte) 2);
        this.w2 = uvaVar3;
        uvaVar3.setOrientation(1);
        uvaVar3.setPadding(gl.M(4.0f) + this.u0, gl.M(20.0f), gl.M(4.0f) + this.u0, gl.M(66.0f));
        xvaVar.addView(uvaVar3, que.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.x2 = textView5;
        nrb.X(textView5, i10, kqbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(gl.o());
        uvaVar3.addView(textView5, que.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        nrb.X(textView6, i10, kqbVar);
        textView6.setTextSize(1, 14.0f);
        ck9.q(textView6, 17, null, 2131749772);
        uvaVar3.addView(textView6, que.t(-1, -2, 7, 20, 6, 20, 24));
        ac acVar4 = new ac(kqbVar, context, false);
        acVar4.a(R.drawable.menu_feature_unique, sc6.M0(2131749778, null), sc6.M0(2131749779, null));
        uvaVar3.addView(r6[0], que.o(-1, -2));
        ac acVar5 = new ac(kqbVar, context, false);
        acVar5.a(R.drawable.menu_feature_cover, sc6.M0(2131749776, null), sc6.M0(2131749777, null));
        uvaVar3.addView(r6[1], que.o(-1, -2));
        ac acVar6 = new ac(kqbVar, context, false);
        ac[] acVarArr2 = {acVar4, acVar5, acVar6};
        acVar6.a(R.drawable.menu_verification, sc6.M0(2131749774, null), sc6.M0(2131749775, null));
        uvaVar3.addView(acVarArr2[2], que.o(-1, -2));
        uva uvaVar4 = new uva(this, context, (byte) 3);
        this.y2 = uvaVar4;
        uvaVar4.setOrientation(1);
        uvaVar4.setPadding(gl.M(4.0f) + this.u0, gl.M(10.0f), gl.M(4.0f) + this.u0, gl.M(92.0f));
        xvaVar.addView(uvaVar4, que.e(-1, -1, 55));
        ac acVar7 = new ac(kqbVar, context, false);
        acVar7.a(R.drawable.menu_feature_unique, sc6.M0(2131749723, null), sc6.M0(2131749724, null));
        uvaVar4.addView(r7[0], que.o(-1, -2));
        ac acVar8 = new ac(kqbVar, context, false);
        acVar8.a(R.drawable.menu_random, sc6.M0(2131749721, null), sc6.M0(2131749722, null));
        uvaVar4.addView(r7[1], que.o(-1, -2));
        ac acVar9 = new ac(kqbVar, context, false);
        ac[] acVarArr3 = {acVar7, acVar8, acVar9};
        acVar9.a(R.drawable.menu_feature_affect, sc6.M0(2131749719, null), sc6.M0(2131749720, null));
        uvaVar4.addView(acVarArr3[2], que.o(-1, -2));
        uvaVar.setAlpha(1.0f);
        uvaVar2.setAlpha(0.0f);
        uvaVar3.setAlpha(0.0f);
        uvaVar4.setAlpha(0.0f);
        byte b = 26;
        gxa gxaVar = new gxa(context, kqbVar, new vta(this, (byte) 16), new tta(this, (byte) 22), new tta(this, (byte) 23), new tta(this, (byte) 24), new tta(this, (byte) 25), new tta(this, b), new tta(this, (byte) 27), new tta(this, (byte) 28));
        this.a2 = gxaVar;
        gxaVar.N.c.setOnClickListener(new tta(this, (byte) 19));
        int i12 = this.u0;
        gxaVar.setPadding(i12, 0, i12, 0);
        xvaVar.addView(gxaVar, que.e(-1, -2, 55));
        zr zrVar = this.m1;
        this.J1 = true;
        zrVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.g2 = frameLayout;
        nrb.h(i2, kqbVar, frameLayout);
        View view4 = new View(context);
        this.j2 = view4;
        nrb.h(i11, kqbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, que.a(-1.0f, 1.0f / gl.p, 55));
        d51 i13 = mqb.i(24, kqbVar, context, true);
        this.f2 = i13;
        i13.i(sc6.M0(2131747550, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = que.d(-1, 48.0f, ep7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = gl.M(14.0f) + this.u0;
        d.rightMargin = gl.M(14.0f) + this.u0;
        frameLayout.addView(i13, d);
        xvaVar.addView(frameLayout, que.e(-1, 72, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.i2 = frameLayout2;
        nrb.h(i2, kqbVar, frameLayout2);
        s76 s76Var3 = new s76(context, null);
        this.h2 = s76Var3;
        s76Var3.setTextSize(1, 12.0f);
        nrb.X(s76Var3, i4, kqbVar);
        nrb.G(s76Var3, i4, kqbVar);
        s76Var3.setGravity(17);
        frameLayout2.addView(s76Var3, que.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        xvaVar.addView(frameLayout2, que.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.n1.setOnScrollListener(new cb8(this, b));
        linearLayout3.setOnClickListener(new tta(this, (byte) 20));
        pk4 pk4Var = new pk4(context);
        this.V1 = pk4Var;
        xvaVar.addView(pk4Var, que.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.k2 = frameLayout3;
        frameLayout3.setPadding(gl.M(6.0f) + this.u0, 0, gl.M(6.0f) + this.u0, 0);
        xvaVar.addView(frameLayout3, que.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        gl.C2(this.o1);
        xvaVar.addView(this.o1, que.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        vva vvaVar = new vva(context);
        this.Z1 = vvaVar;
        xvaVar.addView(vvaVar, que.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        gl.l2(new ak9(vvaVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static String A1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return sc6.M0(2131749400, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return sc6.M0(2131749401, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return sc6.M0(2131749403, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return sc6.M0(2131749402, null);
        }
        if (!(starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
            return "";
        }
        int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        return i <= 0 ? "<0.1%" : bc.I0(i);
    }

    public static boolean E1(int i, TL_stars.StarGift starGift) {
        if (!ev7.n(starGift)) {
            return false;
        }
        if (!ce7.s1(i).l4.v0.f) {
            return true;
        }
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !r2.s.f;
    }

    public static boolean G1(int i, long j) {
        return j >= 0 ? pdc.h(i).e() == j : fd2.w(5, ce7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean H1(int i, long j) {
        if (j >= 0) {
            return pdc.h(i).e() == j;
        }
        TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
        return M0 != null && M0.creator;
    }

    public static boolean J1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = fg3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow Z0(xlb xlbVar, String str, String str2, kqb kqbVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return xlbVar.g(str, str2, null, null);
        }
        float M = gl.M(14.0f);
        TextView qvaVar = new qva(xlbVar.getContext(), M);
        qvaVar.setTypeface(gl.o1("fonts/rmono.ttf"));
        int i = 0;
        qvaVar.setTextSize(0, M);
        qvaVar.setLineSpacing(gl.M(2.0f), 1.0f);
        nrb.X(qvaVar, pqb.G6, kqbVar);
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
                spannableStringBuilder.setSpan(new fp4(pqb.y6, kqbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        qvaVar.setText(spannableStringBuilder);
        return xlbVar.d(qvaVar, str);
    }

    public static void a1(xlb xlbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = sc6.M0(2131750340, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = sc6.M0(2131750333, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = sc6.M0(2131750341, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        xlbVar.f(str, starGiftAttribute.name, A1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void h2(e eVar) {
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        bg0 bg0Var = new bg0();
        bg0Var.a = true;
        S.showAsSheet(eVar, bg0Var);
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
            spannableStringBuilder.setSpan(new l92((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder l2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new fn2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new fn2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        gl.J2(spannableStringBuilder, spannableString, "👌");
        gl.J2(spannableStringBuilder, spannableString2, "👍");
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
        sc6 D0 = sc6.D0();
        return sc6.a0(null, null, 2131742406, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String u1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? sc6.M0(2131750143, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return uv6.m(r3.num, ',', sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A2(int i, boolean z, q58 q58Var) {
        int i2;
        jh5 jh5Var;
        wwa wwaVar;
        ValueAnimator valueAnimator = this.X2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.X2 = null;
        }
        gxa gxaVar = this.a2;
        if (i != 1) {
            gl.r(gxaVar.p0);
        }
        if (!this.Z2) {
            this.V2 = Float.valueOf(this.T1.b());
        }
        mwa mwaVar = this.W2;
        this.W2 = new mwa(mwaVar == null ? (byte) 0 : mwaVar.b, i);
        ox0 ox0Var = this.O2;
        int finalHeight = gxaVar.getFinalHeight();
        int q1 = q1();
        if (this.W2.d(1)) {
            FrameLayout frameLayout = this.i2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                ox0Var.H(finalHeight, q1 + i2);
                if (this.W2.b == 0 && (wwaVar = this.K2) != null) {
                    wwaVar.c();
                }
                mwa mwaVar2 = this.W2;
                uva uvaVar = this.y2;
                byte b = 2;
                uva uvaVar2 = this.w2;
                uva uvaVar3 = this.n2;
                uva uvaVar4 = this.b2;
                if (z) {
                    mwaVar2.c = 1.0f;
                    P1();
                    uvaVar4.setVisibility(i == 0 ? 0 : 8);
                    uvaVar3.setVisibility(i == 1 ? 0 : 8);
                    uvaVar2.setVisibility(i == 2 ? 0 : 8);
                    uvaVar.setVisibility(i != 3 ? 8 : 0);
                    C2();
                    if (q58Var != null) {
                        q58Var.run();
                    }
                } else {
                    uvaVar4.setVisibility(mwaVar2.b(0) ? 0 : 8);
                    uvaVar3.setVisibility(this.W2.b(1) ? 0 : 8);
                    uvaVar2.setVisibility(this.W2.b(2) ? 0 : 8);
                    uvaVar.setVisibility(this.W2.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.X2 = ofFloat;
                    ofFloat.addUpdateListener(new hoa(this, b));
                    this.X2.addListener(new ova(this, i, q58Var));
                    this.X2.setInterpolator(t43.h);
                    this.X2.setDuration(320L);
                    this.X2.start();
                    mwa mwaVar3 = this.W2;
                    de0[] de0VarArr = gxaVar.d;
                    byte b2 = mwaVar3.a;
                    byte b3 = mwaVar3.b;
                    if (b2 != b3) {
                        j49 y = de0VarArr[b2].getImageReceiver().y();
                        j49 y2 = de0VarArr[b3].getImageReceiver().y();
                        if (y2 != null && y != null) {
                            y2.O(false, y.o());
                        }
                    }
                }
                jh5Var = this.w3;
                if (jh5Var == null) {
                    jh5Var.f(true);
                    this.w3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        ox0Var.H(finalHeight, q1 + i2);
        if (this.W2.b == 0) {
            wwaVar.c();
        }
        mwa mwaVar22 = this.W2;
        uva uvaVar5 = this.y2;
        byte b4 = 2;
        uva uvaVar22 = this.w2;
        uva uvaVar32 = this.n2;
        uva uvaVar42 = this.b2;
        if (z) {
        }
        jh5Var = this.w3;
        if (jh5Var == null) {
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
        ce7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean J1 = J1(this.a, B1());
        boolean z3 = !J1;
        boolean J12 = J1(this.a, B1());
        d51 d51Var = this.f2;
        if (J12) {
            ce7.s1(this.a).u5(r1(), new TLRPC.TL_emojiStatusEmpty(), null);
            z2 = z3;
        } else {
            z2 = z3;
            long r1 = r1();
            if (r1 >= 0) {
                if (!pdc.h(this.a).p()) {
                    w21 P = j().P(R.raw.star_premium_2, gl.O2(sc6.M0(2131750376, null), -1, 2, new vta(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                ce7 s1 = ce7.s1(this.a);
                d51Var.setLoading(true);
                ce7.s1(this.a).G0().a(r1, new g7c((Object) this, (Object) s1, r1, (byte) 8));
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = B1.id;
            ce7.s1(this.a).u5(r1(), tL_inputEmojiStatusCollectible, B1);
        }
        st stVar = this.a2.J[1];
        if (J1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750378;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750375;
        }
        stVar.e(i, sc6.M0(i2, null), true);
        if (this.v2) {
            dismiss();
            return;
        }
        q58 q58Var = new q58((byte) 18, (Object) this, z2);
        if (this.W2.c(0)) {
            q58Var.run();
        } else {
            A2(0, true, q58Var);
        }
        d51Var.i(sc6.M0(2131747550, null), !this.Z2, true);
        d51Var.g(null, !this.Z2);
        d51Var.setOnClickListener(new tta(this, (byte) 13));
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

    @Override // oy0, nx0
    public final boolean D() {
        if (this.W2.c(4)) {
            boolean z = this.a2.N.i0;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, p55 p55Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift v1 = v1();
        if (v1 == null) {
            if (p55Var != null) {
                p55Var.a(Boolean.FALSE);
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
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new ui1(this, p55Var, twoStepVerificationActivity, z));
    }

    public final void D2() {
        boolean C1 = C1(false);
        tva tvaVar = this.U1;
        tvaVar.setPosition(C1 ? 1 : 0);
        tvaVar.E(false);
        if (this.B2 == null || C1(true) || this.B2.e() >= this.B2.c()) {
            return;
        }
        this.B2.a();
    }

    @Override // nx0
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

    @Override // nx0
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
                return peer != null && fg3.n(peer) == pdc.h(this.a).e();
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

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        ox0 ox0Var = new ox0(this, (byte) 10);
        this.O2 = ox0Var;
        return ox0Var;
    }

    public final boolean I1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!km8.A(tL_starGiftUnique) || !ev7.n(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.a3 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || fg3.n(peer) != pdc.h(this.a).e()) {
            return !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.C(this.a).x());
        }
        return true;
    }

    @Override // oy0
    public final int J0() {
        return gl.M(12.0f);
    }

    @Override // oy0
    public final CharSequence K0() {
        return this.Q2;
    }

    public final void K1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.E2 = tL_starGiftUnique;
        p2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void L1(hd hdVar, y57 y57Var) {
        hdVar.dismiss();
        this.H2 = true;
        m2(y57Var, null);
        super.show();
    }

    public final void M1(hd hdVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            hdVar.dismiss();
            this.J2 = true;
            o2(savedStarGift, null);
            super.show();
            return;
        }
        hdVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            w21 Q = e31.b0(S).Q(R.raw.error, 36, sc6.M0(2131748298, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void N1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        d51 d51Var = this.f2;
        if (d51Var.R || B1 == null || E1(this.a, B1) || I1(B1)) {
            return;
        }
        boolean n = ev7.n(B1);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
        long j = this.S1;
        if (n) {
            if (tL_starGiftUnique == null || !this.F2 || j == 0) {
                j = pdc.h(this.a).e();
            }
            long j2 = j;
            if (this.E2 == null || !this.F2 || j2 == pdc.h(this.a).e()) {
                e1(B1, j2, null, true, null);
                return;
            }
            ex4 ex4Var = new ex4(getContext(), this.J0, B1, j2);
            ex4Var.E1 = new ln1((Object) this, (Object) ex4Var, (Object) B1, j2, (byte) 9);
            ex4Var.show();
            return;
        }
        if (tL_starGiftUnique == null || !this.F2 || j == 0) {
            j = pdc.h(this.a).e();
        }
        long j3 = j;
        oj ojVar = B1.resale_ton_only ? oj.b : oj.a;
        if (this.E2 == null || !this.F2 || j3 == pdc.h(this.a).e()) {
            d51Var.setLoading(true);
            wza.u(this.a, ojVar).E(B1, j3, null, true, new bua(this, null, ojVar, B1, j3, null, true));
        } else {
            ex4 ex4Var2 = new ex4(getContext(), this.J0, B1, j3);
            ex4Var2.E1 = new qo1(this, ex4Var2, B1, j3, ojVar, (byte) 3);
            ex4Var2.show();
        }
    }

    public final void O1() {
        nva nvaVar = this.U2;
        if (nvaVar != null && !nvaVar.J) {
            nvaVar.dismiss();
        }
        String w1 = w1();
        nva nvaVar2 = new nva(this, getContext(), w1, w1, this.J0);
        this.U2 = nvaVar2;
        nvaVar2.n2 = new us8((Object) this, (byte) 17);
        nvaVar2.show();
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
        mwa mwaVar = this.W2;
        gxa gxaVar = this.a2;
        gxaVar.d(mwaVar);
        ImageView imageView = gxaVar.R;
        if (this.W2.c(0) && (B1 = B1()) != null && !B1.crafted && H1(this.a, fg3.n(B1.owner_id))) {
            y57 y57Var = this.C2;
            if (y57Var != null) {
                TLRPC.Message message = y57Var.k;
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
            xva xvaVar = this.T1;
            float b = xvaVar.b();
            this.Z1.setAlpha(this.W2.a(0) * Utilities.l(gl.y1(b - r6.getHeight(), 0.0f, gl.M(32.0f))));
            xvaVar.c();
            xvaVar.invalidate();
            frameLayout.setVisibility(this.W2.c(4) ? 8 : 0);
            C2();
        }
        int i = 8;
        imageView.setVisibility(i);
        xva xvaVar2 = this.T1;
        float b2 = xvaVar2.b();
        this.Z1.setAlpha(this.W2.a(0) * Utilities.l(gl.y1(b2 - r6.getHeight(), 0.0f, gl.M(32.0f))));
        xvaVar2.c();
        xvaVar2.invalidate();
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
                twoStepVerificationActivity.r0();
            }
            e31.c0("NULL_ERROR");
            return;
        }
        byte b = 1;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new eva(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.r0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                ev7.t(getContext(), this.a, this.J0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                e31.e0(tL_error);
                return;
            } else {
                mqb.x(null, 2131750639, e31.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.r0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = sc6.M0(2131749838, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = pqb.j5;
        nrb.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((sc6.a0 ? 5 : 3) | 48);
        textView.setText(gl.T2(sc6.M0(2131749842, null)));
        linearLayout.addView(textView, que.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(sc6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), sc6.a0 ? 0 : gl.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        nrb.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((sc6.a0 ? 5 : 3) | 48);
        textView2.setText(gl.T2(sc6.M0(2131749841, null)));
        if (sc6.a0) {
            linearLayout2.addView(textView2, que.o(-1, -2));
            linearLayout2.addView(imageView, que.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, que.o(-2, -2));
            linearLayout2.addView(textView2, que.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(sc6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), sc6.a0 ? 0 : gl.M(11.0f), 0);
        nrb.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        nrb.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((sc6.a0 ? 5 : 3) | 48);
        textView3.setText(gl.T2(sc6.M0(2131749840, null)));
        if (sc6.a0) {
            linearLayout3.addView(textView3, que.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, que.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, que.o(-2, -2));
            linearLayout3.addView(textView3, que.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(sc6.M0(2131749837, null), new eu9(this, (byte) 26));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            nrb.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            ck9.q(textView4, (sc6.a0 ? i : 3) | 48, null, 2131749839);
            linearLayout.addView(textView4, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(sc6.M0(2131747550, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(hdVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    public final void R1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        if (!ev7.y(B1)) {
            b2b.i1(getContext(), this.a, B1, new iva(this, B1, (byte) 2), this.J0);
        } else if (i1()) {
            W1();
        } else {
            ev7.t(getContext(), this.a, this.J0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(B1.fixed_sale));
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
        xsc xscVar = this.b3;
        if (xscVar != null) {
            i = ((e) xscVar.c).currentAccount;
            if (!tvc.G(i, xscVar.a.slug)) {
                xsc xscVar2 = this.b3;
                tvc tvcVar = xscVar2.c.k0;
                if (tvcVar == null || (nftitem = xscVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(tvcVar.Q0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    e31 j3 = j();
                    kqb kqbVar = this.J0;
                    TL_stars.TL_starGiftUnique B1 = B1();
                    ArrayList arrayList2 = new ArrayList(ce7.s1(i2).l4.y0.f);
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
                            wza v = wza.v(i2, z);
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
                            spannableString.setSpan(new pva(new boolean[1], i2, context, kqbVar, j, str9, str6), 0, spannableString.length(), 33);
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
                        spannableString2.setSpan(new pva(new boolean[1], i2, context, kqbVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        B1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = sc6.V(null, null, 2131742749, objArr);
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
                        V = sc6.V(null, null, 2131742750, spannableStringBuilder, b00.g(1, arrayList3));
                    }
                    w21 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    a21 a21Var = M.e;
                    if (a21Var instanceof d21) {
                        TextView textView = ((d21) a21Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            xsc xscVar3 = this.b3;
            dismiss();
            Objects.requireNonNull(xscVar3);
            gl.e3(new epa((Object) xscVar3, (byte) 3), 250L);
        }
    }

    public final void T1() {
        if (pdc.h(this.a).p() && (J1(this.a, B1()) || this.T2)) {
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
        long n = fg3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.x2.setText(sc6.a0(null, null, 2131749771, uv6.m(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131749773, null));
        if (!pdc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            fn2 fn2Var = this.S2;
            if (fn2Var == null) {
                fn2Var = new fn2(R.drawable.msg_mini_lock3, 0);
                this.S2 = fn2Var;
            }
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        d51 d51Var = this.f2;
        d51Var.i(spannableStringBuilder, true, true);
        d51Var.g(null, true);
        d51Var.setOnClickListener(new tta(this, (byte) 8));
        this.a2.setWearPreview(ce7.s1(this.a).b2(n));
        A2(2, true, null);
    }

    public final void U1(boolean z) {
        int i;
        y57 y57Var = this.C2;
        int i2 = 0;
        if (y57Var != null) {
            TLRPC.Message message = y57Var.k;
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
            alertDialog$Builder.a.S = sc6.M0(2131749715, null);
            alertDialog$Builder.a.U = sc6.a0(null, null, 2131749716, sc6.x(i, true));
            b00.u(null, 2131747550, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(B1.gift_address) && !ce7.s1(this.a).l4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.J0, getContext());
            alertDialog$Builder2.a.S = sc6.M0(2131749730, null);
            alertDialog$Builder2.a.U = sc6.M0(2131749731, null);
            b00.u(null, 2131747550, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.a2.N.a(this.a, B1.gift_id, B1.getDocument(), B1.title);
            if (g1()) {
                jwa jwaVar = this.a2.N;
                TL_stars.TL_starGiftUnique B12 = B1();
                if (B12 == null) {
                    jwaVar.getClass();
                } else {
                    while (true) {
                        hwa[] hwaVarArr = jwaVar.n;
                        if (i2 >= hwaVarArr.length) {
                            break;
                        }
                        hwa hwaVar = hwaVarArr[i2];
                        TL_stars.StarGift starGift = hwaVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            hwaVar.a(B12, true);
                            break;
                        }
                        i2++;
                    }
                    jwaVar.d(true);
                }
            }
        }
        this.a2.N.setOnCraft(new aua(this, b));
        if (this.R2 == null) {
            vf9 vf9Var = new vf9(this.a, B1.gift_id);
            this.R2 = vf9Var;
            vf9Var.a();
        }
        this.a2.N.setOnAddGift(new iva(this, B1, b));
        this.a2.N.setOnClose(new gva(this, b));
        A2(4, true, null);
    }

    @Override // oy0
    public final boolean V0() {
        return false;
    }

    public final void V1(long j) {
        byte b = 0;
        if (j <= 0 || !cec.c(ce7.s1(this.a).Y1(j))) {
            new vy4(getContext(), this.a, j, null, new yta(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, gl.T2(sc6.a0(null, null, 2131743389, fg3.s(j)))).k(false);
        }
    }

    public final void W1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        byte b = 0;
        if (B1 == null || !B1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
            String M0 = sc6.M0(2131750215, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131749604, null);
            alertDialog$Builder.j(sc6.M0(2131750385, null), new kua(this, b));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (i1()) {
            lv7 lv7Var = new lv7(this.a, this.J0, new eua(this, r5, B1, (byte) 1), getContext());
            lv7[] lv7VarArr = {lv7Var};
            oj ojVar = oj.b;
            long j = B1.getResellAmount(ojVar).b;
            lv7Var.u1 = true;
            lv7Var.v1 = j;
            lv7Var.r1.setText(sc6.M0(2131750215, null));
            if (j > 0) {
                String b2 = nj.j(j, ojVar).b();
                EditTextBoldCursor editTextBoldCursor = lv7Var.n1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                lv7Var.w1 = true;
                editTextBoldCursor.setText(b2);
                lv7Var.w1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            lv7Var.E0(lv7Var.s1);
            lv7VarArr[0].show();
        }
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (i1()) {
            lv7[] lv7VarArr = new lv7[1];
            lv7VarArr[0] = new lv7(this.a, this.J0, new eua(this, lv7VarArr, B1, (byte) 0), getContext());
            gr grVar = ce7.s1(this.a).l4;
            lv7 lv7Var = lv7VarArr[0];
            boolean z = (B1 == null || !B1.onchain_sale) ? grVar.t.f : B1.fixed_sale;
            lv7Var.x1 = z;
            if (!lv7Var.u1) {
                lv7Var.r1.setText(sc6.M0(z ? 2131749482 : 2131749469, null));
            }
            lv7Var.E0(lv7Var.s1);
            lv7VarArr[0].show();
        }
    }

    public final void Y1() {
        TL_stars.TL_starGiftUnique B1 = B1();
        if (i1()) {
            Context context = getContext();
            int i = this.a;
            kqb kqbVar = this.J0;
            d51 d51Var = this.f2;
            Objects.requireNonNull(d51Var);
            byte b = 7;
            sj7 sj7Var = new sj7(d51Var, b);
            e31 j = j();
            vta vtaVar = new vta(this, b);
            HashMap hashMap = ev7.a;
            if (B1 == null || TextUtils.isEmpty(B1.slug)) {
                return;
            }
            TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
            cancelstargiftonchainsale.slug = B1.slug;
            ev7.q(context, i, cancelstargiftonchainsale, Boolean.valueOf(B1.fixed_sale), kqbVar, sj7Var, j, new y55(B1, context, i, kqbVar, ev7.i(B1), vtaVar));
        }
    }

    public final void Z1(long j) {
        jh5 jh5Var = this.w3;
        if (jh5Var != null) {
            jh5Var.f(true);
            this.w3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S == null || cec.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == pdc.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void a2(boolean z, m01 m01Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        ah ahVar = new ah((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.a0 = b;
        twoStepVerificationActivity.c0 = ahVar;
        twoStepVerificationActivity.b0 = t1();
        twoStepVerificationActivity.w0(new dva(this, runnable, m01Var, twoStepVerificationActivity));
    }

    public final void b1(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        wwa wwaVar;
        kxa kxaVar;
        TL_stars.StarGiftAttribute starGiftAttribute2;
        rr8 rr8Var;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = sc6.M0(2131750340, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = sc6.M0(2131750333, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = sc6.M0(2131750341, null);
            c = 0;
        }
        if (!this.L2 && ((wwaVar = this.K2) == null || !wwaVar.o)) {
            boolean[] zArr = new boolean[1];
            z41[] z41VarArr = new z41[1];
            Integer[] numArr = new Integer[1];
            String A1 = A1(starGiftAttribute.rarity, numArr);
            if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                kxaVar = this;
                starGiftAttribute2 = starGiftAttribute;
                rr8Var = new rr8((Object) kxaVar, (Object) zArr, (Object) starGiftAttribute2, (Object) z41VarArr, (byte) 26);
            } else {
                kxaVar = this;
                starGiftAttribute2 = starGiftAttribute;
                rr8Var = null;
            }
            z41VarArr[0] = (z41) ((ulb) kxaVar.d2.f(M0, starGiftAttribute2.name, A1, rr8Var, numArr[0]).getChildAt(1)).getChildAt(0);
            return;
        }
        bxa bxaVar = new bxa(getContext(), this.J0, new aua(this, b));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        xlb xlbVar = this.d2;
        tableRow.addView(new wlb(xlbVar, M0), layoutParams);
        tableRow.addView(new ulb(xlbVar, bxaVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        xlbVar.addView(tableRow);
        wwa wwaVar2 = this.K2;
        if (wwaVar2 != null) {
            if (c == 0) {
                wwaVar2.d = bxaVar;
            }
            if (c == 1) {
                wwaVar2.c = bxaVar;
            }
            if (c == 2) {
                wwaVar2.b = bxaVar;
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
        jh5 jh5Var = this.w3;
        if (jh5Var != null) {
            jh5Var.f(true);
            this.w3 = null;
        }
        if (x2()) {
            return;
        }
        y57 y57Var = this.C2;
        if (y57Var != null && (message3 = y57Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    y57 y57Var2 = this.C2;
                    if (y57Var2 != null && (message2 = y57Var2.k) != null) {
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
                        wx4 wx4Var = new wx4();
                        wx4Var.a = sc6.M0(2131749852, null);
                        wx4Var.c = true;
                        wx4Var.d = max;
                        wx4Var.e = new ig(this, currentTime, i2, max, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        yx4 yx4Var = new yx4(context2, i4, false, pj0.a(i4).b(), null, wx4Var, this.J0);
                        yx4[] yx4VarArr = {yx4Var};
                        yx4Var.show();
                        return;
                    }
                }
                y57 y57Var3 = this.C2;
                if (y57Var3 == null || (message = y57Var3.k) == null) {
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
                        wx4 wx4Var2 = new wx4();
                        wx4Var2.a = sc6.M0(2131749852, null);
                        wx4Var2.c = true;
                        wx4Var2.d = max;
                        wx4Var2.e = new ig(this, currentTime2, i2, max, yx4VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        yx4 yx4Var2 = new yx4(context22, i42, false, pj0.a(i42).b(), null, wx4Var2, this.J0);
                        yx4[] yx4VarArr2 = {yx4Var2};
                        yx4Var2.show();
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
        kqb kqbVar = this.J0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView, i3, kqbVar, mode);
        linearLayout.addView(imageView, que.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = pqb.r5;
        nrb.X(textView, i4, this.J0);
        textView.setText(str);
        linearLayout.addView(textView, que.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            nrb.s(imageView2, i4, this.J0, mode);
            linearLayout.addView(imageView2, que.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, gfc gfcVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder T2;
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
            str = cec.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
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
        linearLayout.addView(new lwa(getContext(), B1, chat), que.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        nrb.X(textView, pqb.j5, this.J0);
        textView.setTextSize(1, 16.0f);
        byte b = 2;
        if (spannableStringBuilder != null) {
            T2 = spannableStringBuilder;
        } else {
            T2 = gl.T2(j2 > 0 ? sc6.K("Gift2TransferPriceText", (int) j2, ',', t1(), fg3.s(j)) : sc6.a0(null, null, 2131749851, t1(), str));
        }
        textView.setText(T2);
        linearLayout.addView(textView, que.t(-1, -2, 48, 24, 4, 24, 4));
        xlb xlbVar = new xlb(getContext(), this.J0);
        a1(xlbVar, wza.i(B1.attributes, TL_stars.starGiftAttributeModel.class));
        a1(xlbVar, wza.i(B1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        a1(xlbVar, wza.i(B1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(B1.slug) && (B1.flags & 256) != 0) {
            di0.h();
            xlbVar.g(sc6.M0(2131749354, null), b00.i("~", di0.f(B1.value_currency, di0.h().g(B1.value_currency), B1.value_amount, true)), null, null);
        }
        linearLayout.addView(xlbVar, que.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? b2b.S0(sc6.a0(null, null, 2131749858, Integer.valueOf((int) j2))) : sc6.M0(2131749859, null), new l62(gfcVar, b));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.Y0 = z;
        hdVar.show();
    }

    public final void d1(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            wza.v(this.a, false).M(r1());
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
            wza.v(this.a, false).M(r1());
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
                oza ozaVar = this.B2;
                if (ozaVar != null) {
                    ozaVar.d();
                } else {
                    wza.v(this.a, false).M(this.S1);
                }
                gl.d3(runnable);
                return;
            }
        }
        if (this.B2 == null) {
            wza.v(this.a, false).M(r1());
        }
        this.L2 = true;
        this.A2 = null;
        this.z2 = false;
        y57 y57Var = new y57(this.a, message, false, false);
        y57Var.K5();
        m2(y57Var, this.B2);
        this.m3 = null;
        this.L2 = false;
        gl.d3(runnable);
    }

    public final void d2(long j, gfc gfcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.A2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            y57 y57Var = this.C2;
            if (y57Var == null || (message = y57Var.k) == null) {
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
        c2(j, j2, null, true, gfcVar);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.I3;
        gxa gxaVar = this.a2;
        if (i != i3) {
            if (i == ep7.d4) {
                gxaVar.setInWallet(this.d3 == null && this.a3 == null && y2(B1()));
                return;
            }
            return;
        }
        if (this.B2 == ((nza) objArr[1])) {
            jwa jwaVar = gxaVar.N;
            if (jwaVar == null || !jwaVar.i0) {
                D2();
            }
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        if (this.W2.c(4) && this.a2.N.i0) {
            return;
        }
        vf9 vf9Var = this.R2;
        if (vf9Var != null) {
            vf9Var.b();
            this.R2 = null;
        }
        wwa wwaVar = this.K2;
        if (wwaVar != null) {
            wwaVar.a();
        }
        super.dismiss();
    }

    public final void e1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ex4 ex4Var) {
        e31 j2;
        oza ozaVar = this.B2;
        if (ex4Var != null) {
            ex0 ex0Var = ex4Var.c;
            gl.u1(ex0Var.findFocus());
            j2 = new e31(ex0Var, this.J0);
        } else {
            j2 = j();
        }
        byte b = 0;
        ev7.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.J0, new hua(this, ex4Var, b), j2, new iua(this, ex4Var, b), new jua(ozaVar, tL_starGiftUnique, (byte) 0));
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
        jh5 jh5Var = this.w3;
        if (jh5Var != null) {
            jh5Var.f(true);
            this.w3 = null;
        }
        if (this.X2 != null || (v1 = v1()) == null) {
            return;
        }
        y57 y57Var = this.C2;
        long j4 = this.S1;
        if (y57Var != null) {
            TLRPC.MessageAction messageAction = y57Var.k.action;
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
            z4 = tL_messageActionStarGift.prepaid_upgrade ? fg3.n(tL_messageActionStarGift.from_id) != this.C2.Z0() : tL_messageActionStarGift.upgrade_separate;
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
            textView.setText(sc6.M0(z3 ? 2131750351 : 2131750352, null));
        } else if (z2) {
            textView.setText(sc6.M0(2131750349, null));
        } else {
            textView.setText(sc6.M0(2131750350, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        xg2 xg2Var = this.r2;
        xg2Var.a(z5, false);
        if (this.m3 == null) {
            wza.v(this.a, false).H(j2, new yta(this, (byte) 2));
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
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = xg2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = v1;
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ce7.s1(this.a).j1(j4);
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = xw0.u(this.J0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new lva(this, (byte) 0));
    }

    public final boolean f1() {
        TLRPC.Peer peer;
        if (v1() == null) {
            return false;
        }
        y57 y57Var = this.C2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (y57Var != null) {
            TLRPC.MessageAction messageAction = y57Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!y57Var.O3() || ((y57.B0(this.C2.k) > pdc.h(this.a).e() ? 1 : (y57.B0(this.C2.k) == pdc.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && H1(this.a, fg3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) ce7.s1(this.a).l4.D3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.C2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                int g = ((int) ce7.s1(this.a).l4.D3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
        y57 y57Var = this.C2;
        if (y57Var != null) {
            TLRPC.MessageAction messageAction = y57Var.k.action;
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
                wwa wwaVar = this.K2;
                gxa gxaVar = this.a2;
                if (wwaVar == null) {
                    wwaVar = new wwa(gxaVar);
                    this.K2 = wwaVar;
                }
                ArrayList arrayList = this.m3;
                gxa gxaVar2 = wwaVar.a;
                ArrayList arrayList2 = wwaVar.g;
                ArrayList arrayList3 = wwaVar.f;
                ArrayList arrayList4 = wwaVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((uwa) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = wza.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    uwa uwaVar = new uwa(gxaVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (gxaVar2.isAttachedToWindow() && uwaVar.c) {
                        uwaVar.d.I();
                    }
                    arrayList4.add(uwaVar);
                }
                ArrayList j4 = wza.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new twa((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = wza.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new vwa((TL_stars.starGiftAttributePattern) obj4));
                }
                gxaVar.setPreviewingAttributes(this.m3);
                long j6 = this.S1;
                if (z) {
                    z2 = true;
                    gxaVar.i(1, sc6.M0(2131750012, null), sc6.a0(null, null, 2131750013, fg3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    gxaVar.i(1, sc6.M0(2131749789, null), sc6.M0(2131749790, null), null);
                }
                d51 d51Var = this.f2;
                d51Var.setFilled(z2);
                d51Var.g(null, z2);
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
                        this.h2.setText(gl.F2(gl.O2("**" + sc6.M0(2131749808, null) + "**", -1, 0, new vta(this, (byte) 4), null), false, gl.M(0.6666667f), gl.M(0.66f)));
                    }
                    C2();
                    fn2[] fn2VarArr = this.r3;
                    if (z) {
                        d51Var.i(b2b.T0(sc6.a0(null, null, 2131750017, Long.valueOf(j2)), 1.13f, fn2VarArr), true, true);
                    } else {
                        d51Var.i(b2b.T0(sc6.a0(null, null, 2131749815, Long.valueOf(j2)), 1.13f, fn2VarArr), true, true);
                    }
                } else {
                    d51Var.i(sc6.M0(2131751774, null), true, true);
                }
                d51Var.setOnClickListener(new tta(this, (byte) 11));
                View view = this.p2;
                ac[] acVarArr = this.o2;
                LinearLayout linearLayout = this.q2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    ac acVar = acVarArr[0];
                    String M03 = sc6.M0(2131749803, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = sc6.a0(null, null, 2131750016, fg3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = sc6.M0(2131749805, null);
                    }
                    acVar.a(R.drawable.menu_feature_unique, M03, M0);
                    ac acVar2 = acVarArr[i];
                    String M04 = sc6.M0(2131749800, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = fg3.r(this.a, j6);
                        M02 = sc6.a0(null, null, 2131750015, objArr);
                    } else {
                        M02 = sc6.M0(2131749802, null);
                    }
                    acVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    acVarArr[b].a(R.drawable.menu_feature_tradable, sc6.M0(2131749797, null), z ? sc6.a0(null, null, 2131750014, fg3.r(this.a, j6)) : sc6.M0(2131749799, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    acVarArr[0].a(R.drawable.menu_feature_unique, sc6.M0(2131749803, null), sc6.M0(2131749338, null));
                    acVarArr[1].a(R.drawable.menu_feature_tradable, sc6.M0(2131749797, null), sc6.M0(2131749336, null));
                    acVarArr[2].a(R.drawable.menu_wear, sc6.M0(2131749333, null), sc6.M0(2131749334, null));
                }
                gl.d3(new xta(this, j2, b));
            }
        }
    }

    public final boolean g1() {
        int i;
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 == null || B1.crafted || ev7.n(B1) || !H1(this.a, fg3.n(B1.owner_id))) {
            return false;
        }
        y57 y57Var = this.C2;
        if (y57Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                i = savedStarGift.can_craft_at;
            }
        }
        TLRPC.Message message = y57Var.k;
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
        wx4 wx4Var = new wx4();
        wx4Var.a = sc6.M0(2131749852, null);
        wx4Var.b = true;
        wx4Var.e = new tw9(this, r1, (byte) 9);
        Context context = getContext();
        int i = this.a;
        yx4 yx4Var = new yx4(context, i, false, pj0.a(i).b(), null, wx4Var, this.J0);
        yx4[] yx4VarArr = {yx4Var};
        yx4Var.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h1() {
        if (this.a3 == null && v1() != null) {
            y57 y57Var = this.C2;
            if (y57Var != null) {
                TLRPC.Message message = y57Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean O3 = y57Var.O3();
                            boolean z = y57.B0(this.C2.k) == pdc.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return H1(this.a, fg3.n(peer));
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
        if (this.a3 == null && !I1(B1) && !F1(B1) && (!ev7.y(B1) || !G1(this.a, fg3.n(B1.owner_id)))) {
            return false;
        }
        gr grVar = ce7.s1(this.a).l4;
        if (grVar.v0.f) {
            return grVar.s.f || grVar.t.f || I1(B1);
        }
        return false;
    }

    public final SpannableStringBuilder i2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = fg3.q(ce7.s1(this.a).b2(fg3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return gl.O2(sc6.a0(null, null, 2131749993, b00.i("@", q)), -1, 0, new fua(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    @Override // nx0, ag0
    public e31 j() {
        return new e31(this.k2, this.J0);
    }

    public final void j1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = sc6.M0(2131750217, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131750218, null);
        TL_stars.TL_starGiftUnique B1 = B1();
        if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
            alertDialog$Builder.j(sc6.M0(2131747524, null), new hva(this, B1, (byte) 1));
        }
        km8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return i2(starGift.released_by);
    }

    public final void k1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, m01 m01Var, yx4 yx4Var) {
        TL_wallet.nftItem F2 = F2();
        TL_stars.TL_starGiftUnique B1 = B1();
        if (F2 == null || B1 == null || TextUtils.isEmpty(B1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.a3 != null;
        String t1 = t1();
        m01Var.d();
        sua suaVar = new sua(this, j2, m01Var, j, B1, F2, yx4Var, z, t1);
        if (stargiftdepositpayload != null) {
            suaVar.a(stargiftdepositpayload);
            return;
        }
        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
        depositstargift.peer = ce7.s1(this.a).j1(j);
        depositstargift.slug = B1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new hc(b), new nu0((Object) this, (Object) m01Var, (Object) yx4Var, (Object) suaVar, (byte) 16));
    }

    public final void l1(long j, gfc gfcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift v1 = v1();
        if (v1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                y57 y57Var = this.C2;
                if (y57Var == null || (message = y57Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = fg3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.S1;
            }
            long j3 = n;
            if (j2 <= 0) {
                TL_stars.transferStarGift transferstargift = new TL_stars.transferStarGift();
                transferstargift.stargift = v1;
                transferstargift.to_id = ce7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new sq6(this, gfcVar, j, j3, (byte) 2));
                return;
            }
            wza v = wza.v(this.a, false);
            if (!v.e) {
                v.o(new h39((Object) this, (Object) v, j, (Object) gfcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = v1;
            tL_inputInvoiceStarGiftTransfer.to_id = ce7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = xw0.u(this.J0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new xa5(this, tL_inputInvoiceStarGiftTransfer, j, j3, gfcVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1() {
        TL_stars.InputSavedStarGift v1;
        long j;
        d51 d51Var = this.f2;
        if (d51Var.R || (v1 = v1()) == null) {
            return;
        }
        y57 y57Var = this.C2;
        String str = null;
        long j2 = 0;
        if (y57Var != null) {
            TLRPC.MessageAction messageAction = y57Var.k.action;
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
            d51Var.setLoading(true);
            int i = 0;
            Object[] objArr = 0;
            xg2 xg2Var = this.r2;
            if (j > 0) {
                TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                upgradestargift.keep_original_details = xg2Var.a.q;
                upgradestargift.stargift = v1;
                ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new tua(this, v1, objArr == true ? 1 : 0));
                return;
            }
            wza v = wza.v(this.a, false);
            if (!v.e) {
                v.o(new x9a((Object) this, (Object) v, (byte) 17));
                return;
            }
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = this.q3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = xg2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = v1;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ce7.s1(this.a).j1(this.S1);
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = this.q3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new ft0((Object) this, (Object) str, (Object) v1, j2, (byte) 5));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:320:0x037e, code lost:
    
        if (H1(r57.a, fg3.n(r6)) != false) goto L162;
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
        r4 = sc6.a0(null, null, 2131750116, r35);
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
    
        r4 = sc6.a0(null, null, 2131750094, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0405, code lost:
    
        if (r24 == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0407, code lost:
    
        r4 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x040c, code lost:
    
        r4 = sc6.K(r4, (int) r8, ',', r35);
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
    
        r4 = sc6.H(',', r4, (int) r8);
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
    /* JADX WARN: Type inference failed for: r14v5, types: [fn2[], wlb[], z41[]] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2(y57 y57Var, oza ozaVar) {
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
        xlb xlbVar;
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
        wwa wwaVar;
        String str6;
        String str7;
        boolean z16;
        float f;
        String M04;
        s76 s76Var;
        int i5;
        int i6;
        TLObject b2;
        boolean z17;
        boolean z18;
        wwa wwaVar2;
        TL_stars.InputSavedStarGift v1;
        if (y57Var == null || y57Var.k == null) {
            return;
        }
        boolean z19 = false;
        this.z2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities5 = null;
        this.A2 = null;
        this.C2 = y57Var;
        this.B2 = ozaVar;
        this.Z1.set(y57Var);
        long e = pdc.h(this.a).e();
        boolean z20 = y57.B0(y57Var.k) == e;
        TLRPC.MessageAction messageAction = y57Var.k.action;
        boolean z21 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        gxa gxaVar = this.a2;
        d51 d51Var = this.f2;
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
                        ce7 s1 = ce7.s1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        b2 = s1.b2(peer4 != null ? fg3.n(peer4) : y57Var.Z0());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z22 = tL_messageActionStarGiftUnique.refunded;
                    p2(tL_starGiftUnique, z22, b2, tL_messageActionStarGiftUnique.message);
                    z15 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift5 = tL_messageActionStarGiftUnique.gift;
                    boolean z23 = (tL_messageActionStarGiftUnique.upgrade ^ true) == y57Var.O3();
                    if (y57.B0(y57Var.k) == e) {
                        z23 = false;
                    }
                    if (!this.I2 && !this.J2 && this.C2 != null && (v1 = v1()) != null) {
                        this.I2 = true;
                        wza.v(this.a, false).J(v1, new yta(this, b));
                    }
                    if (this.L2 || (wwaVar2 = this.K2) == null || !wwaVar2.o || (r5 = wwaVar2.l) == null) {
                        z17 = z23;
                        z18 = z22;
                    } else {
                        z17 = z23;
                        if (starGift5 != null) {
                            z18 = z22;
                        } else {
                            z18 = z22;
                        }
                        wwaVar2.a();
                        this.K2 = null;
                        gxaVar.b.setAlpha(1.0f);
                        gxaVar.c.setAlpha(0.0f);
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
                        d51Var.setFilled(z11);
                        d51Var.i(sc6.M0(2131749732, str4), false, z11);
                        d51Var.setOnClickListener(new tta(this, (byte) 16));
                    }
                    if (starGift2 != null) {
                        str6 = null;
                        str7 = null;
                    } else {
                        str6 = starGift2.owner_address;
                        str7 = starGift2.gift_address;
                    }
                    z16 = starGift2 == null && starGift2.host_id != null;
                    s76 s76Var2 = this.c2;
                    if (z13) {
                        f = 0.66f;
                        if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                            s76Var2.setVisibility(0);
                            s76Var2.setText(gl.F2(gl.O2(sc6.M0(2131750132, null), -1, 0, new fua(this, str7, (byte) 2), null), true, gl.M(2.6666667f), gl.M(0.66f)));
                            nrb.X(s76Var2, pqb.q5, this.J0);
                        } else if (TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && z19 && !z7) {
                            s76Var2.setVisibility(0);
                            if (z14) {
                                M04 = sc6.a0(null, null, (tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750038 : 2131750037, fg3.s(y57.B0(y57Var.k)));
                            } else {
                                M04 = sc6.M0((tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750131 : 2131750130, null);
                            }
                            s76Var2.setText(M04);
                            nrb.X(s76Var2, pqb.q5, this.J0);
                        } else {
                            s76Var2.setVisibility(8);
                        }
                    } else {
                        f = 0.66f;
                        s76Var2.setVisibility(0);
                        s76Var2.setText(sc6.M0(2131749995, null));
                        nrb.X(s76Var2, pqb.q7, this.J0);
                    }
                    s76Var = this.e2;
                    if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                        s76Var.setVisibility(0);
                        s76Var.setText(gl.F2(gl.O2(sc6.M0(2131750132, null), -1, 0, new fua(this, str7, (byte) 3), null), true, gl.M(2.6666667f), gl.M(f)));
                    } else if (z3 && !z13 && starGift2 != null && G1(this.a, r1()) && peer3 == null) {
                        s76Var.setVisibility(0);
                        byte b3 = 12;
                        if (r1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z15) {
                                i5 = 0;
                                i6 = 2131750005;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i5 = 0;
                                spannableStringBuilder.setSpan(new fn2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i6 = 2131750008;
                            }
                            spannableStringBuilder.append((CharSequence) gl.O2(sc6.M0(i6, null), -1, i5, new vta(this, b3), null));
                            s76Var.setText(gl.F2(spannableStringBuilder, true, gl.M(2.6666667f), gl.M(f)));
                        } else {
                            s76Var.setText(gl.F2(gl.O2(sc6.M0(z15 ? 2131750204 : 2131750205, null), -1, 0, new vta(this, b3), null), true, gl.M(2.6666667f), gl.M(f)));
                        }
                    } else {
                        s76Var.setVisibility(8);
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
        byte b4 = 2;
        if (!this.L2 && (wwaVar = this.K2) != null && wwaVar.o && wwaVar.l != null) {
            wwaVar.a();
            this.K2 = null;
            gxaVar.b.setVisibility(0);
            gxaVar.c.setVisibility(4);
        }
        boolean O3 = y57Var.O3();
        if (z20) {
            O3 = false;
        }
        TLRPC.Message message = y57Var.k;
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
        String s = fg3.s(j4);
        boolean v = cec.v(ce7.s1(this.a).X1(Long.valueOf(j4)));
        boolean z31 = peer != null && fg3.n(peer) < 0;
        boolean J1 = J1(this.a, B1());
        w1();
        gxaVar.f(starGift, false, false, J1);
        gxaVar.setShowOptions(h1());
        if (z20) {
            if (i == 0 || starGift.title == null) {
                z7 = z20;
                z8 = O3;
                str5 = null;
                M03 = sc6.M0(2131749878, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = z20;
                sb.append(starGift.title);
                sb.append(" #");
                z8 = O3;
                M03 = uv6.m(i, ',', sb);
                str5 = null;
            }
            this.Q2 = M03;
            CharSequence charSequence4 = str5;
            if (!z) {
                if (z4) {
                    charSequence4 = gl.T2(sc6.M0(2131749935, str5));
                } else if (j > 0) {
                    charSequence4 = gl.T2(sc6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = gl.T2(sc6.M0(2131749942, null));
                }
            }
            gxaVar.i(0, M03, charSequence4, j2(starGift));
        } else {
            z7 = z20;
            z8 = O3;
            if (!z31 || this.z2) {
                if ((z8 || z4) && j2 > 0) {
                    String M05 = sc6.M0(z8 ? 2131749875 : 2131749879, null);
                    this.Q2 = M05;
                    if (z) {
                        a0 = null;
                    } else if (z8) {
                        tL_textWithEntities2 = tL_textWithEntities;
                        a0 = sc6.a0(null, null, 2131750100, s);
                        gxaVar.i(0, M05, a0, j2(starGift));
                        tL_textWithEntities3 = tL_textWithEntities2;
                        z9 = z6;
                        starGift2 = starGift;
                    } else {
                        a0 = sc6.M0(2131750099, null);
                    }
                    tL_textWithEntities2 = tL_textWithEntities;
                    gxaVar.i(0, M05, a0, j2(starGift));
                    tL_textWithEntities3 = tL_textWithEntities2;
                    z9 = z6;
                    starGift2 = starGift;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities7 = tL_textWithEntities;
                    if (i == 0 || starGift.title == null) {
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = sc6.M0(z8 ? 2131749875 : 2131749879, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift.title);
                        sb2.append(" #");
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = uv6.m(i, ',', sb2);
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
                            y57 y57Var2 = this.C2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (y57Var2 != null) {
                                TLRPC.MessageAction messageAction3 = y57Var2.k.action;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z32 = tL_messageActionStarGift2.peer != null;
                                    y57Var2.O3();
                                    y57.B0(this.C2.k);
                                    pdc.h(this.a).e();
                                    z9 = z10;
                                    int g = ((int) ce7.s1(this.a).l4.D3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.C2.k.date);
                                    if (z32) {
                                        TLRPC.Peer peer9 = tL_messageActionStarGift2.peer;
                                        if (peer9 != null) {
                                            tL_textWithEntities3 = tL_textWithEntities7;
                                        }
                                        tL_textWithEntities3 = tL_textWithEntities7;
                                        if (z8) {
                                            str2 = null;
                                            str3 = sc6.M0(!z9 ? z31 ? 2131750124 : 2131750129 : z31 ? 2131750123 : 2131750128, null);
                                            SpannableStringBuilder T2 = gl.T2(str3);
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
                                            str3 = sc6.a0(null, null, (!z4 || j2 <= 0) ? 2131750117 : 2131750116, s);
                                            str2 = str8;
                                            SpannableStringBuilder T22 = gl.T2(str3);
                                            if (v && f1()) {
                                                starGift2 = starGift3;
                                                c = 1;
                                                charSequence = gl.E2(gl.Q2(sc6.M0(2131750061, str2).replace(' ', (char) 160), new vta(this, (byte) 8)), true);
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
                                TL_stars.SavedStarGift savedStarGift = this.A2;
                                if (savedStarGift != null) {
                                    int g2 = ((int) ce7.s1(this.a).l4.D3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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
                    gxaVar.i(i2, M0, concat, j2(starGift2));
                }
                xlbVar = this.d2;
                xlbVar.removeAllViews();
                long n = peer2 == null ? fg3.n(peer2) : z8 ? e : j4;
                if (peer == null) {
                    j4 = fg3.n(peer);
                } else if (!z8) {
                    j4 = e;
                }
                TLRPC.User X1 = ce7.s1(this.a).X1(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = fg3.n(peer3);
                    this.d2.n(sc6.M0(2131749874, null), this.a, n2, new xta(this, n2, (byte) 4), null, z31 ? null : new xta(this, n2, (byte) 6));
                } else {
                    if (n != e || z5 || z31) {
                        this.d2.n(sc6.M0(2131750144, null), this.a, n, new xta(this, n, (byte) 7), (n == e || n == 2666000 || cec.z(X1) || v || z31) ? null : sc6.M0(2131750235, null), z31 ? null : new xta(this, n, (byte) 8));
                    }
                    if (j4 != e || z31) {
                        this.d2.n(sc6.M0(2131749874, null), this.a, j4, new xta(this, j4, (byte) 9), null, z31 ? null : new xta(this, j4, (byte) 10));
                    }
                }
                xlbVar.h(i7, sc6.M0(2131744609, null));
                byte b5 = 14;
                if (starGift2.stars > 0) {
                    String M06 = sc6.M0(2131749785, null);
                    String concat2 = "⭐️ ".concat(sc6.E(starGift2.stars + j2, ','));
                    if (!f1() || z) {
                        r14 = 0;
                        charSequence3 = "";
                    } else {
                        r14 = 0;
                        charSequence3 = a51.b(sc6.H(',', "Gift2ButtonSell", (int) j), new vta(this, b5), this.J0, null);
                    }
                    xlbVar.g(M06, b2b.a1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r14), r14, r14);
                }
                if (starGift2.limited && !z) {
                    b2b.B0(xlbVar, this.a, starGift2, this.J0);
                }
                tL_textWithEntities4 = tL_textWithEntities3;
                if (tL_textWithEntities3 != null && !TextUtils.isEmpty(tL_textWithEntities4.text) && !z) {
                    xlbVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
                }
                if (z8 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    fn2 fn2Var = this.Y2;
                    if (fn2Var == null) {
                        i4 = 0;
                        fn2Var = new fn2(0, new hxa(d51Var, pqb.v0(pqb.Fi, this.J0)));
                        this.Y2 = fn2Var;
                    } else {
                        i4 = 0;
                    }
                    spannableStringBuilder2.setSpan(fn2Var, i4, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M02 = sc6.M0(2131749813, null);
                    } else {
                        charSequence2 = null;
                        M02 = sc6.M0(2131749812, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M02);
                    d51Var.setFilled(true);
                    d51Var.i(spannableStringBuilder2, !this.Z2, true);
                    d51Var.g(charSequence2, !this.Z2);
                    d51Var.setOnClickListener(new tta(this, (byte) 18));
                } else {
                    if (this.m2 || this.U1 == null || this.B2 == null || x1() < 0 || this.B2.b(x1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str4 = null;
                            z11 = true;
                            d51Var.setFilled(true);
                            d51Var.i(sc6.M0(2131747550, null), !this.Z2, true);
                            d51Var.g(null, !this.Z2);
                            d51Var.setOnClickListener(new tta(this, (byte) 15));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            fn2 fn2Var2 = this.Y2;
                            if (fn2Var2 == null) {
                                i3 = 0;
                                fn2Var2 = new fn2(0, new hxa(d51Var, pqb.v0(pqb.Fi, this.J0)));
                                this.Y2 = fn2Var2;
                            } else {
                                i3 = 0;
                            }
                            z11 = true;
                            spannableStringBuilder3.setSpan(fn2Var2, i3, 1, 33);
                            str4 = null;
                            spannableStringBuilder3.append((CharSequence) sc6.M0(2131750142, null));
                            d51Var.setFilled(true);
                            d51Var.i(spannableStringBuilder3, !this.Z2, true);
                            d51Var.g(null, !this.Z2);
                            d51Var.setOnClickListener(new tta(this, b5));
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
                        s76 s76Var22 = this.c2;
                        if (z13) {
                        }
                        s76Var = this.e2;
                        if (z16) {
                        }
                        if (z3) {
                        }
                        s76Var.setVisibility(8);
                        if (this.Z2) {
                        }
                        this.o1.setTitle(this.Q2);
                        D2();
                    }
                    d51Var.setFilled(false);
                    int b6 = this.B2.b(x1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) sc6.M0(2131749793, null));
                    Object obj = this.B2.get(b6);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift4 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift4.getDocument()) == null) {
                        z12 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z12 = true;
                        spannableStringBuilder4.setSpan(new gm(document, d51Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    d51Var.i(spannableStringBuilder4, this.Z2 ^ z12, z12);
                    d51Var.g(null, this.Z2 ^ z12);
                    d51Var.setOnClickListener(new uta(this, b6, b4));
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
                s76 s76Var222 = this.c2;
                if (z13) {
                }
                s76Var = this.e2;
                if (z16) {
                }
                if (z3) {
                }
                s76Var.setVisibility(8);
                if (this.Z2) {
                }
                this.o1.setTitle(this.Q2);
                D2();
            }
            gxaVar.i(0, sc6.M0(2131749880, null), null, j2(starGift));
        }
        z9 = z6;
        starGift2 = starGift;
        tL_textWithEntities3 = tL_textWithEntities;
        xlbVar = this.d2;
        xlbVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User X12 = ce7.s1(this.a).X1(Long.valueOf(n));
        if (peer3 == null) {
        }
        xlbVar.h(i7, sc6.M0(2131744609, null));
        byte b52 = 14;
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            b2b.B0(xlbVar, this.a, starGift2, this.J0);
        }
        tL_textWithEntities4 = tL_textWithEntities3;
        if (tL_textWithEntities3 != null) {
            xlbVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
        }
        if (z8) {
        }
        if (this.m2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str4 = null;
        z11 = true;
        d51Var.setFilled(true);
        d51Var.i(sc6.M0(2131747550, null), !this.Z2, true);
        d51Var.g(null, !this.Z2);
        d51Var.setOnClickListener(new tta(this, (byte) 15));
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
        s76 s76Var2222 = this.c2;
        if (z13) {
        }
        s76Var = this.e2;
        if (z16) {
        }
        if (z3) {
        }
        s76Var.setVisibility(8);
        if (this.Z2) {
        }
        this.o1.setTitle(this.Q2);
        D2();
    }

    public final void n2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, oza ozaVar) {
        float f;
        wwa wwaVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.D2 = str;
        this.E2 = tL_starGiftUnique;
        this.B2 = ozaVar;
        byte b = 1;
        byte b2 = 0;
        this.F2 = (this.d3 != null || tL_starGiftUnique.resell_amount == null || G1(this.a, fg3.n(tL_starGiftUnique.owner_id)) || E1(this.a, tL_starGiftUnique) || I1(tL_starGiftUnique)) ? false : true;
        if (!this.L2 && (wwaVar = this.K2) != null && wwaVar.o && (tL_starGiftUnique2 = wwaVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            wwaVar.a();
            this.K2 = null;
            gxa gxaVar = this.a2;
            gxaVar.b.setAlpha(1.0f);
            gxaVar.c.setAlpha(0.0f);
        }
        this.Z1.b(this.a, this.A2);
        p2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.d3;
        s76 s76Var = this.c2;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            s76Var.setVisibility(8);
        } else {
            f = 0.66f;
            s76Var.setText(gl.F2(gl.O2(sc6.M0(2131750132, null), -1, 0, new fua(this, str3, b2), null), true, gl.M(2.6666667f), gl.M(0.66f)));
            s76Var.setVisibility(0);
            nrb.X(s76Var, pqb.q5, this.J0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.d3;
        s76 s76Var2 = this.e2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            s76Var2.setVisibility(8);
        } else {
            s76Var2.setText(gl.F2(gl.O2(sc6.M0(2131750132, null), -1, 0, new fua(this, str3, b), null), true, gl.M(2.6666667f), gl.M(f)));
            s76Var2.setVisibility(0);
        }
        E2();
        if (this.F2) {
            q2(tL_starGiftUnique);
            this.f2.setOnClickListener(new tta(this, (byte) 12));
        }
        if (this.Z2) {
            A2(0, false, null);
            this.m1.m0(1);
            this.Z2 = false;
        }
        D2();
    }

    @Override // nx0
    public final void o0() {
        jh5 jh5Var = this.w3;
        if (jh5Var != null) {
            jh5Var.f(true);
            this.w3 = null;
        }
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
    /* JADX WARN: Type inference failed for: r12v26, types: [fn2[], wlb[], z41[]] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v53, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r13v56 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, xlb] */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r34v0, types: [kxa, nx0, oy0] */
    /* JADX WARN: Type inference failed for: r6v15, types: [android.view.View, d51] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o2(TL_stars.SavedStarGift savedStarGift, oza ozaVar) {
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
        wwa wwaVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.S1;
        this.z2 = G1(i6, j2);
        this.A2 = savedStarGift;
        this.B2 = ozaVar;
        this.C2 = null;
        boolean z6 = this.L2;
        gxa gxaVar = this.a2;
        if (!z6 && (wwaVar = this.K2) != null && wwaVar.o && wwaVar.l != null) {
            wwaVar.a();
            this.K2 = null;
            gxaVar.b.setVisibility(0);
            gxaVar.c.setVisibility(4);
        }
        this.Z1.b(this.a, savedStarGift);
        String s = fg3.s(j2);
        long n = fg3.n(savedStarGift.from_id);
        boolean v = cec.v(ce7.s1(this.a).X1(Long.valueOf(n)));
        int g = ((int) ce7.s1(this.a).l4.D3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = pdc.h(this.a).e();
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
            p2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? ce7.s1(this.a).b2(fg3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.z2 && e == n && i7 >= 0;
            boolean J1 = J1(this.a, B1());
            w1();
            gxaVar.f(starGift5, false, false, J1);
            gxaVar.setShowOptions(h1());
            ?? r2 = this.d2;
            r2.removeAllViews();
            ?? r33 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = sc6.M0(2131749878, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = uv6.m(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.Q2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = gl.T2(sc6.M0(2131749935, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? gl.T2(sc6.H(',', "Gift2SelfInfoConvert", (int) j3)) : gl.T2(sc6.M0(2131749942, null));
                    }
                }
                gxaVar.i(0, M03, charSequence3, j2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.z2) {
                    boolean z10 = this.z2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = sc6.M0(z10 ? 2131749879 : 2131749880, null);
                            this.Q2 = M04;
                            gxaVar.i(0, M04, z8 ? null : this.z2 ? sc6.M0(2131750099, null) : null, j2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.d2.n(sc6.M0(2131750144, null), this.a, n, new xta(this, n, (byte) 11), (n != j || n == 2666000 || v || cec.z(ce7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : sc6.M0(2131750235, null), new xta(this, n, (byte) 12));
                            }
                            r2.g(sc6.M0(2131744609, null), sc6.a0(null, null, 2131742406, sc6.D0().r0().format(new Date(savedStarGift.date * 1000)), sc6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = sc6.M0(2131749785, null);
                            String concat = "⭐️ ".concat(sc6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (f1() || z8) {
                                r12 = 0;
                                spannableString = r33;
                            } else {
                                r12 = 0;
                                spannableString = a51.b(sc6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new vta(this, (byte) 14), this.J0, null);
                            }
                            r2.g(M05, b2b.a1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r12), r12, r12);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                b2b.B0(r2, this.a, starGift2, this.J0);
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
                                fn2 fn2Var = this.Y2;
                                if (fn2Var == null) {
                                    i5 = 0;
                                    fn2Var = new fn2(0, new hxa(r6, pqb.v0(pqb.Fi, this.J0)));
                                    this.Y2 = fn2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(fn2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = sc6.M0(2131749813, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = sc6.M0(2131749812, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r6.setFilled(true);
                                r6.i(spannableStringBuilder2, !this.Z2, true);
                                r6.g(charSequence2, !this.Z2);
                                r6.setOnClickListener(new tta(this, (byte) 29));
                            } else if (!this.m2 && z2 && this.U1 != null && this.B2 != null && x1() >= 0 && this.B2.b(x1()) >= 0) {
                                r6.setFilled(false);
                                int b2 = this.B2.b(x1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) sc6.M0(2131749793, null));
                                Object obj = this.B2.get(b2);
                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new gm(document, r6.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r6.i(spannableStringBuilder3, this.Z2 ^ z3, z3);
                                r6.g(null, this.Z2 ^ z3);
                                r6.setOnClickListener(new uta(this, b2, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r6.setFilled(true);
                                r6.i(sc6.M0(2131747550, null), !this.Z2, true);
                                r6.g(null, !this.Z2);
                                r6.setOnClickListener(new mva(this, (byte) 1));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                fn2 fn2Var2 = this.Y2;
                                if (fn2Var2 == null) {
                                    i4 = 0;
                                    fn2Var2 = new fn2(0, new hxa(r6, pqb.v0(pqb.Fi, this.J0)));
                                    this.Y2 = fn2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(fn2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) sc6.M0(2131750142, null));
                                r6.setFilled(true);
                                r6.i(spannableStringBuilder4, !this.Z2, true);
                                r6.g(null, !this.Z2);
                                r6.setOnClickListener(new mva(this, (byte) 0));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = sc6.M0(z10 ? 2131749879 : 2131749880, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = uv6.m(savedStarGift.gift_num, ',', sb2);
                    }
                    this.Q2 = M0;
                    if (z8 || !this.z2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && f1()) {
                            if (this.z2) {
                                a0 = sc6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = sc6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.z2) {
                            if (savedStarGift.unsaved) {
                                i3 = z7 ? 2131750124 : 2131750129;
                                str = null;
                            } else {
                                str = null;
                                i3 = z7 ? 2131750123 : 2131750128;
                            }
                            a0 = sc6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = sc6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750117 : 2131750116, s);
                        }
                        SpannableStringBuilder T2 = gl.T2(a0);
                        if (v || !f1()) {
                            z = true;
                            b = 2;
                            spannableStringBuilder = r33;
                        } else {
                            b = 2;
                            z = true;
                            spannableStringBuilder = gl.E2(gl.Q2(sc6.M0(2131750061, str).replace(' ', (char) 160), new gva(this, b)), true);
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
                    gxaVar.i(i2, M0, charSequence, j2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.d2.n(sc6.M0(2131750144, null), this.a, n, new xta(this, n, (byte) 11), (n != j || n == 2666000 || v || cec.z(ce7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : sc6.M0(2131750235, null), new xta(this, n, (byte) 12));
                    r2.g(sc6.M0(2131744609, null), sc6.a0(null, null, 2131742406, sc6.D0().r0().format(new Date(savedStarGift.date * 1000)), sc6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = sc6.M0(2131749785, null);
                    String concat2 = "⭐️ ".concat(sc6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (f1()) {
                    }
                    r12 = 0;
                    spannableString = r33;
                    r2.g(M052, b2b.a1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r12), r12, r12);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        b2b.B0(r2, this.a, starGift2, this.J0);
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
                    r6.i(sc6.M0(2131747550, null), !this.Z2, true);
                    r6.g(null, !this.Z2);
                    r6.setOnClickListener(new mva(this, (byte) 1));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = sc6.M0(2131749880, null);
                    this.Q2 = M06;
                    gxaVar.i(0, M06, null, i2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.d2.n(sc6.M0(2131750144, null), this.a, n, new xta(this, n, (byte) 11), (n != j || n == 2666000 || v || cec.z(ce7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : sc6.M0(2131750235, null), new xta(this, n, (byte) 12));
            r2.g(sc6.M0(2131744609, null), sc6.a0(null, null, 2131742406, sc6.D0().r0().format(new Date(savedStarGift.date * 1000)), sc6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = sc6.M0(2131749785, null);
            String concat22 = "⭐️ ".concat(sc6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (f1()) {
            }
            r12 = 0;
            spannableString = r33;
            r2.g(M0522, b2b.a1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r12), r12, r12);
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
            r6.i(sc6.M0(2131747550, null), !this.Z2, true);
            r6.g(null, !this.Z2);
            r6.setOnClickListener(new mva(this, (byte) 1));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b4 = 8;
        s76 s76Var = this.c2;
        if (z12) {
            s76Var.setVisibility(0);
            s76Var.setText(sc6.M0(2131749995, null));
            f = 0.66f;
            nrb.X(s76Var, pqb.q7, this.J0);
            f2 = 2.6666667f;
        } else {
            f = 0.66f;
            if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                f2 = 2.6666667f;
                if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.z2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                    s76Var.setVisibility(0);
                    s76Var.setText(sc6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750131 : 2131750130, null));
                    nrb.X(s76Var, pqb.q5, this.J0);
                } else {
                    s76Var.setVisibility(8);
                }
            } else {
                f2 = 2.6666667f;
                s76Var.setText(gl.F2(gl.O2(sc6.M0(2131750132, null), -1, 0, new fua(this, str3, (byte) 7), null), true, gl.M(2.6666667f), gl.M(0.66f)));
                s76Var.setVisibility(0);
                nrb.X(s76Var, pqb.q5, this.J0);
            }
        }
        s76 s76Var2 = this.e2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r13 = 0;
            s76Var2.setText(gl.F2(gl.O2(sc6.M0(2131750132, null), -1, 0, new fua(this, str3, b4), null), true, gl.M(f2), gl.M(f)));
            s76Var2.setVisibility(0);
        } else if (this.z2 && G1(this.a, j2)) {
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new fn2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) gl.O2(sc6.M0(!savedStarGift.unsaved ? 2131750005 : 2131750008, null), -1, 0, new vta(this, (byte) 12), null));
                s76Var2.setText(gl.F2(spannableStringBuilder5, true, gl.M(f2), gl.M(f)));
                z5 = false;
            } else {
                z5 = false;
                s76Var2.setText(gl.F2(gl.O2(sc6.M0(!savedStarGift.unsaved ? 2131750204 : 2131750205, null), -1, 0, new vta(this, (byte) 12), null), true, gl.M(f2), gl.M(f)));
            }
            s76Var2.setVisibility(z5 ? 1 : 0);
            r13 = z5;
        } else {
            r13 = 0;
            s76Var2.setVisibility(8);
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
        ep7.f(this.a).b(this, ep7.I3);
        ep7.f(this.a).b(this, ep7.d4);
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        gxa gxaVar;
        jwa jwaVar;
        if (this.W2.c(4) && (gxaVar = this.a2) != null && (jwaVar = gxaVar.N) != null) {
            if (jwaVar.i0) {
                return;
            }
            if (jwaVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.v2 || this.W2.b <= 0 || this.f2.R || this.l3) {
            super.onBackPressed();
            return;
        }
        y57 y57Var = this.C2;
        if (y57Var != null) {
            m2(y57Var, null);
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
        ep7.f(this.a).n(this, ep7.I3);
        ep7.f(this.a).n(this, ep7.d4);
    }

    @Override // nx0
    public final void p0() {
        super.p0();
        try {
            L(pqb.h5);
            gxa gxaVar = this.a2;
            if (gxaVar != null) {
                gxaVar.l();
            }
            fn2 fn2Var = this.Y2;
            if (fn2Var != null) {
                Drawable drawable = fn2Var.c;
                if (drawable instanceof hxa) {
                    ((hxa) drawable).d.setColor(pqb.v0(pqb.Fi, this.J0));
                    d51 d51Var = this.f2;
                    if (d51Var != null) {
                        d51Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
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
    /* JADX WARN: Type inference failed for: r10v67 */
    /* JADX WARN: Type inference failed for: r10v68 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v71 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.String, wlb[], z41[]] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.String, wlb[], z41[]] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [java.lang.String, wlb[], z41[]] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v54, types: [java.lang.String, wlb[], z41[]] */
    /* JADX WARN: Type inference failed for: r11v56, types: [java.lang.String, wlb[], z41[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35 */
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
        gxa gxaVar;
        Class cls;
        Class cls2;
        Class cls3;
        wwa wwaVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        wwa wwaVar2;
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
        y57 y57Var;
        byte b2;
        String str;
        final byte b3;
        int i5;
        TL_wallet.nftItem nftitem;
        String str2;
        TL_wallet.nftItem nftitem2;
        String str3;
        svc svcVar;
        wwa wwaVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = fg3.n(tL_starGiftUnique.owner_id);
        long n2 = fg3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.Q2 = uv6.m(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.L2;
        gxa gxaVar2 = this.a2;
        if (!z4 && (wwaVar3 = this.K2) != null && wwaVar3.o && (tL_starGiftUnique3 = wwaVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            wwaVar3.a();
            this.K2 = null;
            gxaVar2.b.setAlpha(1.0f);
            gxaVar2.c.setAlpha(0.0f);
        } else if (z4 && this.K2 == null) {
            this.K2 = new wwa(gxaVar2);
        }
        boolean z5 = this.d3 == null;
        gxaVar2.setInWallet(z5 && this.a3 == null && y2(tL_starGiftUnique));
        TextPaint textPaint = gxaVar2.H;
        boolean z6 = z5 && H1(this.a, n);
        boolean z7 = z5 && H1(this.a, n2);
        boolean J1 = J1(this.a, B1());
        w1();
        gxaVar2.f(tL_starGiftUnique, z6, z7, J1);
        gxaVar2.setShowOptions(false);
        byte b4 = 5;
        byte b5 = 4;
        byte b6 = 6;
        byte b7 = 3;
        if (this.a3 != null) {
            if (this.c3 != null) {
                gxaVar2.j(new mva(this, (byte) 3), this.b3 == null ? null : new tta(this, b7), new tta(this, b5), true);
                ysc yscVar = this.c3;
                tvc tvcVar = yscVar.b.k0;
                gxaVar2.setWalletCard((tvcVar == null || (nftitem2 = yscVar.a) == null || (str3 = nftitem2.address) == null || (svcVar = (svc) tvcVar.f.get(str3)) == null || !svcVar.b()) ? false : true);
            } else {
                gxaVar2.j(new tta(this, b4), this.b3 == null ? null : new tta(this, b6), new tta(this, (byte) 7), tL_starGiftUnique.host_id != null);
            }
            xsc xscVar = this.b3;
            if (xscVar != null) {
                i5 = ((e) xscVar.c).currentAccount;
                boolean G = tvc.G(i5, xscVar.a.slug);
                xsc xscVar2 = this.b3;
                tvc tvcVar2 = xscVar2.c.k0;
                boolean z8 = (tvcVar2 == null || (nftitem = xscVar2.b) == null || (str2 = nftitem.address) == null || !str2.equals(tvcVar2.Q0)) ? false : true;
                st stVar = gxaVar2.K;
                stVar.e(R.drawable.filled_card_color, sc6.M0(z8 ? 2131742745 : 2131742751, null), false);
                stVar.setAlpha((G || z8) ? 1.0f : 0.5f);
            }
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(sc6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new rk((byte) 2, ep7.T2, false), length, spannableStringBuilder.length(), 33);
        TL_wallet.walletTransaction wallettransaction = this.d3;
        if (wallettransaction == null || fv7.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.d3;
            if (wallettransaction2 != null) {
                M0 = sc6.M0(wallettransaction2.incoming ? 2131742717 : 2131742716, null);
            } else {
                if (tLObject != null) {
                    b = 1;
                    charSequence2 = gl.T2(sc6.a0(null, null, 2131743529, fg3.t(tLObject)));
                } else {
                    b = 1;
                    if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                        charSequence = null;
                        if (tL_textWithEntities != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                            y57.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                            spannable = y57.A5(yv3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                        }
                        gxaVar2.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.h3 = null;
                        xlb xlbVar = this.d2;
                        xlbVar.removeAllViews();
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
                                    Z0(xlbVar, sc6.M0(2131750133, null), str5, this.J0).setOnClickListener(new View.OnClickListener(this) { // from class: wta
                                        public final /* synthetic */ kxa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b8 = b3;
                                            String str6 = str5;
                                            kxa kxaVar = this.b;
                                            switch (b8) {
                                                case 0:
                                                    gl.g(str6);
                                                    kxaVar.j().Q(R.raw.copy, 36, sc6.M0(2131742845, null)).k(false);
                                                    break;
                                                case 1:
                                                    gl.g(str6);
                                                    kxaVar.j().Q(R.raw.copy, 36, sc6.M0(2131742845, null)).k(false);
                                                    break;
                                                default:
                                                    gl.g(str6);
                                                    kxaVar.j().Q(R.raw.copy, 36, sc6.M0(2131742845, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (n2 != 0) {
                                    b2 = b3;
                                    this.h3 = ((ulb) this.d2.p(sc6.M0(2131750134, str), this.a, n2, new xta(this, n2, b3)).getChildAt(b)).getChildAt(b2);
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
                                    Z0(xlbVar, sc6.M0(2131750036, null), str6, this.J0).setOnClickListener(new View.OnClickListener(this) { // from class: wta
                                        public final /* synthetic */ kxa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b8 = b;
                                            String str62 = str6;
                                            kxa kxaVar = this.b;
                                            switch (b8) {
                                                case 0:
                                                    gl.g(str62);
                                                    kxaVar.j().Q(R.raw.copy, 36, sc6.M0(2131742845, null)).k(false);
                                                    break;
                                                case 1:
                                                    gl.g(str62);
                                                    kxaVar.j().Q(R.raw.copy, 36, sc6.M0(2131742845, null)).k(false);
                                                    break;
                                                default:
                                                    gl.g(str62);
                                                    kxaVar.j().Q(R.raw.copy, 36, sc6.M0(2131742845, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                } else if (n != 0) {
                                    r10 = 0;
                                    r14 = 0;
                                    i = 33;
                                    byte b8 = b;
                                    this.h3 = ((ulb) this.d2.p(sc6.M0(2131750036, null), this.a, n, new xta(this, n, b)).getChildAt(b8 == true ? 1 : 0)).getChildAt(0);
                                    r12 = b8;
                                } else if (tL_starGiftUnique.owner_name != null) {
                                    xlbVar.g(sc6.M0(2131750036, null), tL_starGiftUnique.owner_name, null, null);
                                }
                                r14 = b2;
                                r10 = str;
                                r12 = b;
                                i = 33;
                            }
                        }
                        b1(wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        b1(wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        b1(wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        if (!z) {
                            if (this.C2 == null) {
                                ?? r113 = r10;
                                xlbVar.g(sc6.M0(2131750004, r113), sc6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(sc6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r113, r113);
                            } else if (this.H2) {
                                ?? r114 = r10;
                                xlbVar.g(sc6.M0(2131750004, r114), sc6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(sc6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r114, r114);
                            } else {
                                TextView textView = (TextView) ((ulb) xlbVar.g(sc6.M0(2131750004, r10), "", r10, r10).getChildAt(r12)).getChildAt(r14);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                cc6 cc6Var = new cc6(textView, gl.M(90.0f), r14, this.J0);
                                int i6 = pqb.G6;
                                cc6Var.a(pqb.p1(0.21f, pqb.v0(i6, this.J0)), pqb.p1(0.08f, pqb.v0(i6, this.J0)));
                                spannableStringBuilder3.setSpan(cc6Var, r14, r12, i);
                                textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                if (!this.G2 && !this.H2 && (y57Var = this.C2) != null) {
                                    this.G2 = r12;
                                    int e1 = y57Var.e1();
                                    TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                    tL_messages_getMessages.id.add(Integer.valueOf(e1));
                                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new g22(this, e1, (byte) 5));
                                }
                            }
                            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                                di0.h();
                                this.d2.f(sc6.M0(2131749354, null), b00.i("~", di0.f(tL_starGiftUnique.value_currency, di0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r12)), sc6.M0(2131749353, null), new dva((Object) this, (Object) tL_starGiftUnique, (Object) di0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency), (byte) 3), null);
                            }
                        }
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails != null) {
                            if ((stargiftattributeoriginaldetails.flags & r12) != 0) {
                                long n3 = fg3.n(stargiftattributeoriginaldetails.sender_id);
                                SpannableString spannableString = new SpannableString(fg3.k(pdc.t0, n3));
                                spannableString.setSpan(new rva(this, n3), r14, spannableString.length(), i);
                                obj = spannableString;
                            } else {
                                obj = null;
                            }
                            long n4 = fg3.n(stargiftattributeoriginaldetails.recipient_id);
                            f = 14.0f;
                            SpannableString spannableString2 = new SpannableString(fg3.k(pdc.t0, n4));
                            spannableString2.setSpan(new sva(this, n4), r14, spannableString2.length(), i);
                            if (stargiftattributeoriginaldetails.message != null) {
                                TextPaint textPaint2 = new TextPaint((int) r12);
                                textPaint2.setTextSize(gl.M(14.0f));
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                y57.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                obj2 = y57.A5(yv3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), r14, null, r14), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), r14);
                            } else {
                                obj2 = null;
                            }
                            boolean z9 = r12;
                            Object replaceAll = sc6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                            if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                if (obj == null) {
                                    i4 = r14;
                                    if (obj2 == null) {
                                        Object[] objArr = new Object[2];
                                        objArr[i4] = spannableString2;
                                        objArr[z9 ? 1 : 0] = replaceAll;
                                        V = sc6.V(null, null, 2131750337, objArr);
                                    } else {
                                        Object[] objArr2 = new Object[3];
                                        objArr2[i4] = spannableString2;
                                        objArr2[z9 ? 1 : 0] = replaceAll;
                                        objArr2[2] = obj2;
                                        V = sc6.V(null, null, 2131750336, objArr2);
                                    }
                                } else if (obj2 == null) {
                                    Object[] objArr3 = new Object[3];
                                    objArr3[r14] = obj;
                                    objArr3[z9 ? 1 : 0] = spannableString2;
                                    objArr3[2] = replaceAll;
                                    V = sc6.V(null, null, 2131750339, objArr3);
                                } else {
                                    i4 = r14;
                                    Object[] objArr4 = new Object[4];
                                    objArr4[i4] = obj;
                                    objArr4[z9 ? 1 : 0] = spannableString2;
                                    objArr4[2] = replaceAll;
                                    objArr4[3] = obj2;
                                    V = sc6.V(null, null, 2131750338, objArr4);
                                }
                                if (G1(this.a, fg3.n(tL_starGiftUnique.owner_id))) {
                                    TL_stars.SavedStarGift savedStarGift = this.A2;
                                    if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                        y57 y57Var2 = this.C2;
                                        if (y57Var2 != null && (message = y57Var2.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                            }
                                        }
                                    }
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
                                    linearLayout.setOrientation(i4);
                                    fsa fsaVar = new fsa(getContext());
                                    nrb.X(fsaVar, pqb.G6, this.J0);
                                    nrb.G(fsaVar, pqb.Xc, this.J0);
                                    fsaVar.setTextSize(z9 ? 1 : 0, 12.0f);
                                    fsaVar.setGravity(3);
                                    fsaVar.setText(V);
                                    linearLayout.addView(fsaVar, que.p(-1, -2, 1.0f, 19));
                                    ImageView imageView = new ImageView(getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    int i7 = pqb.Fi;
                                    hf0 Y = pqb.Y(pqb.p1(0.1f, pqb.v0(i7, this.J0)), 6, 6);
                                    jrb K = nrb.K(0.1f, i7);
                                    kqb kqbVar = this.J0;
                                    imageView.setBackground(Y);
                                    nrb.j(imageView, Y, null, K, kqbVar);
                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                    nrb.s(imageView, i7, this.J0, PorterDuff.Mode.SRC_IN);
                                    g1f.a(imageView);
                                    imageView.setOnClickListener(new sz8(this, V, (byte) 19));
                                    linearLayout.addView(imageView, que.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                    TableRow tableRow = new TableRow(getContext());
                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                    layoutParams.span = 2;
                                    tableRow.addView(new vlb(xlbVar, linearLayout, true), layoutParams);
                                    xlbVar.addView(tableRow);
                                }
                                vlb b9 = xlbVar.b(V);
                                b9.setFilled(z9);
                                fsa fsaVar2 = (fsa) b9.getChildAt(0);
                                fsaVar2.setTextSize(z9 ? 1 : 0, 12.0f);
                                fsaVar2.setGravity(17);
                            } else if (obj2 == null) {
                                Object[] objArr5 = new Object[2];
                                objArr5[r14] = obj;
                                objArr5[z9 ? 1 : 0] = replaceAll;
                                V = sc6.V(null, null, 2131750335, objArr5);
                            } else {
                                Object[] objArr6 = new Object[3];
                                objArr6[r14] = obj;
                                objArr6[z9 ? 1 : 0] = replaceAll;
                                objArr6[2] = obj2;
                                V = sc6.V(null, null, 2131750334, objArr6);
                            }
                            i4 = r14;
                            if (G1(this.a, fg3.n(tL_starGiftUnique.owner_id))) {
                            }
                            vlb b92 = xlbVar.b(V);
                            b92.setFilled(z9);
                            fsa fsaVar22 = (fsa) b92.getChildAt(0);
                            fsaVar22.setTextSize(z9 ? 1 : 0, 12.0f);
                            fsaVar22.setGravity(17);
                        } else {
                            f = 14.0f;
                        }
                        if (this.d3 != null) {
                            this.h3 = null;
                            xlbVar.removeAllViews();
                            fv7 c = fv7.c(this.d3);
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
                                gxaVar = gxaVar2;
                                SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                                if (abs != 0) {
                                    cls2 = TL_stars.starGiftAttributeBackdrop.class;
                                    u.insert(0, (CharSequence) (j > 0 ? "+" : "–"));
                                } else {
                                    cls2 = TL_stars.starGiftAttributeBackdrop.class;
                                }
                                cls = TL_stars.starGiftAttributePattern.class;
                                cls3 = TL_stars.starGiftAttributeModel.class;
                                u.setSpan(new ForegroundColorSpan(pqb.v0(j > 0 ? pqb.lk : pqb.G6, this.J0)), 0, u.length(), 33);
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
                                this.f3.setText(spannableStringBuilder5);
                                this.g3.setText(c.C(this.a).q(abs, false));
                                boolean z10 = b10 == 0 || b10 == 1 || b10 == 2;
                                if (b10 == 0 && j3 > 0 && j2 > 0) {
                                    xlbVar.g(sc6.M0(2131749486, null), ev7.j(j3), null, null);
                                } else if (z10 && j3 > 0) {
                                    xlbVar.g(sc6.M0(2131749488, null), ev7.j(j3), null, null);
                                }
                                if (z10 && j2 > 0) {
                                    CharSequence j4 = ev7.j(j2);
                                    if (j3 > 0) {
                                        double d = (j2 * 100.0d) / j3;
                                        SpannableString spannableString3 = new SpannableString(me4.y("(", b00.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                        spannableString3.setSpan(new fp4(pqb.z6, this.J0), 0, spannableString3.length(), 33);
                                        j4 = TextUtils.concat(j4, " ", spannableString3);
                                    }
                                    xlbVar.g(sc6.M0(2131749528, null), j4, null, null);
                                }
                                long j5 = this.d3.fee;
                                if (j5 != 0) {
                                    long abs2 = Math.abs(j5);
                                    StringBuilder sb2 = new StringBuilder("⭐️ ");
                                    BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                    sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(b2b.a1(true, sb2.toString(), 0.8f, null));
                                    CharSequence q = c.C(this.a).q(abs2, true);
                                    if (!TextUtils.isEmpty(q)) {
                                        int length3 = spannableStringBuilder6.length();
                                        spannableStringBuilder6.append((CharSequence) " ~").append(q);
                                        spannableStringBuilder6.setSpan(new fp4(pqb.z6, this.J0), length3, spannableStringBuilder6.length(), 33);
                                    }
                                    xlbVar.g(sc6.M0(2131749491, null), spannableStringBuilder6, null, null);
                                }
                                boolean z11 = b10 == 9;
                                if ((b10 == 3 || z11) && j3 > 0) {
                                    r112 = 0;
                                    xlbVar.g(sc6.M0(z11 ? 2131749490 : 2131749488, null), ev7.j(j3), null, null);
                                } else {
                                    r112 = 0;
                                }
                                if (z11 && c.i > 0) {
                                    xlbVar.g(sc6.M0(2131749489, r112), ev7.k(c.i), r112, r112);
                                }
                                if (b10 == 5 && i9 > 0) {
                                    xlbVar.g(sc6.M0(2131749492, r112), p1(i9), r112, r112);
                                }
                                if (b10 == 6 && c.k) {
                                    xlbVar.g(sc6.M0(2131749494, r112), ev7.j(c.h), r112, r112);
                                }
                                final String str7 = c.l;
                                if (str7 != null && (i3 = c.m) != 0) {
                                    final byte b11 = 2;
                                    Z0(xlbVar, sc6.M0(i3, r112), str7, this.J0).setOnClickListener(new View.OnClickListener(this) { // from class: wta
                                        public final /* synthetic */ kxa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b82 = b11;
                                            String str62 = str7;
                                            kxa kxaVar = this.b;
                                            switch (b82) {
                                                case 0:
                                                    gl.g(str62);
                                                    kxaVar.j().Q(R.raw.copy, 36, sc6.M0(2131742845, null)).k(false);
                                                    break;
                                                case 1:
                                                    gl.g(str62);
                                                    kxaVar.j().Q(R.raw.copy, 36, sc6.M0(2131742845, null)).k(false);
                                                    break;
                                                default:
                                                    gl.g(str62);
                                                    kxaVar.j().Q(R.raw.copy, 36, sc6.M0(2131742845, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (this.d3.date != 0) {
                                    xlbVar.g(sc6.M0(2131742787, null), p1(this.d3.date), null, null);
                                }
                            } else {
                                gxaVar = gxaVar2;
                                cls = TL_stars.starGiftAttributePattern.class;
                                cls2 = TL_stars.starGiftAttributeBackdrop.class;
                                cls3 = TL_stars.starGiftAttributeModel.class;
                                long e = pdc.h(this.a).e();
                                this.d2.o(sc6.M0(this.d3.incoming ? 2131742638 : 2131742663, null), this.a, e, new xta(this, e, (byte) 3));
                                long abs3 = Math.abs(this.d3.fee);
                                if (abs3 > 0) {
                                    TextView textView2 = new TextView(getContext());
                                    textView2.setGravity(16);
                                    textView2.setIncludeFontPadding(false);
                                    textView2.setTextSize(1, f);
                                    nrb.X(textView2, pqb.G6, this.J0);
                                    textView2.setText(otc.n0(this.a, abs3, this.J0));
                                    r11 = 0;
                                    xlbVar.d(textView2, sc6.M0(2131742763, null));
                                } else {
                                    r11 = 0;
                                }
                                if (this.d3.date != 0) {
                                    xlbVar.g(sc6.M0(2131742787, r11), sc6.Q(this.d3.date), r11, r11);
                                }
                            }
                        } else {
                            gxaVar = gxaVar2;
                            cls = TL_stars.starGiftAttributePattern.class;
                            cls2 = TL_stars.starGiftAttributeBackdrop.class;
                            cls3 = TL_stars.starGiftAttributeModel.class;
                        }
                        wwaVar = this.K2;
                        d51 d51Var = this.f2;
                        if (wwaVar != null || !wwaVar.o) {
                            if (this.d3 != null) {
                                d51Var.setFilled(true);
                                d51Var.i(sc6.M0(2131747550, null), !this.Z2, true);
                                d51Var.g(null, !this.Z2);
                                d51Var.setOnClickListener(new mva(this, (byte) 4));
                            } else {
                                if (!I1(tL_starGiftUnique) || !i1()) {
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    if (!G1(this.a, fg3.n(tL_starGiftUnique2.owner_id)) && tL_starGiftUnique2.resell_amount != null && !E1(this.a, tL_starGiftUnique2)) {
                                        d51Var.setFilled(true);
                                        q2(tL_starGiftUnique);
                                        d51Var.setOnClickListener(new tta(this, (byte) 0));
                                    } else if (!this.m2 || this.U1 == null || this.B2 == null || x1() < 0 || this.B2.b(x1()) < 0) {
                                        d51Var.setFilled(true);
                                        d51Var.i(sc6.M0(2131747550, null), !this.Z2, true);
                                        d51Var.g(null, !this.Z2);
                                        d51Var.setOnClickListener(new tta(this, (byte) 1));
                                    } else {
                                        d51Var.setFilled(false);
                                        int b12 = this.B2.b(x1());
                                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                        spannableStringBuilder7.append((CharSequence) sc6.M0(2131749793, null));
                                        Object obj3 = this.B2.get(b12);
                                        if (!(obj3 instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj3).gift) == null || (document = starGift.getDocument()) == null) {
                                            z2 = true;
                                        } else {
                                            spannableStringBuilder7.append((CharSequence) " e");
                                            z2 = true;
                                            spannableStringBuilder7.setSpan(new gm(document, d51Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                        }
                                        d51Var.i(spannableStringBuilder7, this.Z2 ^ z2, z2);
                                        d51Var.g(null, this.Z2 ^ z2);
                                        d51Var.setOnClickListener(new uta(this, b12, (byte) 0));
                                    }
                                    this.o1.setTitle(this.Q2);
                                    wwaVar2 = this.K2;
                                    if (wwaVar2 == null) {
                                        boolean z12 = this.L2;
                                        vta vtaVar = new vta(this, (byte) 0);
                                        vta vtaVar2 = new vta(this, (byte) 1);
                                        ArrayList arrayList = wwaVar2.f;
                                        gxa gxaVar3 = wwaVar2.a;
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique4 = wwaVar2.l;
                                        if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                            z3 = wwaVar2.o;
                                        } else if (z12) {
                                            de0 upgradeImageView = gxaVar3.getUpgradeImageView();
                                            zwa zwaVar = gxaVar3.c;
                                            TL_stars.starGiftAttributeModel upgradeImageViewAttribute = gxaVar3.getUpgradeImageViewAttribute();
                                            TL_stars.starGiftAttributePattern upgradePatternAttribute = gxaVar3.getUpgradePatternAttribute();
                                            TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = gxaVar3.getUpgradeBackdropAttribute();
                                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) wza.i(tL_starGiftUnique2.attributes, cls3);
                                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) wza.i(tL_starGiftUnique2.attributes, cls);
                                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) wza.i(tL_starGiftUnique2.attributes, cls2);
                                            wwaVar2.o = true;
                                            wwaVar2.l = tL_starGiftUnique2;
                                            wwaVar2.r = vtaVar;
                                            wwaVar2.s = vtaVar2;
                                            wwaVar2.t = (float) Math.random();
                                            wwaVar2.m = System.currentTimeMillis();
                                            wwaVar2.n = 0.0f;
                                            wwaVar2.p = false;
                                            wwaVar2.q = false;
                                            wwaVar2.o = true;
                                            swa swaVar = wwaVar2.h;
                                            if (swaVar != null) {
                                                swaVar.a();
                                            }
                                            uwa uwaVar = new uwa(zwaVar, stargiftattributemodel2);
                                            if (zwaVar.isAttachedToWindow() && uwaVar.c) {
                                                uwaVar.d.I();
                                            }
                                            wwaVar2.h = new swa(new qwa(wwaVar2, (byte) 0), wwaVar2.e, new uwa(upgradeImageView, upgradeImageViewAttribute), uwaVar, 0.9f, wwaVar2.t > 0.5f ? 3 : 2);
                                            swa swaVar2 = wwaVar2.i;
                                            if (swaVar2 != null) {
                                                swaVar2.a();
                                            }
                                            wwaVar2.i = new swa(new qwa(wwaVar2, (byte) 0), wwaVar2.g, new vwa(upgradePatternAttribute), new vwa(stargiftattributepattern), 1.0f, wwaVar2.t > 0.5f ? 2 : 1);
                                            swa swaVar3 = wwaVar2.j;
                                            if (swaVar3 != null) {
                                                swaVar3.a();
                                            }
                                            wwaVar2.j = new swa(new qwa(wwaVar2, (byte) 0), arrayList, new twa(upgradeBackdropAttribute), new twa(stargiftattributebackdrop), 0.5f, wwaVar2.t > 0.5f ? 2 : 1);
                                            swa swaVar4 = wwaVar2.k;
                                            if (swaVar4 != null) {
                                                swaVar4.a();
                                            }
                                            wwaVar2.k = new swa(new qwa(wwaVar2, (byte) 0), arrayList, new twa(upgradeBackdropAttribute), new twa(stargiftattributebackdrop), 1.25f, wwaVar2.t > 0.5f ? 2 : 1);
                                            wwaVar2.b();
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            gxa gxaVar4 = gxaVar;
                                            gxaVar4.b.setAlpha(0.0f);
                                            gxaVar4.c.setAlpha(1.0f);
                                            d51Var.i(sc6.M0(2131749388, null), true, true);
                                            d51Var.setFilled(true);
                                            byte b13 = 2;
                                            d51Var.setOnClickListener(new tta(this, b13));
                                            int length4 = ((kxa) this.O2.d).N2.length - 1;
                                            l99 l99Var = this.n1;
                                            l99Var.y0(length4);
                                            l99Var.post(new vta(this, b13));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                d51Var.setFilled(true);
                                d51Var.i(sc6.M0(2131750385, null), !this.Z2, true);
                                d51Var.g(null, !this.Z2);
                                d51Var.setOnClickListener(new mva(this, (byte) 5));
                            }
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.o1.setTitle(this.Q2);
                        wwaVar2 = this.K2;
                        if (wwaVar2 == null) {
                        }
                    } else {
                        charSequence2 = stargiftattributemodel.name;
                    }
                }
                charSequence = charSequence2;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                gxaVar2.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.h3 = null;
                xlb xlbVar2 = this.d2;
                xlbVar2.removeAllViews();
                if (z) {
                }
                b1(wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                b1(wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                b1(wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
                if (!z) {
                }
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails != null) {
                }
                if (this.d3 != null) {
                }
                wwaVar = this.K2;
                d51 d51Var2 = this.f2;
                if (wwaVar != null) {
                }
                if (this.d3 != null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.o1.setTitle(this.Q2);
                wwaVar2 = this.K2;
                if (wwaVar2 == null) {
                }
            }
        } else {
            M0 = fv7.c(this.d3).e();
        }
        charSequence = M0;
        b = 1;
        if (tL_textWithEntities != null) {
        }
        spannable = null;
        gxaVar2.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
        this.h3 = null;
        xlb xlbVar22 = this.d2;
        xlbVar22.removeAllViews();
        if (z) {
        }
        b1(wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
        b1(wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
        b1(wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
        if (!z) {
        }
        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
        if (stargiftattributeoriginaldetails != null) {
        }
        if (this.d3 != null) {
        }
        wwaVar = this.K2;
        d51 d51Var22 = this.f2;
        if (wwaVar != null) {
        }
        if (this.d3 != null) {
        }
        tL_starGiftUnique2 = tL_starGiftUnique;
        this.o1.setTitle(this.Q2);
        wwaVar2 = this.K2;
        if (wwaVar2 == null) {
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
        nj resellAmount = tL_starGiftUnique.getResellAmount(oj.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        d51 d51Var = this.f2;
        if (z) {
            d51Var.i(b2b.s1(b2b.U0(sc6.a0(null, null, 2131745865, tL_starGiftUnique.getResellAmount(oj.b).d()), true), true), !this.Z2, true);
            d51Var.g(ev7.n(tL_starGiftUnique) ? null : b2b.S0(sc6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.Z2);
        } else {
            d51Var.i(b2b.S0(sc6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.Z2, true);
            d51Var.g(null, !this.Z2);
        }
    }

    public final long r1() {
        TLRPC.Peer peer;
        y57 y57Var = this.C2;
        if (y57Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.A2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? fg3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.S1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
            if (tL_starGiftUnique != null) {
                return fg3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = y57Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? fg3.n(peer2) : y57Var.O3() ? y57.B0(this.C2.k) : pdc.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return fg3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return fg3.n(peer3);
        }
        return 0L;
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = pdc.h(this.a).e();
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
        y57 y57Var = this.C2;
        if (y57Var != null) {
            TLRPC.Message message = y57Var.k;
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
            oza ozaVar = this.B2;
            Object obj = (ozaVar == null || i < 0 || i >= ozaVar.e()) ? null : this.B2.get(i);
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
                jy4 jy4Var = new jy4(this, getContext(), this.a, this.S1, this.J0, this.T1.getRootView());
                if (obj instanceof TL_stars.SavedStarGift) {
                    jy4Var.o2((TL_stars.SavedStarGift) obj, this.B2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    jy4Var.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.B2);
                }
                gl.C2(jy4Var.b);
                if (z) {
                    this.Y1 = jy4Var;
                } else {
                    this.X1 = jy4Var;
                }
            }
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        y57 y57Var;
        TLRPC.Message message;
        String str;
        if (ce7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null && (str = this.D2) != null && this.E2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new qp8(this, nftitem, str, (byte) 17));
        }
        if (this.D2 != null && this.E2 == null) {
            hd hdVar = new hd(3, null, getContext());
            hdVar.q(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.D2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new zm7(this, hdVar, (byte) 28));
        } else if (this.A2 == null && (y57Var = this.C2) != null && (message = y57Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        hd hdVar2 = new hd(3, null, getContext());
                        hdVar2.q(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new qp8(this, tL_messageActionStarGift, hdVar2, (byte) 15));
                        return;
                    }
                    if (v1() != null) {
                        hd hdVar3 = new hd(3, null, getContext());
                        hdVar3.q(500L);
                        wza.v(this.a, false).J(v1(), new tw9(this, hdVar3, (byte) 7));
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
        return uv6.m(r3.num, ',', sb);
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
        long n = fg3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.x2.setText(sc6.a0(null, null, 2131749771, uv6.m(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131749773, null));
        if (n == pdc.h(this.a).e() && !pdc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            fn2 fn2Var = this.S2;
            if (fn2Var == null) {
                fn2Var = new fn2(R.drawable.msg_mini_lock3, 0);
                this.S2 = fn2Var;
            }
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        d51 d51Var = this.f2;
        d51Var.i(spannableStringBuilder, true, true);
        d51Var.g(null, true);
        d51Var.setOnClickListener(new tta(this, (byte) 9));
        this.a2.setWearPreview(ce7.s1(this.a).b2(n));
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
        JSONObject u = xw0.u(this.J0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new au0((Object) this, (Object) charSequence, (Object) B1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 20));
    }

    public final TL_stars.InputSavedStarGift v1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.S1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = ce7.s1(this.a).j1(j);
            y57 y57Var = this.C2;
            if (y57Var == null || (message3 = y57Var.k) == null) {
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
        y57 y57Var2 = this.C2;
        if (y57Var2 != null && (message2 = y57Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                ce7 s1 = ce7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                tL_inputSavedStarGiftChat2.peer = s1.j1(peer != null ? fg3.n(peer) : y57.B0(this.C2.k));
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (y57Var2 != null && (message = y57Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                ce7 s12 = ce7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                tL_inputSavedStarGiftChat3.peer = s12.j1(peer2 != null ? fg3.n(peer2) : y57.B0(this.C2.k));
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        y57 y57Var3 = this.C2;
        if (y57Var3 != null) {
            TLRPC.Message message4 = y57Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = y57Var3.e1();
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
        jh5 jh5Var = this.w3;
        if ((jh5Var != null && jh5Var.W && this.x3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof qoa)) {
                return;
            } else {
                layout = ((qoa) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            a51[] a51VarArr = (a51[]) spanned.getSpans(0, spanned.length(), a51.class);
            if (a51VarArr == null || a51VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(a51VarArr[a51VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof qoa)) {
                return;
            }
            qoa qoaVar = (qoa) view;
            primaryHorizontal = (qoaVar.getRightDrawableWidth() / 2.0f) + qoaVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        xva xvaVar = this.T1;
        xvaVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        jh5 jh5Var2 = this.w3;
        if (jh5Var2 != null) {
            jh5Var2.f(true);
            this.w3 = null;
        }
        jh5 jh5Var3 = new jh5(getContext(), 3);
        jh5Var3.q(!z);
        jh5Var3.u(charSequence);
        jh5Var3.p(0.0f, (iArr[0] + primaryHorizontal) - (gl.M(16.0f) + this.u0));
        jh5Var3.setTranslationY(((iArr[1] - gl.M(100.0f)) - (view.getHeight() / 2.0f)) + gl.M((z ? 18 : 0) + 4.33f));
        jh5Var3.d = 3000L;
        jh5Var3.setPadding(gl.M(16.0f) + this.u0, 0, gl.M(16.0f) + this.u0, 0);
        jh5Var3.r0 = new tg(jh5Var3, (byte) 8);
        jh5Var3.w();
        xvaVar.addView(jh5Var3, que.c(100.0f, -1));
        this.w3 = jh5Var3;
        this.x3 = view;
    }

    public final String w1() {
        TL_stars.StarGift s1 = s1();
        if (!(s1 instanceof TL_stars.TL_starGiftUnique) || s1.slug == null) {
            return null;
        }
        return ce7.s1(this.a).N2 + "/nft/" + s1.slug;
    }

    public final void w2(int i, Context context, boolean z) {
        LinearLayout j = ck9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(64.0f);
        int i2 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.v0(i2, this.J0));
        jrb M2 = nrb.M(i2);
        kqb kqbVar = this.J0;
        frameLayout.setBackground(K);
        nrb.j(frameLayout, K, M2, null, kqbVar);
        j.addView(frameLayout, que.t(64, 64, 49, 0, 6, 0, 0));
        m49 m49Var = new m49(context);
        m49Var.setScaleType(ImageView.ScaleType.CENTER);
        m49Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(m49Var, que.r(64, 64, 17));
        m49Var.d();
        TextView b = y2f.b(context, 20.0f, pqb.G6, true, null);
        b.setGravity(17);
        b.setText(sc6.M0(z ? 2131749943 : 2131749849, null));
        j.addView(b, que.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = y2f.b(context, 14.0f, pqb.F6, false, null);
        b2.setGravity(17);
        b2.setText(sc6.a0(null, null, z ? 2131749944 : 2131749850, sc6.c0(Math.max(10, i))));
        j.addView(b2, que.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        alertDialog$Builder.o();
    }

    public final int x1() {
        int indexOf;
        oza ozaVar = this.B2;
        if (ozaVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.A2;
        if (savedStarGift != null) {
            indexOf = ozaVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.E2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = ozaVar.indexOf(tL_starGiftUnique);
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
        if (!ev7.n(B1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = sc6.M0(2131749856, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131749468, null);
        if (i1()) {
            alertDialog$Builder.j(sc6.M0(2131750385, null), new kua(this, (byte) 2));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override // nx0
    public final void y0(int i) {
        super.y0(i);
        gl.p3(this, 0, false, null);
    }

    public final TL_stars.SavedStarGift y1(boolean z) {
        int x1 = x1();
        if (x1 >= 0) {
            int i = (z ? 1 : -1) + x1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < x1 : i2 > x1)) {
                i = i2;
            }
            oza ozaVar = this.B2;
            Object obj = (ozaVar == null || i < 0 || i >= ozaVar.e()) ? null : this.B2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final boolean y2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!km8.A(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || ev7.n(tL_starGiftUnique)) {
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
            oza ozaVar = this.B2;
            Object obj = (ozaVar == null || i < 0 || i >= ozaVar.e()) ? null : this.B2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void z2(boolean z, hd hdVar, m01 m01Var, Runnable runnable) {
        m01Var.d();
        pdc h = pdc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            a2(z, m01Var, runnable);
        } else {
            D1(tmppassword2.tmp_password, null, z, new p55(this, z, m01Var, runnable, hdVar));
        }
    }
}
