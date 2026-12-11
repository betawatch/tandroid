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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class d3b extends wz0 implements nu7 {
    public g5b A2;
    public ca7 B2;
    public String C2;
    public TL_stars.TL_starGiftUnique D2;
    public boolean E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public o2b J2;
    public boolean K2;
    public o1b L2;
    public zj9 M2;
    public final int[] N2;
    public final long O1;
    public wy0 O2;
    public final p1b P1;
    public int P2;
    public final l1b Q1;
    public String Q2;
    public final an4 R1;
    public zk9 R2;
    public final View S1;
    public wo2 S2;
    public o25 T1;
    public boolean T2;
    public o25 U1;
    public e1b U2;
    public final n1b V1;
    public Float V2;
    public final z2b W1;
    public e2b W2;
    public final m1b X1;
    public ValueAnimator X2;
    public final hc6 Y1;
    public wo2 Y2;
    public final qrb Z1;
    public boolean Z2;
    public final hc6 a2;
    public TL_wallet.nftItem a3;
    public final l61 b2;
    public qyc b3;
    public final l61 c2;
    public ryc c3;
    public boolean d2;
    public TL_wallet.walletTransaction d3;
    public d25 e2;
    public final LinearLayout e3;
    public final FrameLayout f2;
    public final TextView f3;
    public final hc6 g2;
    public final TextView g3;
    public final FrameLayout h2;
    public View h3;
    public final View i2;
    public p19 i3;
    public final FrameLayout j2;
    public boolean j3;
    public b3b k2;
    public Boolean k3;
    public boolean l2;
    public boolean l3;
    public final m1b m2;
    public ArrayList m3;
    public final dc[] n2;
    public ArrayList n3;
    public final View o2;
    public ArrayList o3;
    public final LinearLayout p2;
    public boolean p3;
    public final mi2 q2;
    public TLRPC.PaymentForm q3;
    public final TextView r2;
    public final wo2[] r3;
    public final LinearLayout s2;
    public final nza s3;
    public final mi2 t2;
    public int t3;
    public boolean u2;
    public Boolean u3;
    public final m1b v2;
    public boolean v3;
    public final TextView w2;
    public xl5 w3;
    public final m1b x2;
    public View x3;
    public boolean y2;
    public TL_stars.SavedStarGift z2;

    public d3b(Context context, int i, long j, ewb ewbVar, View view) {
        super(context, null, false, false, ewbVar);
        this.l2 = false;
        this.N2 = new int[2];
        this.P2 = -1;
        this.Q2 = "";
        this.W2 = new e2b(0, 0);
        this.Z2 = true;
        this.r3 = new wo2[1];
        this.s3 = new nza(this, (byte) 14);
        this.v3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, am.M(82.0f) / (am.q.y + am.m));
        this.w = true;
        this.b = new u76((byte) 26, context, this);
        p1b p1bVar = new p1b(this, context);
        this.P1 = p1bVar;
        l1b l1bVar = new l1b(this, context);
        this.Q1 = l1bVar;
        l1bVar.setAdapter(new ko0((byte) 7, context, this));
        A2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = jwb.h5;
        hxb.h(i2, ewbVar, view2);
        FrameLayout.LayoutParams e = b1f.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(l1bVar, b1f.e(-1, -1, ru7.D1));
        H(i2);
        am.E2(this.j1);
        p1bVar.addView(this.j1, b1f.e(-1, -1, ru7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        m1b m1bVar = new m1b(this, context, (byte) 0);
        this.X1 = m1bVar;
        m1bVar.setOrientation(1);
        m1bVar.setPadding(am.M(14.0f) + this.s0, am.M(16.0f), am.M(14.0f) + this.s0, am.M(68.0f));
        p1bVar.addView(m1bVar, b1f.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.e3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.f3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        ku2.s(textView, 1, 40.0f);
        int i4 = jwb.Di;
        hxb.X(textView, i4, ewbVar);
        linearLayout.addView(textView, b1f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.g3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        hxb.X(textView2, jwb.z6, ewbVar);
        linearLayout.addView(textView2, b1f.t(-1, 20, 1, 0, 3, 0, 0));
        m1bVar.addView(linearLayout, b1f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        hc6 hc6Var = new hc6(context, ewbVar);
        this.Y1 = hc6Var;
        int i5 = jwb.q5;
        hxb.X(hc6Var, i5, ewbVar);
        hc6Var.setTextSize(1, 12.0f);
        hc6Var.setGravity(17);
        hc6Var.setLineSpacing(am.M(2.0f), 1.0f);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        hc6Var.setDisablePaddingsOffsetY(true);
        m1bVar.addView(hc6Var, b1f.t(-2, -2, 1, 4, -2, 4, 16));
        hc6Var.setVisibility(8);
        qrb qrbVar = new qrb(context, ewbVar);
        this.Z1 = qrbVar;
        m1bVar.addView(qrbVar, b1f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        hc6 hc6Var2 = new hc6(context, ewbVar);
        this.a2 = hc6Var2;
        hxb.X(hc6Var2, i5, ewbVar);
        hc6Var2.setTextSize(1, 12.0f);
        hc6Var2.setGravity(17);
        hc6Var2.setLineSpacing(am.M(2.0f), 1.0f);
        hxb.G(hc6Var2, i4, ewbVar);
        hc6Var2.setDisablePaddingsOffsetY(true);
        hc6Var2.setPadding(am.M(5.0f), 0, am.M(5.0f), 0);
        m1bVar.addView(hc6Var2, b1f.t(-2, -2, 1, 4, 2, 4, 8));
        hc6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.s2 = linearLayout2;
        linearLayout2.setPadding(am.M(12.0f), am.M(8.0f), am.M(12.0f), am.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = jwb.i6;
        pg0 Y = jwb.Y(jwb.w0(i6, ewbVar), 21, 21);
        dxb M = hxb.M(i6);
        linearLayout2.setBackground(Y);
        hxb.j(linearLayout2, Y, null, M, ewbVar);
        mi2 mi2Var = new mi2(24, ewbVar, context);
        this.t2 = mi2Var;
        int i7 = jwb.h7;
        int i8 = jwb.j7;
        int i9 = jwb.k7;
        mi2Var.b(i7, i8, i9);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(mi2Var, b1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = jwb.j5;
        hxb.X(textView3, i10, ewbVar);
        ku2.q(14.0f, 1, 2131750344, textView3, null);
        linearLayout2.addView(textView3, b1f.t(-2, -2, 16, 9, 0, 0, 0));
        m1bVar.addView(linearLayout2, b1f.t(-2, -2, 1, 0, -4, 0, 4));
        n7f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new lza(this, (byte) 25));
        linearLayout2.setVisibility(8);
        m1b m1bVar2 = new m1b(this, context, (byte) 1);
        this.m2 = m1bVar2;
        m1bVar2.setOrientation(1);
        m1bVar2.setPadding(am.M(4.0f) + this.s0, am.M(24.0f), am.M(4.0f) + this.s0, am.M(66.0f));
        p1bVar.addView(m1bVar2, b1f.e(-1, -1, 55));
        dc[] dcVarArr = {r7, r7, r7};
        this.n2 = dcVarArr;
        dc dcVar = new dc(ewbVar, context, false);
        dcVar.a(R.drawable.menu_feature_unique, jh6.M0(2131749806, null), jh6.M0(2131749322, null));
        m1bVar2.addView(dcVarArr[0], b1f.o(-1, -2));
        dc dcVar2 = new dc(ewbVar, context, false);
        dcVar2.a(R.drawable.menu_feature_tradable, jh6.M0(2131749800, null), jh6.M0(2131749320, null));
        m1bVar2.addView(dcVarArr[1], b1f.o(-1, -2));
        dc dcVar3 = new dc(ewbVar, context, false);
        dcVar3.a(R.drawable.menu_wear, jh6.M0(2131749317, null), jh6.M0(2131749318, null));
        m1bVar2.addView(dcVarArr[2], b1f.o(-1, -2));
        View view3 = new View(context);
        this.o2 = view3;
        int i11 = jwb.d7;
        hxb.h(i11, ewbVar, view3);
        m1bVar2.addView(view3, b1f.n(1.0f / am.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.p2 = linearLayout3;
        linearLayout3.setPadding(am.M(12.0f), am.M(8.0f), am.M(12.0f), am.M(8.0f));
        linearLayout3.setOrientation(0);
        pg0 Y2 = jwb.Y(jwb.w0(i6, ewbVar), 6, 6);
        dxb M2 = hxb.M(i6);
        linearLayout3.setBackground(Y2);
        hxb.j(linearLayout3, Y2, null, M2, ewbVar);
        mi2 mi2Var2 = new mi2(24, ewbVar, context);
        this.q2 = mi2Var2;
        mi2Var2.b(i7, i8, i9);
        mi2Var2.setDrawUnchecked(true);
        mi2Var2.a(false, false);
        mi2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(mi2Var2, b1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.r2 = textView4;
        hxb.X(textView4, i10, ewbVar);
        ku2.q(14.0f, 1, 2131750352, textView4, null);
        linearLayout3.addView(textView4, b1f.t(-2, -2, 16, 9, 0, 0, 0));
        m1bVar2.addView(linearLayout3, b1f.t(-2, -2, 1, 0, 0, 0, 4));
        n7f.b(linearLayout3, 0.025f, 1.5f);
        m1b m1bVar3 = new m1b(this, context, (byte) 2);
        this.v2 = m1bVar3;
        m1bVar3.setOrientation(1);
        m1bVar3.setPadding(am.M(4.0f) + this.s0, am.M(20.0f), am.M(4.0f) + this.s0, am.M(66.0f));
        p1bVar.addView(m1bVar3, b1f.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.w2 = textView5;
        hxb.X(textView5, i10, ewbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(am.o());
        m1bVar3.addView(textView5, b1f.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        hxb.X(textView6, i10, ewbVar);
        textView6.setTextSize(1, 14.0f);
        gp9.q(textView6, 17, null, 2131749775);
        m1bVar3.addView(textView6, b1f.t(-1, -2, 7, 20, 6, 20, 24));
        dc dcVar4 = new dc(ewbVar, context, false);
        dcVar4.a(R.drawable.menu_feature_unique, jh6.M0(2131749781, null), jh6.M0(2131749782, null));
        m1bVar3.addView(r6[0], b1f.o(-1, -2));
        dc dcVar5 = new dc(ewbVar, context, false);
        dcVar5.a(R.drawable.menu_feature_cover, jh6.M0(2131749779, null), jh6.M0(2131749780, null));
        m1bVar3.addView(r6[1], b1f.o(-1, -2));
        dc dcVar6 = new dc(ewbVar, context, false);
        dc[] dcVarArr2 = {dcVar4, dcVar5, dcVar6};
        dcVar6.a(R.drawable.menu_verification, jh6.M0(2131749777, null), jh6.M0(2131749778, null));
        m1bVar3.addView(dcVarArr2[2], b1f.o(-1, -2));
        m1b m1bVar4 = new m1b(this, context, (byte) 3);
        this.x2 = m1bVar4;
        m1bVar4.setOrientation(1);
        m1bVar4.setPadding(am.M(4.0f) + this.s0, am.M(10.0f), am.M(4.0f) + this.s0, am.M(92.0f));
        p1bVar.addView(m1bVar4, b1f.e(-1, -1, 55));
        dc dcVar7 = new dc(ewbVar, context, false);
        dcVar7.a(R.drawable.menu_feature_unique, jh6.M0(2131749726, null), jh6.M0(2131749727, null));
        m1bVar4.addView(r7[0], b1f.o(-1, -2));
        dc dcVar8 = new dc(ewbVar, context, false);
        dcVar8.a(R.drawable.menu_random, jh6.M0(2131749724, null), jh6.M0(2131749725, null));
        m1bVar4.addView(r7[1], b1f.o(-1, -2));
        dc dcVar9 = new dc(ewbVar, context, false);
        dc[] dcVarArr3 = {dcVar7, dcVar8, dcVar9};
        dcVar9.a(R.drawable.menu_feature_affect, jh6.M0(2131749722, null), jh6.M0(2131749723, null));
        m1bVar4.addView(dcVarArr3[2], b1f.o(-1, -2));
        m1bVar.setAlpha(1.0f);
        m1bVar2.setAlpha(0.0f);
        m1bVar3.setAlpha(0.0f);
        m1bVar4.setAlpha(0.0f);
        z2b z2bVar = new z2b(context, ewbVar, new nza(this, (byte) 15), new lza(this, (byte) 26), new lza(this, (byte) 27), new lza(this, (byte) 28), new lza(this, (byte) 29), new w0b(this, (byte) 0), new w0b(this, (byte) 1), new w0b(this, (byte) 2));
        this.W1 = z2bVar;
        z2bVar.N.c.setOnClickListener(new lza(this, (byte) 22));
        int i12 = this.s0;
        z2bVar.setPadding(i12, 0, i12, 0);
        p1bVar.addView(z2bVar, b1f.e(-1, -2, 55));
        xs xsVar = this.i1;
        this.F1 = true;
        xsVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        hxb.h(i2, ewbVar, frameLayout);
        View view4 = new View(context);
        this.i2 = view4;
        hxb.h(i11, ewbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, b1f.a(-1.0f, 1.0f / am.p, 55));
        l61 i13 = gwb.i(24, ewbVar, context, true);
        this.b2 = i13;
        i13.i(jh6.M0(2131747489, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = b1f.d(-1, 48.0f, ru7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = am.M(14.0f) + this.s0;
        d.rightMargin = am.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        p1bVar.addView(frameLayout, b1f.e(-1, 72, 87));
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        this.c2 = l61Var;
        l61Var.i(jh6.M0(2131749681, null), false, true);
        l61Var.setVisibility(8);
        l61Var.setOnClickListener(new lza(this, (byte) 23));
        FrameLayout.LayoutParams d2 = b1f.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(l61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        hxb.h(i2, ewbVar, frameLayout2);
        hc6 hc6Var3 = new hc6(context, null);
        this.g2 = hc6Var3;
        hc6Var3.setTextSize(1, 12.0f);
        hxb.X(hc6Var3, i4, ewbVar);
        hxb.G(hc6Var3, i4, ewbVar);
        hc6Var3.setGravity(17);
        frameLayout2.addView(hc6Var3, b1f.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        p1bVar.addView(frameLayout2, b1f.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new ao7(this, (byte) 29));
        linearLayout3.setOnClickListener(new lza(this, (byte) 24));
        an4 an4Var = new an4(context);
        this.R1 = an4Var;
        p1bVar.addView(an4Var, b1f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.j2 = frameLayout3;
        frameLayout3.setPadding(am.M(6.0f) + this.s0, 0, am.M(6.0f) + this.s0, 0);
        p1bVar.addView(frameLayout3, b1f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        am.E2(this.k1);
        p1bVar.addView(this.k1, b1f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        n1b n1bVar = new n1b(context);
        this.V1 = n1bVar;
        p1bVar.addView(n1bVar, b1f.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        am.n2(new ox9(n1bVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, TL_stars.StarGift starGift) {
        if (!q08.p(starGift)) {
            return false;
        }
        fs fsVar = li7.s1(i).n4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !fsVar.s.f;
    }

    public static boolean C1(int i, long j) {
        return j >= 0 ? djc.h(i).e() == j : ve2.w(5, li7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean D1(int i, long j) {
        if (j >= 0) {
            return djc.h(i).e() == j;
        }
        TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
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
        long n = fi3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(qrb qrbVar, String str, String str2, ewb ewbVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return qrbVar.g(str, str2, null, null);
        }
        float M = am.M(14.0f);
        TextView i1bVar = new i1b(qrbVar.getContext(), M);
        i1bVar.setTypeface(am.q1("fonts/rmono.ttf"));
        int i = 0;
        i1bVar.setTextSize(0, M);
        i1bVar.setLineSpacing(am.M(2.0f), 1.0f);
        hxb.X(i1bVar, jwb.G6, ewbVar);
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
                spannableStringBuilder.setSpan(new pr4(jwb.y6, ewbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        i1bVar.setText(spannableStringBuilder);
        return qrbVar.d(i1bVar, str);
    }

    public static void U0(qrb qrbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = jh6.M0(2131750342, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = jh6.M0(2131750335, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = jh6.M0(2131750343, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        qrbVar.f(str, starGiftAttribute.name, v1(starGiftAttribute.rarity, numArr), null, numArr[0]);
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
            spannableStringBuilder.setSpan(new bb2((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new wo2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new wo2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        am.L2(spannableStringBuilder, spannableString, "👌");
        am.L2(spannableStringBuilder, spannableString2, "👍");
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
        jh6 D0 = jh6.D0();
        return jh6.a0(null, null, 2131742260, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String p1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? jh6.M0(2131750145, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return xz6.m(r3.num, ',', sb);
    }

    public static String v1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return jh6.M0(2131749384, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return jh6.M0(2131749385, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return jh6.M0(2131749387, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return jh6.M0(2131749386, null);
        }
        if (!(starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
            return "";
        }
        int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        return i <= 0 ? "<0.1%" : ec.K0(i);
    }

    @Override // wz0, vy0
    public final boolean A() {
        if (this.W2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    public final void A2() {
        boolean y1 = y1(false);
        l1b l1bVar = this.Q1;
        l1bVar.setPosition(y1 ? 1 : 0);
        l1bVar.B(false);
        if (this.A2 == null || y1(true) || this.A2.e() >= this.A2.c()) {
            return;
        }
        this.A2.a();
    }

    @Override // vy0
    public final boolean B() {
        if (this.W2.c(4) && this.W1.N.i0) {
            return false;
        }
        return this.c0;
    }

    @Override // wz0
    public final xe9 B0(ye9 ye9Var) {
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
                return peer != null && fi3.n(peer) == djc.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, y) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void B2() {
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

    public final TL_wallet.nftItem C2() {
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (!v2(x1)) {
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
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    @Override // wz0
    public final int D0() {
        return am.M(12.0f);
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.Q2;
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!zr8.A(tL_starGiftUnique) || !q08.p(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.a3 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || fi3.n(peer) != djc.h(this.a).e()) {
            return !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.D(this.a).y());
        }
        return true;
    }

    public final void G1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.D2 = tL_starGiftUnique;
        l2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void H1(ce ceVar, ca7 ca7Var) {
        ceVar.dismiss();
        this.G2 = true;
        i2(ca7Var, null);
        super.show();
    }

    public final void I1(ce ceVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            ceVar.dismiss();
            this.I2 = true;
            k2(savedStarGift, null);
            super.show();
            return;
        }
        ceVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            e41 Q = m41.b0(S).Q(R.raw.error, 36, jh6.M0(2131748279, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void J1(long j) {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (this.b2.R || x1 == null || A1(this.a, x1) || E1(x1)) {
            return;
        }
        if (q08.p(x1) && !li7.s1(this.a).n4.w0.f) {
            e S = LaunchActivity.S();
            dismiss();
            if (S != null) {
                S.presentFragment(new cqb());
                return;
            }
            return;
        }
        if (q08.p(x1)) {
            if (this.D2 == null || !this.E2 || j == djc.h(this.a).e()) {
                Y0(x1, j, null, true, null);
                return;
            }
            j15 j15Var = new j15(getContext(), this.H0, x1, j);
            j15Var.A1 = new hp1((Object) this, (Object) j15Var, (Object) x1, j, (byte) 9);
            j15Var.show();
            return;
        }
        ik ikVar = x1.resale_ton_only ? ik.b : ik.a;
        if (this.D2 == null || !this.E2 || j == djc.h(this.a).e()) {
            this.b2.setLoading(true);
            o5b.u(this.a, ikVar).E(x1, j, null, true, new tza(this, null, ikVar, x1, j, null, true));
        } else {
            j15 j15Var2 = new j15(getContext(), this.H0, x1, j);
            j15Var2.A1 = new yp1(this, j15Var2, x1, j, ikVar, (byte) 4);
            j15Var2.show();
        }
    }

    public final void K1() {
        e1b e1bVar = this.U2;
        if (e1bVar != null && !e1bVar.I) {
            e1bVar.dismiss();
        }
        String r1 = r1();
        e1b e1bVar2 = new e1b(this, getContext(), r1, r1, this.H0);
        this.U2 = e1bVar2;
        e1bVar2.j2 = new uj9((Object) this, (byte) 10);
        e1bVar2.show();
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
        e2b e2bVar = this.W2;
        z2b z2bVar = this.W1;
        z2bVar.d(e2bVar);
        ImageView imageView = z2bVar.S;
        if (this.W2.c(0) && (x1 = x1()) != null && !x1.crafted && D1(this.a, fi3.n(x1.owner_id))) {
            ca7 ca7Var = this.B2;
            if (ca7Var != null) {
                TLRPC.Message message = ca7Var.k;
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
            p1b p1bVar = this.P1;
            float b = p1bVar.b();
            this.V1.setAlpha(this.W2.a(0) * Utilities.l(am.A1(b - r6.getHeight(), 0.0f, am.M(32.0f))));
            p1bVar.c();
            p1bVar.invalidate();
            frameLayout.setVisibility(this.W2.c(4) ? 8 : 0);
            z2();
        }
        int i = 8;
        imageView.setVisibility(i);
        p1b p1bVar2 = this.P1;
        float b2 = p1bVar2.b();
        this.V1.setAlpha(this.W2.a(0) * Utilities.l(am.A1(b2 - r6.getHeight(), 0.0f, am.M(32.0f))));
        p1bVar2.c();
        p1bVar2.invalidate();
        frameLayout.setVisibility(this.W2.c(4) ? 8 : 0);
        z2();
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
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new v0b(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                q08.v(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                m41.e0(tL_error);
                return;
            } else {
                gwb.x(null, 2131750641, m41.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.u0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = jh6.M0(2131749841, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(am.M(24.0f), am.M(2.0f), am.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = jwb.j5;
        hxb.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((jh6.a0 ? 5 : 3) | 48);
        textView.setText(am.V2(jh6.M0(2131749845, null)));
        linearLayout.addView(textView, b1f.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(jh6.a0 ? am.M(11.0f) : 0, am.M(9.0f), jh6.a0 ? 0 : am.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        hxb.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((jh6.a0 ? 5 : 3) | 48);
        textView2.setText(am.V2(jh6.M0(2131749844, null)));
        if (jh6.a0) {
            linearLayout2.addView(textView2, b1f.o(-1, -2));
            linearLayout2.addView(imageView, b1f.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, b1f.o(-2, -2));
            linearLayout2.addView(textView2, b1f.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(jh6.a0 ? am.M(11.0f) : 0, am.M(9.0f), jh6.a0 ? 0 : am.M(11.0f), 0);
        hxb.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        hxb.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((jh6.a0 ? 5 : 3) | 48);
        textView3.setText(am.V2(jh6.M0(2131749843, null)));
        if (jh6.a0) {
            linearLayout3.addView(textView3, b1f.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, b1f.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, b1f.o(-2, -2));
            linearLayout3.addView(textView3, b1f.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(jh6.M0(2131749840, null), new sma(this));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            hxb.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            gp9.q(textView4, (jh6.a0 ? i : 3) | 48, null, 2131749842);
            linearLayout.addView(textView4, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(jh6.M0(2131747489, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(ceVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    public final void N1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        if (!q08.A(x1)) {
            t7b.k1(getContext(), this.a, x1, new a1b(this, x1, (byte) 2), this.H0);
        } else if (c1()) {
            S1();
        } else {
            q08.v(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(x1.fixed_sale));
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
        qyc qycVar = this.b3;
        if (qycVar != null) {
            i = ((e) qycVar.c).currentAccount;
            if (!k1d.G(i, qycVar.a.slug)) {
                qyc qycVar2 = this.b3;
                k1d k1dVar = qycVar2.c.p0;
                if (k1dVar == null || (nftitem = qycVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(k1dVar.Q0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    m41 j3 = j();
                    ewb ewbVar = this.H0;
                    TL_stars.TL_starGiftUnique x1 = x1();
                    ArrayList arrayList2 = new ArrayList(li7.s1(i2).n4.z0.f);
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
                            o5b v = o5b.v(i2, z);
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
                            spannableString.setSpan(new h1b(new boolean[1], i2, context, ewbVar, j, str9, str6), 0, spannableString.length(), 33);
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
                        spannableString2.setSpan(new h1b(new boolean[1], i2, context, ewbVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        x1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = jh6.V(null, null, 2131742676, objArr);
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
                        V = jh6.V(null, null, 2131742677, spannableStringBuilder, j10.g(1, arrayList3));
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
            qyc qycVar3 = this.b3;
            dismiss();
            Objects.requireNonNull(qycVar3);
            am.g3(new jia(qycVar3, (byte) 16), 250L);
        }
    }

    @Override // wz0
    public final boolean P0() {
        return false;
    }

    public final void P1() {
        if (djc.h(this.a).p() && (F1(this.a, x1()) || this.T2)) {
            y2(false);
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
        long n = fi3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(x1.title);
        sb.append(" #");
        this.w2.setText(jh6.a0(null, null, 2131749774, xz6.m(x1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131749776, null));
        if (!djc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            wo2 wo2Var = this.S2;
            if (wo2Var == null) {
                wo2Var = new wo2(R.drawable.msg_mini_lock3, 0);
                this.S2 = wo2Var;
            }
            spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        l61 l61Var = this.b2;
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new lza(this, (byte) 10));
        this.W1.setWearPreview(li7.s1(this.a).b2(n));
        x2(2, true, null);
    }

    public final void Q1(boolean z) {
        int i;
        ca7 ca7Var = this.B2;
        int i2 = 0;
        if (ca7Var != null) {
            TLRPC.Message message = ca7Var.k;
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
            alertDialog$Builder.a.S = jh6.M0(2131749718, null);
            alertDialog$Builder.a.U = jh6.a0(null, null, 2131749719, jh6.x(i, true));
            j10.u(null, 2131747489, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(x1.gift_address) && !li7.s1(this.a).n4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = jh6.M0(2131749733, null);
            alertDialog$Builder2.a.U = jh6.M0(2131749734, null);
            j10.u(null, 2131747489, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.a(this.a, x1.gift_id, x1.getDocument(), x1.title);
            if (a1()) {
                b2b b2bVar = this.W1.N;
                TL_stars.TL_starGiftUnique x12 = x1();
                if (x12 == null) {
                    b2bVar.getClass();
                } else {
                    while (true) {
                        z1b[] z1bVarArr = b2bVar.n;
                        if (i2 >= z1bVarArr.length) {
                            break;
                        }
                        z1b z1bVar = z1bVarArr[i2];
                        TL_stars.StarGift starGift = z1bVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            z1bVar.a(x12, true);
                            break;
                        }
                        i2++;
                    }
                    b2bVar.d(true);
                }
            }
        }
        this.W1.N.setOnCraft(new sza(this, b));
        if (this.R2 == null) {
            zk9 zk9Var = new zk9(this.a, x1.gift_id);
            this.R2 = zk9Var;
            zk9Var.a();
        }
        this.W1.N.setOnAddGift(new a1b(this, x1, b));
        this.W1.N.setOnClose(new x0b(this, b));
        x2(4, true, null);
    }

    public final void R1(long j) {
        byte b = 0;
        if (j <= 0 || !rjc.c(li7.s1(this.a).Y1(j))) {
            new a35(getContext(), this.a, j, null, new qza(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, am.V2(jh6.a0(null, null, 2131743316, fi3.s(j)))).k(false);
        }
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        byte b = 0;
        if (x1 == null || !x1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = jh6.M0(2131750217, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131749591, null);
            alertDialog$Builder.j(jh6.M0(2131750387, null), new c0b(this, b));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (c1()) {
            w08 w08Var = new w08(this.a, this.H0, new wza(this, r5, x1, (byte) 1), getContext());
            w08[] w08VarArr = {w08Var};
            ik ikVar = ik.b;
            long j = x1.getResellAmount(ikVar).b;
            w08Var.q1 = true;
            w08Var.r1 = j;
            w08Var.n1.setText(jh6.M0(2131750217, null));
            if (j > 0) {
                String b2 = hk.j(j, ikVar).b();
                EditTextBoldCursor editTextBoldCursor = w08Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                w08Var.s1 = true;
                editTextBoldCursor.setText(b2);
                w08Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            w08Var.y0(w08Var.o1);
            w08VarArr[0].show();
        }
    }

    public final void T1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (c1()) {
            w08[] w08VarArr = new w08[1];
            w08VarArr[0] = new w08(this.a, this.H0, new wza(this, w08VarArr, x1, (byte) 0), getContext());
            fs fsVar = li7.s1(this.a).n4;
            w08 w08Var = w08VarArr[0];
            boolean z = (x1 == null || !x1.onchain_sale) ? fsVar.t.f : x1.fixed_sale;
            w08Var.t1 = z;
            if (!w08Var.q1) {
                w08Var.n1.setText(jh6.M0(z ? 2131749466 : 2131749453, null));
            }
            w08Var.y0(w08Var.o1);
            w08VarArr[0].show();
        }
    }

    public final void U1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            ewb ewbVar = this.H0;
            l61 l61Var = this.b2;
            Objects.requireNonNull(l61Var);
            vn7 vn7Var = new vn7(l61Var, (byte) 6);
            m41 j = j();
            nza nzaVar = new nza(this, (byte) 7);
            HashMap hashMap = q08.a;
            if (x1 == null || TextUtils.isEmpty(x1.slug)) {
                return;
            }
            TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
            cancelstargiftonchainsale.slug = x1.slug;
            q08.s(context, i, cancelstargiftonchainsale, Boolean.valueOf(x1.fixed_sale), ewbVar, vn7Var, j, new ma5(x1, context, i, ewbVar, q08.j(x1), nzaVar), null);
        }
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        o2b o2bVar;
        Runnable runnable;
        Runnable ex8Var;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = jh6.M0(2131750342, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = jh6.M0(2131750335, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = jh6.M0(2131750343, null);
            c = 0;
        }
        if (this.K2 || ((o2bVar = this.J2) != null && o2bVar.o)) {
            t2b t2bVar = new t2b(getContext(), this.H0, new sza(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            qrb qrbVar = this.Z1;
            tableRow.addView(new prb(qrbVar, M0), layoutParams);
            tableRow.addView(new nrb(qrbVar, t2bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            qrbVar.addView(tableRow);
            o2b o2bVar2 = this.J2;
            if (o2bVar2 != null) {
                if (c == 0) {
                    o2bVar2.d = t2bVar;
                }
                if (c == 1) {
                    o2bVar2.c = t2bVar;
                }
                if (c == 2) {
                    o2bVar2.b = t2bVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        h61[] h61VarArr = new h61[1];
        Integer[] numArr = new Integer[1];
        String v1 = v1(starGiftAttribute.rarity, numArr);
        boolean z = this.M2 != null && (n1() instanceof TL_stars.TL_starGiftUnique);
        if (z) {
            ex8Var = new zpa((Object) this, (Object) starGiftAttribute, (byte) 6);
        } else {
            if (!(starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
                runnable = null;
                TableRow f = this.Z1.f(M0, starGiftAttribute.name, v1, runnable, numArr[0]);
                h61VarArr[0] = (h61) ((nrb) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof nrb) {
                    nrb nrbVar = (nrb) childAt;
                    if (nrbVar.getChildCount() > 0 && (nrbVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) nrbVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (i61 i61Var : (i61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), i61.class)) {
                                i61Var.n = am.M(1.0f);
                                int w0 = jwb.w0(jwb.I6, this.H0);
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
                        textView.addOnLayoutChangeListener(new n0b(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), am.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    k91 k91Var = new k91(getContext(), jwb.w0(jwb.I6, this.H0));
                    k91Var.setContentDescription(jh6.M0(2131749689, null));
                    k91Var.setOnClickListener(new opa(f, (byte) 5));
                    n7f.b(k91Var, 0.15f, 1.5f);
                    viewGroup.addView(k91Var, b1f.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new kn3(runnable, (byte) 8));
                return;
            }
            ex8Var = new ex8((Object) this, (Object) zArr, (Object) starGiftAttribute, (Object) h61VarArr, (byte) 26);
        }
        runnable = ex8Var;
        TableRow f2 = this.Z1.f(M0, starGiftAttribute.name, v1, runnable, numArr[0]);
        h61VarArr[0] = (h61) ((nrb) f2.getChildAt(1)).getChildAt(0);
        if (z) {
        }
    }

    public final void V1(long j) {
        xl5 xl5Var = this.w3;
        if (xl5Var != null) {
            xl5Var.f(true);
            this.w3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S == null || rjc.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == djc.h(this.a).e()) {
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
        ewb ewbVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView, i3, ewbVar, mode);
        linearLayout.addView(imageView, b1f.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = jwb.r5;
        hxb.X(textView, i4, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, b1f.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            hxb.s(imageView2, i4, this.H0, mode);
            linearLayout.addView(imageView2, b1f.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void W1(boolean z, u11 u11Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        uh uhVar = new uh((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.Z = b;
        twoStepVerificationActivity.b0 = uhVar;
        twoStepVerificationActivity.a0 = o1();
        twoStepVerificationActivity.y0(new j0b(this, runnable, u11Var, twoStepVerificationActivity));
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            o5b.v(this.a, false).M(m1());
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
            o5b.v(this.a, false).M(m1());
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
                k2(savedStarGift2, this.A2);
                this.m3 = null;
                this.K2 = false;
                g5b g5bVar = this.A2;
                if (g5bVar != null) {
                    g5bVar.d();
                } else {
                    o5b.v(this.a, false).M(this.O1);
                }
                am.f3(runnable);
                return;
            }
        }
        if (this.A2 == null) {
            o5b.v(this.a, false).M(m1());
        }
        this.K2 = true;
        this.z2 = null;
        this.y2 = false;
        ca7 ca7Var = new ca7(this.a, message, false, false);
        ca7Var.N5();
        i2(ca7Var, this.A2);
        this.m3 = null;
        this.K2 = false;
        am.f3(runnable);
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
        xl5 xl5Var = this.w3;
        if (xl5Var != null) {
            xl5Var.f(true);
            this.w3 = null;
        }
        if (u2()) {
            return;
        }
        ca7 ca7Var = this.B2;
        if (ca7Var != null && (message3 = ca7Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    ca7 ca7Var2 = this.B2;
                    if (ca7Var2 != null && (message2 = ca7Var2.k) != null) {
                        TLRPC.MessageAction messageAction2 = message2.action;
                        if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            i3 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_transfer_at;
                            t2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    TL_stars.SavedStarGift savedStarGift = this.z2;
                    i3 = savedStarGift != null ? savedStarGift.can_transfer_at : 0;
                    t2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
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
                        b25 b25Var = new b25();
                        b25Var.a = jh6.M0(2131749855, null);
                        b25Var.c = true;
                        b25Var.d = max;
                        b25Var.e = new ch(this, currentTime, i2, max, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        d25 d25Var = new d25(context2, i4, false, zk0.a(i4).b(), null, b25Var, this.H0);
                        d25[] d25VarArr = {d25Var};
                        d25Var.show();
                        return;
                    }
                }
                ca7 ca7Var3 = this.B2;
                if (ca7Var3 == null || (message = ca7Var3.k) == null) {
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
                        b25Var2.a = jh6.M0(2131749855, null);
                        b25Var2.c = true;
                        b25Var2.d = max;
                        b25Var2.e = new ch(this, currentTime2, i2, max, d25VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        d25 d25Var2 = new d25(context22, i42, false, zk0.a(i42).b(), null, b25Var2, this.H0);
                        d25[] d25VarArr2 = {d25Var2};
                        d25Var2.show();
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

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, j15 j15Var) {
        m41 j2;
        g5b g5bVar = this.A2;
        if (j15Var != null) {
            my0 my0Var = j15Var.c;
            am.w1(my0Var.findFocus());
            j2 = new m41(my0Var, this.H0);
        } else {
            j2 = j();
        }
        byte b = 0;
        q08.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new zza(this, j15Var, b), j2, new a0b(this, j15Var, b), new b0b(g5bVar, tL_starGiftUnique, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, xkc xkcVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder V2;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
            str = rjc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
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
        linearLayout.addView(new d2b(getContext(), x1, chat), b1f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        hxb.X(textView, jwb.j5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            V2 = spannableStringBuilder;
        } else {
            V2 = am.V2(j2 > 0 ? jh6.K("Gift2TransferPriceText", (int) j2, ',', o1(), fi3.s(j)) : jh6.a0(null, null, 2131749854, o1(), str));
        }
        textView.setText(V2);
        linearLayout.addView(textView, b1f.t(-1, -2, 48, 24, 4, 24, 4));
        qrb qrbVar = new qrb(getContext(), this.H0);
        U0(qrbVar, o5b.i(x1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(qrbVar, o5b.i(x1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(qrbVar, o5b.i(x1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(x1.slug) && (x1.flags & 256) != 0) {
            mj0.h();
            qrbVar.g(jh6.M0(2131749338, null), j10.i("~", mj0.f(x1.value_currency, mj0.h().g(x1.value_currency), x1.value_amount, true)), null, null);
        }
        linearLayout.addView(qrbVar, b1f.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? t7b.U0(jh6.a0(null, null, 2131749861, Integer.valueOf((int) j2))) : jh6.M0(2131749862, null), new z72(xkcVar, (byte) 3));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.V0 = z;
        ceVar.show();
    }

    public final boolean Z0() {
        TLRPC.Peer peer;
        if (q1() == null) {
            return false;
        }
        ca7 ca7Var = this.B2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (ca7Var != null) {
            TLRPC.MessageAction messageAction = ca7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!ca7Var.P3() || ((ca7.B0(this.B2.k) > djc.h(this.a).e() ? 1 : (ca7.B0(this.B2.k) == djc.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && D1(this.a, fi3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) li7.s1(this.a).n4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.B2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                int g = ((int) li7.s1(this.a).n4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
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

    public final void Z1(long j, xkc xkcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            ca7 ca7Var = this.B2;
            if (ca7Var == null || (message = ca7Var.k) == null) {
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
        Y1(j, j2, null, true, xkcVar);
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null || x1.crafted || q08.p(x1) || !D1(this.a, fi3.n(x1.owner_id))) {
            return false;
        }
        ca7 ca7Var = this.B2;
        if (ca7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                i = savedStarGift.can_craft_at;
            }
        }
        TLRPC.Message message = ca7Var.k;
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
        xl5 xl5Var = this.w3;
        if (xl5Var != null) {
            xl5Var.f(true);
            this.w3 = null;
        }
        if (this.X2 != null || (q1 = q1()) == null) {
            return;
        }
        ca7 ca7Var = this.B2;
        long j4 = this.O1;
        if (ca7Var != null) {
            TLRPC.MessageAction messageAction = ca7Var.k.action;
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
            z4 = tL_messageActionStarGift.prepaid_upgrade ? fi3.n(tL_messageActionStarGift.from_id) != this.B2.a1() : tL_messageActionStarGift.upgrade_separate;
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
            textView.setText(jh6.M0(z3 ? 2131750353 : 2131750354, null));
        } else if (z2) {
            textView.setText(jh6.M0(2131750351, null));
        } else {
            textView.setText(jh6.M0(2131750352, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        mi2 mi2Var = this.q2;
        mi2Var.a(z5, false);
        if (this.m3 == null) {
            o5b.v(this.a, false).H(j2, new qza(this, (byte) 2));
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
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = mi2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = q1;
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = li7.s1(this.a).j1(j4);
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = fy0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new d1b(this, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b1() {
        if (this.a3 == null && q1() != null) {
            ca7 ca7Var = this.B2;
            if (ca7Var != null) {
                TLRPC.Message message = ca7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean P3 = ca7Var.P3();
                            boolean z = ca7.B0(this.B2.k) == djc.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return D1(this.a, fi3.n(peer));
                            }
                            if (!P3 || z) {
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
        ca7 ca7Var = this.B2;
        if (ca7Var != null) {
            TLRPC.MessageAction messageAction = ca7Var.k.action;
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
                o2b o2bVar = this.J2;
                z2b z2bVar = this.W1;
                if (o2bVar == null) {
                    o2bVar = new o2b(z2bVar);
                    this.J2 = o2bVar;
                }
                ArrayList arrayList = this.m3;
                z2b z2bVar2 = o2bVar.a;
                ArrayList arrayList2 = o2bVar.g;
                ArrayList arrayList3 = o2bVar.f;
                ArrayList arrayList4 = o2bVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((m2b) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = o5b.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    m2b m2bVar = new m2b(z2bVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (z2bVar2.isAttachedToWindow() && m2bVar.c) {
                        m2bVar.d.I();
                    }
                    arrayList4.add(m2bVar);
                }
                ArrayList j4 = o5b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new l2b((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = o5b.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new n2b((TL_stars.starGiftAttributePattern) obj4));
                }
                z2bVar.setPreviewingAttributes(this.m3);
                long j6 = this.O1;
                if (z) {
                    z2 = true;
                    z2bVar.i(1, jh6.M0(2131750014, null), jh6.a0(null, null, 2131750015, fi3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    z2bVar.i(1, jh6.M0(2131749792, null), jh6.M0(2131749793, null), null);
                }
                l61 l61Var = this.b2;
                l61Var.setFilled(z2);
                l61Var.g(null, z2);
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
                        this.g2.setText(am.H2(am.Q2("**" + jh6.M0(2131749811, null) + "**", -1, 0, new nza(this, (byte) 4), null), false, am.M(0.6666667f), am.M(0.66f)));
                    }
                    z2();
                    wo2[] wo2VarArr = this.r3;
                    if (z) {
                        l61Var.i(t7b.V0(jh6.a0(null, null, 2131750019, Long.valueOf(j2)), 1.13f, wo2VarArr), true, true);
                    } else {
                        l61Var.i(t7b.V0(jh6.a0(null, null, 2131749818, Long.valueOf(j2)), 1.13f, wo2VarArr), true, true);
                    }
                } else {
                    l61Var.i(jh6.M0(2131751776, null), true, true);
                }
                l61Var.setOnClickListener(new lza(this, (byte) 13));
                View view = this.o2;
                dc[] dcVarArr = this.n2;
                LinearLayout linearLayout = this.p2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    dc dcVar = dcVarArr[0];
                    String M03 = jh6.M0(2131749806, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = jh6.a0(null, null, 2131750018, fi3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = jh6.M0(2131749808, null);
                    }
                    dcVar.a(R.drawable.menu_feature_unique, M03, M0);
                    dc dcVar2 = dcVarArr[i];
                    String M04 = jh6.M0(2131749803, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = fi3.r(this.a, j6);
                        M02 = jh6.a0(null, null, 2131750017, objArr);
                    } else {
                        M02 = jh6.M0(2131749805, null);
                    }
                    dcVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    dcVarArr[b].a(R.drawable.menu_feature_tradable, jh6.M0(2131749800, null), z ? jh6.a0(null, null, 2131750016, fi3.r(this.a, j6)) : jh6.M0(2131749802, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    dcVarArr[0].a(R.drawable.menu_feature_unique, jh6.M0(2131749806, null), jh6.M0(2131749322, null));
                    dcVarArr[1].a(R.drawable.menu_feature_tradable, jh6.M0(2131749800, null), jh6.M0(2131749320, null));
                    dcVarArr[2].a(R.drawable.menu_wear, jh6.M0(2131749317, null), jh6.M0(2131749318, null));
                }
                am.f3(new pza(this, j2, b));
            }
        }
    }

    public final boolean c1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null || TextUtils.isEmpty(x1.slug)) {
            return false;
        }
        if (this.a3 == null && !E1(x1) && !B1(x1) && (!q08.A(x1) || !C1(this.a, fi3.n(x1.owner_id)))) {
            return false;
        }
        fs fsVar = li7.s1(this.a).n4;
        if (fsVar.w0.f) {
            return fsVar.s.f || fsVar.t.f || E1(x1);
        }
        return false;
    }

    public final void c2() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (u2() || C2() == null || x1 == null || TextUtils.isEmpty(x1.slug)) {
            return;
        }
        b25 b25Var = new b25();
        b25Var.a = jh6.M0(2131749855, null);
        b25Var.b = true;
        b25Var.e = new y0b(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        d25 d25Var = new d25(context, i, false, zk0.a(i).b(), null, b25Var, this.H0);
        d25[] d25VarArr = {d25Var};
        d25Var.show();
    }

    public final boolean d1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        return (!this.d2 || !this.E2 || this.D2 == null || x1 == null || x1.resell_amount == null || w1() != djc.h(this.a).e() || A1(this.a, x1) || E1(x1)) ? false : true;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.J3;
        z2b z2bVar = this.W1;
        if (i != i3) {
            if (i == ru7.e4) {
                z2bVar.setInWallet(this.d3 == null && this.a3 == null && v2(x1()));
                return;
            }
            return;
        }
        if (this.A2 == ((f5b) objArr[1])) {
            b2b b2bVar = z2bVar.N;
            if (b2bVar == null || !b2bVar.i0) {
                A2();
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        if (this.W2.c(4) && this.W1.N.i0) {
            return;
        }
        zk9 zk9Var = this.R2;
        if (zk9Var != null) {
            zk9Var.b();
            this.R2 = null;
        }
        o2b o2bVar = this.J2;
        if (o2bVar != null) {
            o2bVar.a();
        }
        super.dismiss();
    }

    public final void e1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = jh6.M0(2131750219, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131750220, null);
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 != null && !TextUtils.isEmpty(x1.slug)) {
            alertDialog$Builder.j(jh6.M0(2131747463, null), new z0b(this, x1, (byte) 1));
        }
        zr8.y(null, 2131752564, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder e2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = fi3.q(li7.s1(this.a).b2(fi3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return am.Q2(jh6.a0(null, null, 2131749995, j10.i("@", q)), -1, 0, new xza(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void f1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, u11 u11Var, d25 d25Var) {
        TL_wallet.nftItem C2 = C2();
        TL_stars.TL_starGiftUnique x1 = x1();
        if (C2 == null || x1 == null || TextUtils.isEmpty(x1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.a3 != null;
        String o1 = o1();
        u11Var.d();
        m0b m0bVar = new m0b(this, j2, u11Var, j, x1, C2, d25Var, z, o1);
        if (stargiftdepositpayload != null) {
            m0bVar.a(stargiftdepositpayload);
            return;
        }
        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
        depositstargift.peer = li7.s1(this.a).j1(j);
        depositstargift.slug = x1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new sc(b), new wv0((Object) this, (Object) u11Var, (Object) d25Var, (Object) m0bVar, (byte) 16));
    }

    public final SpannableStringBuilder f2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return e2(starGift.released_by);
    }

    public final void g1(long j, xkc xkcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift q1 = q1();
        if (q1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                ca7 ca7Var = this.B2;
                if (ca7Var == null || (message = ca7Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = fi3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.O1;
            }
            long j3 = n;
            if (j2 <= 0) {
                TL_stars.transferStarGift transferstargift = new TL_stars.transferStarGift();
                transferstargift.stargift = q1;
                transferstargift.to_id = li7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new wu6(this, xkcVar, j, j3, (byte) 2));
                return;
            }
            o5b v = o5b.v(this.a, false);
            if (!v.e) {
                v.o(new x89((Object) this, (Object) v, j, (Object) xkcVar, (byte) 4));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = q1;
            tL_inputInvoiceStarGiftTransfer.to_id = li7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = fy0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new nf5(this, tL_inputInvoiceStarGiftTransfer, j, j3, xkcVar));
        }
    }

    public final void h1() {
        TL_stars.InputSavedStarGift q1;
        long j;
        l61 l61Var = this.b2;
        if (l61Var.R || (q1 = q1()) == null) {
            return;
        }
        ca7 ca7Var = this.B2;
        String str = null;
        long j2 = 0;
        if (ca7Var != null) {
            TLRPC.MessageAction messageAction = ca7Var.k.action;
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
            l61Var.setLoading(true);
            mi2 mi2Var = this.q2;
            if (j > 0) {
                TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                upgradestargift.keep_original_details = mi2Var.a.q;
                upgradestargift.stargift = q1;
                ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new dr7(this, q1, (byte) 29));
                return;
            }
            int i = 0;
            o5b v = o5b.v(this.a, false);
            if (!v.e) {
                v.o(new zpa((Object) this, (Object) v, (byte) 9));
                return;
            }
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = this.q3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = mi2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = q1;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = li7.s1(this.a).j1(this.O1);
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

    /* JADX WARN: Code restructure failed: missing block: B:320:0x037e, code lost:
    
        if (D1(r57.a, fi3.n(r6)) != false) goto L162;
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
        r4 = jh6.a0(null, null, 2131750118, r35);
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
    
        r4 = jh6.a0(null, null, 2131750096, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0405, code lost:
    
        if (r24 == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0407, code lost:
    
        r4 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x040c, code lost:
    
        r4 = jh6.K(r4, (int) r8, ',', r35);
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
    
        r4 = jh6.H(',', r4, (int) r8);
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
    /* JADX WARN: Type inference failed for: r14v5, types: [h61[], prb[], wo2[]] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i2(ca7 ca7Var, g5b g5bVar) {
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
        qrb qrbVar;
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
        o2b o2bVar;
        String str6;
        String str7;
        boolean z16;
        float f;
        String M04;
        hc6 hc6Var;
        int i5;
        int i6;
        TLObject b2;
        boolean z17;
        boolean z18;
        o2b o2bVar2;
        TL_stars.InputSavedStarGift q1;
        if (ca7Var == null || ca7Var.k == null) {
            return;
        }
        boolean z19 = false;
        this.y2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities5 = null;
        this.z2 = null;
        this.B2 = ca7Var;
        this.A2 = g5bVar;
        this.V1.set(ca7Var);
        long e = djc.h(this.a).e();
        boolean z20 = ca7.B0(ca7Var.k) == e;
        TLRPC.MessageAction messageAction = ca7Var.k.action;
        boolean z21 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        z2b z2bVar = this.W1;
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
                        li7 s1 = li7.s1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        b2 = s1.b2(peer4 != null ? fi3.n(peer4) : ca7Var.a1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z22 = tL_messageActionStarGiftUnique.refunded;
                    l2(tL_starGiftUnique, z22, b2, tL_messageActionStarGiftUnique.message);
                    z15 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift5 = tL_messageActionStarGiftUnique.gift;
                    boolean z23 = (tL_messageActionStarGiftUnique.upgrade ^ true) == ca7Var.P3();
                    if (ca7.B0(ca7Var.k) == e) {
                        z23 = false;
                    }
                    if (!this.H2 && !this.I2 && this.B2 != null && (q1 = q1()) != null) {
                        this.H2 = true;
                        o5b.v(this.a, false).J(q1, new qza(this, b));
                    }
                    if (this.K2 || (o2bVar2 = this.J2) == null || !o2bVar2.o || (r5 = o2bVar2.l) == null) {
                        z17 = z23;
                        z18 = z22;
                    } else {
                        z17 = z23;
                        if (starGift5 != null) {
                            z18 = z22;
                        } else {
                            z18 = z22;
                        }
                        o2bVar2.a();
                        this.J2 = null;
                        z2bVar.b.setAlpha(1.0f);
                        z2bVar.c.setAlpha(0.0f);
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
                        l61Var.setFilled(z11);
                        l61Var.i(jh6.M0(2131749735, str4), false, z11);
                        l61Var.setOnClickListener(new lza(this, (byte) 19));
                    }
                    if (starGift2 != null) {
                        str6 = null;
                        str7 = null;
                    } else {
                        str6 = starGift2.owner_address;
                        str7 = starGift2.gift_address;
                    }
                    z16 = starGift2 == null && starGift2.host_id != null;
                    hc6 hc6Var2 = this.Y1;
                    if (z13) {
                        f = 0.66f;
                        if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                            hc6Var2.setVisibility(0);
                            hc6Var2.setText(am.H2(am.Q2(jh6.M0(2131750134, null), -1, 0, new xza(this, str7, (byte) 2), null), true, am.M(2.6666667f), am.M(0.66f)));
                            hxb.X(hc6Var2, jwb.q5, this.H0);
                        } else if (TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && z19 && !z7) {
                            hc6Var2.setVisibility(0);
                            if (z14) {
                                M04 = jh6.a0(null, null, (tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750040 : 2131750039, fi3.s(ca7.B0(ca7Var.k)));
                            } else {
                                M04 = jh6.M0((tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750133 : 2131750132, null);
                            }
                            hc6Var2.setText(M04);
                            hxb.X(hc6Var2, jwb.q5, this.H0);
                        } else {
                            hc6Var2.setVisibility(8);
                        }
                    } else {
                        f = 0.66f;
                        hc6Var2.setVisibility(0);
                        hc6Var2.setText(jh6.M0(2131749997, null));
                        hxb.X(hc6Var2, jwb.q7, this.H0);
                    }
                    hc6Var = this.a2;
                    if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                        hc6Var.setVisibility(0);
                        hc6Var.setText(am.H2(am.Q2(jh6.M0(2131750134, null), -1, 0, new xza(this, str7, (byte) 3), null), true, am.M(2.6666667f), am.M(f)));
                    } else if (z3 && !z13 && starGift2 != null && C1(this.a, m1()) && peer3 == null) {
                        hc6Var.setVisibility(0);
                        byte b3 = 11;
                        if (m1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z15) {
                                i5 = 0;
                                i6 = 2131750007;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i5 = 0;
                                spannableStringBuilder.setSpan(new wo2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i6 = 2131750010;
                            }
                            spannableStringBuilder.append((CharSequence) am.Q2(jh6.M0(i6, null), -1, i5, new nza(this, b3), null));
                            hc6Var.setText(am.H2(spannableStringBuilder, true, am.M(2.6666667f), am.M(f)));
                        } else {
                            hc6Var.setText(am.H2(am.Q2(jh6.M0(z15 ? 2131750206 : 2131750207, null), -1, 0, new nza(this, b3), null), true, am.M(2.6666667f), am.M(f)));
                        }
                    } else {
                        hc6Var.setVisibility(8);
                    }
                    if (this.Z2) {
                        x2(0, false, null);
                        this.i1.m0(1);
                        this.Z2 = false;
                    }
                    this.k1.setTitle(this.Q2);
                    A2();
                }
                return;
            }
        }
        byte b4 = 2;
        if (!this.K2 && (o2bVar = this.J2) != null && o2bVar.o && o2bVar.l != null) {
            o2bVar.a();
            this.J2 = null;
            z2bVar.b.setVisibility(0);
            z2bVar.c.setVisibility(4);
        }
        boolean P3 = ca7Var.P3();
        if (z20) {
            P3 = false;
        }
        TLRPC.Message message = ca7Var.k;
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
        String s = fi3.s(j4);
        boolean v = rjc.v(li7.s1(this.a).X1(Long.valueOf(j4)));
        boolean z31 = peer != null && fi3.n(peer) < 0;
        boolean F1 = F1(this.a, x1());
        r1();
        z2bVar.f(starGift, false, false, F1);
        z2bVar.setShowOptions(b1());
        if (z20) {
            if (i == 0 || starGift.title == null) {
                z7 = z20;
                z8 = P3;
                str5 = null;
                M03 = jh6.M0(2131749881, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = z20;
                sb.append(starGift.title);
                sb.append(" #");
                z8 = P3;
                M03 = xz6.m(i, ',', sb);
                str5 = null;
            }
            this.Q2 = M03;
            CharSequence charSequence4 = str5;
            if (!z) {
                if (z4) {
                    charSequence4 = am.V2(jh6.M0(2131749938, str5));
                } else if (j > 0) {
                    charSequence4 = am.V2(jh6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = am.V2(jh6.M0(2131749945, null));
                }
            }
            z2bVar.i(0, M03, charSequence4, f2(starGift));
        } else {
            z7 = z20;
            z8 = P3;
            if (!z31 || this.y2) {
                if ((z8 || z4) && j2 > 0) {
                    String M05 = jh6.M0(z8 ? 2131749878 : 2131749882, null);
                    this.Q2 = M05;
                    if (z) {
                        a0 = null;
                    } else if (z8) {
                        tL_textWithEntities2 = tL_textWithEntities;
                        a0 = jh6.a0(null, null, 2131750102, s);
                        z2bVar.i(0, M05, a0, f2(starGift));
                        tL_textWithEntities3 = tL_textWithEntities2;
                        z9 = z6;
                        starGift2 = starGift;
                    } else {
                        a0 = jh6.M0(2131750101, null);
                    }
                    tL_textWithEntities2 = tL_textWithEntities;
                    z2bVar.i(0, M05, a0, f2(starGift));
                    tL_textWithEntities3 = tL_textWithEntities2;
                    z9 = z6;
                    starGift2 = starGift;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities7 = tL_textWithEntities;
                    if (i == 0 || starGift.title == null) {
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = jh6.M0(z8 ? 2131749878 : 2131749882, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift.title);
                        sb2.append(" #");
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = xz6.m(i, ',', sb2);
                    }
                    this.Q2 = M0;
                    if (z) {
                        z9 = z10;
                        tL_textWithEntities3 = tL_textWithEntities7;
                        starGift2 = starGift3;
                        concat = null;
                        i2 = 0;
                    } else {
                        if (!v && q1() != null) {
                            ca7 ca7Var2 = this.B2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (ca7Var2 != null) {
                                TLRPC.MessageAction messageAction3 = ca7Var2.k.action;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z32 = tL_messageActionStarGift2.peer != null;
                                    ca7Var2.P3();
                                    ca7.B0(this.B2.k);
                                    djc.h(this.a).e();
                                    z9 = z10;
                                    int g = ((int) li7.s1(this.a).n4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.B2.k.date);
                                    if (z32) {
                                        TLRPC.Peer peer9 = tL_messageActionStarGift2.peer;
                                        if (peer9 != null) {
                                            tL_textWithEntities3 = tL_textWithEntities7;
                                        }
                                        tL_textWithEntities3 = tL_textWithEntities7;
                                        if (z8) {
                                            str2 = null;
                                            str3 = jh6.M0(!z9 ? z31 ? 2131750126 : 2131750131 : z31 ? 2131750125 : 2131750130, null);
                                            SpannableStringBuilder V2 = am.V2(str3);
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
                                            str3 = jh6.a0(null, null, (!z4 || j2 <= 0) ? 2131750119 : 2131750118, s);
                                            str2 = str8;
                                            SpannableStringBuilder V22 = am.V2(str3);
                                            if (v && Z0()) {
                                                starGift2 = starGift3;
                                                c = 1;
                                                charSequence = am.G2(am.S2(jh6.M0(2131750063, str2).replace(' ', (char) 160), new nza(this, (byte) 8)), true);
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
                                TL_stars.SavedStarGift savedStarGift = this.z2;
                                if (savedStarGift != null) {
                                    int g2 = ((int) li7.s1(this.a).n4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                                    if (D1(this.a, j4)) {
                                        int i8 = this.z2.flags;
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
                    z2bVar.i(i2, M0, concat, f2(starGift2));
                }
                qrbVar = this.Z1;
                qrbVar.removeAllViews();
                long n = peer2 == null ? fi3.n(peer2) : z8 ? e : j4;
                if (peer == null) {
                    j4 = fi3.n(peer);
                } else if (!z8) {
                    j4 = e;
                }
                TLRPC.User X1 = li7.s1(this.a).X1(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = fi3.n(peer3);
                    this.Z1.n(jh6.M0(2131749877, null), this.a, n2, new pza(this, n2, (byte) 4), null, z31 ? null : new pza(this, n2, (byte) 5));
                } else {
                    if (n != e || z5 || z31) {
                        this.Z1.n(jh6.M0(2131750146, null), this.a, n, new pza(this, n, (byte) 7), (n == e || n == 2666000 || rjc.z(X1) || v || z31) ? null : jh6.M0(2131750237, null), z31 ? null : new pza(this, n, (byte) 8));
                    }
                    if (j4 != e || z31) {
                        this.Z1.n(jh6.M0(2131749877, null), this.a, j4, new pza(this, j4, (byte) 9), null, z31 ? null : new pza(this, j4, (byte) 10));
                    }
                }
                qrbVar.h(i7, jh6.M0(2131744536, null));
                if (starGift2.stars > 0) {
                    String M06 = jh6.M0(2131749788, null);
                    String concat2 = "⭐️ ".concat(jh6.E(starGift2.stars + j2, ','));
                    if (!Z0() || z) {
                        r14 = 0;
                        charSequence3 = "";
                    } else {
                        r14 = 0;
                        charSequence3 = i61.b(jh6.H(',', "Gift2ButtonSell", (int) j), new nza(this, (byte) 13), this.H0, null);
                    }
                    qrbVar.g(M06, t7b.c1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r14), r14, r14);
                }
                if (starGift2.limited && !z) {
                    t7b.D0(qrbVar, this.a, starGift2, this.H0);
                }
                tL_textWithEntities4 = tL_textWithEntities3;
                if (tL_textWithEntities3 != null && !TextUtils.isEmpty(tL_textWithEntities4.text) && !z) {
                    qrbVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
                }
                if (z8 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    wo2 wo2Var = this.Y2;
                    if (wo2Var == null) {
                        i4 = 0;
                        wo2Var = new wo2(0, new a3b(l61Var, jwb.w0(jwb.Di, this.H0)));
                        this.Y2 = wo2Var;
                    } else {
                        i4 = 0;
                    }
                    spannableStringBuilder2.setSpan(wo2Var, i4, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M02 = jh6.M0(2131749816, null);
                    } else {
                        charSequence2 = null;
                        M02 = jh6.M0(2131749815, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M02);
                    l61Var.setFilled(true);
                    l61Var.i(spannableStringBuilder2, !this.Z2, true);
                    l61Var.g(charSequence2, !this.Z2);
                    l61Var.setOnClickListener(new lza(this, (byte) 21));
                } else {
                    if (this.l2 || this.Q1 == null || this.A2 == null || s1() < 0 || this.A2.b(s1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str4 = null;
                            z11 = true;
                            l61Var.setFilled(true);
                            l61Var.i(jh6.M0(2131747489, null), !this.Z2, true);
                            l61Var.g(null, !this.Z2);
                            l61Var.setOnClickListener(new lza(this, (byte) 18));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            wo2 wo2Var2 = this.Y2;
                            if (wo2Var2 == null) {
                                i3 = 0;
                                wo2Var2 = new wo2(0, new a3b(l61Var, jwb.w0(jwb.Di, this.H0)));
                                this.Y2 = wo2Var2;
                            } else {
                                i3 = 0;
                            }
                            z11 = true;
                            spannableStringBuilder3.setSpan(wo2Var2, i3, 1, 33);
                            str4 = null;
                            spannableStringBuilder3.append((CharSequence) jh6.M0(2131750144, null));
                            l61Var.setFilled(true);
                            l61Var.i(spannableStringBuilder3, !this.Z2, true);
                            l61Var.g(null, !this.Z2);
                            l61Var.setOnClickListener(new lza(this, (byte) 17));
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
                        hc6 hc6Var22 = this.Y1;
                        if (z13) {
                        }
                        hc6Var = this.a2;
                        if (z16) {
                        }
                        if (z3) {
                        }
                        hc6Var.setVisibility(8);
                        if (this.Z2) {
                        }
                        this.k1.setTitle(this.Q2);
                        A2();
                    }
                    l61Var.setFilled(false);
                    int b5 = this.A2.b(s1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) jh6.M0(2131749796, null));
                    Object obj = this.A2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift4 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift4.getDocument()) == null) {
                        z12 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z12 = true;
                        spannableStringBuilder4.setSpan(new an(document, l61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    l61Var.i(spannableStringBuilder4, this.Z2 ^ z12, z12);
                    l61Var.g(null, this.Z2 ^ z12);
                    l61Var.setOnClickListener(new mza(this, b5, b4));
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
                hc6 hc6Var222 = this.Y1;
                if (z13) {
                }
                hc6Var = this.a2;
                if (z16) {
                }
                if (z3) {
                }
                hc6Var.setVisibility(8);
                if (this.Z2) {
                }
                this.k1.setTitle(this.Q2);
                A2();
            }
            z2bVar.i(0, jh6.M0(2131749883, null), null, f2(starGift));
        }
        z9 = z6;
        starGift2 = starGift;
        tL_textWithEntities3 = tL_textWithEntities;
        qrbVar = this.Z1;
        qrbVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User X12 = li7.s1(this.a).X1(Long.valueOf(n));
        if (peer3 == null) {
        }
        qrbVar.h(i7, jh6.M0(2131744536, null));
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            t7b.D0(qrbVar, this.a, starGift2, this.H0);
        }
        tL_textWithEntities4 = tL_textWithEntities3;
        if (tL_textWithEntities3 != null) {
            qrbVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
        }
        if (z8) {
        }
        if (this.l2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str4 = null;
        z11 = true;
        l61Var.setFilled(true);
        l61Var.i(jh6.M0(2131747489, null), !this.Z2, true);
        l61Var.g(null, !this.Z2);
        l61Var.setOnClickListener(new lza(this, (byte) 18));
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
        hc6 hc6Var2222 = this.Y1;
        if (z13) {
        }
        hc6Var = this.a2;
        if (z16) {
        }
        if (z3) {
        }
        hc6Var.setVisibility(8);
        if (this.Z2) {
        }
        this.k1.setTitle(this.Q2);
        A2();
    }

    @Override // vy0, jh0
    public m41 j() {
        return new m41(this.j2, this.H0);
    }

    public final void j2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, g5b g5bVar) {
        float f;
        o2b o2bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.C2 = str;
        this.D2 = tL_starGiftUnique;
        this.A2 = g5bVar;
        byte b = 1;
        byte b2 = 0;
        this.E2 = (this.d3 != null || tL_starGiftUnique.resell_amount == null || C1(this.a, fi3.n(tL_starGiftUnique.owner_id)) || A1(this.a, tL_starGiftUnique) || E1(tL_starGiftUnique)) ? false : true;
        if (!this.K2 && (o2bVar = this.J2) != null && o2bVar.o && (tL_starGiftUnique2 = o2bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            o2bVar.a();
            this.J2 = null;
            z2b z2bVar = this.W1;
            z2bVar.b.setAlpha(1.0f);
            z2bVar.c.setAlpha(0.0f);
        }
        this.V1.b(this.a, this.z2);
        l2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.d3;
        hc6 hc6Var = this.Y1;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            hc6Var.setVisibility(8);
        } else {
            f = 0.66f;
            hc6Var.setText(am.H2(am.Q2(jh6.M0(2131750134, null), -1, 0, new xza(this, str3, b2), null), true, am.M(2.6666667f), am.M(0.66f)));
            hc6Var.setVisibility(0);
            hxb.X(hc6Var, jwb.q5, this.H0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.d3;
        hc6 hc6Var2 = this.a2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            hc6Var2.setVisibility(8);
        } else {
            hc6Var2.setText(am.H2(am.Q2(jh6.M0(2131750134, null), -1, 0, new xza(this, str3, b), null), true, am.M(2.6666667f), am.M(f)));
            hc6Var2.setVisibility(0);
        }
        B2();
        if (this.E2) {
            m2(tL_starGiftUnique);
            this.b2.setOnClickListener(new lza(this, (byte) 15));
        }
        boolean d1 = d1();
        l61 l61Var = this.c2;
        if ((l61Var.getVisibility() == 0) != d1) {
            l61Var.setVisibility(d1 ? 0 : 8);
            m1b m1bVar = this.X1;
            m1bVar.setPadding(m1bVar.getPaddingLeft(), m1bVar.getPaddingTop(), m1bVar.getPaddingRight(), am.M(d1 ? 124.0f : 68.0f));
        }
        if (this.Z2) {
            x2(0, false, null);
            this.i1.m0(1);
            this.Z2 = false;
        }
        A2();
    }

    @Override // vy0
    public final void k0() {
        xl5 xl5Var = this.w3;
        if (xl5Var != null) {
            xl5Var.f(true);
            this.w3 = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03ae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0479 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0313  */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28, types: [h61[], prb[], wo2[]] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r14v46 */
    /* JADX WARN: Type inference failed for: r14v52, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v53 */
    /* JADX WARN: Type inference failed for: r14v55 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, qrb] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [d3b, vy0, wz0] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, l61] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k2(TL_stars.SavedStarGift savedStarGift, g5b g5bVar) {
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
        o2b o2bVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.O1;
        this.y2 = C1(i6, j2);
        this.z2 = savedStarGift;
        this.A2 = g5bVar;
        this.B2 = null;
        boolean z6 = this.K2;
        z2b z2bVar = this.W1;
        if (!z6 && (o2bVar = this.J2) != null && o2bVar.o && o2bVar.l != null) {
            o2bVar.a();
            this.J2 = null;
            z2bVar.b.setVisibility(0);
            z2bVar.c.setVisibility(4);
        }
        this.V1.b(this.a, savedStarGift);
        String s = fi3.s(j2);
        long n = fi3.n(savedStarGift.from_id);
        boolean v = rjc.v(li7.s1(this.a).X1(Long.valueOf(n)));
        int g = ((int) li7.s1(this.a).n4.F3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = djc.h(this.a).e();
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
            l2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? li7.s1(this.a).b2(fi3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.y2 && e == n && i7 >= 0;
            boolean F1 = F1(this.a, x1());
            r1();
            z2bVar.f(starGift5, false, false, F1);
            z2bVar.setShowOptions(b1());
            ?? r2 = this.Z1;
            r2.removeAllViews();
            ?? r34 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = jh6.M0(2131749881, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = xz6.m(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.Q2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = am.V2(jh6.M0(2131749938, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? am.V2(jh6.H(',', "Gift2SelfInfoConvert", (int) j3)) : am.V2(jh6.M0(2131749945, null));
                    }
                }
                z2bVar.i(0, M03, charSequence3, f2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.y2) {
                    boolean z10 = this.y2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = jh6.M0(z10 ? 2131749882 : 2131749883, null);
                            this.Q2 = M04;
                            z2bVar.i(0, M04, z8 ? null : this.y2 ? jh6.M0(2131750101, null) : null, f2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.Z1.n(jh6.M0(2131750146, null), this.a, n, new pza(this, n, (byte) 11), (n != j || n == 2666000 || v || rjc.z(li7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : jh6.M0(2131750237, null), new pza(this, n, (byte) 12));
                            }
                            r2.g(jh6.M0(2131744536, null), jh6.a0(null, null, 2131742260, jh6.D0().r0().format(new Date(savedStarGift.date * 1000)), jh6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = jh6.M0(2131749788, null);
                            String concat = "⭐️ ".concat(jh6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (Z0() || z8) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = i61.b(jh6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new nza(this, (byte) 13), this.H0, null);
                            }
                            r2.g(M05, t7b.c1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                t7b.D0(r2, this.a, starGift2, this.H0);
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
                                wo2 wo2Var = this.Y2;
                                if (wo2Var == null) {
                                    i5 = 0;
                                    wo2Var = new wo2(0, new a3b(r7, jwb.w0(jwb.Di, this.H0)));
                                    this.Y2 = wo2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(wo2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = jh6.M0(2131749816, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = jh6.M0(2131749815, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.Z2, true);
                                r7.g(charSequence2, !this.Z2);
                                r7.setOnClickListener(new w0b(this, (byte) 3));
                            } else if (!this.l2 && z2 && this.Q1 != null && this.A2 != null && s1() >= 0 && this.A2.b(s1()) >= 0) {
                                r7.setFilled(false);
                                int b2 = this.A2.b(s1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) jh6.M0(2131749796, null));
                                Object obj = this.A2.get(b2);
                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new an(document, r7.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r7.i(spannableStringBuilder3, this.Z2 ^ z3, z3);
                                r7.g(null, this.Z2 ^ z3);
                                r7.setOnClickListener(new mza(this, b2, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(jh6.M0(2131747489, null), !this.Z2, true);
                                r7.g(null, !this.Z2);
                                r7.setOnClickListener(new w0b(this, (byte) 5));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                wo2 wo2Var2 = this.Y2;
                                if (wo2Var2 == null) {
                                    i4 = 0;
                                    wo2Var2 = new wo2(0, new a3b(r7, jwb.w0(jwb.Di, this.H0)));
                                    this.Y2 = wo2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(wo2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) jh6.M0(2131750144, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.Z2, true);
                                r7.g(null, !this.Z2);
                                r7.setOnClickListener(new w0b(this, (byte) 4));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = jh6.M0(z10 ? 2131749882 : 2131749883, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = xz6.m(savedStarGift.gift_num, ',', sb2);
                    }
                    this.Q2 = M0;
                    if (z8 || !this.y2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && Z0()) {
                            if (this.y2) {
                                a0 = jh6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = jh6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.y2) {
                            if (savedStarGift.unsaved) {
                                i3 = z7 ? 2131750126 : 2131750131;
                                str = null;
                            } else {
                                str = null;
                                i3 = z7 ? 2131750125 : 2131750130;
                            }
                            a0 = jh6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = jh6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750119 : 2131750118, s);
                        }
                        SpannableStringBuilder V2 = am.V2(a0);
                        if (v || !Z0()) {
                            z = true;
                            b = 2;
                            spannableStringBuilder = r34;
                        } else {
                            b = 2;
                            z = true;
                            spannableStringBuilder = am.G2(am.S2(jh6.M0(2131750063, str).replace(' ', (char) 160), new x0b(this, b)), true);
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
                    z2bVar.i(i2, M0, charSequence, f2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.Z1.n(jh6.M0(2131750146, null), this.a, n, new pza(this, n, (byte) 11), (n != j || n == 2666000 || v || rjc.z(li7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : jh6.M0(2131750237, null), new pza(this, n, (byte) 12));
                    r2.g(jh6.M0(2131744536, null), jh6.a0(null, null, 2131742260, jh6.D0().r0().format(new Date(savedStarGift.date * 1000)), jh6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = jh6.M0(2131749788, null);
                    String concat2 = "⭐️ ".concat(jh6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (Z0()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, t7b.c1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        t7b.D0(r2, this.a, starGift2, this.H0);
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
                    r7.i(jh6.M0(2131747489, null), !this.Z2, true);
                    r7.g(null, !this.Z2);
                    r7.setOnClickListener(new w0b(this, (byte) 5));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = jh6.M0(2131749883, null);
                    this.Q2 = M06;
                    z2bVar.i(0, M06, null, e2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.Z1.n(jh6.M0(2131750146, null), this.a, n, new pza(this, n, (byte) 11), (n != j || n == 2666000 || v || rjc.z(li7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : jh6.M0(2131750237, null), new pza(this, n, (byte) 12));
            r2.g(jh6.M0(2131744536, null), jh6.a0(null, null, 2131742260, jh6.D0().r0().format(new Date(savedStarGift.date * 1000)), jh6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = jh6.M0(2131749788, null);
            String concat22 = "⭐️ ".concat(jh6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (Z0()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, t7b.c1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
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
            r7.i(jh6.M0(2131747489, null), !this.Z2, true);
            r7.g(null, !this.Z2);
            r7.setOnClickListener(new w0b(this, (byte) 5));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b4 = 8;
        hc6 hc6Var = this.Y1;
        if (z12) {
            hc6Var.setVisibility(0);
            hc6Var.setText(jh6.M0(2131749997, null));
            hxb.X(hc6Var, jwb.q7, this.H0);
            f = 0.66f;
            f2 = 2.6666667f;
        } else if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            f2 = 2.6666667f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.y2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                hc6Var.setVisibility(0);
                hc6Var.setText(jh6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750133 : 2131750132, null));
                hxb.X(hc6Var, jwb.q5, this.H0);
            } else {
                hc6Var.setVisibility(8);
            }
        } else {
            f = 0.66f;
            f2 = 2.6666667f;
            hc6Var.setText(am.H2(am.Q2(jh6.M0(2131750134, null), -1, 0, new xza(this, str3, (byte) 7), null), true, am.M(2.6666667f), am.M(0.66f)));
            hc6Var.setVisibility(0);
            hxb.X(hc6Var, jwb.q5, this.H0);
        }
        hc6 hc6Var2 = this.a2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r14 = 0;
            hc6Var2.setText(am.H2(am.Q2(jh6.M0(2131750134, null), -1, 0, new xza(this, str3, b4), null), true, am.M(f2), am.M(f)));
            hc6Var2.setVisibility(0);
        } else if (this.y2 && C1(this.a, j2)) {
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new wo2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) am.Q2(jh6.M0(!savedStarGift.unsaved ? 2131750007 : 2131750010, null), -1, 0, new nza(this, (byte) 11), null));
                hc6Var2.setText(am.H2(spannableStringBuilder5, true, am.M(f2), am.M(f)));
                z5 = false;
            } else {
                z5 = false;
                hc6Var2.setText(am.H2(am.Q2(jh6.M0(!savedStarGift.unsaved ? 2131750206 : 2131750207, null), -1, 0, new nza(this, (byte) 11), null), true, am.M(f2), am.M(f)));
            }
            hc6Var2.setVisibility(z5 ? 1 : 0);
            r14 = z5;
        } else {
            r14 = 0;
            hc6Var2.setVisibility(8);
        }
        if (this.Z2) {
            x2(r14, r14, null);
            this.i1.m0(1);
            this.Z2 = r14;
        }
        this.k1.setTitle(this.Q2);
        A2();
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            H(jwb.h5);
            z2b z2bVar = this.W1;
            if (z2bVar != null) {
                z2bVar.l();
            }
            wo2 wo2Var = this.Y2;
            if (wo2Var != null) {
                Drawable drawable = wo2Var.c;
                if (drawable instanceof a3b) {
                    ((a3b) drawable).d.setColor(jwb.w0(jwb.Di, this.H0));
                    l61 l61Var = this.b2;
                    if (l61Var != null) {
                        l61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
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

    /* JADX WARN: Code restructure failed: missing block: B:372:0x0600, code lost:
    
        if (((org.telegram.tgnet.TLRPC.TL_messageActionStarGiftUnique) r4).drop_original_details_stars >= 0) goto L208;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0b94  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0a67  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0a49  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x024c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a2  */
    /* JADX WARN: Type inference failed for: r10v59 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v67 */
    /* JADX WARN: Type inference failed for: r10v68 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24, types: [h61[], java.lang.String, prb[]] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30, types: [h61[], java.lang.String, prb[]] */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [h61[], java.lang.String, prb[]] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z, TLObject tLObject, TLRPC.TL_textWithEntities tL_textWithEntities) {
        z2b z2bVar;
        int i;
        int i2;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        Class cls;
        ?? r12;
        ?? r13;
        int i3;
        ?? r10;
        TL_stars.starGiftAttributeOriginalDetails stargiftattributeoriginaldetails;
        Class cls2;
        float f;
        z2b z2bVar2;
        Class cls3;
        Class cls4;
        Class cls5;
        o2b o2bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        o2b o2bVar2;
        boolean z3;
        ?? r11;
        int i4;
        ?? r112;
        int i5;
        Object obj;
        Object obj2;
        int i6;
        CharSequence V;
        TLRPC.Message message;
        ca7 ca7Var;
        byte b;
        String str;
        int i7;
        final byte b2;
        String str2;
        int i8;
        TL_wallet.nftItem nftitem;
        String str3;
        TL_wallet.nftItem nftitem2;
        String str4;
        j1d j1dVar;
        o2b o2bVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = fi3.n(tL_starGiftUnique.owner_id);
        long n2 = fi3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.Q2 = xz6.m(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.K2;
        z2b z2bVar3 = this.W1;
        if (!z4 && (o2bVar3 = this.J2) != null && o2bVar3.o && (tL_starGiftUnique3 = o2bVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            o2bVar3.a();
            this.J2 = null;
            z2bVar3.b.setAlpha(1.0f);
            z2bVar3.c.setAlpha(0.0f);
        } else if (z4 && this.J2 == null) {
            this.J2 = new o2b(z2bVar3);
        }
        boolean z5 = this.d3 == null;
        z2bVar3.setInWallet(z5 && this.a3 == null && v2(tL_starGiftUnique));
        TextPaint textPaint = z2bVar3.H;
        boolean z6 = z5 && D1(this.a, n);
        boolean z7 = z5 && D1(this.a, n2);
        boolean F1 = F1(this.a, x1());
        r1();
        z2bVar3.f(tL_starGiftUnique, z6, z7, F1);
        z2bVar3.setShowOptions(false);
        byte b3 = 9;
        byte b4 = 8;
        byte b5 = 5;
        byte b6 = 6;
        if (this.a3 != null) {
            byte b7 = 7;
            if (this.c3 != null) {
                z2bVar3.j(new w0b(this, b7), this.b3 == null ? null : new lza(this, b5), new lza(this, b6), true);
                ryc rycVar = this.c3;
                k1d k1dVar = rycVar.b.p0;
                z2bVar3.setWalletCard((k1dVar == null || (nftitem2 = rycVar.a) == null || (str4 = nftitem2.address) == null || (j1dVar = (j1d) k1dVar.f.get(str4)) == null || !j1dVar.b()) ? false : true);
            } else {
                z2bVar3.j(new lza(this, b7), this.b3 == null ? null : new lza(this, b4), new lza(this, b3), tL_starGiftUnique.host_id != null);
            }
            qyc qycVar = this.b3;
            if (qycVar != null) {
                i8 = ((e) qycVar.c).currentAccount;
                boolean G = k1d.G(i8, qycVar.a.slug);
                qyc qycVar2 = this.b3;
                k1d k1dVar2 = qycVar2.c.p0;
                boolean z8 = (k1dVar2 == null || (nftitem = qycVar2.b) == null || (str3 = nftitem.address) == null || !str3.equals(k1dVar2.Q0)) ? false : true;
                y2b y2bVar = z2bVar3.K;
                y2bVar.a(R.drawable.filled_card_color, jh6.M0(z8 ? 2131742672 : 2131742678, null), false);
                y2bVar.setAlpha((G || z8) ? 1.0f : 0.5f);
            }
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(jh6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        if (!z2bVar3.P || stargiftattributebackdrop == null) {
            z2bVar = z2bVar3;
            i = 33;
            spannableStringBuilder.setSpan(new ll((byte) 2, ru7.T2, false), length, spannableStringBuilder.length(), 33);
        } else {
            i = 33;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(stargiftattributebackdrop.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
            z2bVar = z2bVar3;
        }
        TL_wallet.walletTransaction wallettransaction = this.d3;
        if (wallettransaction == null || r08.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.d3;
            if (wallettransaction2 != null) {
                charSequence = jh6.M0(wallettransaction2.incoming ? 2131742644 : 2131742643, null);
            } else {
                if (tLObject != null) {
                    i2 = 1;
                    charSequence2 = am.V2(jh6.a0(null, null, 2131743456, fi3.t(tLObject)));
                } else {
                    i2 = 1;
                    if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                        charSequence = null;
                        if (tL_textWithEntities != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                            ca7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                            spannable = ca7.D5(ay3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                        }
                        z2b z2bVar4 = z2bVar;
                        z2bVar4.h(0, spannableStringBuilder, charSequence, e2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.h3 = null;
                        qrb qrbVar = this.Z1;
                        qrbVar.removeAllViews();
                        if (z) {
                            cls = TL_stars.starGiftAttributeBackdrop.class;
                            r12 = 0;
                            r13 = 0;
                            i3 = 8;
                            r10 = i2;
                        } else {
                            TLRPC.Peer peer = tL_starGiftUnique.host_id;
                            String str5 = tL_starGiftUnique.owner_address;
                            if (peer != null) {
                                if (TextUtils.isEmpty(str5)) {
                                    b2 = 0;
                                    str2 = null;
                                } else {
                                    final String str6 = tL_starGiftUnique.owner_address;
                                    str2 = null;
                                    b2 = 0;
                                    T0(qrbVar, jh6.M0(2131750135, null), str6, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: oza
                                        public final /* synthetic */ d3b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b8 = b2;
                                            String str7 = str6;
                                            d3b d3bVar = this.b;
                                            switch (b8) {
                                                case 0:
                                                    am.g(str7);
                                                    d3bVar.j().Q(R.raw.copy, 36, jh6.M0(2131742772, null)).k(false);
                                                    break;
                                                case 1:
                                                    am.g(str7);
                                                    d3bVar.j().Q(R.raw.copy, 36, jh6.M0(2131742772, null)).k(false);
                                                    break;
                                                default:
                                                    am.g(str7);
                                                    d3bVar.j().Q(R.raw.copy, 36, jh6.M0(2131742772, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (n2 != 0) {
                                    byte b8 = b2;
                                    int i9 = i2;
                                    this.h3 = ((nrb) this.Z1.p(jh6.M0(2131750136, str2), this.a, n2, new pza(this, n2, b2)).getChildAt(i9)).getChildAt(b8);
                                    b = b8;
                                    str = str2;
                                    i7 = i9;
                                    cls = TL_stars.starGiftAttributeBackdrop.class;
                                    i3 = 8;
                                    r10 = i7;
                                    r12 = str;
                                    r13 = b;
                                } else {
                                    r13 = b2;
                                    r12 = str2;
                                    i3 = 8;
                                    cls = TL_stars.starGiftAttributeBackdrop.class;
                                    r10 = i2;
                                }
                            } else {
                                cls = TL_stars.starGiftAttributeBackdrop.class;
                                int i10 = i2;
                                if (!TextUtils.isEmpty(str5)) {
                                    final String str7 = tL_starGiftUnique.owner_address;
                                    TableRow T0 = T0(qrbVar, jh6.M0(2131750038, null), str7, this.H0);
                                    final byte b9 = i10 == true ? (byte) 1 : (byte) 0;
                                    T0.setOnClickListener(new View.OnClickListener(this) { // from class: oza
                                        public final /* synthetic */ d3b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b82 = b9;
                                            String str72 = str7;
                                            d3b d3bVar = this.b;
                                            switch (b82) {
                                                case 0:
                                                    am.g(str72);
                                                    d3bVar.j().Q(R.raw.copy, 36, jh6.M0(2131742772, null)).k(false);
                                                    break;
                                                case 1:
                                                    am.g(str72);
                                                    d3bVar.j().Q(R.raw.copy, 36, jh6.M0(2131742772, null)).k(false);
                                                    break;
                                                default:
                                                    am.g(str72);
                                                    d3bVar.j().Q(R.raw.copy, 36, jh6.M0(2131742772, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                } else if (n != 0) {
                                    r12 = 0;
                                    r13 = 0;
                                    i3 = 8;
                                    this.h3 = ((nrb) this.Z1.p(jh6.M0(2131750038, null), this.a, n, new pza(this, n, i10 == true ? (byte) 1 : (byte) 0)).getChildAt(i10 == true ? 1 : 0)).getChildAt(0);
                                    r10 = i10;
                                } else if (tL_starGiftUnique.owner_name != null) {
                                    qrbVar.g(jh6.M0(2131750038, null), tL_starGiftUnique.owner_name, null, null);
                                }
                                b = 0;
                                str = null;
                                i7 = i10;
                                i3 = 8;
                                r10 = i7;
                                r12 = str;
                                r13 = b;
                            }
                        }
                        V0(o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        V0(o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        V0(o5b.i(tL_starGiftUnique.attributes, cls));
                        if (!z) {
                            if (this.B2 == null) {
                                qrbVar.g(jh6.M0(2131750006, r12), jh6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(jh6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r12, r12);
                            } else if (this.G2) {
                                qrbVar.g(jh6.M0(2131750006, r12), jh6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(jh6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r12, r12);
                            } else {
                                TextView textView = (TextView) ((nrb) qrbVar.g(jh6.M0(2131750006, r12), "", r12, r12).getChildAt(r10)).getChildAt(r13);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                sg6 sg6Var = new sg6(textView, am.M(90.0f), r13, this.H0);
                                int i11 = jwb.G6;
                                sg6Var.a(jwb.r1(0.21f, jwb.w0(i11, this.H0)), jwb.r1(0.08f, jwb.w0(i11, this.H0)));
                                spannableStringBuilder3.setSpan(sg6Var, r13, r10, i);
                                textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                if (!this.F2 && !this.G2 && (ca7Var = this.B2) != null) {
                                    this.F2 = r10;
                                    int f1 = ca7Var.f1();
                                    TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                    tL_messages_getMessages.id.add(Integer.valueOf(f1));
                                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new o32(this, f1, (byte) 5));
                                }
                            }
                            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                                mj0.h();
                                this.Z1.f(jh6.M0(2131749338, null), j10.i("~", mj0.f(tL_starGiftUnique.value_currency, mj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r10)), jh6.M0(2131749337, null), new j0b(this, tL_starGiftUnique, mj0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency)), null);
                            }
                        }
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails != null) {
                            if ((stargiftattributeoriginaldetails.flags & r10) != 0) {
                                f = 14.0f;
                                long n3 = fi3.n(stargiftattributeoriginaldetails.sender_id);
                                SpannableString spannableString = new SpannableString(fi3.k(djc.t0, n3));
                                spannableString.setSpan(new j1b(this, n3), r13, spannableString.length(), i);
                                obj = spannableString;
                            } else {
                                f = 14.0f;
                                obj = null;
                            }
                            long n4 = fi3.n(stargiftattributeoriginaldetails.recipient_id);
                            SpannableString spannableString2 = new SpannableString(fi3.k(djc.t0, n4));
                            spannableString2.setSpan(new k1b(this, n4), r13, spannableString2.length(), i);
                            if (stargiftattributeoriginaldetails.message != null) {
                                TextPaint textPaint2 = new TextPaint((int) r10);
                                textPaint2.setTextSize(am.M(f));
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                ca7.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                obj2 = ca7.D5(ay3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), r13, null, r13), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), r13);
                            } else {
                                obj2 = null;
                            }
                            boolean z9 = r10;
                            cls2 = cls;
                            Object replaceAll = jh6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                            if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                if (obj == null) {
                                    i6 = r13;
                                    if (obj2 == null) {
                                        Object[] objArr = new Object[2];
                                        objArr[i6] = spannableString2;
                                        objArr[z9 ? 1 : 0] = replaceAll;
                                        V = jh6.V(null, null, 2131750339, objArr);
                                    } else {
                                        Object[] objArr2 = new Object[3];
                                        objArr2[i6] = spannableString2;
                                        objArr2[z9 ? 1 : 0] = replaceAll;
                                        objArr2[2] = obj2;
                                        V = jh6.V(null, null, 2131750338, objArr2);
                                    }
                                } else if (obj2 == null) {
                                    Object[] objArr3 = new Object[3];
                                    objArr3[r13] = obj;
                                    objArr3[z9 ? 1 : 0] = spannableString2;
                                    objArr3[2] = replaceAll;
                                    V = jh6.V(null, null, 2131750341, objArr3);
                                } else {
                                    i6 = r13;
                                    Object[] objArr4 = new Object[4];
                                    objArr4[i6] = obj;
                                    objArr4[z9 ? 1 : 0] = spannableString2;
                                    objArr4[2] = replaceAll;
                                    objArr4[3] = obj2;
                                    V = jh6.V(null, null, 2131750340, objArr4);
                                }
                                if (C1(this.a, fi3.n(tL_starGiftUnique.owner_id))) {
                                    TL_stars.SavedStarGift savedStarGift = this.z2;
                                    if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                        ca7 ca7Var2 = this.B2;
                                        if (ca7Var2 != null && (message = ca7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                            }
                                        }
                                    }
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
                                    linearLayout.setOrientation(i6);
                                    xxa xxaVar = new xxa(getContext());
                                    hxb.X(xxaVar, jwb.G6, this.H0);
                                    hxb.G(xxaVar, jwb.Xc, this.H0);
                                    xxaVar.setTextSize(z9 ? 1 : 0, 12.0f);
                                    xxaVar.setGravity(3);
                                    xxaVar.setText(V);
                                    linearLayout.addView(xxaVar, b1f.p(-1, -2, 1.0f, 19));
                                    ImageView imageView = new ImageView(getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    int i12 = jwb.Di;
                                    pg0 Y = jwb.Y(jwb.r1(0.1f, jwb.w0(i12, this.H0)), 6, 6);
                                    dxb K = hxb.K(0.1f, i12);
                                    ewb ewbVar = this.H0;
                                    imageView.setBackground(Y);
                                    hxb.j(imageView, Y, null, K, ewbVar);
                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                    hxb.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                                    n7f.a(imageView);
                                    imageView.setOnClickListener(new gx8(this, V, (byte) 22));
                                    linearLayout.addView(imageView, b1f.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                    TableRow tableRow = new TableRow(getContext());
                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                    layoutParams.span = 2;
                                    tableRow.addView(new orb(qrbVar, linearLayout, true), layoutParams);
                                    qrbVar.addView(tableRow);
                                }
                                orb b10 = qrbVar.b(V);
                                b10.setFilled(z9);
                                xxa xxaVar2 = (xxa) b10.getChildAt(0);
                                xxaVar2.setTextSize(z9 ? 1 : 0, 12.0f);
                                xxaVar2.setGravity(17);
                            } else if (obj2 == null) {
                                Object[] objArr5 = new Object[2];
                                objArr5[r13] = obj;
                                objArr5[z9 ? 1 : 0] = replaceAll;
                                V = jh6.V(null, null, 2131750337, objArr5);
                            } else {
                                Object[] objArr6 = new Object[3];
                                objArr6[r13] = obj;
                                objArr6[z9 ? 1 : 0] = replaceAll;
                                objArr6[2] = obj2;
                                V = jh6.V(null, null, 2131750336, objArr6);
                            }
                            i6 = r13;
                            if (C1(this.a, fi3.n(tL_starGiftUnique.owner_id))) {
                            }
                            orb b102 = qrbVar.b(V);
                            b102.setFilled(z9);
                            xxa xxaVar22 = (xxa) b102.getChildAt(0);
                            xxaVar22.setTextSize(z9 ? 1 : 0, 12.0f);
                            xxaVar22.setGravity(17);
                        } else {
                            cls2 = cls;
                            f = 14.0f;
                        }
                        if (this.d3 != null) {
                            this.h3 = null;
                            qrbVar.removeAllViews();
                            r08 c = r08.c(this.d3);
                            int i13 = c != null ? 0 : i3;
                            LinearLayout linearLayout2 = this.e3;
                            linearLayout2.setVisibility(i13);
                            if (c != null) {
                                long j = c.e;
                                int i14 = c.j;
                                byte b11 = c.a;
                                long j2 = c.g;
                                long j3 = c.f;
                                long abs = Math.abs(j);
                                z2bVar2 = z2bVar4;
                                cls5 = cls2;
                                SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                                if (abs != 0) {
                                    cls4 = TL_stars.starGiftAttributePattern.class;
                                    u.insert(0, (CharSequence) (j > 0 ? "+" : "–"));
                                } else {
                                    cls4 = TL_stars.starGiftAttributePattern.class;
                                }
                                cls3 = TL_stars.starGiftAttributeModel.class;
                                u.setSpan(new ForegroundColorSpan(jwb.w0(j > 0 ? jwb.jk : jwb.G6, this.H0)), 0, u.length(), 33);
                                linearLayout2.setVisibility((abs == 0 || (b11 == 9 || b11 == 4)) ? i3 : 0);
                                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c.p("GramCapital", u, 2131749266));
                                int indexOf = TextUtils.indexOf(spannableStringBuilder5, u);
                                int length2 = u.length() + indexOf;
                                if (indexOf > 0) {
                                    i4 = 33;
                                    spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                                } else {
                                    i4 = 33;
                                }
                                if (indexOf >= 0 && length2 < spannableStringBuilder5.length()) {
                                    spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), length2, spannableStringBuilder5.length(), i4);
                                }
                                this.f3.setText(spannableStringBuilder5);
                                this.g3.setText(c.D(this.a).q(abs, false));
                                boolean z10 = b11 == 0 || b11 == 1 || b11 == 2;
                                if (b11 == 0 && j3 > 0 && j2 > 0) {
                                    qrbVar.g(jh6.M0(2131749470, null), q08.l(j3), null, null);
                                } else if (z10 && j3 > 0) {
                                    qrbVar.g(jh6.M0(2131749472, null), q08.l(j3), null, null);
                                }
                                if (z10 && j2 > 0) {
                                    CharSequence l = q08.l(j2);
                                    if (j3 > 0) {
                                        double d = (j2 * 100.0d) / j3;
                                        SpannableString spannableString3 = new SpannableString(ah4.y("(", j10.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                        spannableString3.setSpan(new pr4(jwb.z6, this.H0), 0, spannableString3.length(), 33);
                                        l = TextUtils.concat(l, " ", spannableString3);
                                    }
                                    qrbVar.g(jh6.M0(2131749512, null), l, null, null);
                                }
                                long j4 = this.d3.fee;
                                if (j4 != 0) {
                                    long abs2 = Math.abs(j4);
                                    StringBuilder sb2 = new StringBuilder("⭐️ ");
                                    BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                    sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(t7b.c1(true, sb2.toString(), 0.8f, null));
                                    CharSequence q = c.D(this.a).q(abs2, true);
                                    if (!TextUtils.isEmpty(q)) {
                                        int length3 = spannableStringBuilder6.length();
                                        spannableStringBuilder6.append((CharSequence) " ~").append(q);
                                        spannableStringBuilder6.setSpan(new pr4(jwb.z6, this.H0), length3, spannableStringBuilder6.length(), 33);
                                    }
                                    qrbVar.g(jh6.M0(2131749475, null), spannableStringBuilder6, null, null);
                                }
                                boolean z11 = b11 == 9;
                                if ((b11 == 3 || z11) && j3 > 0) {
                                    r112 = 0;
                                    qrbVar.g(jh6.M0(z11 ? 2131749474 : 2131749472, null), q08.l(j3), null, null);
                                } else {
                                    r112 = 0;
                                }
                                if (z11 && c.i > 0) {
                                    qrbVar.g(jh6.M0(2131749473, r112), q08.m(c.i), r112, r112);
                                }
                                if (b11 == 5 && i14 > 0) {
                                    qrbVar.g(jh6.M0(2131749476, r112), k1(i14), r112, r112);
                                }
                                if (b11 == 6 && c.k) {
                                    qrbVar.g(jh6.M0(2131749478, r112), q08.l(c.h), r112, r112);
                                }
                                final String str8 = c.l;
                                if (str8 != null && (i5 = c.m) != 0) {
                                    final byte b12 = 2;
                                    T0(qrbVar, jh6.M0(i5, r112), str8, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: oza
                                        public final /* synthetic */ d3b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b82 = b12;
                                            String str72 = str8;
                                            d3b d3bVar = this.b;
                                            switch (b82) {
                                                case 0:
                                                    am.g(str72);
                                                    d3bVar.j().Q(R.raw.copy, 36, jh6.M0(2131742772, null)).k(false);
                                                    break;
                                                case 1:
                                                    am.g(str72);
                                                    d3bVar.j().Q(R.raw.copy, 36, jh6.M0(2131742772, null)).k(false);
                                                    break;
                                                default:
                                                    am.g(str72);
                                                    d3bVar.j().Q(R.raw.copy, 36, jh6.M0(2131742772, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (this.d3.date != 0) {
                                    qrbVar.g(jh6.M0(2131742714, null), k1(this.d3.date), null, null);
                                }
                            } else {
                                z2bVar2 = z2bVar4;
                                cls3 = TL_stars.starGiftAttributeModel.class;
                                cls4 = TL_stars.starGiftAttributePattern.class;
                                cls5 = cls2;
                                long e = djc.h(this.a).e();
                                this.Z1.o(jh6.M0(this.d3.incoming ? 2131742565 : 2131742590, null), this.a, e, new pza(this, e, (byte) 3));
                                long abs3 = Math.abs(this.d3.fee);
                                if (abs3 > 0) {
                                    TextView textView2 = new TextView(getContext());
                                    textView2.setGravity(16);
                                    textView2.setIncludeFontPadding(false);
                                    textView2.setTextSize(1, f);
                                    hxb.X(textView2, jwb.G6, this.H0);
                                    textView2.setText(hzc.q0(this.a, abs3, this.H0));
                                    r11 = 0;
                                    qrbVar.d(textView2, jh6.M0(2131742690, null));
                                } else {
                                    r11 = 0;
                                }
                                if (this.d3.date != 0) {
                                    qrbVar.g(jh6.M0(2131742714, r11), jh6.Q(this.d3.date), r11, r11);
                                }
                            }
                        } else {
                            z2bVar2 = z2bVar4;
                            cls3 = TL_stars.starGiftAttributeModel.class;
                            cls4 = TL_stars.starGiftAttributePattern.class;
                            cls5 = cls2;
                        }
                        o2bVar = this.J2;
                        l61 l61Var = this.b2;
                        if (o2bVar != null || !o2bVar.o) {
                            byte b13 = 1;
                            if (this.d3 != null) {
                                l61Var.setFilled(true);
                                l61Var.i(jh6.M0(2131747489, null), !this.Z2, true);
                                l61Var.g(null, !this.Z2);
                                l61Var.setOnClickListener(new lza(this, (byte) 0));
                            } else {
                                if (!E1(tL_starGiftUnique) || !c1()) {
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    if (!C1(this.a, fi3.n(tL_starGiftUnique2.owner_id)) && tL_starGiftUnique2.resell_amount != null && !A1(this.a, tL_starGiftUnique2)) {
                                        l61Var.setFilled(true);
                                        m2(tL_starGiftUnique);
                                        l61Var.setOnClickListener(new lza(this, (byte) 2));
                                    } else if (!this.l2 || this.Q1 == null || this.A2 == null || s1() < 0 || this.A2.b(s1()) < 0) {
                                        l61Var.setFilled(true);
                                        l61Var.i(jh6.M0(2131747489, null), !this.Z2, true);
                                        l61Var.g(null, !this.Z2);
                                        l61Var.setOnClickListener(new lza(this, (byte) 3));
                                    } else {
                                        l61Var.setFilled(false);
                                        int b14 = this.A2.b(s1());
                                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                        spannableStringBuilder7.append((CharSequence) jh6.M0(2131749796, null));
                                        Object obj3 = this.A2.get(b14);
                                        if (!(obj3 instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj3).gift) == null || (document = starGift.getDocument()) == null) {
                                            z2 = true;
                                        } else {
                                            spannableStringBuilder7.append((CharSequence) " e");
                                            z2 = true;
                                            spannableStringBuilder7.setSpan(new an(document, l61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                        }
                                        l61Var.i(spannableStringBuilder7, this.Z2 ^ z2, z2);
                                        l61Var.g(null, this.Z2 ^ z2);
                                        l61Var.setOnClickListener(new mza(this, b14, (byte) 0));
                                    }
                                    this.k1.setTitle(this.Q2);
                                    o2bVar2 = this.J2;
                                    if (o2bVar2 == null) {
                                        boolean z12 = this.K2;
                                        nza nzaVar = new nza(this, (byte) 0);
                                        nza nzaVar2 = new nza(this, (byte) 1);
                                        ArrayList arrayList = o2bVar2.f;
                                        z2b z2bVar5 = o2bVar2.a;
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique4 = o2bVar2.l;
                                        if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                            z3 = o2bVar2.o;
                                        } else if (z12) {
                                            lf0 upgradeImageView = z2bVar5.getUpgradeImageView();
                                            r2b r2bVar = z2bVar5.c;
                                            TL_stars.starGiftAttributeModel upgradeImageViewAttribute = z2bVar5.getUpgradeImageViewAttribute();
                                            TL_stars.starGiftAttributePattern upgradePatternAttribute = z2bVar5.getUpgradePatternAttribute();
                                            TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = z2bVar5.getUpgradeBackdropAttribute();
                                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) o5b.i(tL_starGiftUnique2.attributes, cls3);
                                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) o5b.i(tL_starGiftUnique2.attributes, cls4);
                                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) o5b.i(tL_starGiftUnique2.attributes, cls5);
                                            o2bVar2.o = true;
                                            o2bVar2.l = tL_starGiftUnique2;
                                            o2bVar2.r = nzaVar;
                                            o2bVar2.s = nzaVar2;
                                            o2bVar2.t = (float) Math.random();
                                            o2bVar2.m = System.currentTimeMillis();
                                            o2bVar2.n = 0.0f;
                                            o2bVar2.p = false;
                                            o2bVar2.q = false;
                                            o2bVar2.o = true;
                                            k2b k2bVar = o2bVar2.h;
                                            if (k2bVar != null) {
                                                k2bVar.a();
                                            }
                                            m2b m2bVar = new m2b(r2bVar, stargiftattributemodel2);
                                            if (r2bVar.isAttachedToWindow() && m2bVar.c) {
                                                m2bVar.d.I();
                                            }
                                            o2bVar2.h = new k2b(new i2b(o2bVar2, (byte) 0), o2bVar2.e, new m2b(upgradeImageView, upgradeImageViewAttribute), m2bVar, 0.9f, o2bVar2.t > 0.5f ? 3 : 2);
                                            k2b k2bVar2 = o2bVar2.i;
                                            if (k2bVar2 != null) {
                                                k2bVar2.a();
                                            }
                                            o2bVar2.i = new k2b(new i2b(o2bVar2, (byte) 0), o2bVar2.g, new n2b(upgradePatternAttribute), new n2b(stargiftattributepattern), 1.0f, o2bVar2.t > 0.5f ? 2 : 1);
                                            k2b k2bVar3 = o2bVar2.j;
                                            if (k2bVar3 != null) {
                                                k2bVar3.a();
                                            }
                                            o2bVar2.j = new k2b(new i2b(o2bVar2, (byte) 0), arrayList, new l2b(upgradeBackdropAttribute), new l2b(stargiftattributebackdrop2), 0.5f, o2bVar2.t > 0.5f ? 2 : 1);
                                            k2b k2bVar4 = o2bVar2.k;
                                            if (k2bVar4 != null) {
                                                k2bVar4.a();
                                            }
                                            o2bVar2.k = new k2b(new i2b(o2bVar2, (byte) 0), arrayList, new l2b(upgradeBackdropAttribute), new l2b(stargiftattributebackdrop2), 1.25f, o2bVar2.t > 0.5f ? 2 : 1);
                                            o2bVar2.b();
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            z2b z2bVar6 = z2bVar2;
                                            z2bVar6.b.setAlpha(0.0f);
                                            z2bVar6.c.setAlpha(1.0f);
                                            l61Var.i(jh6.M0(2131749372, null), true, true);
                                            l61Var.setFilled(true);
                                            l61Var.setOnClickListener(new lza(this, (byte) 4));
                                            int length4 = ((d3b) this.O2.d).N2.length - 1;
                                            ye9 ye9Var = this.j1;
                                            ye9Var.z0(length4);
                                            ye9Var.post(new nza(this, (byte) 2));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                l61Var.setFilled(true);
                                l61Var.i(jh6.M0(2131750387, null), !this.Z2, true);
                                l61Var.g(null, !this.Z2);
                                l61Var.setOnClickListener(new lza(this, b13));
                            }
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.k1.setTitle(this.Q2);
                        o2bVar2 = this.J2;
                        if (o2bVar2 == null) {
                        }
                    } else {
                        charSequence2 = stargiftattributemodel.name;
                    }
                }
                charSequence = charSequence2;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                z2b z2bVar42 = z2bVar;
                z2bVar42.h(0, spannableStringBuilder, charSequence, e2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.h3 = null;
                qrb qrbVar2 = this.Z1;
                qrbVar2.removeAllViews();
                if (z) {
                }
                V0(o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                V0(o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                V0(o5b.i(tL_starGiftUnique.attributes, cls));
                if (!z) {
                }
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails != null) {
                }
                if (this.d3 != null) {
                }
                o2bVar = this.J2;
                l61 l61Var2 = this.b2;
                if (o2bVar != null) {
                }
                byte b132 = 1;
                if (this.d3 != null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.k1.setTitle(this.Q2);
                o2bVar2 = this.J2;
                if (o2bVar2 == null) {
                }
            }
        } else {
            charSequence = r08.c(this.d3).e();
        }
        i2 = 1;
        if (tL_textWithEntities != null) {
        }
        spannable = null;
        z2b z2bVar422 = z2bVar;
        z2bVar422.h(0, spannableStringBuilder, charSequence, e2(tL_starGiftUnique.released_by), null, tLObject, spannable);
        this.h3 = null;
        qrb qrbVar22 = this.Z1;
        qrbVar22.removeAllViews();
        if (z) {
        }
        V0(o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
        V0(o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
        V0(o5b.i(tL_starGiftUnique.attributes, cls));
        if (!z) {
        }
        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
        if (stargiftattributeoriginaldetails != null) {
        }
        if (this.d3 != null) {
        }
        o2bVar = this.J2;
        l61 l61Var22 = this.b2;
        if (o2bVar != null) {
        }
        byte b1322 = 1;
        if (this.d3 != null) {
        }
        tL_starGiftUnique2 = tL_starGiftUnique;
        this.k1.setTitle(this.Q2);
        o2bVar2 = this.J2;
        if (o2bVar2 == null) {
        }
    }

    public final long m1() {
        TLRPC.Peer peer;
        ca7 ca7Var = this.B2;
        if (ca7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? fi3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.O1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
            if (tL_starGiftUnique != null) {
                return fi3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = ca7Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? fi3.n(peer2) : ca7Var.P3() ? ca7.B0(this.B2.k) : djc.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return fi3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return fi3.n(peer3);
        }
        return 0L;
    }

    public final void m2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        hk resellAmount = tL_starGiftUnique.getResellAmount(ik.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        ik ikVar = ik.b;
        l61 l61Var = this.b2;
        if (z) {
            l61Var.i(t7b.u1(t7b.W0(jh6.a0(null, null, 2131745801, tL_starGiftUnique.getResellAmount(ikVar).d()), true), true), !this.Z2, true);
            l61Var.g(q08.p(tL_starGiftUnique) ? null : t7b.U0(jh6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.Z2);
            return;
        }
        l61Var.i(t7b.U0(jh6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.Z2, true);
        hk resellAmount2 = tL_starGiftUnique.getResellAmount(ikVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && q08.g(this.a, tL_starGiftUnique, w1())) {
            r4 = t7b.u1(t7b.W0(jh6.a0(null, null, 2131745802, resellAmount2.d()), true), true);
        }
        l61Var.g(r4, !this.Z2);
    }

    public final TL_stars.StarGift n1() {
        ca7 ca7Var = this.B2;
        if (ca7Var != null) {
            TLRPC.Message message = ca7Var.k;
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

    public final void n2() {
        z2b z2bVar = this.W1;
        z2bVar.P = true;
        m1b m1bVar = this.X1;
        m1bVar.setPadding(m1bVar.getPaddingLeft(), am.M(18.0f), m1bVar.getPaddingRight(), m1bVar.getPaddingBottom());
        qrb qrbVar = this.Z1;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qrbVar.getLayoutParams();
        marginLayoutParams.bottomMargin = am.M(9.33f);
        qrbVar.setLayoutParams(marginLayoutParams);
        z2bVar.d[0].setOnClickListener(new lza(this, (byte) 14));
        hc6 hc6Var = z2bVar.E[0];
        if (hc6Var != null) {
            hc6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final String o1() {
        TL_stars.StarGift n1 = n1();
        if (!(n1 instanceof TL_stars.TL_starGiftUnique)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) n1).title);
        sb.append(" #");
        return xz6.m(r3.num, ',', sb);
    }

    public final void o2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = djc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= TLObject.FLAG_12;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.W1.setWalletDisplayed(z);
        B2();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.a).b(this, ru7.J3);
        ru7.f(this.a).b(this, ru7.e4);
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        z2b z2bVar;
        b2b b2bVar;
        if (this.W2.c(4) && (z2bVar = this.W1) != null && (b2bVar = z2bVar.N) != null) {
            if (b2bVar.i0) {
                return;
            }
            if (b2bVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.u2 || this.W2.b <= 0 || this.b2.R || this.l3) {
            super.onBackPressed();
            return;
        }
        ca7 ca7Var = this.B2;
        if (ca7Var != null) {
            i2(ca7Var, null);
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                k2(savedStarGift, this.A2);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
                if (tL_starGiftUnique != null) {
                    j2(this.C2, tL_starGiftUnique, this.A2);
                }
            }
        }
        x2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.a).n(this, ru7.J3);
        ru7.f(this.a).n(this, ru7.e4);
    }

    public final void p2(boolean z) {
        int s1 = s1();
        if (s1 >= 0) {
            int i = (z ? 1 : -1) + s1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < s1 : i2 > s1)) {
                i = i2;
            }
            g5b g5bVar = this.A2;
            Object obj = (g5bVar == null || i < 0 || i >= g5bVar.e()) ? null : this.A2.get(i);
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
                o25 o25Var = new o25(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (this.W1.P) {
                    o25Var.n2();
                }
                zj9 zj9Var = this.M2;
                if (zj9Var != null) {
                    o25Var.M2 = zj9Var;
                }
                if (this.d2) {
                    o25Var.d2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    o25Var.k2((TL_stars.SavedStarGift) obj, this.A2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    o25Var.j2(tL_starGiftUnique.slug, tL_starGiftUnique, this.A2);
                }
                am.E2(o25Var.b);
                if (z) {
                    this.U1 = o25Var;
                } else {
                    this.T1 = o25Var;
                }
            }
        }
    }

    public final TL_stars.InputSavedStarGift q1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.O1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = li7.s1(this.a).j1(j);
            ca7 ca7Var = this.B2;
            if (ca7Var == null || (message3 = ca7Var.k) == null) {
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
        ca7 ca7Var2 = this.B2;
        if (ca7Var2 != null && (message2 = ca7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                li7 s1 = li7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                tL_inputSavedStarGiftChat2.peer = s1.j1(peer != null ? fi3.n(peer) : ca7.B0(this.B2.k));
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (ca7Var2 != null && (message = ca7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                li7 s12 = li7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                tL_inputSavedStarGiftChat3.peer = s12.j1(peer2 != null ? fi3.n(peer2) : ca7.B0(this.B2.k));
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        ca7 ca7Var3 = this.B2;
        if (ca7Var3 != null) {
            TLRPC.Message message4 = ca7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = ca7Var3.f1();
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

    public final void q2() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        TLRPC.Peer peer = x1.owner_id;
        if (peer == null) {
            peer = x1.host_id;
        }
        long n = fi3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(x1.title);
        sb.append(" #");
        this.w2.setText(jh6.a0(null, null, 2131749774, xz6.m(x1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131749776, null));
        if (n == djc.h(this.a).e() && !djc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            wo2 wo2Var = this.S2;
            if (wo2Var == null) {
                wo2Var = new wo2(R.drawable.msg_mini_lock3, 0);
                this.S2 = wo2Var;
            }
            spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        l61 l61Var = this.b2;
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new lza(this, (byte) 11));
        this.W1.setWearPreview(li7.s1(this.a).b2(n));
        x2(2, false, null);
        this.u2 = true;
    }

    public final String r1() {
        TL_stars.StarGift n1 = n1();
        if (!(n1 instanceof TL_stars.TL_starGiftUnique) || n1.slug == null) {
            return null;
        }
        return li7.s1(this.a).P2 + "/nft/" + n1.slug;
    }

    public final void r2(CharSequence charSequence) {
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

    public final int s1() {
        int indexOf;
        g5b g5bVar = this.A2;
        if (g5bVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift != null) {
            indexOf = g5bVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = g5bVar.indexOf(tL_starGiftUnique);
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

    public final void s2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        xl5 xl5Var = this.w3;
        if ((xl5Var != null && xl5Var.W && this.x3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof kua)) {
                return;
            } else {
                layout = ((kua) view).getLayout();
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
            if (!(view instanceof kua)) {
                return;
            }
            kua kuaVar = (kua) view;
            primaryHorizontal = (kuaVar.getRightDrawableWidth() / 2.0f) + kuaVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        p1b p1bVar = this.P1;
        p1bVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        xl5 xl5Var2 = this.w3;
        if (xl5Var2 != null) {
            xl5Var2.f(true);
            this.w3 = null;
        }
        xl5 xl5Var3 = new xl5(getContext(), 3);
        xl5Var3.q(!z);
        xl5Var3.u(charSequence);
        xl5Var3.p(0.0f, (iArr[0] + primaryHorizontal) - (am.M(16.0f) + this.s0));
        xl5Var3.setTranslationY(((iArr[1] - am.M(100.0f)) - (view.getHeight() / 2.0f)) + am.M((z ? 18 : 0) + 4.33f));
        xl5Var3.d = 3000L;
        xl5Var3.setPadding(am.M(16.0f) + this.s0, 0, am.M(16.0f) + this.s0, 0);
        xl5Var3.r0 = new nh(xl5Var3, (byte) 8);
        xl5Var3.w();
        p1bVar.addView(xl5Var3, b1f.c(100.0f, -1));
        this.w3 = xl5Var3;
        this.x3 = view;
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        ca7 ca7Var;
        TLRPC.Message message;
        String str;
        if (li7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null && (str = this.C2) != null && this.D2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new fv8(this, nftitem, str, (byte) 19));
        }
        if (this.C2 != null && this.D2 == null) {
            ce ceVar = new ce(3, null, getContext());
            ceVar.r(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.C2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new dr7(this, ceVar, (byte) 27));
        } else if (this.z2 == null && (ca7Var = this.B2) != null && (message = ca7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        ce ceVar2 = new ce(3, null, getContext());
                        ceVar2.r(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new fv8(this, tL_messageActionStarGift, ceVar2, (byte) 17));
                        return;
                    }
                    if (q1() != null) {
                        ce ceVar3 = new ce(3, null, getContext());
                        ceVar3.r(500L);
                        o5b.v(this.a, false).J(q1(), new yn9(this, ceVar3, (byte) 10));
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
        am.r3(this, 0, false, null);
    }

    public final TL_stars.SavedStarGift t1(boolean z) {
        int s1 = s1();
        if (s1 >= 0) {
            int i = (z ? 1 : -1) + s1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < s1 : i2 > s1)) {
                i = i2;
            }
            g5b g5bVar = this.A2;
            Object obj = (g5bVar == null || i < 0 || i >= g5bVar.e()) ? null : this.A2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final void t2(int i, Context context, boolean z) {
        LinearLayout j = gp9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = am.M(64.0f);
        int i2 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.w0(i2, this.H0));
        dxb M2 = hxb.M(i2);
        ewb ewbVar = this.H0;
        frameLayout.setBackground(K);
        hxb.j(frameLayout, K, M2, null, ewbVar);
        j.addView(frameLayout, b1f.t(64, 64, 49, 0, 6, 0, 0));
        ca9 ca9Var = new ca9(context);
        ca9Var.setScaleType(ImageView.ScaleType.CENTER);
        ca9Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(ca9Var, b1f.r(64, 64, 17));
        ca9Var.d();
        TextView b = e9f.b(context, 20.0f, jwb.G6, true, null);
        b.setGravity(17);
        b.setText(jh6.M0(z ? 2131749946 : 2131749852, null));
        j.addView(b, b1f.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = e9f.b(context, 14.0f, jwb.F6, false, null);
        b2.setGravity(17);
        b2.setText(jh6.a0(null, null, z ? 2131749947 : 2131749853, jh6.c0(Math.max(10, i))));
        j.addView(b2, b1f.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        alertDialog$Builder.o();
    }

    public final TL_stars.TL_starGiftUnique u1(boolean z) {
        int s1 = s1();
        if (s1 >= 0) {
            int i = (z ? 1 : -1) + s1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < s1 : i2 > s1)) {
                i = i2;
            }
            g5b g5bVar = this.A2;
            Object obj = (g5bVar == null || i < 0 || i >= g5bVar.e()) ? null : this.A2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final boolean u2() {
        if (!q08.p(x1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = jh6.M0(2131749859, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131749452, null);
        if (c1()) {
            alertDialog$Builder.j(jh6.M0(2131750387, null), new c0b(this, (byte) 2));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    public final boolean v2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!zr8.A(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || q08.p(tL_starGiftUnique)) {
            return false;
        }
        c D = c.D(this.a);
        return c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address);
    }

    public final long w1() {
        if (this.D2 != null && this.E2) {
            long j = this.O1;
            if (j != 0) {
                return j;
            }
        }
        return djc.h(this.a).e();
    }

    public final void w2(boolean z, ce ceVar, u11 u11Var, Runnable runnable) {
        u11Var.d();
        djc h = djc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            W1(z, u11Var, runnable);
        } else {
            z1(tmppassword2.tmp_password, null, z, new da5(this, z, u11Var, runnable, ceVar));
        }
    }

    public final TL_stars.TL_starGiftUnique x1() {
        TL_stars.StarGift n1 = n1();
        if (n1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) n1;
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
    public final void x2(int i, boolean z, cb8 cb8Var) {
        int i2;
        xl5 xl5Var;
        o2b o2bVar;
        ValueAnimator valueAnimator = this.X2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.X2 = null;
        }
        z2b z2bVar = this.W1;
        if (i != 1) {
            am.r(z2bVar.q0);
        }
        if (!this.Z2) {
            this.V2 = Float.valueOf(this.P1.b());
        }
        e2b e2bVar = this.W2;
        this.W2 = new e2b(e2bVar == null ? (byte) 0 : e2bVar.b, i);
        wy0 wy0Var = this.O2;
        int finalHeight = z2bVar.getFinalHeight();
        int l1 = l1();
        if (this.W2.d(1)) {
            FrameLayout frameLayout = this.h2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                wy0Var.H(finalHeight, l1 + i2);
                if (this.W2.b == 0 && (o2bVar = this.J2) != null) {
                    o2bVar.c();
                }
                e2b e2bVar2 = this.W2;
                m1b m1bVar = this.x2;
                m1b m1bVar2 = this.v2;
                m1b m1bVar3 = this.m2;
                m1b m1bVar4 = this.X1;
                if (z) {
                    e2bVar2.c = 1.0f;
                    L1();
                    m1bVar4.setVisibility(i == 0 ? 0 : 8);
                    m1bVar3.setVisibility(i == 1 ? 0 : 8);
                    m1bVar2.setVisibility(i == 2 ? 0 : 8);
                    m1bVar.setVisibility(i != 3 ? 8 : 0);
                    z2();
                    if (cb8Var != null) {
                        cb8Var.run();
                    }
                } else {
                    m1bVar4.setVisibility(e2bVar2.b(0) ? 0 : 8);
                    m1bVar3.setVisibility(this.W2.b(1) ? 0 : 8);
                    m1bVar2.setVisibility(this.W2.b(2) ? 0 : 8);
                    m1bVar.setVisibility(this.W2.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.X2 = ofFloat;
                    ofFloat.addUpdateListener(new oaa(this, (byte) 12));
                    this.X2.addListener(new f1b(this, i, cb8Var));
                    this.X2.setInterpolator(r63.h);
                    this.X2.setDuration(320L);
                    this.X2.start();
                    e2b e2bVar3 = this.W2;
                    lf0[] lf0VarArr = z2bVar.d;
                    byte b = e2bVar3.a;
                    byte b2 = e2bVar3.b;
                    if (b != b2) {
                        z99 y = lf0VarArr[b].getImageReceiver().y();
                        z99 y2 = lf0VarArr[b2].getImageReceiver().y();
                        if (y2 != null && y != null) {
                            y2.P(false, y.p());
                        }
                    }
                }
                xl5Var = this.w3;
                if (xl5Var == null) {
                    xl5Var.f(true);
                    this.w3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        wy0Var.H(finalHeight, l1 + i2);
        if (this.W2.b == 0) {
            o2bVar.c();
        }
        e2b e2bVar22 = this.W2;
        m1b m1bVar5 = this.x2;
        m1b m1bVar22 = this.v2;
        m1b m1bVar32 = this.m2;
        m1b m1bVar42 = this.X1;
        if (z) {
        }
        xl5Var = this.w3;
        if (xl5Var == null) {
        }
    }

    public final boolean y1(boolean z) {
        return (t1(z) == null && u1(z) == null) ? false : true;
    }

    public final void y2(boolean z) {
        d3b d3bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        li7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean F1 = F1(this.a, x1());
        boolean z2 = !F1;
        boolean F12 = F1(this.a, x1());
        l61 l61Var = this.b2;
        if (F12) {
            li7.s1(this.a).v5(m1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            d3bVar = this;
        } else {
            long m1 = m1();
            if (m1 >= 0) {
                if (!djc.h(this.a).p()) {
                    e41 P = j().P(R.raw.star_premium_2, am.Q2(jh6.M0(2131750378, null), -1, 2, new nza(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                li7 s1 = li7.s1(this.a);
                l61Var.setLoading(true);
                li7.s1(this.a).G0().a(m1, new vcc((Object) this, (Object) s1, m1, (byte) 8));
                return;
            }
            d3bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = x1.id;
            li7.s1(d3bVar.a).v5(d3bVar.m1(), tL_inputEmojiStatusCollectible, x1, null);
        }
        y2b y2bVar = d3bVar.W1.J[1];
        if (F1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750380;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750377;
        }
        y2bVar.a(i, jh6.M0(i2, null), true);
        if (d3bVar.u2) {
            d3bVar.dismiss();
            return;
        }
        cb8 cb8Var = new cb8((byte) 15, (Object) d3bVar, z2);
        if (d3bVar.W2.c(0)) {
            cb8Var.run();
        } else {
            d3bVar.x2(0, true, cb8Var);
        }
        l61Var.i(jh6.M0(2131747489, null), !d3bVar.Z2, true);
        l61Var.g(null, !d3bVar.Z2);
        l61Var.setOnClickListener(new lza(d3bVar, (byte) 16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, da5 da5Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift q1 = q1();
        if (q1 == null) {
            if (da5Var != null) {
                da5Var.a(Boolean.FALSE);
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
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new bk1(this, da5Var, twoStepVerificationActivity, z));
    }

    public final void z2() {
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
}
