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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class pcb extends k01 implements r18 {
    public static final /* synthetic */ int C3 = 0;
    public final xab A2;
    public pr5 A3;
    public boolean B2;
    public View B3;
    public TL_stars.SavedStarGift C2;
    public seb D2;
    public ug7 E2;
    public String F2;
    public TL_stars.TL_starGiftUnique G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public bcb M2;
    public boolean N2;
    public zab O2;
    public boolean P2;
    public cs9 Q2;
    public final long R1;
    public final int[] R2;
    public final abb S1;
    public kz0 S2;
    public final wab T1;
    public int T2;
    public final jr4 U1;
    public String U2;
    public final View V1;
    public gt9 V2;
    public i75 W1;
    public mq2 W2;
    public i75 X1;
    public boolean X2;
    public final yab Y1;
    public pab Y2;
    public final lcb Z1;
    public Float Z2;
    public final xab a2;
    public rbb a3;
    public final mi6 b2;
    public ValueAnimator b3;
    public final q1c c2;
    public mq2 c3;
    public final mi6 d2;
    public boolean d3;
    public final f71 e2;
    public TL_wallet.nftItem e3;
    public final f71 f2;
    public ebd f3;
    public boolean g2;
    public fbd g3;
    public y65 h2;
    public TL_wallet.walletTransaction h3;
    public final FrameLayout i2;
    public final LinearLayout i3;
    public final mi6 j2;
    public final TextView j3;
    public final FrameLayout k2;
    public final TextView k3;
    public final View l2;
    public View l3;
    public final FrameLayout m2;
    public q99 m3;
    public ncb n2;
    public boolean n3;
    public boolean o2;
    public Boolean o3;
    public final xab p2;
    public boolean p3;
    public final ec[] q2;
    public ArrayList q3;
    public final View r2;
    public ArrayList r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final ck2 t2;
    public boolean t3;
    public final TextView u2;
    public TLRPC.PaymentForm u3;
    public final LinearLayout v2;
    public final mq2[] v3;
    public final ck2 w2;
    public final u8b w3;
    public boolean x2;
    public int x3;
    public final xab y2;
    public Boolean y3;
    public final TextView z2;
    public boolean z3;

    public pcb(Context context, int i, long j, f6c f6cVar, View view) {
        super(context, null, false, false, f6cVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.a3 = new rbb(0, 0);
        this.d3 = true;
        this.v3 = new mq2[1];
        this.w3 = new u8b(this, (byte) 16);
        this.z3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, cm.M(82.0f) / (cm.q.y + cm.m));
        this.w = true;
        this.b = new la6((byte) 27, context, this);
        abb abbVar = new abb(this, context);
        this.S1 = abbVar;
        wab wabVar = new wab(this, context);
        this.T1 = wabVar;
        wabVar.setAdapter(new ap0((byte) 7, context, this));
        C2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = j6c.b5;
        m7c.h(i2, f6cVar, view2);
        FrameLayout.LayoutParams e = zdf.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(wabVar, zdf.e(-1, -1, v18.D1));
        G(i2);
        cm.E2(this.m1);
        abbVar.addView(this.m1, zdf.e(-1, -1, v18.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        xab xabVar = new xab(this, context, (byte) 0);
        this.a2 = xabVar;
        xabVar.setOrientation(1);
        xabVar.setPadding(cm.M(14.0f) + this.v0, cm.M(16.0f), cm.M(14.0f) + this.v0, cm.M(68.0f));
        abbVar.addView(xabVar, zdf.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.i3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.j3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        xv2.t(textView, 1, 40.0f);
        int i4 = j6c.xi;
        m7c.X(textView, i4, f6cVar);
        linearLayout.addView(textView, zdf.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.k3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, j6c.t6, f6cVar);
        linearLayout.addView(textView2, zdf.t(-1, 20, 1, 0, 3, 0, 0));
        xabVar.addView(linearLayout, zdf.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        mi6 mi6Var = new mi6(context, f6cVar);
        this.b2 = mi6Var;
        int i5 = j6c.k5;
        m7c.X(mi6Var, i5, f6cVar);
        mi6Var.setTextSize(1, 12.0f);
        mi6Var.setGravity(17);
        mi6Var.setLineSpacing(cm.M(2.0f), 1.0f);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        mi6Var.setDisablePaddingsOffsetY(true);
        xabVar.addView(mi6Var, zdf.t(-2, -2, 1, 4, -2, 4, 16));
        mi6Var.setVisibility(8);
        q1c q1cVar = new q1c(context, f6cVar);
        this.c2 = q1cVar;
        xabVar.addView(q1cVar, zdf.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        mi6 mi6Var2 = new mi6(context, f6cVar);
        this.d2 = mi6Var2;
        m7c.X(mi6Var2, i5, f6cVar);
        mi6Var2.setTextSize(1, 12.0f);
        mi6Var2.setGravity(17);
        mi6Var2.setLineSpacing(cm.M(2.0f), 1.0f);
        m7c.G(mi6Var2, i4, f6cVar);
        mi6Var2.setDisablePaddingsOffsetY(true);
        mi6Var2.setPadding(cm.M(5.0f), 0, cm.M(5.0f), 0);
        xabVar.addView(mi6Var2, zdf.t(-2, -2, 1, 4, 2, 4, 8));
        mi6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(12.0f), cm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = j6c.c6;
        w2a V = j6c.V(j6c.u0(i6, f6cVar), 21, 21);
        i7c M = m7c.M(i6);
        linearLayout2.setBackground(V);
        m7c.j(linearLayout2, V, null, M, f6cVar);
        ck2 ck2Var = new ck2(24, f6cVar, context);
        this.w2 = ck2Var;
        int i7 = j6c.b7;
        int i8 = j6c.d7;
        int i9 = j6c.e7;
        ck2Var.b(i7, i8, i9);
        ck2Var.setDrawUnchecked(true);
        ck2Var.a(false, false);
        ck2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ck2Var, zdf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = j6c.d5;
        m7c.X(textView3, i10, f6cVar);
        xv2.q(14.0f, 1, 2131750316, textView3, null);
        linearLayout2.addView(textView3, zdf.t(-2, -2, 16, 9, 0, 0, 0));
        xabVar.addView(linearLayout2, zdf.t(-2, -2, 1, 0, -4, 0, 4));
        nkf.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new v8b(this, (byte) 26));
        linearLayout2.setVisibility(8);
        xab xabVar2 = new xab(this, context, (byte) 1);
        this.p2 = xabVar2;
        xabVar2.setOrientation(1);
        xabVar2.setPadding(cm.M(4.0f) + this.v0, cm.M(24.0f), cm.M(4.0f) + this.v0, cm.M(66.0f));
        abbVar.addView(xabVar2, zdf.e(-1, -1, 55));
        ec[] ecVarArr = {r8, r8, r8};
        this.q2 = ecVarArr;
        ec ecVar = new ec(f6cVar, context, false);
        ecVar.a(R.drawable.menu_feature_unique, on6.M0(2131749778, null), on6.M0(2131749277, null));
        xabVar2.addView(ecVarArr[0], zdf.o(-1, -2));
        ec ecVar2 = new ec(f6cVar, context, false);
        ecVar2.a(R.drawable.menu_feature_tradable, on6.M0(2131749772, null), on6.M0(2131749275, null));
        xabVar2.addView(ecVarArr[1], zdf.o(-1, -2));
        ec ecVar3 = new ec(f6cVar, context, false);
        ecVar3.a(R.drawable.menu_wear, on6.M0(2131749272, null), on6.M0(2131749273, null));
        xabVar2.addView(ecVarArr[2], zdf.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = j6c.X6;
        m7c.h(i11, f6cVar, view3);
        xabVar2.addView(view3, zdf.n(1.0f / cm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(12.0f), cm.M(8.0f));
        linearLayout3.setOrientation(0);
        w2a V2 = j6c.V(j6c.u0(i6, f6cVar), 6, 6);
        i7c M2 = m7c.M(i6);
        linearLayout3.setBackground(V2);
        m7c.j(linearLayout3, V2, null, M2, f6cVar);
        ck2 ck2Var2 = new ck2(24, f6cVar, context);
        this.t2 = ck2Var2;
        ck2Var2.b(i7, i8, i9);
        ck2Var2.setDrawUnchecked(true);
        ck2Var2.a(false, false);
        ck2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(ck2Var2, zdf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        m7c.X(textView4, i10, f6cVar);
        xv2.q(14.0f, 1, 2131750324, textView4, null);
        linearLayout3.addView(textView4, zdf.t(-2, -2, 16, 9, 0, 0, 0));
        xabVar2.addView(linearLayout3, zdf.t(-2, -2, 1, 0, 0, 0, 4));
        nkf.b(linearLayout3, 0.025f, 1.5f);
        xab xabVar3 = new xab(this, context, (byte) 2);
        this.y2 = xabVar3;
        xabVar3.setOrientation(1);
        xabVar3.setPadding(cm.M(4.0f) + this.v0, cm.M(20.0f), cm.M(4.0f) + this.v0, cm.M(66.0f));
        abbVar.addView(xabVar3, zdf.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        m7c.X(textView5, i10, f6cVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(cm.o());
        xabVar3.addView(textView5, zdf.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        m7c.X(textView6, i10, f6cVar);
        textView6.setTextSize(1, 14.0f);
        le9.q(textView6, 17, null, 2131749747);
        xabVar3.addView(textView6, zdf.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(f6cVar, context, false);
        ecVar4.a(R.drawable.menu_feature_unique, on6.M0(2131749753, null), on6.M0(2131749754, null));
        xabVar3.addView(r6[0], zdf.o(-1, -2));
        ec ecVar5 = new ec(f6cVar, context, false);
        ecVar5.a(R.drawable.menu_feature_cover, on6.M0(2131749751, null), on6.M0(2131749752, null));
        xabVar3.addView(r6[1], zdf.o(-1, -2));
        ec ecVar6 = new ec(f6cVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(R.drawable.menu_verification, on6.M0(2131749749, null), on6.M0(2131749750, null));
        xabVar3.addView(ecVarArr2[2], zdf.o(-1, -2));
        xab xabVar4 = new xab(this, context, (byte) 3);
        this.A2 = xabVar4;
        xabVar4.setOrientation(1);
        xabVar4.setPadding(cm.M(4.0f) + this.v0, cm.M(10.0f), cm.M(4.0f) + this.v0, cm.M(92.0f));
        abbVar.addView(xabVar4, zdf.e(-1, -1, 55));
        ec ecVar7 = new ec(f6cVar, context, false);
        ecVar7.a(R.drawable.menu_feature_unique, on6.M0(2131749698, null), on6.M0(2131749699, null));
        xabVar4.addView(r7[0], zdf.o(-1, -2));
        ec ecVar8 = new ec(f6cVar, context, false);
        ecVar8.a(R.drawable.menu_random, on6.M0(2131749696, null), on6.M0(2131749697, null));
        xabVar4.addView(r7[1], zdf.o(-1, -2));
        ec ecVar9 = new ec(f6cVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(R.drawable.menu_feature_affect, on6.M0(2131749694, null), on6.M0(2131749695, null));
        xabVar4.addView(ecVarArr3[2], zdf.o(-1, -2));
        xabVar.setAlpha(1.0f);
        xabVar2.setAlpha(0.0f);
        xabVar3.setAlpha(0.0f);
        xabVar4.setAlpha(0.0f);
        lcb lcbVar = new lcb(context, f6cVar, new u8b(this, (byte) 17), new v8b(this, (byte) 27), new v8b(this, (byte) 28), new v8b(this, (byte) 29), new hab(this, (byte) 0), new hab(this, (byte) 1), new hab(this, (byte) 2), new hab(this, (byte) 3));
        this.Z1 = lcbVar;
        lcbVar.Q.c.setOnClickListener(new v8b(this, (byte) 23));
        int i12 = this.v0;
        lcbVar.setPadding(i12, 0, i12, 0);
        abbVar.addView(lcbVar, zdf.e(-1, -2, 55));
        zs zsVar = this.l1;
        this.I1 = true;
        zsVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        m7c.h(i2, f6cVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        m7c.h(i11, f6cVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, zdf.a(-1.0f, 1.0f / cm.p, 55));
        f71 f = cyb.f(24, f6cVar, context, true);
        this.e2 = f;
        f.i(on6.M0(2131747437, null), false, true);
        f.g(null, false);
        FrameLayout.LayoutParams d = zdf.d(-1, 48.0f, v18.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = cm.M(14.0f) + this.v0;
        d.rightMargin = cm.M(14.0f) + this.v0;
        frameLayout.addView(f, d);
        abbVar.addView(frameLayout, zdf.e(-1, 72, 87));
        f71 f71Var = new f71(f6cVar, context, true);
        f71Var.setRoundRadius(24);
        f71Var.e();
        this.f2 = f71Var;
        f71Var.i(on6.M0(2131749648, null), false, true);
        f71Var.setVisibility(8);
        f71Var.setOnClickListener(new v8b(this, (byte) 24));
        FrameLayout.LayoutParams d2 = zdf.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(f71Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        m7c.h(i2, f6cVar, frameLayout2);
        mi6 mi6Var3 = new mi6(context, null);
        this.j2 = mi6Var3;
        mi6Var3.setTextSize(1, 12.0f);
        m7c.X(mi6Var3, i4, f6cVar);
        m7c.G(mi6Var3, i4, f6cVar);
        mi6Var3.setGravity(17);
        frameLayout2.addView(mi6Var3, zdf.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        abbVar.addView(frameLayout2, zdf.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new xu7(this, (byte) 29));
        linearLayout3.setOnClickListener(new v8b(this, (byte) 25));
        jr4 jr4Var = new jr4(context);
        this.U1 = jr4Var;
        abbVar.addView(jr4Var, zdf.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(cm.M(6.0f) + this.v0, 0, cm.M(6.0f) + this.v0, 0);
        abbVar.addView(frameLayout3, zdf.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        cm.E2(this.n1);
        abbVar.addView(this.n1, zdf.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        yab yabVar = new yab(context);
        this.Y1 = yabVar;
        abbVar.addView(yabVar, zdf.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        cm.n2(new nx9(yabVar, (byte) 9), 12.0f, 12, arrayList);
    }

    public static boolean B1(int i, TL_stars.StarGift starGift) {
        if (!j88.p(starGift)) {
            return false;
        }
        hs hsVar = ep7.s1(i).q4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !hsVar.s.f;
    }

    public static boolean D1(int i, long j) {
        return j >= 0 ? ztc.h(i).e() == j : dg2.w(5, ep7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean E1(int i, long j) {
        if (j >= 0) {
            return ztc.h(i).e() == j;
        }
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
        return M0 != null && M0.creator;
    }

    public static boolean G1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = gl3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(q1c q1cVar, String str, String str2, float f, float f2, f6c f6cVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return q1cVar.g(str, str2, null, null);
        }
        float M = cm.M(f);
        TextView sabVar = new sab(q1cVar.getContext(), M);
        sabVar.setTypeface(cm.q1("fonts/rmono.ttf"));
        int i = 0;
        sabVar.setTextSize(0, M);
        sabVar.setLineSpacing(cm.O(f2), 1.0f);
        m7c.X(sabVar, j6c.A6, f6cVar);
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
                spannableStringBuilder.setSpan(new bw4(j6c.s6, f6cVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        sabVar.setText(spannableStringBuilder);
        return q1cVar.d(sabVar, str);
    }

    public static void U0(q1c q1cVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = on6.M0(2131750314, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = on6.M0(2131750307, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = on6.M0(2131750315, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        q1cVar.f(str, starGiftAttribute.name, w1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void e2(e eVar) {
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        vh0 vh0Var = new vh0();
        vh0Var.a = true;
        S.showAsSheet(eVar, vh0Var);
    }

    public static SpannableStringBuilder h2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new mq2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new mq2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        cm.L2(spannableStringBuilder, spannableString, "👌");
        cm.L2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean j1(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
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

    public static boolean k1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
        if (tL_starGiftUnique == tL_starGiftUnique2) {
            return true;
        }
        if (tL_starGiftUnique != null) {
            return tL_starGiftUnique.id == tL_starGiftUnique2.id || TextUtils.equals(tL_starGiftUnique.slug, tL_starGiftUnique2.slug);
        }
        return false;
    }

    public static String l1(int i) {
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        on6 D0 = on6.D0();
        return on6.a0(null, null, 2131742202, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String q1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? on6.M0(2131750117, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return ny6.k(r3.num, ',', sb);
    }

    public static String w1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return on6.M0(2131749351, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return on6.M0(2131749352, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return on6.M0(2131749354, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return on6.M0(2131749353, null);
        }
        if (!(starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
            return "";
        }
        int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        return i <= 0 ? "<0.1%" : fc.R0(i);
    }

    @Override // jz0
    public final boolean A() {
        if (this.a3.c(4) && this.Z1.Q.m0) {
            return false;
        }
        return this.f0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, of5 of5Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift r1 = r1();
        if (r1 == null) {
            if (of5Var != null) {
                of5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TL_stars.withdrawStarGift withdrawstargift = new TL_stars.withdrawStarGift();
            withdrawstargift.keep_on_profile = this.z3;
            withdrawstargift.stargift = r1;
            withdrawstargift.tmp_password = bArr;
            getstargiftwithdrawalurl = withdrawstargift;
        } else {
            TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl2 = new TL_stars.getStarGiftWithdrawalUrl();
            getstargiftwithdrawalurl2.stargift = r1;
            getstargiftwithdrawalurl2.tmp_password = bArr;
            getstargiftwithdrawalurl = getstargiftwithdrawalurl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new al1(this, of5Var, twoStepVerificationActivity, z));
    }

    public final void A2(boolean z) {
        pcb pcbVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null) {
            return;
        }
        ep7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean G1 = G1(this.a, y1());
        boolean z2 = !G1;
        boolean G12 = G1(this.a, y1());
        f71 f71Var = this.e2;
        if (G12) {
            ep7.s1(this.a).v5(n1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            pcbVar = this;
        } else {
            long n1 = n1();
            if (n1 >= 0) {
                if (!ztc.h(this.a).p()) {
                    w41 P = j().P(R.raw.star_premium_2, cm.Q2(on6.M0(2131750350, null), -1, 2, new u8b(this, (byte) 9), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                ep7 s1 = ep7.s1(this.a);
                f71Var.setLoading(true);
                ep7.s1(this.a).G0().a(n1, new pnc((Object) this, (Object) s1, n1, (byte) 8));
                return;
            }
            pcbVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = y1.id;
            ep7.s1(pcbVar.a).v5(pcbVar.n1(), tL_inputEmojiStatusCollectible, y1, null);
        }
        je9 je9Var = pcbVar.Z1.M[1];
        if (G1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750352;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750349;
        }
        je9Var.a(i, on6.M0(i2, null), true);
        if (pcbVar.x2) {
            pcbVar.dismiss();
            return;
        }
        lb8 lb8Var = new lb8((byte) 15, (Object) pcbVar, z2);
        if (pcbVar.a3.c(0)) {
            lb8Var.run();
        } else {
            pcbVar.z2(0, true, lb8Var);
        }
        f71Var.i(on6.M0(2131747437, null), !pcbVar.d3, true);
        f71Var.g(null, !pcbVar.d3);
        f71Var.setOnClickListener(new v8b(pcbVar, (byte) 17));
    }

    @Override // jz0
    public final boolean B(MotionEvent motionEvent) {
        if (this.a3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        kz0 kz0Var = new kz0(this, (byte) 10);
        this.S2 = kz0Var;
        return kz0Var;
    }

    public final void B2() {
        FrameLayout frameLayout = this.k2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.m2;
        FrameLayout frameLayout3 = this.i2;
        if (visibility != 0) {
            frameLayout3.setTranslationY(0.0f);
            frameLayout.setTranslationY(0.0f);
            frameLayout2.setTranslationY(0.0f);
        } else {
            frameLayout3.setTranslationY(this.a3.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.a3.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.a3.a(1) * (-frameLayout.getMeasuredHeight()));
        }
    }

    public final boolean C1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c D = c.D(this.a);
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                return peer != null && gl3.n(peer) == ztc.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, y) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void C2() {
        boolean z1 = z1(false);
        wab wabVar = this.T1;
        wabVar.setPosition(z1 ? 1 : 0);
        wabVar.D(false);
        if (this.D2 == null || z1(true) || this.D2.e() >= this.D2.c()) {
            return;
        }
        this.D2.a();
    }

    @Override // k01
    public final int D0() {
        return cm.M(12.0f);
    }

    public final void D2() {
        TL_stars.TL_starGiftUnique y1 = y1();
        TL_wallet.nftItem nftitem = this.e3;
        LinearLayout linearLayout = this.v2;
        if (nftitem == null || y1 == null) {
            linearLayout.setVisibility(8);
            return;
        }
        this.b2.setVisibility(8);
        this.d2.setVisibility(8);
        linearLayout.setVisibility(0);
        this.w2.a(y1.host_id != null, linearLayout.isAttachedToWindow());
    }

    @Override // k01
    public final CharSequence E0() {
        return this.U2;
    }

    public final TL_wallet.nftItem E2() {
        TL_wallet.nftItem nftitem = this.e3;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique y1 = y1();
        if (!x2(y1)) {
            return null;
        }
        c D = c.D(this.a);
        if (y1 == null || TextUtils.isEmpty(y1.gift_address)) {
            return null;
        }
        ArrayList arrayList = D.B().b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) obj;
            if (c.b(nftitem2.address, y1.gift_address)) {
                return nftitem2;
            }
        }
        TL_wallet.nftItem nftitem3 = new TL_wallet.nftItem();
        nftitem3.address = y1.gift_address;
        nftitem3.owner_address = D.y();
        nftitem3.index = "";
        nftitem3.name = y1.title + " #" + y1.num;
        nftitem3.gift = y1;
        return nftitem3;
    }

    public final boolean F1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!wz8.B(tL_starGiftUnique) || !j88.p(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.e3 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || gl3.n(peer) != ztc.h(this.a).e()) {
            return !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.D(this.a).y());
        }
        return true;
    }

    public final void H1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.G2 = tL_starGiftUnique;
        l2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void I1(ee eeVar, ug7 ug7Var) {
        eeVar.dismiss();
        this.J2 = true;
        i2(ug7Var, null);
        super.show();
    }

    public final void J1(ee eeVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            eeVar.dismiss();
            this.L2 = true;
            k2(savedStarGift, null);
            super.show();
            return;
        }
        eeVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            w41 Q = d51.b0(S).Q(R.raw.error, 36, on6.M0(2131748234, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void K1(long j) {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (this.e2.U || y1 == null || B1(this.a, y1) || F1(y1)) {
            return;
        }
        if (j88.p(y1) && !ep7.s1(this.a).q4.x0.f) {
            e S = LaunchActivity.S();
            dismiss();
            if (S != null) {
                S.presentFragment(new c0c());
                return;
            }
            return;
        }
        if (j88.p(y1)) {
            if (this.G2 == null || !this.H2 || j == ztc.h(this.a).e()) {
                Y0(y1, j, null, true, null);
                return;
            }
            e65 e65Var = new e65(getContext(), this.K0, y1, j);
            e65Var.D1 = new yp1((Object) this, (Object) e65Var, (Object) y1, j, (byte) 9);
            e65Var.show();
            return;
        }
        kk kkVar = y1.resale_ton_only ? kk.b : kk.a;
        if (this.G2 == null || !this.H2 || j == ztc.h(this.a).e()) {
            this.e2.setLoading(true);
            afb.u(this.a, kkVar).E(y1, j, null, true, new c9b(this, null, kkVar, y1, j, null, true));
        } else {
            e65 e65Var2 = new e65(getContext(), this.K0, y1, j);
            e65Var2.D1 = new tq1(this, e65Var2, y1, j, kkVar, (byte) 4);
            e65Var2.show();
        }
    }

    public final void L1() {
        pab pabVar = this.Y2;
        if (pabVar != null && !pabVar.L) {
            pabVar.dismiss();
        }
        String s1 = s1();
        pab pabVar2 = new pab(this, getContext(), s1, s1, this.K0);
        this.Y2 = pabVar2;
        pabVar2.m2 = new it8(this, (byte) 20);
        pabVar2.show();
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
    public final void M1() {
        TL_stars.TL_starGiftUnique y1;
        this.a2.setAlpha(this.a3.a(0));
        this.p2.setAlpha(this.a3.a(1));
        this.y2.setAlpha(this.a3.a(2));
        this.A2.setAlpha(this.a3.a(3));
        float a = 1.0f - this.a3.a(4);
        FrameLayout frameLayout = this.i2;
        frameLayout.setAlpha(a);
        rbb rbbVar = this.a3;
        lcb lcbVar = this.Z1;
        lcbVar.d(rbbVar);
        ImageView imageView = lcbVar.V;
        if (this.a3.c(0) && (y1 = y1()) != null && !y1.crafted && E1(this.a, gl3.n(y1.owner_id))) {
            ug7 ug7Var = this.E2;
            if (ug7Var != null) {
                TLRPC.Message message = ug7Var.k;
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
            imageView.setVisibility(r4);
            abb abbVar = this.S1;
            float b = abbVar.b();
            this.Y1.setAlpha(this.a3.a(0) * Utilities.l(cm.A1(b - r6.getHeight(), 0.0f, cm.M(32.0f))));
            abbVar.c();
            abbVar.invalidate();
            frameLayout.setVisibility(this.a3.c(4) ? 8 : 0);
            B2();
        }
        int i = 8;
        imageView.setVisibility(i);
        abb abbVar2 = this.S1;
        float b2 = abbVar2.b();
        this.Y1.setAlpha(this.a3.a(0) * Utilities.l(cm.A1(b2 - r6.getHeight(), 0.0f, cm.M(32.0f))));
        abbVar2.c();
        abbVar2.invalidate();
        frameLayout.setVisibility(this.a3.c(4) ? 8 : 0);
        B2();
    }

    public final void N1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        if (getContext() == null) {
            return;
        }
        if (tL_error == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            d51.c0("NULL_ERROR");
            return;
        }
        byte b = 1;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new fab(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                j88.v(getContext(), this.a, this.K0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                d51.e0(tL_error);
                return;
            } else {
                cyb.v(null, 2131750641, d51.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = on6.M0(2131749813, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(cm.M(24.0f), cm.M(2.0f), cm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = j6c.d5;
        m7c.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((on6.a0 ? 5 : 3) | 48);
        textView.setText(cm.V2(on6.M0(2131749817, null)));
        linearLayout.addView(textView, zdf.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(on6.a0 ? cm.M(11.0f) : 0, cm.M(9.0f), on6.a0 ? 0 : cm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        m7c.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((on6.a0 ? 5 : 3) | 48);
        textView2.setText(cm.V2(on6.M0(2131749816, null)));
        if (on6.a0) {
            linearLayout2.addView(textView2, zdf.o(-1, -2));
            linearLayout2.addView(imageView, zdf.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, zdf.o(-2, -2));
            linearLayout2.addView(textView2, zdf.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(on6.a0 ? cm.M(11.0f) : 0, cm.M(9.0f), on6.a0 ? 0 : cm.M(11.0f), 0);
        m7c.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        m7c.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((on6.a0 ? 5 : 3) | 48);
        textView3.setText(cm.V2(on6.M0(2131749815, null)));
        if (on6.a0) {
            linearLayout3.addView(textView3, zdf.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, zdf.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, zdf.o(-2, -2));
            linearLayout3.addView(textView3, zdf.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(on6.M0(2131749812, null), new ffa(this, (byte) 18));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            m7c.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            le9.q(textView4, (on6.a0 ? i : 3) | 48, null, 2131749814);
            linearLayout.addView(textView4, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(on6.M0(2131747437, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(eeVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    public final void O1() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null) {
            return;
        }
        if (!j88.A(y1)) {
            fhb.r1(getContext(), this.a, y1, new mab(this, y1, (byte) 2), this.K0);
        } else if (d1()) {
            T1();
        } else {
            j88.v(getContext(), this.a, this.K0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(y1.fixed_sale));
        }
    }

    @Override // k01
    public final boolean P0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ed A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P1() {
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
        ebd ebdVar = this.f3;
        if (ebdVar != null) {
            i = ((e) ebdVar.c).currentAccount;
            if (!zdd.G(i, ebdVar.a.slug)) {
                ebd ebdVar2 = this.f3;
                zdd zddVar = ebdVar2.c.s0;
                if (zddVar == null || (nftitem = ebdVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(zddVar.T0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    d51 j3 = j();
                    f6c f6cVar = this.K0;
                    TL_stars.TL_starGiftUnique y1 = y1();
                    ArrayList arrayList2 = new ArrayList(ep7.s1(i2).q4.A0.f);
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
                        if (y1 == null || (str4 = y1.title) == null || !lowerCase.equals(str4.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase(locale))) {
                            afb v = afb.v(i2, z);
                            v.U();
                            ArrayList arrayList4 = v.H;
                            int size2 = arrayList4.size();
                            ArrayList arrayList5 = arrayList4;
                            int i5 = z;
                            while (i5 < size2) {
                                Object obj = arrayList5.get(i5);
                                int i6 = i5 + 1;
                                tL_starGiftUnique = y1;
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
                                y1 = tL_starGiftUnique;
                                str7 = str2;
                                i5 = i6;
                            }
                            tL_starGiftUnique = y1;
                            j = 0;
                            str = null;
                            if (str != null) {
                                str = str6.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
                            }
                            String str9 = str;
                            SpannableString spannableString = new SpannableString(str9);
                            spannableString.setSpan(new rab(new boolean[1], i2, context, f6cVar, j, str9, str6), 0, spannableString.length(), 33);
                            arrayList3.add(spannableString);
                            z = 0;
                            i3 = i4;
                            y1 = tL_starGiftUnique;
                        } else {
                            str3 = y1.title;
                            j2 = y1.gift_id;
                            tL_starGiftUnique = y1;
                        }
                        str = str3;
                        j = j2;
                        if (str != null) {
                        }
                        String str92 = str;
                        SpannableString spannableString2 = new SpannableString(str92);
                        spannableString2.setSpan(new rab(new boolean[1], i2, context, f6cVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        y1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = on6.V(null, null, 2131742622, objArr);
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
                        V = on6.V(null, null, 2131742623, spannableStringBuilder, y40.g(1, arrayList3));
                    }
                    w41 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    a41 a41Var = M.e;
                    if (a41Var instanceof d41) {
                        TextView textView = ((d41) a41Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            ebd ebdVar3 = this.f3;
            dismiss();
            Objects.requireNonNull(ebdVar3);
            cm.g3(new cla(ebdVar3, (byte) 25), 250L);
        }
    }

    public final void Q1() {
        if (ztc.h(this.a).p() && (G1(this.a, y1()) || this.X2)) {
            A2(false);
            return;
        }
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null) {
            return;
        }
        TLRPC.Peer peer = y1.owner_id;
        if (peer == null) {
            peer = y1.host_id;
        }
        long n = gl3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(y1.title);
        sb.append(" #");
        this.z2.setText(on6.a0(null, null, 2131749746, ny6.k(y1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131749748, null));
        if (!ztc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            mq2 mq2Var = this.W2;
            if (mq2Var == null) {
                mq2Var = new mq2(R.drawable.msg_mini_lock3, 0);
                this.W2 = mq2Var;
            }
            spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        f71 f71Var = this.e2;
        f71Var.i(spannableStringBuilder, true, true);
        f71Var.g(null, true);
        f71Var.setOnClickListener(new v8b(this, (byte) 11));
        this.Z1.setWearPreview(ep7.s1(this.a).b2(n));
        z2(2, true, null);
    }

    public final void R1(boolean z) {
        int i;
        ug7 ug7Var = this.E2;
        int i2 = 0;
        if (ug7Var != null) {
            TLRPC.Message message = ug7Var.k;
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
            alertDialog$Builder.a.V = on6.M0(2131749690, null);
            alertDialog$Builder.a.X = on6.a0(null, null, 2131749691, on6.x(i, true));
            y40.v(null, 2131747437, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(y1.gift_address) && !ep7.s1(this.a).q4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = on6.M0(2131749705, null);
            alertDialog$Builder2.a.X = on6.M0(2131749706, null);
            y40.v(null, 2131747437, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, y1.gift_id, y1.getDocument(), y1.title);
            if (a1()) {
                obb obbVar = this.Z1.Q;
                TL_stars.TL_starGiftUnique y12 = y1();
                if (y12 == null) {
                    obbVar.getClass();
                } else {
                    while (true) {
                        mbb[] mbbVarArr = obbVar.n;
                        if (i2 >= mbbVarArr.length) {
                            break;
                        }
                        mbb mbbVar = mbbVarArr[i2];
                        TL_stars.StarGift starGift = mbbVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            mbbVar.a(y12, true);
                            break;
                        }
                        i2++;
                    }
                    obbVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new b9b(this, b));
        if (this.V2 == null) {
            gt9 gt9Var = new gt9(this.a, y1.gift_id);
            this.V2 = gt9Var;
            gt9Var.a();
        }
        this.Z1.Q.setOnAddGift(new mab(this, y1, b));
        this.Z1.Q.setOnClose(new jab(this, (byte) 2));
        this.Z1.Q.setOnPendingTap(new jab(this, (byte) 3));
        z2(4, true, null);
    }

    public final void S1(long j) {
        byte b = 0;
        if (j <= 0 || !muc.c(ep7.s1(this.a).Y1(j))) {
            new u75(getContext(), this.a, j, null, new z8b(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, cm.V2(on6.a0(null, null, 2131743264, gl3.s(j)))).k(false);
        }
    }

    public final void T1() {
        TL_stars.TL_starGiftUnique y1 = y1();
        byte b = 0;
        if (y1 == null || !y1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = on6.M0(2131750189, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131749558, null);
            alertDialog$Builder.j(on6.M0(2131750359, null), new l9b(this, b));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (d1()) {
            q88 q88Var = new q88(this.a, this.K0, new g9b(this, r5, y1, (byte) 1), getContext());
            q88[] q88VarArr = {q88Var};
            kk kkVar = kk.b;
            long j = y1.getResellAmount(kkVar).b;
            q88Var.t1 = true;
            q88Var.u1 = j;
            q88Var.q1.setText(on6.M0(2131750189, null));
            if (j > 0) {
                String b2 = jk.j(j, kkVar).b();
                EditTextBoldCursor editTextBoldCursor = q88Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                q88Var.v1 = true;
                editTextBoldCursor.setText(b2);
                q88Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            q88Var.x0(q88Var.r1);
            q88VarArr[0].show();
        }
    }

    public final void U1() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (d1()) {
            q88[] q88VarArr = new q88[1];
            q88VarArr[0] = new q88(this.a, this.K0, new g9b(this, q88VarArr, y1, (byte) 0), getContext());
            hs hsVar = ep7.s1(this.a).q4;
            q88 q88Var = q88VarArr[0];
            boolean z = (y1 == null || !y1.onchain_sale) ? hsVar.t.f : y1.fixed_sale;
            q88Var.w1 = z;
            if (!q88Var.t1) {
                q88Var.q1.setText(on6.M0(z ? 2131749433 : 2131749420, null));
            }
            q88Var.x0(q88Var.r1);
            q88VarArr[0].show();
        }
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        bcb bcbVar;
        Runnable runnable;
        Runnable y49Var;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = on6.M0(2131750314, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = on6.M0(2131750307, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = on6.M0(2131750315, null);
            c = 0;
        }
        if (this.N2 || ((bcbVar = this.M2) != null && bcbVar.o)) {
            gcb gcbVar = new gcb(getContext(), this.K0, new b9b(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            q1c q1cVar = this.c2;
            tableRow.addView(new p1c(q1cVar, M0), layoutParams);
            tableRow.addView(new n1c(q1cVar, gcbVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            q1cVar.addView(tableRow);
            bcb bcbVar2 = this.M2;
            if (bcbVar2 != null) {
                if (c == 0) {
                    bcbVar2.d = gcbVar;
                }
                if (c == 1) {
                    bcbVar2.c = gcbVar;
                }
                if (c == 2) {
                    bcbVar2.b = gcbVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        b71[] b71VarArr = new b71[1];
        Integer[] numArr = new Integer[1];
        String w1 = w1(starGiftAttribute.rarity, numArr);
        boolean z = this.Q2 != null && (o1() instanceof TL_stars.TL_starGiftUnique);
        if (z) {
            y49Var = new gka((Object) this, (Object) starGiftAttribute, (byte) 22);
        } else {
            if (!(starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
                runnable = null;
                TableRow f = this.c2.f(M0, starGiftAttribute.name, w1, runnable, numArr[0]);
                b71VarArr[0] = (b71) ((n1c) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof n1c) {
                    n1c n1cVar = (n1c) childAt;
                    if (n1cVar.getChildCount() > 0 && (n1cVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) n1cVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (c71 c71Var : (c71[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), c71.class)) {
                                c71Var.n = cm.M(1.0f);
                                int u0 = j6c.u0(j6c.C6, this.K0);
                                Integer num = c71Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(u0);
                                    c71Var.f = num;
                                }
                                c71Var.h = num.intValue() == u0 ? 0.12f : 0.14f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new w9b(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), cm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    ea1 ea1Var = new ea1(getContext(), j6c.u0(j6c.C6, this.K0));
                    ea1Var.setContentDescription(on6.M0(2131749658, null));
                    ea1Var.setOnClickListener(new wya(f, (byte) 5));
                    nkf.b(ea1Var, 0.15f, 1.5f);
                    viewGroup.addView(ea1Var, zdf.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new lq3(runnable, (byte) 9));
                return;
            }
            y49Var = new y49((Object) this, (Object) zArr, (Object) starGiftAttribute, (Object) b71VarArr, (byte) 28);
        }
        runnable = y49Var;
        TableRow f2 = this.c2.f(M0, starGiftAttribute.name, w1, runnable, numArr[0]);
        b71VarArr[0] = (b71) ((n1c) f2.getChildAt(1)).getChildAt(0);
        if (z) {
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (d1()) {
            Context context = getContext();
            int i = this.a;
            f6c f6cVar = this.K0;
            f71 f71Var = this.e2;
            Objects.requireNonNull(f71Var);
            hi7 hi7Var = new hi7(f71Var, (byte) 7);
            d51 j = j();
            u8b u8bVar = new u8b(this, (byte) 10);
            HashMap hashMap = j88.a;
            if (y1 == null || TextUtils.isEmpty(y1.slug)) {
                return;
            }
            TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
            cancelstargiftonchainsale.slug = y1.slug;
            j88.s(context, i, cancelstargiftonchainsale, Boolean.valueOf(y1.fixed_sale), f6cVar, hi7Var, j, new xf5(y1, context, i, f6cVar, j88.j(y1), u8bVar), null);
        }
    }

    public final void W0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        f6c f6cVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(imageView, i3, f6cVar, mode);
        linearLayout.addView(imageView, zdf.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = j6c.l5;
        m7c.X(textView, i4, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, zdf.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            m7c.s(imageView2, i4, this.K0, mode);
            linearLayout.addView(imageView2, zdf.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void W1(long j) {
        pr5 pr5Var = this.A3;
        if (pr5Var != null) {
            pr5Var.f(true);
            this.A3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S == null || muc.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == ztc.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            afb.v(this.a, false).M(n1());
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
            afb.v(this.a, false).M(n1());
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
                k2(savedStarGift2, this.D2);
                this.q3 = null;
                this.N2 = false;
                seb sebVar = this.D2;
                if (sebVar != null) {
                    sebVar.d();
                } else {
                    afb.v(this.a, false).M(this.R1);
                }
                cm.f3(runnable);
                return;
            }
        }
        if (this.D2 == null) {
            afb.v(this.a, false).M(n1());
        }
        this.N2 = true;
        this.C2 = null;
        this.B2 = false;
        ug7 ug7Var = new ug7(this.a, message, false, false);
        ug7Var.S5();
        i2(ug7Var, this.D2);
        this.q3 = null;
        this.N2 = false;
        cm.f3(runnable);
    }

    public final void X1(boolean z, k21 k21Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        wh whVar = new wh((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = whVar;
        twoStepVerificationActivity.d0 = p1();
        twoStepVerificationActivity.F0(new eza(this, runnable, k21Var, twoStepVerificationActivity));
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, e65 e65Var) {
        d51 j2;
        seb sebVar = this.D2;
        if (e65Var != null) {
            az0 az0Var = e65Var.c;
            cm.w1(az0Var.findFocus());
            j2 = new d51(az0Var, this.K0);
        } else {
            j2 = j();
        }
        byte b = 0;
        j88.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.K0, new i9b(this, e65Var, b), j2, new j9b(this, e65Var, b), new k9b(sebVar, tL_starGiftUnique, (byte) 0), null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y1() {
        int i;
        TLRPC.Message message;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        int i2;
        int i3;
        TLRPC.Message message2;
        TLRPC.Message message3;
        pr5 pr5Var = this.A3;
        if (pr5Var != null) {
            pr5Var.f(true);
            this.A3 = null;
        }
        if (w2()) {
            return;
        }
        ug7 ug7Var = this.E2;
        if (ug7Var != null && (message3 = ug7Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    ug7 ug7Var2 = this.E2;
                    if (ug7Var2 != null && (message2 = ug7Var2.k) != null) {
                        TLRPC.MessageAction messageAction2 = message2.action;
                        if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            i3 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_transfer_at;
                            v2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    TL_stars.SavedStarGift savedStarGift = this.C2;
                    i3 = savedStarGift != null ? savedStarGift.can_transfer_at : 0;
                    v2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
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
                        int f = currentTime <= i2 ? 0 : le9.f(Math.max(0, i2 - currentTime), 86400.0f, 1);
                        w65 w65Var = new w65();
                        w65Var.a = on6.M0(2131749827, null);
                        w65Var.c = true;
                        w65Var.d = f;
                        w65Var.e = new eh(this, currentTime, i2, f, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        y65 y65Var = new y65(context2, i4, false, kl0.a(i4).b(), null, w65Var, this.K0);
                        y65[] y65VarArr = {y65Var};
                        y65Var.show();
                        return;
                    }
                }
                ug7 ug7Var3 = this.E2;
                if (ug7Var3 == null || (message = ug7Var3.k) == null) {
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
                        w65 w65Var2 = new w65();
                        w65Var2.a = on6.M0(2131749827, null);
                        w65Var2.c = true;
                        w65Var2.d = f;
                        w65Var2.e = new eh(this, currentTime2, i2, f, y65VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        y65 y65Var2 = new y65(context22, i42, false, kl0.a(i42).b(), null, w65Var2, this.K0);
                        y65[] y65VarArr2 = {y65Var2};
                        y65Var2.show();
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

    public final boolean Z0() {
        TLRPC.Peer peer;
        if (r1() == null) {
            return false;
        }
        ug7 ug7Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (ug7Var != null) {
            TLRPC.MessageAction messageAction = ug7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!ug7Var.T3() || ((ug7.B0(this.E2.k) > ztc.h(this.a).e() ? 1 : (ug7.B0(this.E2.k) == ztc.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && E1(this.a, gl3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) ep7.s1(this.a).q4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                int g = ((int) ep7.s1(this.a).q4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i = this.a;
                long j = this.R1;
                if (E1(i, j)) {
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
    public final void Z1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, yvc yvcVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder V2;
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
            str = muc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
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
        linearLayout.addView(new qbb(getContext(), y1, chat), zdf.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        m7c.X(textView, j6c.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            V2 = spannableStringBuilder;
        } else {
            V2 = cm.V2(j2 > 0 ? on6.K("Gift2TransferPriceText", (int) j2, ',', p1(), gl3.s(j)) : on6.a0(null, null, 2131749826, p1(), str));
        }
        textView.setText(V2);
        linearLayout.addView(textView, zdf.t(-1, -2, 48, 24, 4, 24, 4));
        q1c q1cVar = new q1c(getContext(), this.K0);
        U0(q1cVar, afb.i(y1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(q1cVar, afb.i(y1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(q1cVar, afb.i(y1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(y1.slug) && (y1.flags & 256) != 0) {
            yj0.h();
            q1cVar.g(on6.M0(2131749294, null), y40.i("~", yj0.f(y1.value_currency, yj0.h().g(y1.value_currency), y1.value_amount, true)), null, null);
        }
        linearLayout.addView(q1cVar, zdf.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? fhb.b1(on6.a0(null, null, 2131749833, Integer.valueOf((int) j2))) : on6.M0(2131749834, null), new c92(yvcVar, (byte) 3));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.Y0 = z;
        eeVar.show();
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null || y1.crafted || j88.p(y1) || !E1(this.a, gl3.n(y1.owner_id))) {
            return false;
        }
        ug7 ug7Var = this.E2;
        if (ug7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                i = savedStarGift.can_craft_at;
            }
        }
        TLRPC.Message message = ug7Var.k;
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

    public final void a2(long j, yvc yvcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            ug7 ug7Var = this.E2;
            if (ug7Var == null || (message = ug7Var.k) == null) {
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
        Z1(j, j2, null, true, yvcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b1() {
        if (this.e3 == null && r1() != null) {
            ug7 ug7Var = this.E2;
            if (ug7Var != null) {
                TLRPC.Message message = ug7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean T3 = ug7Var.T3();
                            boolean z = ug7.B0(this.E2.k) == ztc.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return E1(this.a, gl3.n(peer));
                            }
                            if (!T3 || z) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                TL_stars.SavedStarGift savedStarGift = this.C2;
                if (savedStarGift != null) {
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (!(starGift2 instanceof TL_stars.TL_starGift) || starGift2.limited || starGift2.availability_total > 0 || starGift2.auction || savedStarGift.refunded || !E1(this.a, this.R1)) {
                    }
                }
            }
        }
        return false;
    }

    public final void b2() {
        TL_stars.InputSavedStarGift r1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        pr5 pr5Var = this.A3;
        if (pr5Var != null) {
            pr5Var.f(true);
            this.A3 = null;
        }
        if (this.b3 != null || (r1 = r1()) == null) {
            return;
        }
        ug7 ug7Var = this.E2;
        long j4 = this.R1;
        if (ug7Var != null) {
            TLRPC.MessageAction messageAction = ug7Var.k.action;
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
            z4 = tL_messageActionStarGift.prepaid_upgrade ? gl3.n(tL_messageActionStarGift.from_id) != this.E2.a1() : tL_messageActionStarGift.upgrade_separate;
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
            textView.setText(on6.M0(z3 ? 2131750325 : 2131750326, null));
        } else if (z2) {
            textView.setText(on6.M0(2131750323, null));
        } else {
            textView.setText(on6.M0(2131750324, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        ck2 ck2Var = this.t2;
        ck2Var.a(z5, false);
        if (this.q3 == null) {
            afb.v(this.a, false).H(j2, new z8b(this, (byte) 2));
        } else if (j3 > j || this.u3 != null) {
            c2();
            return;
        }
        if (j3 > j || this.u3 != null) {
            return;
        }
        this.t3 = true;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        if (TextUtils.isEmpty(str)) {
            TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = ck2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = r1;
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ep7.s1(this.a).j1(j4);
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = ty0.u(this.K0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new oab(this, (byte) 0));
    }

    public final boolean c1() {
        ArrayList<TL_stars.StarsAmount> arrayList;
        String y;
        TL_stars.TL_starGiftUnique y1;
        TLRPC.Peer peer;
        if (this.h3 == null) {
            int i = this.a;
            TL_stars.TL_starGiftUnique y12 = y1();
            boolean z = (this.e3 == null && !C1(y1()) && ((y1 = y1()) == null || (peer = y1.host_id) == null || gl3.n(peer) != ztc.h(this.a).e())) ? false : true;
            HashMap hashMap = r78.a;
            if (y12 != null && !TextUtils.isEmpty(y12.gift_address) && !TextUtils.isEmpty(y12.owner_address) && !TextUtils.isEmpty(y12.slug) && !z && y12.offer_min_amount > 0 && (((arrayList = y12.resell_amount) == null || arrayList.isEmpty()) && ep7.s1(i).q4.x0.f)) {
                long n = gl3.n(y12.owner_id);
                if ((n == 0 || n != ztc.h(i).e()) && (TextUtils.isEmpty(y12.owner_address) || (y = c.D(i).y()) == null || !c.b(y12.owner_address, y))) {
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
    public final void c2() {
        long j;
        boolean z;
        boolean z2;
        byte b;
        int i;
        String M0;
        String M02;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        ug7 ug7Var = this.E2;
        if (ug7Var != null) {
            TLRPC.MessageAction messageAction = ug7Var.k.action;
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
        if (this.q3 != null) {
            if (j > 0 || this.u3 != null) {
                long j2 = 0;
                if (this.u3 != null) {
                    for (int i2 = 0; i2 < this.u3.invoice.prices.size(); i2++) {
                        j2 += this.u3.invoice.prices.get(i2).amount;
                    }
                }
                bcb bcbVar = this.M2;
                lcb lcbVar = this.Z1;
                if (bcbVar == null) {
                    bcbVar = new bcb(lcbVar);
                    this.M2 = bcbVar;
                }
                ArrayList arrayList = this.q3;
                lcb lcbVar2 = bcbVar.a;
                ArrayList arrayList2 = bcbVar.g;
                ArrayList arrayList3 = bcbVar.f;
                ArrayList arrayList4 = bcbVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((zbb) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = afb.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    zbb zbbVar = new zbb(lcbVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (lcbVar2.isAttachedToWindow() && zbbVar.c) {
                        zbbVar.d.H();
                    }
                    arrayList4.add(zbbVar);
                }
                ArrayList j4 = afb.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new ybb((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = afb.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new acb((TL_stars.starGiftAttributePattern) obj4));
                }
                lcbVar.setPreviewingAttributes(this.q3);
                long j6 = this.R1;
                if (z) {
                    z2 = true;
                    lcbVar.i(1, on6.M0(2131749986, null), on6.a0(null, null, 2131749987, gl3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    lcbVar.i(1, on6.M0(2131749764, null), on6.M0(2131749765, null), null);
                }
                f71 f71Var = this.e2;
                f71Var.setFilled(z2);
                f71Var.g(null, z2);
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.s3 != null) {
                        for (int i7 = 0; i7 < this.s3.size(); i7++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) this.s3.get(i7);
                            if (starGiftUpgradePrice.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    ArrayList arrayList5 = this.r3;
                    FrameLayout frameLayout = this.k2;
                    if (arrayList5 == null || starGiftUpgradePrice == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.j2.setText(cm.H2(cm.Q2("**" + on6.M0(2131749783, null) + "**", -1, 0, new u8b(this, (byte) 5), null), false, cm.M(0.6666667f), cm.M(0.66f)));
                    }
                    B2();
                    mq2[] mq2VarArr = this.v3;
                    if (z) {
                        f71Var.i(fhb.c1(on6.a0(null, null, 2131749991, Long.valueOf(j2)), 1.13f, mq2VarArr), true, true);
                    } else {
                        f71Var.i(fhb.c1(on6.a0(null, null, 2131749790, Long.valueOf(j2)), 1.13f, mq2VarArr), true, true);
                    }
                } else {
                    f71Var.i(on6.M0(2131751776, null), true, true);
                }
                f71Var.setOnClickListener(new v8b(this, (byte) 14));
                View view = this.r2;
                ec[] ecVarArr = this.q2;
                LinearLayout linearLayout = this.s2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    ec ecVar = ecVarArr[0];
                    String M03 = on6.M0(2131749778, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = on6.a0(null, null, 2131749990, gl3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = on6.M0(2131749780, null);
                    }
                    ecVar.a(R.drawable.menu_feature_unique, M03, M0);
                    ec ecVar2 = ecVarArr[i];
                    String M04 = on6.M0(2131749775, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = gl3.r(this.a, j6);
                        M02 = on6.a0(null, null, 2131749989, objArr);
                    } else {
                        M02 = on6.M0(2131749777, null);
                    }
                    ecVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ecVarArr[b].a(R.drawable.menu_feature_tradable, on6.M0(2131749772, null), z ? on6.a0(null, null, 2131749988, gl3.r(this.a, j6)) : on6.M0(2131749774, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ecVarArr[0].a(R.drawable.menu_feature_unique, on6.M0(2131749778, null), on6.M0(2131749277, null));
                    ecVarArr[1].a(R.drawable.menu_feature_tradable, on6.M0(2131749772, null), on6.M0(2131749275, null));
                    ecVarArr[2].a(R.drawable.menu_wear, on6.M0(2131749272, null), on6.M0(2131749273, null));
                }
                cm.f3(new y8b(this, j2, b));
            }
        }
    }

    public final boolean d1() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null || TextUtils.isEmpty(y1.slug)) {
            return false;
        }
        if (this.e3 == null && !F1(y1) && !C1(y1) && (!j88.A(y1) || !D1(this.a, gl3.n(y1.owner_id)))) {
            return false;
        }
        hs hsVar = ep7.s1(this.a).q4;
        if (hsVar.x0.f) {
            return hsVar.s.f || hsVar.t.f || F1(y1);
        }
        return false;
    }

    public final void d2() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (w2() || E2() == null || y1 == null || TextUtils.isEmpty(y1.slug)) {
            return;
        }
        w65 w65Var = new w65();
        w65Var.a = on6.M0(2131749827, null);
        w65Var.b = true;
        w65Var.e = new kab(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        y65 y65Var = new y65(context, i, false, kl0.a(i).b(), null, w65Var, this.K0);
        y65[] y65VarArr = {y65Var};
        y65Var.show();
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.J3;
        lcb lcbVar = this.Z1;
        if (i != i3) {
            if (i == v18.e4) {
                lcbVar.setInWallet(this.h3 == null && this.e3 == null && x2(y1()));
                return;
            }
            return;
        }
        if (this.D2 == ((reb) objArr[1])) {
            obb obbVar = lcbVar.Q;
            if (obbVar == null || !obbVar.m0) {
                C2();
            }
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        if (this.a3.c(4) && this.Z1.Q.m0) {
            return;
        }
        gt9 gt9Var = this.V2;
        if (gt9Var != null) {
            gt9Var.b();
            this.V2 = null;
        }
        w41.h(this.c);
        bcb bcbVar = this.M2;
        if (bcbVar != null) {
            bcbVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        TL_stars.TL_starGiftUnique y1 = y1();
        return (!this.g2 || !this.H2 || this.G2 == null || y1 == null || y1.resell_amount == null || x1() != ztc.h(this.a).e() || B1(this.a, y1) || F1(y1)) ? false : true;
    }

    public final void f1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = on6.M0(2131750191, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131750192, null);
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 != null && !TextUtils.isEmpty(y1.slug)) {
            alertDialog$Builder.j(on6.M0(2131747411, null), new lab(this, y1, (byte) 1));
        }
        wz8.z(null, 2131752564, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder f2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = gl3.q(ep7.s1(this.a).b2(gl3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return cm.Q2(on6.a0(null, null, 2131749967, y40.i("@", q)), -1, 0, new f9b(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void g1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, k21 k21Var, y65 y65Var) {
        TL_wallet.nftItem E2 = E2();
        TL_stars.TL_starGiftUnique y1 = y1();
        if (E2 == null || y1 == null || TextUtils.isEmpty(y1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.e3 != null;
        String p1 = p1();
        k21Var.d();
        v9b v9bVar = new v9b(this, j2, k21Var, j, y1, E2, y65Var, z, p1);
        if (stargiftdepositpayload != null) {
            v9bVar.a(stargiftdepositpayload);
            return;
        }
        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
        depositstargift.peer = ep7.s1(this.a).j1(j);
        depositstargift.slug = y1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new tc(b), new kw0((Object) this, (Object) k21Var, (Object) y65Var, (Object) v9bVar, (byte) 16));
    }

    public final SpannableStringBuilder g2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return f2(starGift.released_by);
    }

    public final void h1(long j, yvc yvcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift r1 = r1();
        if (r1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                ug7 ug7Var = this.E2;
                if (ug7Var == null || (message = ug7Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = gl3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.R1;
            }
            long j3 = n;
            if (j2 <= 0) {
                TL_stars.transferStarGift transferstargift = new TL_stars.transferStarGift();
                transferstargift.stargift = r1;
                transferstargift.to_id = ep7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new q17(this, yvcVar, j, j3, (byte) 2));
                return;
            }
            afb v = afb.v(this.a, false);
            if (!v.e) {
                v.o(new zg9((Object) this, (Object) v, j, (Object) yvcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = r1;
            tL_inputInvoiceStarGiftTransfer.to_id = ep7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = ty0.u(this.K0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new hl5(this, tL_inputInvoiceStarGiftTransfer, j, j3, yvcVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1() {
        TL_stars.InputSavedStarGift r1;
        long j;
        f71 f71Var = this.e2;
        if (f71Var.U || (r1 = r1()) == null) {
            return;
        }
        ug7 ug7Var = this.E2;
        String str = null;
        long j2 = 0;
        if (ug7Var != null) {
            TLRPC.MessageAction messageAction = ug7Var.k.action;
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
        if (j > 0 || this.u3 != null) {
            f71Var.setLoading(true);
            int i = 0;
            Object[] objArr = 0;
            ck2 ck2Var = this.t2;
            if (j > 0) {
                TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                upgradestargift.keep_original_details = ck2Var.a.q;
                upgradestargift.stargift = r1;
                ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new x9b(this, r1, objArr == true ? 1 : 0));
                return;
            }
            afb v = afb.v(this.a, false);
            if (!v.e) {
                v.o(new gka((Object) this, (Object) v, (byte) 25));
                return;
            }
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = this.u3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = ck2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = r1;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ep7.s1(this.a).j1(this.R1);
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = this.u3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new cv0((Object) this, (Object) str, (Object) r1, j2, (byte) 6));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:320:0x037e, code lost:
    
        if (E1(r57.a, gl3.n(r6)) != false) goto L162;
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
        r4 = on6.a0(null, null, 2131750090, r35);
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
    
        r4 = on6.a0(null, null, 2131750068, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0405, code lost:
    
        if (r24 == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0407, code lost:
    
        r4 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x040c, code lost:
    
        r4 = on6.K(r4, (int) r8, ',', r35);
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
    
        r4 = on6.H(',', r4, (int) r8);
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
    /* JADX WARN: Type inference failed for: r14v5, types: [b71[], mq2[], p1c[]] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i2(ug7 ug7Var, seb sebVar) {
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
        q1c q1cVar;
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
        bcb bcbVar;
        String str6;
        String str7;
        boolean z16;
        float f;
        String M04;
        mi6 mi6Var;
        int i5;
        int i6;
        TLObject b2;
        boolean z17;
        boolean z18;
        bcb bcbVar2;
        TL_stars.InputSavedStarGift r1;
        if (ug7Var == null || ug7Var.k == null) {
            return;
        }
        boolean z19 = false;
        this.B2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities5 = null;
        this.C2 = null;
        this.E2 = ug7Var;
        this.D2 = sebVar;
        this.Y1.set(ug7Var);
        long e = ztc.h(this.a).e();
        boolean z20 = ug7.B0(ug7Var.k) == e;
        TLRPC.MessageAction messageAction = ug7Var.k.action;
        boolean z21 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        lcb lcbVar = this.Z1;
        f71 f71Var = this.e2;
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
                        ep7 s1 = ep7.s1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        b2 = s1.b2(peer4 != null ? gl3.n(peer4) : ug7Var.a1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z22 = tL_messageActionStarGiftUnique.refunded;
                    l2(tL_starGiftUnique, z22, b2, tL_messageActionStarGiftUnique.message);
                    z15 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift5 = tL_messageActionStarGiftUnique.gift;
                    boolean z23 = (tL_messageActionStarGiftUnique.upgrade ^ true) == ug7Var.T3();
                    if (ug7.B0(ug7Var.k) == e) {
                        z23 = false;
                    }
                    if (!this.K2 && !this.L2 && this.E2 != null && (r1 = r1()) != null) {
                        this.K2 = true;
                        afb.v(this.a, false).J(r1, new z8b(this, b));
                    }
                    if (this.N2 || (bcbVar2 = this.M2) == null || !bcbVar2.o || (r5 = bcbVar2.l) == null) {
                        z17 = z23;
                        z18 = z22;
                    } else {
                        z17 = z23;
                        if (starGift5 != null) {
                            z18 = z22;
                        } else {
                            z18 = z22;
                        }
                        bcbVar2.a();
                        this.M2 = null;
                        lcbVar.b.setAlpha(1.0f);
                        lcbVar.c.setAlpha(0.0f);
                    }
                    z3 = false;
                    peer3 = null;
                    z7 = z20;
                    starGift2 = starGift5;
                    z14 = z17;
                    z13 = z18;
                    z11 = true;
                    str4 = null;
                    if (this.n3) {
                        f71Var.setFilled(z11);
                        f71Var.i(on6.M0(2131749707, str4), false, z11);
                        f71Var.setOnClickListener(new v8b(this, (byte) 20));
                    }
                    if (starGift2 != null) {
                        str6 = null;
                        str7 = null;
                    } else {
                        str6 = starGift2.owner_address;
                        str7 = starGift2.gift_address;
                    }
                    z16 = starGift2 == null && starGift2.host_id != null;
                    mi6 mi6Var2 = this.b2;
                    if (z13) {
                        f = 0.66f;
                        if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                            mi6Var2.setVisibility(0);
                            mi6Var2.setText(cm.H2(cm.Q2(on6.M0(2131750106, null), -1, 0, new f9b(this, str7, (byte) 2), null), true, cm.M(2.6666667f), cm.M(0.66f)));
                            m7c.X(mi6Var2, j6c.k5, this.K0);
                        } else if (TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && z19 && !z7) {
                            mi6Var2.setVisibility(0);
                            if (z14) {
                                M04 = on6.a0(null, null, (tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750012 : 2131750011, gl3.s(ug7.B0(ug7Var.k)));
                            } else {
                                M04 = on6.M0((tL_textWithEntities5 == null || TextUtils.isEmpty(tL_textWithEntities5.text)) ? 2131750105 : 2131750104, null);
                            }
                            mi6Var2.setText(M04);
                            m7c.X(mi6Var2, j6c.k5, this.K0);
                        } else {
                            mi6Var2.setVisibility(8);
                        }
                    } else {
                        f = 0.66f;
                        mi6Var2.setVisibility(0);
                        mi6Var2.setText(on6.M0(2131749969, null));
                        m7c.X(mi6Var2, j6c.k7, this.K0);
                    }
                    mi6Var = this.d2;
                    if (z16 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                        mi6Var.setVisibility(0);
                        mi6Var.setText(cm.H2(cm.Q2(on6.M0(2131750106, null), -1, 0, new f9b(this, str7, (byte) 3), null), true, cm.M(2.6666667f), cm.M(f)));
                    } else if (z3 && !z13 && starGift2 != null && D1(this.a, n1()) && peer3 == null) {
                        mi6Var.setVisibility(0);
                        byte b3 = 13;
                        if (n1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z15) {
                                i5 = 0;
                                i6 = 2131749979;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i5 = 0;
                                spannableStringBuilder.setSpan(new mq2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i6 = 2131749982;
                            }
                            spannableStringBuilder.append((CharSequence) cm.Q2(on6.M0(i6, null), -1, i5, new u8b(this, b3), null));
                            mi6Var.setText(cm.H2(spannableStringBuilder, true, cm.M(2.6666667f), cm.M(f)));
                        } else {
                            mi6Var.setText(cm.H2(cm.Q2(on6.M0(z15 ? 2131750178 : 2131750179, null), -1, 0, new u8b(this, b3), null), true, cm.M(2.6666667f), cm.M(f)));
                        }
                    } else {
                        mi6Var.setVisibility(8);
                    }
                    if (this.d3) {
                        z2(0, false, null);
                        this.l1.m0(1);
                        this.d3 = false;
                    }
                    this.n1.setTitle(this.U2);
                    C2();
                }
                return;
            }
        }
        byte b4 = 2;
        if (!this.N2 && (bcbVar = this.M2) != null && bcbVar.o && bcbVar.l != null) {
            bcbVar.a();
            this.M2 = null;
            lcbVar.b.setVisibility(0);
            lcbVar.c.setVisibility(4);
        }
        boolean T3 = ug7Var.T3();
        if (z20) {
            T3 = false;
        }
        TLRPC.Message message = ug7Var.k;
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
        long j4 = this.R1;
        String s = gl3.s(j4);
        boolean v = muc.v(ep7.s1(this.a).X1(Long.valueOf(j4)));
        boolean z31 = peer != null && gl3.n(peer) < 0;
        boolean G1 = G1(this.a, y1());
        s1();
        lcbVar.f(starGift, false, false, G1);
        lcbVar.setShowOptions(b1());
        if (z20) {
            if (i == 0 || starGift.title == null) {
                z7 = z20;
                z8 = T3;
                str5 = null;
                M03 = on6.M0(2131749853, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = z20;
                sb.append(starGift.title);
                sb.append(" #");
                z8 = T3;
                M03 = ny6.k(i, ',', sb);
                str5 = null;
            }
            this.U2 = M03;
            CharSequence charSequence4 = str5;
            if (!z) {
                if (z4) {
                    charSequence4 = cm.V2(on6.M0(2131749910, str5));
                } else if (j > 0) {
                    charSequence4 = cm.V2(on6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = cm.V2(on6.M0(2131749917, null));
                }
            }
            lcbVar.i(0, M03, charSequence4, g2(starGift));
        } else {
            z7 = z20;
            z8 = T3;
            if (!z31 || this.B2) {
                if ((z8 || z4) && j2 > 0) {
                    String M05 = on6.M0(z8 ? 2131749850 : 2131749854, null);
                    this.U2 = M05;
                    if (z) {
                        a0 = null;
                    } else if (z8) {
                        tL_textWithEntities2 = tL_textWithEntities;
                        a0 = on6.a0(null, null, 2131750074, s);
                        lcbVar.i(0, M05, a0, g2(starGift));
                        tL_textWithEntities3 = tL_textWithEntities2;
                        z9 = z6;
                        starGift2 = starGift;
                    } else {
                        a0 = on6.M0(2131750073, null);
                    }
                    tL_textWithEntities2 = tL_textWithEntities;
                    lcbVar.i(0, M05, a0, g2(starGift));
                    tL_textWithEntities3 = tL_textWithEntities2;
                    z9 = z6;
                    starGift2 = starGift;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities7 = tL_textWithEntities;
                    if (i == 0 || starGift.title == null) {
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = on6.M0(z8 ? 2131749850 : 2131749854, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift.title);
                        sb2.append(" #");
                        z10 = z6;
                        starGift3 = starGift;
                        M0 = ny6.k(i, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z) {
                        z9 = z10;
                        tL_textWithEntities3 = tL_textWithEntities7;
                        starGift2 = starGift3;
                        concat = null;
                        i2 = 0;
                    } else {
                        if (!v && r1() != null) {
                            ug7 ug7Var2 = this.E2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (ug7Var2 != null) {
                                TLRPC.MessageAction messageAction3 = ug7Var2.k.action;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z32 = tL_messageActionStarGift2.peer != null;
                                    ug7Var2.T3();
                                    ug7.B0(this.E2.k);
                                    ztc.h(this.a).e();
                                    z9 = z10;
                                    int g = ((int) ep7.s1(this.a).q4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
                                    if (z32) {
                                        TLRPC.Peer peer9 = tL_messageActionStarGift2.peer;
                                        if (peer9 != null) {
                                            tL_textWithEntities3 = tL_textWithEntities7;
                                        }
                                        tL_textWithEntities3 = tL_textWithEntities7;
                                        if (z8) {
                                            str2 = null;
                                            str3 = on6.M0(!z9 ? z31 ? 2131750098 : 2131750103 : z31 ? 2131750097 : 2131750102, null);
                                            SpannableStringBuilder V2 = cm.V2(str3);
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
                                            str3 = on6.a0(null, null, (!z4 || j2 <= 0) ? 2131750091 : 2131750090, s);
                                            str2 = str8;
                                            SpannableStringBuilder V22 = cm.V2(str3);
                                            if (v && Z0()) {
                                                starGift2 = starGift3;
                                                c = 1;
                                                charSequence = cm.G2(cm.S2(on6.M0(2131750035, str2).replace(' ', (char) 160), new u8b(this, (byte) 8)), true);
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
                                TL_stars.SavedStarGift savedStarGift = this.C2;
                                if (savedStarGift != null) {
                                    int g2 = ((int) ep7.s1(this.a).q4.F3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                                    if (E1(this.a, j4)) {
                                        int i8 = this.C2.flags;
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
                    lcbVar.i(i2, M0, concat, g2(starGift2));
                }
                q1cVar = this.c2;
                q1cVar.removeAllViews();
                long n = peer2 == null ? gl3.n(peer2) : z8 ? e : j4;
                if (peer == null) {
                    j4 = gl3.n(peer);
                } else if (!z8) {
                    j4 = e;
                }
                TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = gl3.n(peer3);
                    this.c2.n(on6.M0(2131749849, null), this.a, n2, new y8b(this, n2, (byte) 4), null, z31 ? null : new y8b(this, n2, (byte) 5));
                } else {
                    if (n != e || z5 || z31) {
                        this.c2.n(on6.M0(2131750118, null), this.a, n, new y8b(this, n, (byte) 6), (n == e || n == 2666000 || muc.z(X1) || v || z31) ? null : on6.M0(2131750209, null), z31 ? null : new y8b(this, n, (byte) 8));
                    }
                    if (j4 != e || z31) {
                        this.c2.n(on6.M0(2131749849, null), this.a, j4, new y8b(this, j4, (byte) 9), null, z31 ? null : new y8b(this, j4, (byte) 10));
                    }
                }
                q1cVar.h(i7, on6.M0(2131744484, null));
                if (starGift2.stars > 0) {
                    String M06 = on6.M0(2131749760, null);
                    String concat2 = "⭐️ ".concat(on6.E(starGift2.stars + j2, ','));
                    if (!Z0() || z) {
                        r14 = 0;
                        charSequence3 = "";
                    } else {
                        r14 = 0;
                        charSequence3 = c71.b(on6.H(',', "Gift2ButtonSell", (int) j), new u8b(this, (byte) 15), this.K0, null);
                    }
                    q1cVar.g(M06, fhb.j1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r14), r14, r14);
                }
                if (starGift2.limited && !z) {
                    fhb.K0(q1cVar, this.a, starGift2, this.K0);
                }
                tL_textWithEntities4 = tL_textWithEntities3;
                if (tL_textWithEntities3 != null && !TextUtils.isEmpty(tL_textWithEntities4.text) && !z) {
                    q1cVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
                }
                if (z8 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    mq2 mq2Var = this.c3;
                    if (mq2Var == null) {
                        i4 = 0;
                        mq2Var = new mq2(0, new mcb(f71Var, j6c.u0(j6c.xi, this.K0)));
                        this.c3 = mq2Var;
                    } else {
                        i4 = 0;
                    }
                    spannableStringBuilder2.setSpan(mq2Var, i4, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M02 = on6.M0(2131749788, null);
                    } else {
                        charSequence2 = null;
                        M02 = on6.M0(2131749787, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M02);
                    f71Var.setFilled(true);
                    f71Var.i(spannableStringBuilder2, !this.d3, true);
                    f71Var.g(charSequence2, !this.d3);
                    f71Var.setOnClickListener(new v8b(this, (byte) 22));
                } else {
                    if (this.o2 || this.T1 == null || this.D2 == null || t1() < 0 || this.D2.b(t1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str4 = null;
                            z11 = true;
                            f71Var.setFilled(true);
                            f71Var.i(on6.M0(2131747437, null), !this.d3, true);
                            f71Var.g(null, !this.d3);
                            f71Var.setOnClickListener(new v8b(this, (byte) 19));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            mq2 mq2Var2 = this.c3;
                            if (mq2Var2 == null) {
                                i3 = 0;
                                mq2Var2 = new mq2(0, new mcb(f71Var, j6c.u0(j6c.xi, this.K0)));
                                this.c3 = mq2Var2;
                            } else {
                                i3 = 0;
                            }
                            z11 = true;
                            spannableStringBuilder3.setSpan(mq2Var2, i3, 1, 33);
                            str4 = null;
                            spannableStringBuilder3.append((CharSequence) on6.M0(2131750116, null));
                            f71Var.setFilled(true);
                            f71Var.i(spannableStringBuilder3, !this.d3, true);
                            f71Var.g(null, !this.d3);
                            f71Var.setOnClickListener(new v8b(this, (byte) 18));
                        }
                        tL_textWithEntities5 = tL_textWithEntities4;
                        z19 = z2;
                        z13 = z;
                        z14 = z8;
                        z15 = z9;
                        if (this.n3) {
                        }
                        if (starGift2 != null) {
                        }
                        if (starGift2 == null) {
                        }
                        mi6 mi6Var22 = this.b2;
                        if (z13) {
                        }
                        mi6Var = this.d2;
                        if (z16) {
                        }
                        if (z3) {
                        }
                        mi6Var.setVisibility(8);
                        if (this.d3) {
                        }
                        this.n1.setTitle(this.U2);
                        C2();
                    }
                    f71Var.setFilled(false);
                    int b5 = this.D2.b(t1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) on6.M0(2131749768, null));
                    Object obj = this.D2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift4 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift4.getDocument()) == null) {
                        z12 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z12 = true;
                        spannableStringBuilder4.setSpan(new cn(document, f71Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    f71Var.i(spannableStringBuilder4, this.d3 ^ z12, z12);
                    f71Var.g(null, this.d3 ^ z12);
                    f71Var.setOnClickListener(new w8b(this, b5, b4));
                }
                str4 = null;
                z11 = true;
                tL_textWithEntities5 = tL_textWithEntities4;
                z19 = z2;
                z13 = z;
                z14 = z8;
                z15 = z9;
                if (this.n3) {
                }
                if (starGift2 != null) {
                }
                if (starGift2 == null) {
                }
                mi6 mi6Var222 = this.b2;
                if (z13) {
                }
                mi6Var = this.d2;
                if (z16) {
                }
                if (z3) {
                }
                mi6Var.setVisibility(8);
                if (this.d3) {
                }
                this.n1.setTitle(this.U2);
                C2();
            }
            lcbVar.i(0, on6.M0(2131749855, null), null, g2(starGift));
        }
        z9 = z6;
        starGift2 = starGift;
        tL_textWithEntities3 = tL_textWithEntities;
        q1cVar = this.c2;
        q1cVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User X12 = ep7.s1(this.a).X1(Long.valueOf(n));
        if (peer3 == null) {
        }
        q1cVar.h(i7, on6.M0(2131744484, null));
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            fhb.K0(q1cVar, this.a, starGift2, this.K0);
        }
        tL_textWithEntities4 = tL_textWithEntities3;
        if (tL_textWithEntities3 != null) {
            q1cVar.c(tL_textWithEntities4.text, tL_textWithEntities4.entities);
        }
        if (z8) {
        }
        if (this.o2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str4 = null;
        z11 = true;
        f71Var.setFilled(true);
        f71Var.i(on6.M0(2131747437, null), !this.d3, true);
        f71Var.g(null, !this.d3);
        f71Var.setOnClickListener(new v8b(this, (byte) 19));
        tL_textWithEntities5 = tL_textWithEntities4;
        z19 = z2;
        z13 = z;
        z14 = z8;
        z15 = z9;
        if (this.n3) {
        }
        if (starGift2 != null) {
        }
        if (starGift2 == null) {
        }
        mi6 mi6Var2222 = this.b2;
        if (z13) {
        }
        mi6Var = this.d2;
        if (z16) {
        }
        if (z3) {
        }
        mi6Var.setVisibility(8);
        if (this.d3) {
        }
        this.n1.setTitle(this.U2);
        C2();
    }

    @Override // jz0, uh0
    public d51 j() {
        return new d51(this.m2, this.K0);
    }

    @Override // jz0
    public final void j0() {
        pr5 pr5Var = this.A3;
        if (pr5Var != null) {
            pr5Var.f(true);
            this.A3 = null;
        }
    }

    public final void j2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, seb sebVar) {
        float f;
        bcb bcbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.F2 = str;
        this.G2 = tL_starGiftUnique;
        this.D2 = sebVar;
        byte b = 1;
        byte b2 = 0;
        this.H2 = (this.h3 != null || tL_starGiftUnique.resell_amount == null || D1(this.a, gl3.n(tL_starGiftUnique.owner_id)) || B1(this.a, tL_starGiftUnique) || F1(tL_starGiftUnique)) ? false : true;
        if (!this.N2 && (bcbVar = this.M2) != null && bcbVar.o && (tL_starGiftUnique2 = bcbVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            bcbVar.a();
            this.M2 = null;
            lcb lcbVar = this.Z1;
            lcbVar.b.setAlpha(1.0f);
            lcbVar.c.setAlpha(0.0f);
        }
        this.Y1.b(this.a, this.C2);
        l2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.h3;
        mi6 mi6Var = this.b2;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            mi6Var.setVisibility(8);
        } else {
            f = 0.66f;
            mi6Var.setText(cm.H2(cm.Q2(on6.M0(2131750106, null), -1, 0, new f9b(this, str3, b2), null), true, cm.M(2.6666667f), cm.M(0.66f)));
            mi6Var.setVisibility(0);
            m7c.X(mi6Var, j6c.k5, this.K0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.h3;
        mi6 mi6Var2 = this.d2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            mi6Var2.setVisibility(8);
        } else {
            mi6Var2.setText(cm.H2(cm.Q2(on6.M0(2131750106, null), -1, 0, new f9b(this, str3, b), null), true, cm.M(2.6666667f), cm.M(f)));
            mi6Var2.setVisibility(0);
        }
        D2();
        if (this.H2) {
            m2(tL_starGiftUnique);
            this.e2.setOnClickListener(new v8b(this, (byte) 16));
        }
        boolean e1 = e1();
        f71 f71Var = this.f2;
        if ((f71Var.getVisibility() == 0) != e1) {
            f71Var.setVisibility(e1 ? 0 : 8);
            xab xabVar = this.a2;
            xabVar.setPadding(xabVar.getPaddingLeft(), xabVar.getPaddingTop(), xabVar.getPaddingRight(), cm.M(e1 ? 124.0f : 68.0f));
        }
        if (this.d3) {
            z2(0, false, null);
            this.l1.m0(1);
            this.d3 = false;
        }
        C2();
    }

    @Override // jz0
    public final void k0() {
        super.k0();
        try {
            G(j6c.b5);
            lcb lcbVar = this.Z1;
            if (lcbVar != null) {
                lcbVar.l();
            }
            mq2 mq2Var = this.c3;
            if (mq2Var != null) {
                Drawable drawable = mq2Var.c;
                if (drawable instanceof mcb) {
                    ((mcb) drawable).d.setColor(j6c.u0(j6c.xi, this.K0));
                    f71 f71Var = this.e2;
                    if (f71Var != null) {
                        f71Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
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
    /* JADX WARN: Type inference failed for: r13v28, types: [b71[], mq2[], p1c[]] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, q1c] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [jz0, k01, pcb] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, f71] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k2(TL_stars.SavedStarGift savedStarGift, seb sebVar) {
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
        bcb bcbVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.R1;
        this.B2 = D1(i6, j2);
        this.C2 = savedStarGift;
        this.D2 = sebVar;
        this.E2 = null;
        boolean z6 = this.N2;
        lcb lcbVar = this.Z1;
        if (!z6 && (bcbVar = this.M2) != null && bcbVar.o && bcbVar.l != null) {
            bcbVar.a();
            this.M2 = null;
            lcbVar.b.setVisibility(0);
            lcbVar.c.setVisibility(4);
        }
        this.Y1.b(this.a, savedStarGift);
        String s = gl3.s(j2);
        long n = gl3.n(savedStarGift.from_id);
        boolean v = muc.v(ep7.s1(this.a).X1(Long.valueOf(n)));
        int g = ((int) ep7.s1(this.a).q4.F3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = ztc.h(this.a).e();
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
            l2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? ep7.s1(this.a).b2(gl3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.B2 && e == n && i7 >= 0;
            boolean G1 = G1(this.a, y1());
            s1();
            lcbVar.f(starGift5, false, false, G1);
            lcbVar.setShowOptions(b1());
            ?? r2 = this.c2;
            r2.removeAllViews();
            ?? r34 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = on6.M0(2131749853, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = ny6.k(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.U2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = cm.V2(on6.M0(2131749910, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? cm.V2(on6.H(',', "Gift2SelfInfoConvert", (int) j3)) : cm.V2(on6.M0(2131749917, null));
                    }
                }
                lcbVar.i(0, M03, charSequence3, g2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.B2) {
                    boolean z10 = this.B2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = on6.M0(z10 ? 2131749854 : 2131749855, null);
                            this.U2 = M04;
                            lcbVar.i(0, M04, z8 ? null : this.B2 ? on6.M0(2131750073, null) : null, g2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.c2.n(on6.M0(2131750118, null), this.a, n, new y8b(this, n, (byte) 11), (n != j || n == 2666000 || v || muc.z(ep7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : on6.M0(2131750209, null), new y8b(this, n, (byte) 12));
                            }
                            r2.g(on6.M0(2131744484, null), on6.a0(null, null, 2131742202, on6.D0().r0().format(new Date(savedStarGift.date * 1000)), on6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = on6.M0(2131749760, null);
                            String concat = "⭐️ ".concat(on6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (Z0() || z8) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = c71.b(on6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new u8b(this, (byte) 15), this.K0, null);
                            }
                            r2.g(M05, fhb.j1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                fhb.K0(r2, this.a, starGift2, this.K0);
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
                                mq2 mq2Var = this.c3;
                                if (mq2Var == null) {
                                    i5 = 0;
                                    mq2Var = new mq2(0, new mcb(r7, j6c.u0(j6c.xi, this.K0)));
                                    this.c3 = mq2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(mq2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = on6.M0(2131749788, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = on6.M0(2131749787, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.d3, true);
                                r7.g(charSequence2, !this.d3);
                                r7.setOnClickListener(new hab(this, (byte) 4));
                            } else if (!this.o2 && z2 && this.T1 != null && this.D2 != null && t1() >= 0 && this.D2.b(t1()) >= 0) {
                                r7.setFilled(false);
                                int b = this.D2.b(t1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) on6.M0(2131749768, null));
                                Object obj = this.D2.get(b);
                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new cn(document, r7.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r7.i(spannableStringBuilder3, this.d3 ^ z3, z3);
                                r7.g(null, this.d3 ^ z3);
                                r7.setOnClickListener(new w8b(this, b, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(on6.M0(2131747437, null), !this.d3, true);
                                r7.g(null, !this.d3);
                                r7.setOnClickListener(new hab(this, (byte) 6));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                mq2 mq2Var2 = this.c3;
                                if (mq2Var2 == null) {
                                    i4 = 0;
                                    mq2Var2 = new mq2(0, new mcb(r7, j6c.u0(j6c.xi, this.K0)));
                                    this.c3 = mq2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(mq2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) on6.M0(2131750116, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.d3, true);
                                r7.g(null, !this.d3);
                                r7.setOnClickListener(new hab(this, (byte) 5));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = on6.M0(z10 ? 2131749854 : 2131749855, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = ny6.k(savedStarGift.gift_num, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z8 || !this.B2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && Z0()) {
                            if (this.B2) {
                                a0 = on6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = on6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.B2) {
                            if (savedStarGift.unsaved) {
                                i3 = z7 ? 2131750098 : 2131750103;
                                str = null;
                            } else {
                                str = null;
                                i3 = z7 ? 2131750097 : 2131750102;
                            }
                            a0 = on6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = on6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750091 : 2131750090, s);
                        }
                        SpannableStringBuilder V2 = cm.V2(a0);
                        if (v || !Z0()) {
                            z = true;
                            spannableStringBuilder = r34;
                        } else {
                            z = true;
                            spannableStringBuilder = cm.G2(cm.S2(on6.M0(2131750035, str).replace(' ', (char) 160), new jab(this, (byte) 4)), true);
                        }
                        boolean z11 = z;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = V2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[2] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    lcbVar.i(i2, M0, charSequence, g2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.c2.n(on6.M0(2131750118, null), this.a, n, new y8b(this, n, (byte) 11), (n != j || n == 2666000 || v || muc.z(ep7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : on6.M0(2131750209, null), new y8b(this, n, (byte) 12));
                    r2.g(on6.M0(2131744484, null), on6.a0(null, null, 2131742202, on6.D0().r0().format(new Date(savedStarGift.date * 1000)), on6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = on6.M0(2131749760, null);
                    String concat2 = "⭐️ ".concat(on6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (Z0()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, fhb.j1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        fhb.K0(r2, this.a, starGift2, this.K0);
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
                    r7.i(on6.M0(2131747437, null), !this.d3, true);
                    r7.g(null, !this.d3);
                    r7.setOnClickListener(new hab(this, (byte) 6));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = on6.M0(2131749855, null);
                    this.U2 = M06;
                    lcbVar.i(0, M06, null, f2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.c2.n(on6.M0(2131750118, null), this.a, n, new y8b(this, n, (byte) 11), (n != j || n == 2666000 || v || muc.z(ep7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : on6.M0(2131750209, null), new y8b(this, n, (byte) 12));
            r2.g(on6.M0(2131744484, null), on6.a0(null, null, 2131742202, on6.D0().r0().format(new Date(savedStarGift.date * 1000)), on6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = on6.M0(2131749760, null);
            String concat22 = "⭐️ ".concat(on6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (Z0()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, fhb.j1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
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
            r7.i(on6.M0(2131747437, null), !this.d3, true);
            r7.g(null, !this.d3);
            r7.setOnClickListener(new hab(this, (byte) 6));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b2 = 8;
        mi6 mi6Var = this.b2;
        if (z12) {
            mi6Var.setVisibility(0);
            mi6Var.setText(on6.M0(2131749969, null));
            m7c.X(mi6Var, j6c.k7, this.K0);
            f = 0.66f;
            f2 = 2.6666667f;
        } else if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            f2 = 2.6666667f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.B2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                mi6Var.setVisibility(0);
                mi6Var.setText(on6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750105 : 2131750104, null));
                m7c.X(mi6Var, j6c.k5, this.K0);
            } else {
                mi6Var.setVisibility(8);
            }
        } else {
            f = 0.66f;
            f2 = 2.6666667f;
            mi6Var.setText(cm.H2(cm.Q2(on6.M0(2131750106, null), -1, 0, new f9b(this, str3, (byte) 7), null), true, cm.M(2.6666667f), cm.M(0.66f)));
            mi6Var.setVisibility(0);
            m7c.X(mi6Var, j6c.k5, this.K0);
        }
        mi6 mi6Var2 = this.d2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r14 = 0;
            mi6Var2.setText(cm.H2(cm.Q2(on6.M0(2131750106, null), -1, 0, new f9b(this, str3, b2), null), true, cm.M(f2), cm.M(f)));
            mi6Var2.setVisibility(0);
        } else if (this.B2 && D1(this.a, j2)) {
            byte b3 = 13;
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new mq2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) cm.Q2(on6.M0(!savedStarGift.unsaved ? 2131749979 : 2131749982, null), -1, 0, new u8b(this, b3), null));
                mi6Var2.setText(cm.H2(spannableStringBuilder5, true, cm.M(f2), cm.M(f)));
                z5 = false;
            } else {
                z5 = false;
                mi6Var2.setText(cm.H2(cm.Q2(on6.M0(!savedStarGift.unsaved ? 2131750178 : 2131750179, null), -1, 0, new u8b(this, b3), null), true, cm.M(f2), cm.M(f)));
            }
            mi6Var2.setVisibility(z5 ? 1 : 0);
            r14 = z5;
        } else {
            r14 = 0;
            mi6Var2.setVisibility(8);
        }
        if (this.d3) {
            z2(r14, r14, null);
            this.l1.m0(1);
            this.d3 = r14;
        }
        this.n1.setTitle(this.U2);
        C2();
    }

    /* JADX WARN: Code restructure failed: missing block: B:318:0x0bc9, code lost:
    
        if (r4.owner_id != null) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x06c7, code lost:
    
        if (((org.telegram.tgnet.TLRPC.TL_messageActionStarGiftUnique) r7).drop_original_details_stars >= 0) goto L230;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0b26  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0cbb  */
    /* JADX WARN: Removed duplicated region for block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0b35  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0b54  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0b18  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03aa  */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25, types: [b71[], java.lang.String, p1c[]] */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v68 */
    /* JADX WARN: Type inference failed for: r12v70 */
    /* JADX WARN: Type inference failed for: r12v72 */
    /* JADX WARN: Type inference failed for: r12v73 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26, types: [b71[], java.lang.String, p1c[]] */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v4, types: [b71[], java.lang.String, p1c[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z, TLObject tLObject, TLRPC.TL_textWithEntities tL_textWithEntities) {
        int i;
        SpannableStringBuilder spannableStringBuilder;
        int length;
        lcb lcbVar;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        final byte b;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        q1c q1cVar;
        byte b2;
        byte b3;
        ?? r14;
        ?? r12;
        q1c q1cVar2;
        String str;
        double d;
        TL_stars.starGiftAttributeOriginalDetails stargiftattributeoriginaldetails;
        float f;
        lcb lcbVar2;
        Class cls;
        Class cls2;
        Class<TL_stars.starGiftAttributeBackdrop> cls3;
        bcb bcbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        bcb bcbVar2;
        boolean z3;
        ?? r11;
        int i2;
        ?? r13;
        int i3;
        SpannableString spannableString;
        Spannable spannable2;
        CharSequence V;
        CharSequence V2;
        TLRPC.Message message;
        String str2;
        ug7 ug7Var;
        q1c q1cVar3;
        q1c q1cVar4;
        final byte b4;
        int i4;
        TL_wallet.nftItem nftitem;
        String str3;
        TL_wallet.nftItem nftitem2;
        String str4;
        ydd yddVar;
        bcb bcbVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = gl3.n(tL_starGiftUnique.owner_id);
        long n2 = gl3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.U2 = ny6.k(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.N2;
        lcb lcbVar3 = this.Z1;
        if (!z4 && (bcbVar3 = this.M2) != null && bcbVar3.o && (tL_starGiftUnique3 = bcbVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            bcbVar3.a();
            this.M2 = null;
            lcbVar3.b.setAlpha(1.0f);
            lcbVar3.c.setAlpha(0.0f);
        } else if (z4 && this.M2 == null) {
            this.M2 = new bcb(lcbVar3);
        }
        boolean z5 = this.h3 == null;
        lcbVar3.setInWallet(z5 && this.e3 == null && x2(tL_starGiftUnique));
        TextPaint textPaint = lcbVar3.K;
        boolean z6 = z5 && E1(this.a, n);
        boolean z7 = z5 && E1(this.a, n2);
        boolean G1 = G1(this.a, y1());
        s1();
        lcbVar3.f(tL_starGiftUnique, z6, z7, G1);
        lcbVar3.setShowOptions(false);
        byte b5 = 9;
        byte b6 = 5;
        byte b7 = 8;
        if (this.e3 != null) {
            if (this.g3 != null) {
                lcbVar3.j(new hab(this, b7), this.f3 == null ? null : new v8b(this, b6), new v8b(this, (byte) 7), true);
                fbd fbdVar = this.g3;
                zdd zddVar = fbdVar.b.s0;
                lcbVar3.setWalletCard((zddVar == null || (nftitem2 = fbdVar.a) == null || (str4 = nftitem2.address) == null || (yddVar = (ydd) zddVar.f.get(str4)) == null || !yddVar.b()) ? false : true);
            } else {
                lcbVar3.j(new v8b(this, b7), this.f3 == null ? null : new v8b(this, b5), new v8b(this, (byte) 10), tL_starGiftUnique.host_id != null);
            }
            ebd ebdVar = this.f3;
            if (ebdVar != null) {
                i4 = ((e) ebdVar.c).currentAccount;
                boolean G = zdd.G(i4, ebdVar.a.slug);
                ebd ebdVar2 = this.f3;
                zdd zddVar2 = ebdVar2.c.s0;
                boolean z8 = (zddVar2 == null || (nftitem = ebdVar2.b) == null || (str3 = nftitem.address) == null || !str3.equals(zddVar2.T0)) ? false : true;
                je9 je9Var = lcbVar3.N;
                i = 8;
                je9Var.a(R.drawable.filled_card_color, on6.M0(z8 ? 2131742618 : 2131742624, null), false);
                je9Var.setAlpha((G || z8) ? 1.0f : 0.5f);
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
                spannableStringBuilder.append((CharSequence) " ");
                length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) "#".concat(on6.E(tL_starGiftUnique.num, ',')));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                Class<TL_stars.starGiftAttributeBackdrop> cls4 = TL_stars.starGiftAttributeBackdrop.class;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) afb.i(tL_starGiftUnique.attributes, cls4);
                if (lcbVar3.S || stargiftattributebackdrop == null) {
                    lcbVar = lcbVar3;
                    spannableStringBuilder.setSpan(new nl((byte) 2, v18.T2, false), length, spannableStringBuilder.length(), 33);
                } else {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(stargiftattributebackdrop.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
                    lcbVar = lcbVar3;
                }
                wallettransaction = this.h3;
                if (wallettransaction != null || k88.c(wallettransaction) == null) {
                    wallettransaction2 = this.h3;
                    if (wallettransaction2 == null) {
                        charSequence = on6.M0(wallettransaction2.incoming ? 2131742590 : 2131742589, null);
                    } else {
                        if (tLObject != null) {
                            b = 1;
                            charSequence2 = cm.V2(on6.a0(null, null, 2131743404, gl3.t(tLObject)));
                        } else {
                            b = 1;
                            if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                                charSequence = null;
                                if (tL_textWithEntities != null || textPaint == null) {
                                    spannable = null;
                                } else {
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                                    ug7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                                    spannable = ug7.H5(m14.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                                }
                                lcb lcbVar4 = lcbVar;
                                lcbVar4.h(0, spannableStringBuilder, charSequence, f2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                                this.l3 = null;
                                q1c q1cVar5 = this.c2;
                                q1cVar5.removeAllViews();
                                if (z) {
                                    q1cVar = q1cVar5;
                                    b2 = b;
                                    b3 = 0;
                                } else {
                                    TLRPC.Peer peer = tL_starGiftUnique.host_id;
                                    String str5 = tL_starGiftUnique.owner_address;
                                    if (peer != null) {
                                        if (TextUtils.isEmpty(str5)) {
                                            q1cVar4 = q1cVar5;
                                            b4 = 0;
                                        } else {
                                            final String str6 = tL_starGiftUnique.owner_address;
                                            q1cVar4 = q1cVar5;
                                            b4 = 0;
                                            T0(q1cVar4, on6.M0(2131750107, null), str6, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: x8b
                                                public final /* synthetic */ pcb b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    byte b8 = b4;
                                                    String str7 = str6;
                                                    pcb pcbVar = this.b;
                                                    switch (b8) {
                                                        case 0:
                                                            cm.g(str7);
                                                            pcbVar.j().Q(R.raw.copy, 36, on6.M0(2131742719, null)).k(false);
                                                            break;
                                                        case 1:
                                                            cm.g(str7);
                                                            pcbVar.j().Q(R.raw.copy, 36, on6.M0(2131742719, null)).k(false);
                                                            break;
                                                        default:
                                                            cm.g(str7);
                                                            pcbVar.j().Q(R.raw.copy, 36, on6.M0(2131742719, null)).k(false);
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                        if (n2 != 0) {
                                            b3 = b4;
                                            this.l3 = ((n1c) this.c2.p(on6.M0(2131750108, null), this.a, n2, new y8b(this, n2, b4)).getChildAt(b)).getChildAt(b3);
                                            r14 = 0;
                                            r12 = b;
                                            cls4 = cls4;
                                            q1cVar2 = q1cVar4;
                                        } else {
                                            b3 = b4;
                                            b2 = b;
                                            q1cVar = q1cVar4;
                                        }
                                    } else {
                                        b3 = 0;
                                        if (TextUtils.isEmpty(str5)) {
                                            q1c q1cVar6 = q1cVar5;
                                            if (n == 0) {
                                                q1cVar3 = q1cVar6;
                                                if (tL_starGiftUnique.owner_name != null) {
                                                    q1cVar6.g(on6.M0(2131750010, null), tL_starGiftUnique.owner_name, null, null);
                                                    q1cVar3 = q1cVar6;
                                                }
                                            } else {
                                                byte b8 = b;
                                                r14 = 0;
                                                this.l3 = ((n1c) this.c2.p(on6.M0(2131750010, null), this.a, n, new y8b(this, n, b)).getChildAt(b8 == true ? 1 : 0)).getChildAt(0);
                                                q1cVar2 = q1cVar6;
                                                r12 = b8;
                                            }
                                        } else {
                                            final String str7 = tL_starGiftUnique.owner_address;
                                            q1cVar3 = q1cVar5;
                                            T0(q1cVar5, on6.M0(2131750010, null), str7, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: x8b
                                                public final /* synthetic */ pcb b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    byte b82 = b;
                                                    String str72 = str7;
                                                    pcb pcbVar = this.b;
                                                    switch (b82) {
                                                        case 0:
                                                            cm.g(str72);
                                                            pcbVar.j().Q(R.raw.copy, 36, on6.M0(2131742719, null)).k(false);
                                                            break;
                                                        case 1:
                                                            cm.g(str72);
                                                            pcbVar.j().Q(R.raw.copy, 36, on6.M0(2131742719, null)).k(false);
                                                            break;
                                                        default:
                                                            cm.g(str72);
                                                            pcbVar.j().Q(R.raw.copy, 36, on6.M0(2131742719, null)).k(false);
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                        r14 = 0;
                                        r12 = b;
                                        q1cVar2 = q1cVar3;
                                    }
                                    V0(afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                                    V0(afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                                    V0(afb.i(tL_starGiftUnique.attributes, cls4));
                                    String str8 = "+";
                                    if (z) {
                                        d = 100.0d;
                                        if (this.E2 == null) {
                                            q1cVar2.g(on6.M0(2131749978, r14), on6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(on6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                                        } else if (this.J2) {
                                            q1cVar2.g(on6.M0(2131749978, r14), on6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(on6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                                        } else {
                                            TextView textView = (TextView) ((n1c) q1cVar2.g(on6.M0(2131749978, r14), "", r14, r14).getChildAt(r12)).getChildAt(b3);
                                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                            xm6 xm6Var = new xm6(textView, cm.M(90.0f), b3, this.K0);
                                            int i5 = j6c.A6;
                                            xm6Var.a(j6c.p1(0.21f, j6c.u0(i5, this.K0)), j6c.p1(0.08f, j6c.u0(i5, this.K0)));
                                            spannableStringBuilder3.setSpan(xm6Var, 0, r12, 33);
                                            textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                            if (!this.I2 && !this.J2 && (ug7Var = this.E2) != null) {
                                                this.I2 = r12;
                                                int f1 = ug7Var.f1();
                                                TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                                tL_messages_getMessages.id.add(Integer.valueOf(f1));
                                                ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new q42(this, f1, (byte) 5));
                                            }
                                        }
                                        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || (tL_starGiftUnique.flags & 256) == 0) {
                                            str = "+";
                                        } else {
                                            yj0.h();
                                            String f2 = yj0.f(tL_starGiftUnique.value_currency, yj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r12);
                                            String e = yj0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency);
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
                                                        SpannableString spannableString2 = new SpannableString(on6.a0(null, null, 2131749279, str8 + on6.E(Math.abs(round), ' ') + "%"));
                                                        spannableString2.setSpan(new ForegroundColorSpan(j6c.u0(round > 0 ? j6c.dk : j6c.k7, this.K0)), 0, spannableString2.length(), 33);
                                                        str2 = spannableString2;
                                                        String M0 = on6.M0(2131749294, null);
                                                        if (str2 == null) {
                                                            str2 = y40.i("~", f2);
                                                        }
                                                        this.c2.f(M0, str2, on6.M0(2131749293, null), new eza((Object) this, (Object) tL_starGiftUnique, (Object) e, (byte) 11), null);
                                                    }
                                                }
                                            }
                                            str = "+";
                                            str2 = null;
                                            String M02 = on6.M0(2131749294, null);
                                            if (str2 == null) {
                                            }
                                            this.c2.f(M02, str2, on6.M0(2131749293, null), new eza((Object) this, (Object) tL_starGiftUnique, (Object) e, (byte) 11), null);
                                        }
                                    } else {
                                        str = "+";
                                        d = 100.0d;
                                    }
                                    stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                    if (stargiftattributeoriginaldetails == null) {
                                        if ((stargiftattributeoriginaldetails.flags & 1) != 0) {
                                            long n3 = gl3.n(stargiftattributeoriginaldetails.sender_id);
                                            f = 14.0f;
                                            SpannableString spannableString3 = new SpannableString(gl3.k(ztc.w0, n3));
                                            spannableString3.setSpan(new tab(this, n3), 0, spannableString3.length(), 33);
                                            spannableString = spannableString3;
                                        } else {
                                            f = 14.0f;
                                            spannableString = null;
                                        }
                                        long n4 = gl3.n(stargiftattributeoriginaldetails.recipient_id);
                                        SpannableString spannableString4 = new SpannableString(gl3.k(ztc.w0, n4));
                                        spannableString4.setSpan(new uab(this, n4), 0, spannableString4.length(), 33);
                                        if (stargiftattributeoriginaldetails.message != null) {
                                            TextPaint textPaint2 = new TextPaint(1);
                                            textPaint2.setTextSize(cm.M(f));
                                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                            ug7.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                            spannable2 = ug7.H5(m14.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), false, null, 0), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), false);
                                        } else {
                                            spannable2 = null;
                                        }
                                        String replaceAll = on6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                                        if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                            if (spannableString == null) {
                                                V = spannable2 == null ? on6.V(null, null, 2131750311, spannableString4, replaceAll) : on6.V(null, null, 2131750310, spannableString4, replaceAll, spannable2);
                                            } else if (spannable2 == null) {
                                                V2 = on6.V(null, null, 2131750313, spannableString, spannableString4, replaceAll);
                                                V = V2;
                                            } else {
                                                V = on6.V(null, null, 2131750312, spannableString, spannableString4, replaceAll, spannable2);
                                            }
                                            if (D1(this.a, gl3.n(tL_starGiftUnique.owner_id))) {
                                            }
                                            o1c b9 = q1cVar2.b(V);
                                            b9.setFilled(true);
                                            h7b h7bVar = (h7b) b9.getChildAt(0);
                                            h7bVar.setTextSize(1, 12.0f);
                                            h7bVar.setGravity(17);
                                        } else if (spannable2 == null) {
                                            V = on6.V(null, null, 2131750309, spannableString, replaceAll);
                                            if (D1(this.a, gl3.n(tL_starGiftUnique.owner_id))) {
                                                TL_stars.SavedStarGift savedStarGift = this.C2;
                                                if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                                    ug7 ug7Var2 = this.E2;
                                                    if (ug7Var2 != null && (message = ug7Var2.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                        }
                                                    }
                                                }
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
                                                linearLayout.setOrientation(0);
                                                h7b h7bVar2 = new h7b(getContext());
                                                m7c.X(h7bVar2, j6c.A6, this.K0);
                                                m7c.G(h7bVar2, j6c.Rc, this.K0);
                                                h7bVar2.setTextSize(1, 12.0f);
                                                h7bVar2.setGravity(3);
                                                h7bVar2.setText(V);
                                                linearLayout.addView(h7bVar2, zdf.p(-1, -2, 1.0f, 19));
                                                ImageView imageView = new ImageView(getContext());
                                                imageView.setScaleType(ImageView.ScaleType.CENTER);
                                                int i6 = j6c.xi;
                                                w2a V3 = j6c.V(j6c.p1(0.1f, j6c.u0(i6, this.K0)), 6, 6);
                                                i7c K = m7c.K(0.1f, i6);
                                                f6c f6cVar = this.K0;
                                                imageView.setBackground(V3);
                                                m7c.j(imageView, V3, null, K, f6cVar);
                                                imageView.setImageResource(R.drawable.menu_delete_old);
                                                m7c.s(imageView, i6, this.K0, PorterDuff.Mode.SRC_IN);
                                                nkf.a(imageView);
                                                imageView.setOnClickListener(new g59(this, V, (byte) 20));
                                                linearLayout.addView(imageView, zdf.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                                TableRow tableRow = new TableRow(getContext());
                                                TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                                layoutParams.span = 2;
                                                tableRow.addView(new o1c(q1cVar2, linearLayout, true), layoutParams);
                                                q1cVar2.addView(tableRow);
                                            }
                                            o1c b92 = q1cVar2.b(V);
                                            b92.setFilled(true);
                                            h7b h7bVar3 = (h7b) b92.getChildAt(0);
                                            h7bVar3.setTextSize(1, 12.0f);
                                            h7bVar3.setGravity(17);
                                        } else {
                                            V2 = on6.V(null, null, 2131750308, spannableString, replaceAll, spannable2);
                                            V = V2;
                                            if (D1(this.a, gl3.n(tL_starGiftUnique.owner_id))) {
                                            }
                                            o1c b922 = q1cVar2.b(V);
                                            b922.setFilled(true);
                                            h7b h7bVar32 = (h7b) b922.getChildAt(0);
                                            h7bVar32.setTextSize(1, 12.0f);
                                            h7bVar32.setGravity(17);
                                        }
                                    } else {
                                        f = 14.0f;
                                    }
                                    if (this.h3 == null) {
                                        this.l3 = null;
                                        q1c q1cVar7 = this.c2;
                                        q1cVar7.removeAllViews();
                                        k88 c = k88.c(this.h3);
                                        int i7 = c != null ? 0 : i;
                                        LinearLayout linearLayout2 = this.i3;
                                        linearLayout2.setVisibility(i7);
                                        if (c != null) {
                                            long j2 = c.e;
                                            int i8 = c.j;
                                            byte b10 = c.a;
                                            long j3 = c.g;
                                            long j4 = c.f;
                                            cls = TL_stars.starGiftAttributeModel.class;
                                            cls2 = TL_stars.starGiftAttributePattern.class;
                                            long abs = Math.abs(j2);
                                            cls3 = cls4;
                                            SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                                            if (abs != 0) {
                                                if (j2 <= 0) {
                                                    str = "–";
                                                }
                                                String str9 = str;
                                                lcbVar2 = lcbVar4;
                                                u.insert(0, (CharSequence) str9);
                                            } else {
                                                lcbVar2 = lcbVar4;
                                            }
                                            u.setSpan(new ForegroundColorSpan(j6c.u0(j2 > 0 ? j6c.dk : j6c.A6, this.K0)), 0, u.length(), 33);
                                            linearLayout2.setVisibility((abs == 0 || (b10 == 9 || b10 == 4)) ? i : 0);
                                            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c.p("GramCapital", u, 2131749221));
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
                                            this.j3.setText(spannableStringBuilder5);
                                            this.k3.setText(c.D(this.a).q(abs, false));
                                            boolean z9 = b10 == 0 || b10 == 1 || b10 == 2;
                                            if (b10 == 0 && j4 > 0 && j3 > 0) {
                                                q1cVar7.g(on6.M0(2131749437, null), j88.l(j4), null, null);
                                            } else if (z9 && j4 > 0) {
                                                q1cVar7.g(on6.M0(2131749439, null), j88.l(j4), null, null);
                                            }
                                            if (z9 && j3 > 0) {
                                                CharSequence l = j88.l(j3);
                                                if (j4 > 0) {
                                                    double d2 = (j3 * d) / j4;
                                                    SpannableString spannableString5 = new SpannableString(ny6.m("(", y40.k(new StringBuilder(), Math.abs(d2 - ((double) Math.round(d2))) < 0.05d ? String.valueOf(Math.round(d2)) : String.format(Locale.US, "%.1f", Double.valueOf(d2)), "%"), ")"));
                                                    spannableString5.setSpan(new bw4(j6c.t6, this.K0), 0, spannableString5.length(), 33);
                                                    l = TextUtils.concat(l, " ", spannableString5);
                                                }
                                                q1cVar7.g(on6.M0(2131749479, null), l, null, null);
                                            }
                                            long j5 = this.h3.fee;
                                            if (j5 != 0) {
                                                long abs2 = Math.abs(j5);
                                                StringBuilder sb2 = new StringBuilder("⭐️ ");
                                                BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                                sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(fhb.j1(true, sb2.toString(), 0.8f, null));
                                                CharSequence q = c.D(this.a).q(abs2, true);
                                                if (!TextUtils.isEmpty(q)) {
                                                    int length3 = spannableStringBuilder6.length();
                                                    spannableStringBuilder6.append((CharSequence) " ~").append(q);
                                                    spannableStringBuilder6.setSpan(new bw4(j6c.t6, this.K0), length3, spannableStringBuilder6.length(), 33);
                                                }
                                                q1cVar7.g(on6.M0(2131749442, null), spannableStringBuilder6, null, null);
                                            }
                                            boolean z10 = b10 == 9;
                                            if ((b10 == 3 || z10) && j4 > 0) {
                                                r13 = 0;
                                                q1cVar7.g(on6.M0(z10 ? 2131749441 : 2131749439, null), j88.l(j4), null, null);
                                            } else {
                                                r13 = 0;
                                            }
                                            if (z10 && c.i > 0) {
                                                q1cVar7.g(on6.M0(2131749440, r13), j88.m(c.i), r13, r13);
                                            }
                                            if (b10 == 5 && i8 > 0) {
                                                q1cVar7.g(on6.M0(2131749443, r13), l1(i8), r13, r13);
                                            }
                                            if (b10 == 6 && c.k) {
                                                q1cVar7.g(on6.M0(2131749445, r13), j88.l(c.h), r13, r13);
                                            }
                                            final String str10 = c.l;
                                            if (str10 != null && (i3 = c.m) != 0) {
                                                final byte b11 = 2;
                                                T0(q1cVar7, on6.M0(i3, r13), str10, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: x8b
                                                    public final /* synthetic */ pcb b;

                                                    {
                                                        this.b = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        byte b82 = b11;
                                                        String str72 = str10;
                                                        pcb pcbVar = this.b;
                                                        switch (b82) {
                                                            case 0:
                                                                cm.g(str72);
                                                                pcbVar.j().Q(R.raw.copy, 36, on6.M0(2131742719, null)).k(false);
                                                                break;
                                                            case 1:
                                                                cm.g(str72);
                                                                pcbVar.j().Q(R.raw.copy, 36, on6.M0(2131742719, null)).k(false);
                                                                break;
                                                            default:
                                                                cm.g(str72);
                                                                pcbVar.j().Q(R.raw.copy, 36, on6.M0(2131742719, null)).k(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            if (this.h3.date != 0) {
                                                q1cVar7.g(on6.M0(2131742660, null), l1(this.h3.date), null, null);
                                            }
                                        } else {
                                            lcbVar2 = lcbVar4;
                                            cls = TL_stars.starGiftAttributeModel.class;
                                            cls2 = TL_stars.starGiftAttributePattern.class;
                                            cls3 = cls4;
                                            long e2 = ztc.h(this.a).e();
                                            this.c2.o(on6.M0(this.h3.incoming ? 2131742510 : 2131742535, null), this.a, e2, new y8b(this, e2, (byte) 3));
                                            long abs3 = Math.abs(this.h3.fee);
                                            if (abs3 > 0) {
                                                TextView textView2 = new TextView(getContext());
                                                textView2.setGravity(16);
                                                textView2.setIncludeFontPadding(false);
                                                textView2.setTextSize(1, f);
                                                m7c.X(textView2, j6c.A6, this.K0);
                                                textView2.setText(vbd.w0(this.a, abs3, this.K0));
                                                r11 = 0;
                                                q1cVar7.d(textView2, on6.M0(2131742636, null));
                                            } else {
                                                r11 = 0;
                                            }
                                            if (this.h3.date != 0) {
                                                q1cVar7.g(on6.M0(2131742660, r11), on6.Q(this.h3.date), r11, r11);
                                            }
                                        }
                                    } else {
                                        lcbVar2 = lcbVar4;
                                        cls = TL_stars.starGiftAttributeModel.class;
                                        cls2 = TL_stars.starGiftAttributePattern.class;
                                        cls3 = cls4;
                                    }
                                    bcbVar = this.M2;
                                    f71 f71Var = this.e2;
                                    if (bcbVar != null || !bcbVar.o) {
                                        if (this.h3 == null) {
                                            f71Var.setFilled(true);
                                            f71Var.i(on6.M0(2131747437, null), !this.d3, true);
                                            f71Var.g(null, !this.d3);
                                            f71Var.setOnClickListener(new v8b(this, (byte) 0));
                                        } else {
                                            byte b12 = 1;
                                            if (!F1(tL_starGiftUnique) || !d1()) {
                                                tL_starGiftUnique2 = tL_starGiftUnique;
                                                if (D1(this.a, gl3.n(tL_starGiftUnique2.owner_id)) || tL_starGiftUnique2.resell_amount == null || B1(this.a, tL_starGiftUnique2)) {
                                                    if (this.P2) {
                                                        if (!c1()) {
                                                            HashMap hashMap = r78.a;
                                                            if (TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                                                if (tL_starGiftUnique2.offer_min_stars > 0) {
                                                                }
                                                            }
                                                        }
                                                        f71Var.setFilled(true);
                                                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder("$ ");
                                                        spannableStringBuilder7.setSpan(new mq2(R.drawable.settings_dollar_circle, 0), 0, 1, 33);
                                                        spannableStringBuilder7.append((CharSequence) on6.M0(2131749578, null));
                                                        f71Var.i(spannableStringBuilder7, !this.d3, true);
                                                        f71Var.g(null, !this.d3);
                                                        f71Var.setOnClickListener(new v8b(this, (byte) 3));
                                                    }
                                                    if (!this.o2 || this.T1 == null || this.D2 == null || t1() < 0 || this.D2.b(t1()) < 0) {
                                                        f71Var.setFilled(true);
                                                        f71Var.i(on6.M0(2131747437, null), !this.d3, true);
                                                        f71Var.g(null, !this.d3);
                                                        f71Var.setOnClickListener(new v8b(this, (byte) 4));
                                                    } else {
                                                        f71Var.setFilled(false);
                                                        int b13 = this.D2.b(t1());
                                                        SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                        spannableStringBuilder8.append((CharSequence) on6.M0(2131749768, null));
                                                        Object obj = this.D2.get(b13);
                                                        if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                                                            z2 = true;
                                                        } else {
                                                            spannableStringBuilder8.append((CharSequence) " e");
                                                            z2 = true;
                                                            spannableStringBuilder8.setSpan(new cn(document, f71Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                        }
                                                        f71Var.i(spannableStringBuilder8, this.d3 ^ z2, z2);
                                                        f71Var.g(null, this.d3 ^ z2);
                                                        f71Var.setOnClickListener(new w8b(this, b13, (byte) 0));
                                                    }
                                                } else {
                                                    f71Var.setFilled(true);
                                                    m2(tL_starGiftUnique);
                                                    f71Var.setOnClickListener(new v8b(this, (byte) 2));
                                                }
                                                this.n1.setTitle(this.U2);
                                                bcbVar2 = this.M2;
                                                if (bcbVar2 != null) {
                                                    boolean z11 = this.N2;
                                                    u8b u8bVar = new u8b(this, (byte) 1);
                                                    u8b u8bVar2 = new u8b(this, (byte) 2);
                                                    ArrayList arrayList = bcbVar2.f;
                                                    lcb lcbVar5 = bcbVar2.a;
                                                    TL_stars.TL_starGiftUnique tL_starGiftUnique4 = bcbVar2.l;
                                                    if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                                        z3 = bcbVar2.o;
                                                    } else if (z11) {
                                                        xf0 upgradeImageView = lcbVar5.getUpgradeImageView();
                                                        ecb ecbVar = lcbVar5.c;
                                                        TL_stars.starGiftAttributeModel upgradeImageViewAttribute = lcbVar5.getUpgradeImageViewAttribute();
                                                        TL_stars.starGiftAttributePattern upgradePatternAttribute = lcbVar5.getUpgradePatternAttribute();
                                                        TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = lcbVar5.getUpgradeBackdropAttribute();
                                                        TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) afb.i(tL_starGiftUnique2.attributes, cls);
                                                        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) afb.i(tL_starGiftUnique2.attributes, cls2);
                                                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) afb.i(tL_starGiftUnique2.attributes, cls3);
                                                        bcbVar2.o = true;
                                                        bcbVar2.l = tL_starGiftUnique2;
                                                        bcbVar2.r = u8bVar;
                                                        bcbVar2.s = u8bVar2;
                                                        bcbVar2.t = (float) Math.random();
                                                        bcbVar2.m = System.currentTimeMillis();
                                                        bcbVar2.n = 0.0f;
                                                        bcbVar2.p = false;
                                                        bcbVar2.q = false;
                                                        bcbVar2.o = true;
                                                        xbb xbbVar = bcbVar2.h;
                                                        if (xbbVar != null) {
                                                            xbbVar.a();
                                                        }
                                                        zbb zbbVar = new zbb(ecbVar, stargiftattributemodel2);
                                                        if (ecbVar.isAttachedToWindow() && zbbVar.c) {
                                                            zbbVar.d.H();
                                                        }
                                                        bcbVar2.h = new xbb(new vbb(bcbVar2, (byte) 0), bcbVar2.e, new zbb(upgradeImageView, upgradeImageViewAttribute), zbbVar, 0.9f, bcbVar2.t > 0.5f ? 3 : 2);
                                                        xbb xbbVar2 = bcbVar2.i;
                                                        if (xbbVar2 != null) {
                                                            xbbVar2.a();
                                                        }
                                                        bcbVar2.i = new xbb(new vbb(bcbVar2, (byte) 0), bcbVar2.g, new acb(upgradePatternAttribute), new acb(stargiftattributepattern), 1.0f, bcbVar2.t > 0.5f ? 2 : 1);
                                                        xbb xbbVar3 = bcbVar2.j;
                                                        if (xbbVar3 != null) {
                                                            xbbVar3.a();
                                                        }
                                                        bcbVar2.j = new xbb(new vbb(bcbVar2, (byte) 0), arrayList, new ybb(upgradeBackdropAttribute), new ybb(stargiftattributebackdrop2), 0.5f, bcbVar2.t > 0.5f ? 2 : 1);
                                                        xbb xbbVar4 = bcbVar2.k;
                                                        if (xbbVar4 != null) {
                                                            xbbVar4.a();
                                                        }
                                                        bcbVar2.k = new xbb(new vbb(bcbVar2, (byte) 0), arrayList, new ybb(upgradeBackdropAttribute), new ybb(stargiftattributebackdrop2), 1.25f, bcbVar2.t > 0.5f ? 2 : 1);
                                                        bcbVar2.b();
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    if (z3) {
                                                        lcb lcbVar6 = lcbVar2;
                                                        lcbVar6.b.setAlpha(0.0f);
                                                        lcbVar6.c.setAlpha(1.0f);
                                                        f71Var.i(on6.M0(2131749339, null), true, true);
                                                        f71Var.setFilled(true);
                                                        f71Var.setOnClickListener(new v8b(this, (byte) 6));
                                                        int length4 = ((pcb) this.S2.d).R2.length - 1;
                                                        bn9 bn9Var = this.m1;
                                                        bn9Var.B0(length4);
                                                        bn9Var.post(new u8b(this, (byte) 3));
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            f71Var.setFilled(true);
                                            f71Var.i(on6.M0(2131750359, null), !this.d3, true);
                                            f71Var.g(null, !this.d3);
                                            f71Var.setOnClickListener(new v8b(this, b12));
                                        }
                                    }
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    this.n1.setTitle(this.U2);
                                    bcbVar2 = this.M2;
                                    if (bcbVar2 != null) {
                                    }
                                }
                                r14 = 0;
                                q1cVar2 = q1cVar;
                                r12 = b2;
                                V0(afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                                V0(afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                                V0(afb.i(tL_starGiftUnique.attributes, cls4));
                                String str82 = "+";
                                if (z) {
                                }
                                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                if (stargiftattributeoriginaldetails == null) {
                                }
                                if (this.h3 == null) {
                                }
                                bcbVar = this.M2;
                                f71 f71Var2 = this.e2;
                                if (bcbVar != null) {
                                }
                                if (this.h3 == null) {
                                }
                                tL_starGiftUnique2 = tL_starGiftUnique;
                                this.n1.setTitle(this.U2);
                                bcbVar2 = this.M2;
                                if (bcbVar2 != null) {
                                }
                            } else {
                                charSequence2 = stargiftattributemodel.name;
                            }
                        }
                        charSequence = charSequence2;
                        if (tL_textWithEntities != null) {
                        }
                        spannable = null;
                        lcb lcbVar42 = lcbVar;
                        lcbVar42.h(0, spannableStringBuilder, charSequence, f2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.l3 = null;
                        q1c q1cVar52 = this.c2;
                        q1cVar52.removeAllViews();
                        if (z) {
                        }
                        r14 = 0;
                        q1cVar2 = q1cVar;
                        r12 = b2;
                        V0(afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        V0(afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        V0(afb.i(tL_starGiftUnique.attributes, cls4));
                        String str822 = "+";
                        if (z) {
                        }
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails == null) {
                        }
                        if (this.h3 == null) {
                        }
                        bcbVar = this.M2;
                        f71 f71Var22 = this.e2;
                        if (bcbVar != null) {
                        }
                        if (this.h3 == null) {
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.n1.setTitle(this.U2);
                        bcbVar2 = this.M2;
                        if (bcbVar2 != null) {
                        }
                    }
                } else {
                    charSequence = k88.c(this.h3).e();
                }
                b = 1;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                lcb lcbVar422 = lcbVar;
                lcbVar422.h(0, spannableStringBuilder, charSequence, f2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.l3 = null;
                q1c q1cVar522 = this.c2;
                q1cVar522.removeAllViews();
                if (z) {
                }
                r14 = 0;
                q1cVar2 = q1cVar;
                r12 = b2;
                V0(afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                V0(afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                V0(afb.i(tL_starGiftUnique.attributes, cls4));
                String str8222 = "+";
                if (z) {
                }
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails == null) {
                }
                if (this.h3 == null) {
                }
                bcbVar = this.M2;
                f71 f71Var222 = this.e2;
                if (bcbVar != null) {
                }
                if (this.h3 == null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.n1.setTitle(this.U2);
                bcbVar2 = this.M2;
                if (bcbVar2 != null) {
                }
            }
        }
        i = 8;
        TL_stars.starGiftAttributeModel stargiftattributemodel3 = (TL_stars.starGiftAttributeModel) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(on6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        Class<TL_stars.starGiftAttributeBackdrop> cls42 = TL_stars.starGiftAttributeBackdrop.class;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = (TL_stars.starGiftAttributeBackdrop) afb.i(tL_starGiftUnique.attributes, cls42);
        if (lcbVar3.S) {
        }
        lcbVar = lcbVar3;
        spannableStringBuilder.setSpan(new nl((byte) 2, v18.T2, false), length, spannableStringBuilder.length(), 33);
        wallettransaction = this.h3;
        if (wallettransaction != null) {
        }
        wallettransaction2 = this.h3;
        if (wallettransaction2 == null) {
        }
    }

    public final int m1() {
        if (this.a3.d(1)) {
            return this.p2.getMeasuredHeight();
        }
        if (this.a3.d(2)) {
            return this.y2.getMeasuredHeight();
        }
        if (this.a3.d(3)) {
            return this.A2.getMeasuredHeight();
        }
        if (this.a3.d(4)) {
            return 0;
        }
        return this.a2.getMeasuredHeight();
    }

    public final void m2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        jk resellAmount = tL_starGiftUnique.getResellAmount(kk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        kk kkVar = kk.b;
        f71 f71Var = this.e2;
        if (z) {
            f71Var.i(fhb.B1(fhb.d1(on6.a0(null, null, 2131745749, tL_starGiftUnique.getResellAmount(kkVar).d()), true), true), !this.d3, true);
            f71Var.g(j88.p(tL_starGiftUnique) ? null : fhb.b1(on6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.d3);
            return;
        }
        f71Var.i(fhb.b1(on6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.d3, true);
        jk resellAmount2 = tL_starGiftUnique.getResellAmount(kkVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && j88.g(this.a, tL_starGiftUnique, x1())) {
            r4 = fhb.B1(fhb.d1(on6.a0(null, null, 2131745750, resellAmount2.d()), true), true);
        }
        f71Var.g(r4, !this.d3);
    }

    public final long n1() {
        TLRPC.Peer peer;
        ug7 ug7Var = this.E2;
        if (ug7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? gl3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.R1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return gl3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = ug7Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? gl3.n(peer2) : ug7Var.T3() ? ug7.B0(this.E2.k) : ztc.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return gl3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return gl3.n(peer3);
        }
        return 0L;
    }

    public final void n2() {
        lcb lcbVar = this.Z1;
        lcbVar.S = true;
        xab xabVar = this.a2;
        xabVar.setPadding(xabVar.getPaddingLeft(), cm.M(18.0f), xabVar.getPaddingRight(), xabVar.getPaddingBottom());
        q1c q1cVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q1cVar.getLayoutParams();
        marginLayoutParams.bottomMargin = cm.M(9.33f);
        q1cVar.setLayoutParams(marginLayoutParams);
        lcbVar.d[0].setOnClickListener(new v8b(this, (byte) 15));
        mi6 mi6Var = lcbVar.H[0];
        if (mi6Var != null) {
            mi6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final TL_stars.StarGift o1() {
        ug7 ug7Var = this.E2;
        if (ug7Var != null) {
            TLRPC.Message message = ug7Var.k;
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

    public final void o2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = ztc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= TLObject.FLAG_12;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.Z1.setWalletDisplayed(z);
        D2();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.a).b(this, v18.J3);
        v18.f(this.a).b(this, v18.e4);
    }

    @Override // jz0, android.app.Dialog
    public final void onBackPressed() {
        lcb lcbVar;
        obb obbVar;
        if (this.a3.c(4) && (lcbVar = this.Z1) != null && (obbVar = lcbVar.Q) != null) {
            if (obbVar.m0) {
                return;
            }
            if (obbVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.x2 || this.a3.b <= 0 || this.e2.U || this.p3) {
            super.onBackPressed();
            return;
        }
        ug7 ug7Var = this.E2;
        if (ug7Var != null) {
            i2(ug7Var, null);
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                k2(savedStarGift, this.D2);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
                if (tL_starGiftUnique != null) {
                    j2(this.F2, tL_starGiftUnique, this.D2);
                }
            }
        }
        z2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.a).n(this, v18.J3);
        v18.f(this.a).n(this, v18.e4);
    }

    public final String p1() {
        TL_stars.StarGift o1 = o1();
        if (!(o1 instanceof TL_stars.TL_starGiftUnique)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) o1).title);
        sb.append(" #");
        return ny6.k(r3.num, ',', sb);
    }

    public final void p2(boolean z) {
        int t1 = t1();
        if (t1 >= 0) {
            int i = (z ? 1 : -1) + t1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < t1 : i2 > t1)) {
                i = i2;
            }
            seb sebVar = this.D2;
            Object obj = (sebVar == null || i < 0 || i >= sebVar.e()) ? null : this.D2.get(i);
            if (obj != null) {
                if ((z ? this.X1 : this.W1) != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (j1((z ? this.X1 : this.W1).C2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (k1((z ? this.X1 : this.W1).G2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                i75 i75Var = new i75(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    i75Var.n2();
                }
                cs9 cs9Var = this.Q2;
                if (cs9Var != null) {
                    i75Var.Q2 = cs9Var;
                }
                if (this.g2) {
                    i75Var.g2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    i75Var.k2((TL_stars.SavedStarGift) obj, this.D2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    i75Var.j2(tL_starGiftUnique.slug, tL_starGiftUnique, this.D2);
                }
                cm.E2(i75Var.b);
                if (z) {
                    this.X1 = i75Var;
                } else {
                    this.W1 = i75Var;
                }
            }
        }
    }

    public final void q2() {
        TL_stars.TL_starGiftUnique y1 = y1();
        if (y1 == null) {
            return;
        }
        TLRPC.Peer peer = y1.owner_id;
        if (peer == null) {
            peer = y1.host_id;
        }
        long n = gl3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(y1.title);
        sb.append(" #");
        this.z2.setText(on6.a0(null, null, 2131749746, ny6.k(y1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131749748, null));
        if (n == ztc.h(this.a).e() && !ztc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            mq2 mq2Var = this.W2;
            if (mq2Var == null) {
                mq2Var = new mq2(R.drawable.msg_mini_lock3, 0);
                this.W2 = mq2Var;
            }
            spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        f71 f71Var = this.e2;
        f71Var.i(spannableStringBuilder, true, true);
        f71Var.g(null, true);
        f71Var.setOnClickListener(new v8b(this, (byte) 12));
        this.Z1.setWearPreview(ep7.s1(this.a).b2(n));
        z2(2, false, null);
        this.x2 = true;
    }

    public final TL_stars.InputSavedStarGift r1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.R1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = ep7.s1(this.a).j1(j);
            ug7 ug7Var = this.E2;
            if (ug7Var == null || (message3 = ug7Var.k) == null) {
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
        ug7 ug7Var2 = this.E2;
        if (ug7Var2 != null && (message2 = ug7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                ep7 s1 = ep7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                tL_inputSavedStarGiftChat2.peer = s1.j1(peer != null ? gl3.n(peer) : ug7.B0(this.E2.k));
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (ug7Var2 != null && (message = ug7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                ep7 s12 = ep7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                tL_inputSavedStarGiftChat3.peer = s12.j1(peer2 != null ? gl3.n(peer2) : ug7.B0(this.E2.k));
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        ug7 ug7Var3 = this.E2;
        if (ug7Var3 != null) {
            TLRPC.Message message4 = ug7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = ug7Var3.f1();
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

    public final void r2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique y1 = y1();
        TL_stars.InputSavedStarGift r1 = r1();
        if (r1 == null || y1 == null) {
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
        tL_inputInvoiceStarGiftDropOriginalDetails.stargift = r1;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
        JSONObject u = ty0.u(this.K0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new xv0((Object) this, (Object) charSequence, (Object) y1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 21));
    }

    @Override // jz0
    public final void s0(int i) {
        super.s0(i);
        cm.r3(this, 0, false, null);
    }

    public final String s1() {
        TL_stars.StarGift o1 = o1();
        if (!(o1 instanceof TL_stars.TL_starGiftUnique) || o1.slug == null) {
            return null;
        }
        return ep7.s1(this.a).S2 + "/nft/" + o1.slug;
    }

    public final void s2() {
        TL_stars.TL_starGiftUnique y1 = y1();
        Context context = getContext();
        new l65(this.a, gl3.n(y1.owner_id), new u8b(this, (byte) 7), this.K0, context, y1).show();
    }

    @Override // jz0, android.app.Dialog
    public final void show() {
        ug7 ug7Var;
        TLRPC.Message message;
        String str;
        if (ep7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.e3;
        if (nftitem != null && (str = this.F2) != null && this.G2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new nh8((r18) this, (Object) nftitem, str, (byte) 22));
        }
        if (this.F2 != null && this.G2 == null) {
            ee eeVar = new ee(3, null, getContext());
            eeVar.r(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new ym7(this, eeVar, (byte) 28));
        } else if (this.C2 == null && (ug7Var = this.E2) != null && (message = ug7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        ee eeVar2 = new ee(3, null, getContext());
                        eeVar2.r(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new nh8((Object) this, (Object) tL_messageActionStarGift, (Object) eeVar2, (byte) 20));
                        return;
                    }
                    if (r1() != null) {
                        ee eeVar3 = new ee(3, null, getContext());
                        eeVar3.r(500L);
                        afb.v(this.a, false).J(r1(), new tv9(this, eeVar3, (byte) 11));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final int t1() {
        int indexOf;
        seb sebVar = this.D2;
        if (sebVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift != null) {
            indexOf = sebVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = sebVar.indexOf(tL_starGiftUnique);
        }
        if (indexOf >= 0) {
            return indexOf;
        }
        TL_stars.StarGift o1 = o1();
        for (int i = 0; i < this.D2.e(); i++) {
            Object obj = this.D2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift2 = this.C2;
                if (savedStarGift2 != null) {
                    if (j1(savedStarGift2, (TL_stars.SavedStarGift) obj)) {
                        return i;
                    }
                }
                if (o1 != null) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj).gift;
                    if (o1 != starGift) {
                        if ((o1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && o1.id == starGift.id) {
                        }
                    }
                    return i;
                }
                continue;
            } else {
                if ((obj instanceof TL_stars.TL_starGiftUnique) && k1(this.G2, (TL_stars.TL_starGiftUnique) obj)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final void t2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        pr5 pr5Var = this.A3;
        if ((pr5Var != null && pr5Var.c0 && this.B3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof t3b)) {
                return;
            } else {
                layout = ((t3b) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            c71[] c71VarArr = (c71[]) spanned.getSpans(0, spanned.length(), c71.class);
            if (c71VarArr == null || c71VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(c71VarArr[c71VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof t3b)) {
                return;
            }
            t3b t3bVar = (t3b) view;
            primaryHorizontal = (t3bVar.getRightDrawableWidth() / 2.0f) + t3bVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        abb abbVar = this.S1;
        abbVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        pr5 pr5Var2 = this.A3;
        if (pr5Var2 != null) {
            pr5Var2.f(true);
            this.A3 = null;
        }
        pr5 pr5Var3 = new pr5(getContext(), 3);
        pr5Var3.r(!z);
        pr5Var3.v(charSequence);
        pr5Var3.q(0.0f, (iArr[0] + primaryHorizontal) - (cm.M(16.0f) + this.v0));
        pr5Var3.setTranslationY(((iArr[1] - cm.M(100.0f)) - (view.getHeight() / 2.0f)) + cm.M((z ? 18 : 0) + 4.33f));
        pr5Var3.d = 3000L;
        pr5Var3.setPadding(cm.M(16.0f) + this.v0, 0, cm.M(16.0f) + this.v0, 0);
        pr5Var3.u0 = new ph(pr5Var3, (byte) 8);
        pr5Var3.x();
        abbVar.addView(pr5Var3, zdf.c(100.0f, -1));
        this.A3 = pr5Var3;
        this.B3 = view;
    }

    public final TL_stars.SavedStarGift u1(boolean z) {
        int t1 = t1();
        if (t1 >= 0) {
            int i = (z ? 1 : -1) + t1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < t1 : i2 > t1)) {
                i = i2;
            }
            seb sebVar = this.D2;
            Object obj = (sebVar == null || i < 0 || i >= sebVar.e()) ? null : this.D2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final void u2() {
        TL_stars.TL_starGiftUnique y1 = y1();
        Context context = getContext();
        new o88(this.a, gl3.n(y1.owner_id), new u8b(this, (byte) 4), this.K0, context, y1).show();
    }

    public final TL_stars.TL_starGiftUnique v1(boolean z) {
        int t1 = t1();
        if (t1 >= 0) {
            int i = (z ? 1 : -1) + t1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < t1 : i2 > t1)) {
                i = i2;
            }
            seb sebVar = this.D2;
            Object obj = (sebVar == null || i < 0 || i >= sebVar.e()) ? null : this.D2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void v2(int i, Context context, boolean z) {
        LinearLayout k = le9.k(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cm.M(64.0f);
        int i2 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.u0(i2, this.K0));
        i7c M2 = m7c.M(i2);
        f6c f6cVar = this.K0;
        frameLayout.setBackground(H);
        m7c.j(frameLayout, H, M2, null, f6cVar);
        k.addView(frameLayout, zdf.t(64, 64, 49, 0, 6, 0, 0));
        ei9 ei9Var = new ei9(context);
        ei9Var.setScaleType(ImageView.ScaleType.CENTER);
        ei9Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(ei9Var, zdf.r(64, 64, 17));
        ei9Var.d();
        TextView b = ymf.b(context, 20.0f, j6c.A6, true, null);
        b.setGravity(17);
        b.setText(on6.M0(z ? 2131749918 : 2131749824, null));
        k.addView(b, zdf.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = ymf.b(context, 14.0f, j6c.z6, false, null);
        b2.setGravity(17);
        b2.setText(on6.a0(null, null, z ? 2131749919 : 2131749825, on6.c0(Math.max(10, i))));
        k.addView(b2, zdf.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        alertDialog$Builder.o();
    }

    public final boolean w2() {
        if (!j88.p(y1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = on6.M0(2131749831, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131749419, null);
        if (d1()) {
            alertDialog$Builder.j(on6.M0(2131750359, null), new l9b(this, (byte) 2));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    public final long x1() {
        if (this.G2 != null && this.H2) {
            long j = this.R1;
            if (j != 0) {
                return j;
            }
        }
        return ztc.h(this.a).e();
    }

    public final boolean x2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!wz8.B(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || j88.p(tL_starGiftUnique)) {
            return false;
        }
        c D = c.D(this.a);
        return c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address);
    }

    public final TL_stars.TL_starGiftUnique y1() {
        TL_stars.StarGift o1 = o1();
        if (o1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) o1;
        }
        return null;
    }

    public final void y2(boolean z, ee eeVar, k21 k21Var, Runnable runnable) {
        k21Var.d();
        ztc h = ztc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            X1(z, k21Var, runnable);
        } else {
            A1(tmppassword2.tmp_password, null, z, new of5(this, z, k21Var, runnable, eeVar));
        }
    }

    @Override // k01, jz0
    public final boolean z() {
        if (this.a3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    public final boolean z1(boolean z) {
        return (u1(z) == null && v1(z) == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z2(int i, boolean z, lb8 lb8Var) {
        int i2;
        pr5 pr5Var;
        bcb bcbVar;
        ValueAnimator valueAnimator = this.b3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b3 = null;
        }
        lcb lcbVar = this.Z1;
        if (i != 1) {
            cm.r(lcbVar.t0);
        }
        if (!this.d3) {
            this.Z2 = Float.valueOf(this.S1.b());
        }
        rbb rbbVar = this.a3;
        this.a3 = new rbb(rbbVar == null ? (byte) 0 : rbbVar.b, i);
        kz0 kz0Var = this.S2;
        int finalHeight = lcbVar.getFinalHeight();
        int m1 = m1();
        if (this.a3.d(1)) {
            FrameLayout frameLayout = this.k2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                kz0Var.H(finalHeight, m1 + i2);
                if (this.a3.b == 0 && (bcbVar = this.M2) != null) {
                    bcbVar.c();
                }
                rbb rbbVar2 = this.a3;
                xab xabVar = this.A2;
                xab xabVar2 = this.y2;
                xab xabVar3 = this.p2;
                xab xabVar4 = this.a2;
                if (z) {
                    rbbVar2.c = 1.0f;
                    M1();
                    xabVar4.setVisibility(i == 0 ? 0 : 8);
                    xabVar3.setVisibility(i == 1 ? 0 : 8);
                    xabVar2.setVisibility(i == 2 ? 0 : 8);
                    xabVar.setVisibility(i != 3 ? 8 : 0);
                    B2();
                    if (lb8Var != null) {
                        lb8Var.run();
                    }
                } else {
                    xabVar4.setVisibility(rbbVar2.b(0) ? 0 : 8);
                    xabVar3.setVisibility(this.a3.b(1) ? 0 : 8);
                    xabVar2.setVisibility(this.a3.b(2) ? 0 : 8);
                    xabVar.setVisibility(this.a3.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.b3 = ofFloat;
                    ofFloat.addUpdateListener(new vha(this, (byte) 14));
                    this.b3.addListener(new qab(this, i, lb8Var));
                    this.b3.setInterpolator(i83.h);
                    this.b3.setDuration(320L);
                    this.b3.start();
                    rbb rbbVar3 = this.a3;
                    xf0[] xf0VarArr = lcbVar.d;
                    byte b = rbbVar3.a;
                    byte b2 = rbbVar3.b;
                    if (b != b2) {
                        bi9 x = xf0VarArr[b].getImageReceiver().x();
                        bi9 x2 = xf0VarArr[b2].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                    }
                }
                pr5Var = this.A3;
                if (pr5Var == null) {
                    pr5Var.f(true);
                    this.A3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        kz0Var.H(finalHeight, m1 + i2);
        if (this.a3.b == 0) {
            bcbVar.c();
        }
        rbb rbbVar22 = this.a3;
        xab xabVar5 = this.A2;
        xab xabVar22 = this.y2;
        xab xabVar32 = this.p2;
        xab xabVar42 = this.a2;
        if (z) {
        }
        pr5Var = this.A3;
        if (pr5Var == null) {
        }
    }
}
