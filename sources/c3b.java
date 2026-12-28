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
import java.util.Set;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class c3b extends d01 implements uv7 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final l1b A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public dmc C2;
    public ym5 C3;
    public g5b D2;
    public View D3;
    public xa7 E2;
    public String F2;
    public TL_stars.TL_starGiftUnique G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public o2b M2;
    public boolean N2;
    public n1b O2;
    public boolean P2;
    public mk9 Q2;
    public final long R1;
    public final int[] R2;
    public final o1b S1;
    public vc S2;
    public final k1b T1;
    public int T2;
    public final lo4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public j45 W1;
    public final HashSet W2;
    public j45 X1;
    public ml9 X2;
    public final m1b Y1;
    public so2 Y2;
    public final y2b Z1;
    public boolean Z2;
    public final l1b a2;
    public c1b a3;
    public final kd6 b2;
    public Float b3;
    public final nee c2;
    public e2b c3;
    public final kd6 d2;
    public ValueAnimator d3;
    public final v61 e2;
    public so2 e3;
    public final v61 f2;
    public boolean f3;
    public boolean g2;
    public TL_wallet.nftItem g3;
    public z35 h2;
    public knf h3;
    public final FrameLayout i2;
    public lnf i3;
    public final kd6 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public a3b n2;
    public View n3;
    public boolean o2;
    public h29 o3;
    public final l1b p2;
    public boolean p3;
    public final cc[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final ji2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final ji2 w2;
    public yed w3;
    public boolean x2;
    public final so2[] x3;
    public final l1b y2;
    public final lza y3;
    public final TextView z2;
    public int z3;

    public c3b(Context context, int i, long j, wie wieVar, View view) {
        super(context, (e) null, false, false, wieVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new e2b(0, 0);
        this.f3 = true;
        this.x3 = new so2[1];
        this.y3 = new lza(this, (byte) 15);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, nm.M(82.0f) / (nm.q.y + nm.m));
        this.w = true;
        this.b = new j1b((byte) 0, context, this);
        o1b o1bVar = new o1b(this, context);
        this.S1 = o1bVar;
        k1b k1bVar = new k1b(this, context);
        this.T1 = k1bVar;
        k1bVar.setAdapter(new ap0((byte) 8, context, this));
        G2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = aje.b5;
        cke.h(i2, wieVar, view2);
        FrameLayout.LayoutParams e = nqh.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(k1bVar, nqh.e(-1, -1, yv7.D1));
        F(i2);
        nm.F2(this.m1);
        o1bVar.addView(this.m1, nqh.e(-1, -1, yv7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        l1b l1bVar = new l1b(this, context, (byte) 0);
        this.a2 = l1bVar;
        l1bVar.setOrientation(1);
        l1bVar.setPadding(nm.M(14.0f) + this.v0, nm.M(16.0f), nm.M(14.0f) + this.v0, nm.M(68.0f));
        o1bVar.addView(l1bVar, nqh.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        du2.t(textView, 1, 40.0f);
        int i4 = aje.xi;
        cke.X(textView, i4, wieVar);
        linearLayout.addView(textView, nqh.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        cke.X(textView2, aje.t6, wieVar);
        linearLayout.addView(textView2, nqh.t(-1, 20, 1, 0, 3, 0, 0));
        l1bVar.addView(linearLayout, nqh.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        kd6 kd6Var = new kd6(context, wieVar);
        this.b2 = kd6Var;
        int i5 = aje.k5;
        cke.X(kd6Var, i5, wieVar);
        kd6Var.setTextSize(1, 12.0f);
        kd6Var.setGravity(17);
        kd6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        cke.G(kd6Var, aje.Rc, wieVar);
        kd6Var.setDisablePaddingsOffsetY(true);
        l1bVar.addView(kd6Var, nqh.t(-2, -2, 1, 4, -2, 4, 16));
        kd6Var.setVisibility(8);
        nee neeVar = new nee(context, wieVar);
        this.c2 = neeVar;
        l1bVar.addView(neeVar, nqh.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        kd6 kd6Var2 = new kd6(context, wieVar);
        this.d2 = kd6Var2;
        cke.X(kd6Var2, i5, wieVar);
        kd6Var2.setTextSize(1, 12.0f);
        kd6Var2.setGravity(17);
        kd6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
        cke.G(kd6Var2, i4, wieVar);
        kd6Var2.setDisablePaddingsOffsetY(true);
        kd6Var2.setPadding(nm.M(5.0f), 0, nm.M(5.0f), 0);
        l1bVar.addView(kd6Var2, nqh.t(-2, -2, 1, 4, 2, 4, 8));
        kd6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = aje.c6;
        wu9 W = aje.W(aje.u0(i6, wieVar), 21, 21);
        yje M = cke.M(i6);
        linearLayout2.setBackground(W);
        cke.j(linearLayout2, W, null, M, wieVar);
        ji2 ji2Var = new ji2(24, wieVar, context);
        this.w2 = ji2Var;
        int i7 = aje.b7;
        int i8 = aje.d7;
        int i9 = aje.e7;
        ji2Var.b(i7, i8, i9);
        ji2Var.setDrawUnchecked(true);
        ji2Var.a(false, false);
        ji2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ji2Var, nqh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = aje.d5;
        cke.X(textView3, i10, wieVar);
        du2.q(14.0f, 1, 2131750269, textView3, null);
        linearLayout2.addView(textView3, nqh.t(-2, -2, 16, 9, 0, 0, 0));
        l1bVar.addView(linearLayout2, nqh.t(-2, -2, 1, 0, -4, 0, 4));
        cxh.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new hza(this, (byte) 27));
        linearLayout2.setVisibility(8);
        l1b l1bVar2 = new l1b(this, context, (byte) 1);
        this.p2 = l1bVar2;
        l1bVar2.setOrientation(1);
        l1bVar2.setPadding(nm.M(4.0f) + this.v0, nm.M(24.0f), nm.M(4.0f) + this.v0, nm.M(66.0f));
        o1bVar.addView(l1bVar2, nqh.e(-1, -1, 55));
        cc[] ccVarArr = {r9, r7, r7};
        this.q2 = ccVarArr;
        cc ccVar = new cc(wieVar, context, false);
        ccVar.a(R.drawable.menu_feature_unique, ki6.M0(2131749731, null), ki6.M0(2131749234, null));
        l1bVar2.addView(ccVarArr[0], nqh.o(-1, -2));
        cc ccVar2 = new cc(wieVar, context, false);
        ccVar2.a(R.drawable.menu_feature_tradable, ki6.M0(2131749725, null), ki6.M0(2131749232, null));
        l1bVar2.addView(ccVarArr[1], nqh.o(-1, -2));
        cc ccVar3 = new cc(wieVar, context, false);
        ccVar3.a(R.drawable.menu_wear, ki6.M0(2131749229, null), ki6.M0(2131749230, null));
        l1bVar2.addView(ccVarArr[2], nqh.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = aje.X6;
        cke.h(i11, wieVar, view3);
        l1bVar2.addView(view3, nqh.n(1.0f / nm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        linearLayout3.setOrientation(0);
        wu9 W2 = aje.W(aje.u0(i6, wieVar), 6, 6);
        yje M2 = cke.M(i6);
        linearLayout3.setBackground(W2);
        cke.j(linearLayout3, W2, null, M2, wieVar);
        ji2 ji2Var2 = new ji2(24, wieVar, context);
        this.t2 = ji2Var2;
        ji2Var2.b(i7, i8, i9);
        ji2Var2.setDrawUnchecked(true);
        ji2Var2.a(false, false);
        ji2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(ji2Var2, nqh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        cke.X(textView4, i10, wieVar);
        du2.q(14.0f, 1, 2131750277, textView4, null);
        linearLayout3.addView(textView4, nqh.t(-2, -2, 16, 9, 0, 0, 0));
        l1bVar2.addView(linearLayout3, nqh.t(-2, -2, 1, 0, 0, 0, 4));
        cxh.b(linearLayout3, 0.025f, 1.5f);
        l1b l1bVar3 = new l1b(this, context, (byte) 2);
        this.y2 = l1bVar3;
        l1bVar3.setOrientation(1);
        l1bVar3.setPadding(nm.M(4.0f) + this.v0, nm.M(20.0f), nm.M(4.0f) + this.v0, nm.M(66.0f));
        o1bVar.addView(l1bVar3, nqh.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        cke.X(textView5, i10, wieVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(nm.o());
        l1bVar3.addView(textView5, nqh.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        cke.X(textView6, i10, wieVar);
        textView6.setTextSize(1, 14.0f);
        g59.p(textView6, 17, null, 2131749700);
        l1bVar3.addView(textView6, nqh.t(-1, -2, 7, 20, 6, 20, 24));
        cc ccVar4 = new cc(wieVar, context, false);
        ccVar4.a(R.drawable.menu_feature_unique, ki6.M0(2131749706, null), ki6.M0(2131749707, null));
        l1bVar3.addView(r6[0], nqh.o(-1, -2));
        cc ccVar5 = new cc(wieVar, context, false);
        ccVar5.a(R.drawable.menu_feature_cover, ki6.M0(2131749704, null), ki6.M0(2131749705, null));
        l1bVar3.addView(r6[1], nqh.o(-1, -2));
        cc ccVar6 = new cc(wieVar, context, false);
        cc[] ccVarArr2 = {ccVar4, ccVar5, ccVar6};
        ccVar6.a(R.drawable.menu_verification, ki6.M0(2131749702, null), ki6.M0(2131749703, null));
        l1bVar3.addView(ccVarArr2[2], nqh.o(-1, -2));
        l1b l1bVar4 = new l1b(this, context, (byte) 3);
        this.A2 = l1bVar4;
        l1bVar4.setOrientation(1);
        l1bVar4.setPadding(nm.M(4.0f) + this.v0, nm.M(10.0f), nm.M(4.0f) + this.v0, nm.M(92.0f));
        o1bVar.addView(l1bVar4, nqh.e(-1, -1, 55));
        cc ccVar7 = new cc(wieVar, context, false);
        ccVar7.a(R.drawable.menu_feature_unique, ki6.M0(2131749651, null), ki6.M0(2131749652, null));
        l1bVar4.addView(r7[0], nqh.o(-1, -2));
        cc ccVar8 = new cc(wieVar, context, false);
        ccVar8.a(R.drawable.menu_random, ki6.M0(2131749649, null), ki6.M0(2131749650, null));
        l1bVar4.addView(r7[1], nqh.o(-1, -2));
        cc ccVar9 = new cc(wieVar, context, false);
        cc[] ccVarArr3 = {ccVar7, ccVar8, ccVar9};
        ccVar9.a(R.drawable.menu_feature_affect, ki6.M0(2131749647, null), ki6.M0(2131749648, null));
        l1bVar4.addView(ccVarArr3[2], nqh.o(-1, -2));
        l1bVar.setAlpha(1.0f);
        l1bVar2.setAlpha(0.0f);
        l1bVar3.setAlpha(0.0f);
        l1bVar4.setAlpha(0.0f);
        y2b y2bVar = new y2b(context, wieVar, new lza(this, (byte) 16), new hza(this, (byte) 28), new hza(this, (byte) 29), new v0b(this, (byte) 0), new v0b(this, (byte) 1), new v0b(this, (byte) 2), new v0b(this, (byte) 3), new v0b(this, (byte) 4));
        this.Z1 = y2bVar;
        y2bVar.Q.c.setOnClickListener(new hza(this, (byte) 24));
        int i12 = this.v0;
        y2bVar.setPadding(i12, 0, i12, 0);
        o1bVar.addView(y2bVar, nqh.e(-1, -2, 55));
        lt ltVar = this.l1;
        this.I1 = true;
        ltVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        cke.h(i2, wieVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        cke.h(i11, wieVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, nqh.a(-1.0f, 1.0f / nm.p, 55));
        v61 h = emb.h(24, wieVar, context, true);
        this.e2 = h;
        h.i(ki6.M0(2131747396, null), false, true);
        h.g(null, false);
        FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, yv7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = nm.M(14.0f) + this.v0;
        d.rightMargin = nm.M(14.0f) + this.v0;
        frameLayout.addView(h, d);
        o1bVar.addView(frameLayout, nqh.e(-1, 72, 87));
        v61 v61Var = new v61(wieVar, context, true);
        v61Var.setRoundRadius(24);
        v61Var.e();
        this.f2 = v61Var;
        v61Var.i(ki6.M0(2131749601, null), false, true);
        v61Var.setVisibility(8);
        v61Var.setOnClickListener(new hza(this, (byte) 25));
        FrameLayout.LayoutParams d2 = nqh.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(v61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        cke.h(i2, wieVar, frameLayout2);
        kd6 kd6Var3 = new kd6(context, null);
        this.j2 = kd6Var3;
        kd6Var3.setTextSize(1, 12.0f);
        cke.X(kd6Var3, i4, wieVar);
        cke.G(kd6Var3, i4, wieVar);
        kd6Var3.setGravity(17);
        frameLayout2.addView(kd6Var3, nqh.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        o1bVar.addView(frameLayout2, nqh.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new hsa(this, (byte) 3));
        linearLayout3.setOnClickListener(new hza(this, (byte) 26));
        lo4 lo4Var = new lo4(context);
        this.U1 = lo4Var;
        o1bVar.addView(lo4Var, nqh.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(nm.M(6.0f) + this.v0, 0, nm.M(6.0f) + this.v0, 0);
        o1bVar.addView(frameLayout3, nqh.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        nm.F2(this.n1);
        o1bVar.addView(this.n1, nqh.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        m1b m1bVar = new m1b(context);
        this.Y1 = m1bVar;
        o1bVar.addView(m1bVar, nqh.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        nm.o2(new mo9(m1bVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean D1(int i, TL_stars.StarGift starGift) {
        if (!d28.p(starGift)) {
            return false;
        }
        ss ssVar = gj7.w1(i).r4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !ssVar.s.f;
    }

    public static boolean F1(int i, long j) {
        return j >= 0 ? b6f.h(i).e() == j : pe2.w(5, gj7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            return b6f.h(i).e() == j;
        }
        tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
        return O0 != null && O0.creator;
    }

    public static boolean I1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        cic cicVar = tL_starGiftUnique.owner_id;
        if (cicVar == null) {
            cicVar = tL_starGiftUnique.host_id;
        }
        long n = fj3.n(cicVar);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(n));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            tub O0 = gj7.w1(i).O0(Long.valueOf(-n));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(nee neeVar, String str, String str2, float f, float f2, wie wieVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return neeVar.g(str, str2, null, null);
        }
        float M = nm.M(f);
        TextView f1bVar = new f1b(neeVar.getContext(), M);
        f1bVar.setTypeface(nm.r1("fonts/rmono.ttf"));
        int i = 0;
        f1bVar.setTextSize(0, M);
        f1bVar.setLineSpacing(nm.O(f2), 1.0f);
        cke.X(f1bVar, aje.A6, wieVar);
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
                spannableStringBuilder.setSpan(new at4(aje.s6, wieVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        f1bVar.setText(spannableStringBuilder);
        return neeVar.d(f1bVar, str);
    }

    public static void X0(nee neeVar, fpc fpcVar) {
        String M0;
        if (fpcVar instanceof tpc) {
            M0 = ki6.M0(2131750267, null);
        } else if (fpcVar instanceof xpc) {
            M0 = ki6.M0(2131750260, null);
        } else if (!(fpcVar instanceof rpc)) {
            return;
        } else {
            M0 = ki6.M0(2131750268, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        neeVar.f(str, fpcVar.name, y1(fpcVar.rarity, numArr), null, numArr[0]);
    }

    public static void h2(e eVar) {
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        T.showAsSheet(eVar, ai0Var);
    }

    public static SpannableStringBuilder k2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new so2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new so2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        nm.N2(spannableStringBuilder, spannableString, "👌");
        nm.N2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean l1(dmc dmcVar, dmc dmcVar2) {
        if (dmcVar == dmcVar2) {
            return true;
        }
        if (dmcVar == null) {
            return false;
        }
        TL_stars.StarGift starGift = dmcVar.gift;
        TL_stars.StarGift starGift2 = dmcVar2.gift;
        if (starGift != starGift2) {
            return ((starGift instanceof TL_stars.TL_starGiftUnique) && (starGift2 instanceof TL_stars.TL_starGiftUnique)) ? starGift.id == starGift2.id : (starGift instanceof TL_stars.TL_starGift) && (starGift2 instanceof TL_stars.TL_starGift) && starGift.id == starGift2.id && dmcVar.date == dmcVar2.date;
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
        ki6 D0 = ki6.D0();
        return ki6.a0(null, null, 2131742129, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String s1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? ki6.M0(2131750070, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return ss6.m(r3.num, ',', sb);
    }

    public static String y1(lpc lpcVar, Integer[] numArr) {
        if (lpcVar instanceof qpc) {
            numArr[0] = -12539616;
            return ki6.M0(2131749308, null);
        }
        if (lpcVar instanceof ppc) {
            numArr[0] = -15619394;
            return ki6.M0(2131749309, null);
        }
        if (lpcVar instanceof npc) {
            numArr[0] = -6988581;
            return ki6.M0(2131749311, null);
        }
        if (lpcVar instanceof opc) {
            numArr[0] = -4229632;
            return ki6.M0(2131749310, null);
        }
        if (!(lpcVar instanceof mpc)) {
            return "";
        }
        int i = ((mpc) lpcVar).permille;
        return i <= 0 ? "<0.1%" : dc.R0(i);
    }

    @Override // dz0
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
        if (!d28.p(A1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = ki6.M0(2131749784, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131749376, null);
        if (f1()) {
            alertDialog$Builder.j(ki6.M0(2131750312, null), new b0b(this, (byte) 2));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override // dz0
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
        if (!vs8.B(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || d28.p(tL_starGiftUnique)) {
            return false;
        }
        c F = c.F(this.a);
        return c.b(tL_starGiftUnique.owner_address, F.A()) || F.D().c(tL_starGiftUnique.gift_address);
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        vc vcVar = new vc(this, (byte) 18);
        this.S2 = vcVar;
        return vcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, kc5 kc5Var) {
        d6e d6eVar;
        f7c t1 = t1();
        if (t1 == null) {
            if (kc5Var != null) {
                kc5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            i7e i7eVar = new i7e();
            i7eVar.keep_on_profile = this.B3;
            i7eVar.stargift = t1;
            i7eVar.tmp_password = bArr;
            d6eVar = i7eVar;
        } else {
            d6e d6eVar2 = new d6e();
            d6eVar2.stargift = t1;
            d6eVar2.tmp_password = bArr;
            d6eVar = d6eVar2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(d6eVar, new ik1(this, kc5Var, twoStepVerificationActivity, z));
    }

    public final void C2(boolean z, ze zeVar, d21 d21Var, Runnable runnable) {
        d21Var.d();
        b6f h = b6f.h(this.a);
        p4d p4dVar = h.y;
        if (p4dVar != null && p4dVar.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        p4d p4dVar2 = h.y;
        if (p4dVar2 == null) {
            Z1(z, d21Var, runnable);
        } else {
            C1(p4dVar2.tmp_password, null, z, new kc5(this, z, d21Var, runnable, zeVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D2(int i, boolean z, dc8 dc8Var) {
        int i2;
        ym5 ym5Var;
        o2b o2bVar;
        ValueAnimator valueAnimator = this.d3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d3 = null;
        }
        y2b y2bVar = this.Z1;
        if (i != 1) {
            nm.r(y2bVar.t0);
        }
        if (!this.f3) {
            this.b3 = Float.valueOf(this.S1.b());
        }
        e2b e2bVar = this.c3;
        this.c3 = new e2b(e2bVar == null ? (byte) 0 : e2bVar.b, i);
        vc vcVar = this.S2;
        int finalHeight = y2bVar.getFinalHeight();
        int o1 = o1();
        if (this.c3.d(1)) {
            FrameLayout frameLayout = this.k2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                vcVar.K(finalHeight, o1 + i2);
                if (this.c3.b == 0 && (o2bVar = this.M2) != null) {
                    o2bVar.c();
                }
                e2b e2bVar2 = this.c3;
                l1b l1bVar = this.A2;
                l1b l1bVar2 = this.y2;
                l1b l1bVar3 = this.p2;
                l1b l1bVar4 = this.a2;
                if (z) {
                    e2bVar2.c = 1.0f;
                    O1();
                    l1bVar4.setVisibility(i == 0 ? 0 : 8);
                    l1bVar3.setVisibility(i == 1 ? 0 : 8);
                    l1bVar2.setVisibility(i == 2 ? 0 : 8);
                    l1bVar.setVisibility(i != 3 ? 8 : 0);
                    F2();
                    if (dc8Var != null) {
                        dc8Var.run();
                    }
                } else {
                    l1bVar4.setVisibility(e2bVar2.b(0) ? 0 : 8);
                    l1bVar3.setVisibility(this.c3.b(1) ? 0 : 8);
                    l1bVar2.setVisibility(this.c3.b(2) ? 0 : 8);
                    l1bVar.setVisibility(this.c3.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.d3 = ofFloat;
                    ofFloat.addUpdateListener(new k6a(this, (byte) 16));
                    this.d3.addListener(new d1b(this, i, dc8Var));
                    this.d3.setInterpolator(h63.h);
                    this.d3.setDuration(320L);
                    this.d3.start();
                    e2b e2bVar3 = this.c3;
                    cg0[] cg0VarArr = y2bVar.d;
                    byte b = e2bVar3.a;
                    byte b2 = e2bVar3.b;
                    if (b != b2) {
                        pa9 x = cg0VarArr[b].getImageReceiver().x();
                        pa9 x2 = cg0VarArr[b2].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                    }
                }
                ym5Var = this.C3;
                if (ym5Var == null) {
                    ym5Var.f(true);
                    this.C3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        vcVar.K(finalHeight, o1 + i2);
        if (this.c3.b == 0) {
            o2bVar.c();
        }
        e2b e2bVar22 = this.c3;
        l1b l1bVar5 = this.A2;
        l1b l1bVar22 = this.y2;
        l1b l1bVar32 = this.p2;
        l1b l1bVar42 = this.a2;
        if (z) {
        }
        ym5Var = this.C3;
        if (ym5Var == null) {
        }
    }

    @Override // d01
    public final int E0() {
        return nm.M(12.0f);
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                cic cicVar = tL_starGiftUnique.host_id;
                return cicVar != null && fj3.n(cicVar) == b6f.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, A) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void E2(boolean z) {
        c3b c3bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        gj7.g1().edit().putInt("statusgiftpage", 3).apply();
        boolean I1 = I1(this.a, A1());
        boolean z2 = !I1;
        boolean I12 = I1(this.a, A1());
        v61 v61Var = this.e2;
        if (I12) {
            gj7.w1(this.a).B5(p1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            c3bVar = this;
        } else {
            long p1 = p1();
            if (p1 >= 0) {
                if (!b6f.h(this.a).p()) {
                    n41 P = i().P(R.raw.star_premium_2, nm.S2(ki6.M0(2131750303, null), -1, 2, new lza(this, (byte) 7), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                gj7 w1 = gj7.w1(this.a);
                v61Var.setLoading(true);
                gj7.w1(this.a).I0().a(p1, new wze((Object) this, (Object) w1, p1, (byte) 8));
                return;
            }
            c3bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = A1.id;
            gj7.w1(c3bVar.a).B5(c3bVar.p1(), tL_inputEmojiStatusCollectible, A1, null);
        }
        y69 y69Var = c3bVar.Z1.M[1];
        if (I1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750305;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750302;
        }
        y69Var.a(i, ki6.M0(i2, null), true);
        if (c3bVar.x2) {
            c3bVar.dismiss();
            return;
        }
        dc8 dc8Var = new dc8((Object) c3bVar, z2, (byte) 14);
        if (c3bVar.c3.c(0)) {
            dc8Var.run();
        } else {
            c3bVar.D2(0, true, dc8Var);
        }
        v61Var.i(ki6.M0(2131747396, null), !c3bVar.f3, true);
        v61Var.g(null, !c3bVar.f3);
        v61Var.setOnClickListener(new hza(c3bVar, (byte) 16));
    }

    @Override // d01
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
        k1b k1bVar = this.T1;
        k1bVar.setPosition(B1 ? 1 : 0);
        k1bVar.D(false);
        if (this.D2 == null || B1(true) || this.D2.e() >= this.D2.c()) {
            return;
        }
        this.D2.a();
    }

    public final boolean H1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!vs8.B(tL_starGiftUnique) || !d28.p(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.g3 != null) {
            return true;
        }
        cic cicVar = tL_starGiftUnique.host_id;
        if (cicVar == null || fj3.n(cicVar) != b6f.h(this.a).e()) {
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

    public final void J1(jgd jgdVar) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) jgdVar.gift;
        this.G2 = tL_starGiftUnique;
        o2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void K1(ze zeVar, xa7 xa7Var) {
        zeVar.dismiss();
        this.J2 = true;
        l2(xa7Var, null);
        super.show();
    }

    public final void L1(ze zeVar, dmc dmcVar) {
        if (dmcVar != null) {
            zeVar.dismiss();
            this.L2 = true;
            m2(dmcVar, null);
            super.show();
            return;
        }
        zeVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            n41 Q = u41.b0(T).Q(R.raw.error, 36, ki6.M0(2131748191, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void M1(long j) {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (this.e2.U || A1 == null || D1(this.a, A1) || H1(A1)) {
            return;
        }
        if (d28.p(A1) && !gj7.w1(this.a).r4.C0.f) {
            e T = LaunchActivity.T();
            dismiss();
            if (T != null) {
                T.presentFragment(new ade());
                return;
            }
            return;
        }
        if (d28.p(A1)) {
            if (this.G2 == null || !this.H2 || j == b6f.h(this.a).e()) {
                a1(A1, j, null, true, null);
                return;
            }
            f35 f35Var = new f35(getContext(), this.K0, A1, j);
            f35Var.E1 = new ip1((Object) this, (Object) f35Var, (Object) A1, j, (byte) 9);
            f35Var.show();
            return;
        }
        vk vkVar = A1.resale_ton_only ? vk.b : vk.a;
        if (this.G2 == null || !this.H2 || j == b6f.h(this.a).e()) {
            this.e2.setLoading(true);
            o5b.u(this.a, vkVar).E(A1, j, null, true, new uza(this, null, vkVar, A1, j, null, true));
        } else {
            f35 f35Var2 = new f35(getContext(), this.K0, A1, j);
            f35Var2.E1 = new aq1(this, f35Var2, A1, j, vkVar, (byte) 3);
            f35Var2.show();
        }
    }

    public final void N1() {
        c1b c1bVar = this.a3;
        if (c1bVar != null && !c1bVar.L) {
            c1bVar.dismiss();
        }
        String u1 = u1();
        c1b c1bVar2 = new c1b(this, getContext(), u1, u1, this.K0);
        this.a3 = c1bVar2;
        c1bVar2.m2 = new ph8((Object) this, (byte) 21);
        c1bVar2.show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0088, code lost:
    
        if (org.telegram.tgnet.TLObject.hasFlag(r8.flags, 65536) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00bb, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
    
        if (((gec) r6).can_craft_at > 0) goto L35;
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
        m1b m1bVar = this.Y1;
        o1b o1bVar = this.S1;
        this.a2.setAlpha(this.c3.a(0));
        this.p2.setAlpha(this.c3.a(1));
        this.y2.setAlpha(this.c3.a(2));
        this.A2.setAlpha(this.c3.a(3));
        FrameLayout frameLayout = this.i2;
        frameLayout.setAlpha(1.0f - this.c3.a(4));
        y2b y2bVar = this.Z1;
        y2bVar.d(this.c3);
        ImageView imageView = y2bVar.V;
        if (this.c3.c(0) && (A1 = A1()) != null && !A1.crafted) {
            if (gj7.w1(this.a).r4.C0.f) {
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
            if (G1(this.a, fj3.n(A1.owner_id))) {
                xa7 xa7Var = this.E2;
                if (xa7Var != null) {
                    TLRPC.Message message = xa7Var.k;
                    if (message != null) {
                        ibc ibcVar = message.action;
                        if (ibcVar instanceof gec) {
                        }
                    }
                } else {
                    dmc dmcVar = this.C2;
                    if (dmcVar != null) {
                        if (dmcVar.gift instanceof TL_stars.TL_starGiftUnique) {
                        }
                    }
                }
                imageView.setVisibility(r6);
                m1bVar.setAlpha(this.c3.a(0) * Utilities.l(nm.B1(o1bVar.b() - m1bVar.getHeight(), 0.0f, nm.M(32.0f))));
                o1bVar.c();
                o1bVar.invalidate();
                frameLayout.setVisibility(this.c3.c(4) ? 8 : 0);
                F2();
            }
        }
        int i = 8;
        imageView.setVisibility(i);
        m1bVar.setAlpha(this.c3.a(0) * Utilities.l(nm.B1(o1bVar.b() - m1bVar.getHeight(), 0.0f, nm.M(32.0f))));
        o1bVar.c();
        o1bVar.invalidate();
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
            u41.c0("NULL_ERROR");
            return;
        }
        byte b = 0;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new wkd(), new jza(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                d28.v(getContext(), this.a, this.K0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                u41.e0(tL_error);
                return;
            } else {
                emb.w(null, 2131750605, u41.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = ki6.M0(2131749766, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = aje.d5;
        cke.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((ki6.a0 ? 5 : 3) | 48);
        textView.setText(nm.X2(ki6.M0(2131749770, null)));
        linearLayout.addView(textView, nqh.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(ki6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), ki6.a0 ? 0 : nm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        cke.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((ki6.a0 ? 5 : 3) | 48);
        textView2.setText(nm.X2(ki6.M0(2131749769, null)));
        if (ki6.a0) {
            linearLayout2.addView(textView2, nqh.o(-1, -2));
            linearLayout2.addView(imageView, nqh.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, nqh.o(-2, -2));
            linearLayout2.addView(textView2, nqh.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(ki6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), ki6.a0 ? 0 : nm.M(11.0f), 0);
        cke.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        cke.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((ki6.a0 ? 5 : 3) | 48);
        textView3.setText(nm.X2(ki6.M0(2131749768, null)));
        if (ki6.a0) {
            linearLayout3.addView(textView3, nqh.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, nqh.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, nqh.o(-2, -2));
            linearLayout3.addView(textView3, nqh.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(ki6.M0(2131749765, null), new t6a(this, (byte) 18));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            cke.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            g59.p(textView4, (ki6.a0 ? i : 3) | 48, null, 2131749767);
            linearLayout.addView(textView4, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(ki6.M0(2131747396, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(zeVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // d01
    public final boolean Q0() {
        return false;
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!d28.B(A1)) {
            s7b.r1(getContext(), this.a, A1, new z0b(this, A1, (byte) 2), this.K0);
        } else if (f1()) {
            V1();
        } else {
            d28.v(getContext(), this.a, this.K0, i(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R1() {
        int i;
        CharSequence V;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        long j;
        String str;
        String str2;
        String str3;
        String str4;
        TL_wallet.nftItem nftitem;
        String str5;
        knf knfVar = this.h3;
        if (knfVar != null) {
            i = ((e) knfVar.c).currentAccount;
            if (!hqf.G(i, knfVar.a.slug)) {
                knf knfVar2 = this.h3;
                hqf hqfVar = knfVar2.c.s0;
                if (hqfVar == null || (nftitem = knfVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(hqfVar.T0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    u41 i3 = i();
                    wie wieVar = this.K0;
                    TL_stars.TL_starGiftUnique A1 = A1();
                    ArrayList arrayList = new ArrayList((Set) gj7.w1(i2).r4.F0.g);
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    boolean z = 0;
                    int i4 = 0;
                    while (i4 < size) {
                        int i5 = i4 + 1;
                        String str6 = (String) arrayList.get(i4);
                        String str7 = "[^\\p{L}\\p{N}]";
                        String replaceAll = str6.replaceAll("[^\\p{L}\\p{N}]", "");
                        Locale locale = Locale.ROOT;
                        String lowerCase = replaceAll.toLowerCase(locale);
                        if (A1 == null || (str4 = A1.title) == null || !lowerCase.equals(str4.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase(locale))) {
                            o5b v = o5b.v(i2, z);
                            v.U();
                            ArrayList arrayList3 = v.H;
                            int size2 = arrayList3.size();
                            int i6 = z;
                            while (true) {
                                if (i6 >= size2) {
                                    tL_starGiftUnique = A1;
                                    j = 0;
                                    str = null;
                                    break;
                                }
                                Object obj = arrayList3.get(i6);
                                int i7 = i6 + 1;
                                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                                tL_starGiftUnique = A1;
                                if (starGift != null && (str3 = starGift.title) != null) {
                                    str2 = str7;
                                    if (lowerCase.equals(str3.replaceAll(str7, "").toLowerCase(Locale.ROOT))) {
                                        str = starGift.title;
                                        j = starGift.id;
                                        break;
                                    }
                                } else {
                                    str2 = str7;
                                }
                                A1 = tL_starGiftUnique;
                                str7 = str2;
                                i6 = i7;
                            }
                        } else {
                            str = A1.title;
                            j = A1.gift_id;
                            tL_starGiftUnique = A1;
                        }
                        if (str == null) {
                            str = str6.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
                        }
                        String str8 = str;
                        SpannableString spannableString = new SpannableString(str8);
                        spannableString.setSpan(new e1b(new boolean[1], i2, context, wieVar, j, str8, str6), 0, spannableString.length(), 33);
                        arrayList2.add(spannableString);
                        z = 0;
                        i4 = i5;
                        A1 = tL_starGiftUnique;
                    }
                    int i8 = z;
                    if (arrayList2.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i8] = arrayList2.get(i8);
                        V = ki6.V(null, null, 2131742549, objArr);
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        int i9 = 0;
                        for (int i10 = 1; i9 < arrayList2.size() - i10; i10 = 1) {
                            if (i9 > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i9));
                            i9++;
                        }
                        V = ki6.V(null, null, 2131742550, spannableStringBuilder, h50.g(1, arrayList2));
                    }
                    n41 M = i3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    s31 s31Var = M.e;
                    if (s31Var instanceof u31) {
                        TextView textView = ((u31) s31Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            knf knfVar3 = this.h3;
            dismiss();
            Objects.requireNonNull(knfVar3);
            nm.i3(new zya((Object) knfVar3, (byte) 1), 250L);
        }
    }

    public final void S1() {
        if (b6f.h(this.a).p() && (I1(this.a, A1()) || this.Z2)) {
            E2(false);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        cic cicVar = A1.owner_id;
        if (cicVar == null) {
            cicVar = A1.host_id;
        }
        long n = fj3.n(cicVar);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(ki6.a0(null, null, 2131749699, ss6.m(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131749701, null));
        if (!b6f.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            so2 so2Var = this.Y2;
            if (so2Var == null) {
                so2Var = new so2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = so2Var;
            }
            spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        v61 v61Var = this.e2;
        v61Var.i(spannableStringBuilder, true, true);
        v61Var.g(null, true);
        v61Var.setOnClickListener(new hza(this, (byte) 13));
        this.Z1.setWearPreview(gj7.w1(this.a).f2(n));
        D2(2, true, null);
    }

    public final void T1(boolean z) {
        int i;
        xa7 xa7Var = this.E2;
        int i2 = 0;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if (message != null) {
                ibc ibcVar = message.action;
                if (ibcVar instanceof gec) {
                    i = ((gec) ibcVar).can_craft_at;
                }
            }
            i = 0;
        } else {
            dmc dmcVar = this.C2;
            if (dmcVar != null) {
                i = dmcVar.can_craft_at;
            }
            i = 0;
        }
        byte b = 1;
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder.a.V = ki6.M0(2131749643, null);
            alertDialog$Builder.a.X = ki6.a0(null, null, 2131749644, ki6.x(i, true));
            h50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(A1.gift_address) && !gj7.w1(this.a).r4.z.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = ki6.M0(2131749658, null);
            alertDialog$Builder2.a.X = ki6.M0(2131749659, null);
            h50.v(null, 2131747396, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, A1.gift_id, A1.getDocument(), A1.title);
            if (c1()) {
                b2b b2bVar = this.Z1.Q;
                TL_stars.TL_starGiftUnique A12 = A1();
                if (A12 == null) {
                    b2bVar.getClass();
                } else {
                    while (true) {
                        z1b[] z1bVarArr = b2bVar.n;
                        if (i2 >= z1bVarArr.length) {
                            break;
                        }
                        z1b z1bVar = z1bVarArr[i2];
                        TL_stars.StarGift starGift = z1bVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            z1bVar.a(A12, true);
                            break;
                        }
                        i2++;
                    }
                    b2bVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new tza(this, b));
        if (this.X2 == null) {
            ml9 ml9Var = new ml9(this.a, A1.gift_id);
            this.X2 = ml9Var;
            ml9Var.a();
        }
        this.Z1.Q.setOnAddGift(new z0b(this, A1, b));
        this.Z1.Q.setOnClose(new w0b(this, b));
        this.Z1.Q.setOnPendingTap(new w0b(this, (byte) 2));
        D2(4, true, null);
    }

    public final u41 U0() {
        uy0 uy0Var = this.c;
        n41.a(uy0Var, new i1b(this, uy0Var));
        return new u41(uy0Var, this.K0);
    }

    public final void U1(long j) {
        byte b = 0;
        if (j <= 0 || !n6f.c(gj7.w1(this.a).c2(j))) {
            new w45(getContext(), this.a, j, null, new oza(this, b)).show();
        } else {
            i().Q(R.raw.error, 36, nm.X2(ki6.a0(null, null, 2131743191, fj3.s(j)))).k(false);
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        byte b = 0;
        if (A1 == null || !A1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = ki6.M0(2131750142, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131749515, null);
            alertDialog$Builder.j(ki6.M0(2131750312, null), new b0b(this, b));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (f1()) {
            j28 j28Var = new j28(this.a, this.K0, new vza(this, r5, A1, (byte) 1), getContext());
            j28[] j28VarArr = {j28Var};
            vk vkVar = vk.b;
            long j = A1.getResellAmount(vkVar).b;
            j28Var.t1 = true;
            j28Var.u1 = j;
            j28Var.q1.setText(ki6.M0(2131750142, null));
            if (j > 0) {
                String b2 = uk.j(j, vkVar).b();
                EditTextBoldCursor editTextBoldCursor = j28Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                j28Var.v1 = true;
                editTextBoldCursor.setText(b2);
                j28Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            j28Var.z0(j28Var.r1);
            j28VarArr[0].show();
        }
    }

    public final void W0(fpc fpcVar) {
        String M0;
        char c;
        o2b o2bVar;
        Runnable runnable;
        Runnable xx8Var;
        byte b = 0;
        if (fpcVar instanceof tpc) {
            M0 = ki6.M0(2131750267, null);
            c = 2;
        } else if (fpcVar instanceof xpc) {
            M0 = ki6.M0(2131750260, null);
            c = 1;
        } else {
            if (!(fpcVar instanceof rpc)) {
                return;
            }
            M0 = ki6.M0(2131750268, null);
            c = 0;
        }
        if (this.N2 || ((o2bVar = this.M2) != null && o2bVar.o)) {
            t2b t2bVar = new t2b(getContext(), this.K0, new tza(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            nee neeVar = this.c2;
            tableRow.addView(new mee(neeVar, M0), layoutParams);
            tableRow.addView(new kee(neeVar, t2bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            neeVar.addView(tableRow);
            o2b o2bVar2 = this.M2;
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
        r61[] r61VarArr = new r61[1];
        Integer[] numArr = new Integer[1];
        String y1 = y1(fpcVar.rarity, numArr);
        boolean z = this.Q2 != null && (q1() instanceof TL_stars.TL_starGiftUnique);
        if (z) {
            xx8Var = new mda((Object) this, (Object) fpcVar, (byte) 25);
        } else {
            if (!(fpcVar.rarity instanceof mpc)) {
                runnable = null;
                TableRow f = this.c2.f(M0, fpcVar.name, y1, runnable, numArr[0]);
                r61VarArr[0] = (r61) ((kee) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof kee) {
                    kee keeVar = (kee) childAt;
                    if (keeVar.getChildCount() > 0 && (keeVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) keeVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (s61 s61Var : (s61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), s61.class)) {
                                s61Var.n = nm.M(1.0f);
                                int u0 = aje.u0(aje.C6, this.K0);
                                Integer num = s61Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(u0);
                                    s61Var.f = num;
                                }
                                s61Var.h = num.intValue() == u0 ? 0.12f : 0.14f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new l0b(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), nm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    t91 t91Var = new t91(getContext(), aje.u0(aje.C6, this.K0));
                    t91Var.setContentDescription(ki6.M0(2131749611, null));
                    t91Var.setOnClickListener(new dja(f, (byte) 8));
                    cxh.b(t91Var, 0.15f, 1.5f);
                    viewGroup.addView(t91Var, nqh.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new jo3(runnable, (byte) 10));
                return;
            }
            xx8Var = new xx8((Object) this, (Object) zArr, (Object) fpcVar, (Object) r61VarArr, (byte) 29);
        }
        runnable = xx8Var;
        TableRow f2 = this.c2.f(M0, fpcVar.name, y1, runnable, numArr[0]);
        r61VarArr[0] = (r61) ((kee) f2.getChildAt(1)).getChildAt(0);
        if (z) {
        }
    }

    public final void W1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            j28[] j28VarArr = new j28[1];
            j28VarArr[0] = new j28(this.a, this.K0, new vza(this, j28VarArr, A1, (byte) 0), getContext());
            ss ssVar = gj7.w1(this.a).r4;
            j28 j28Var = j28VarArr[0];
            boolean z = (A1 == null || !A1.onchain_sale) ? ssVar.t.f : A1.fixed_sale;
            j28Var.w1 = z;
            if (!j28Var.t1) {
                j28Var.q1.setText(ki6.M0(z ? 2131749390 : 2131749377, null));
            }
            j28Var.z0(j28Var.r1);
            j28VarArr[0].show();
        }
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            wie wieVar = this.K0;
            v61 v61Var = this.e2;
            Objects.requireNonNull(v61Var);
            byte b = 8;
            gb7 gb7Var = new gb7(v61Var, b);
            u41 i2 = i();
            lza lzaVar = new lza(this, b);
            HashMap hashMap = d28.a;
            if (A1 == null || TextUtils.isEmpty(A1.slug)) {
                return;
            }
            t4e t4eVar = new t4e();
            t4eVar.slug = A1.slug;
            d28.s(context, i, t4eVar, Boolean.valueOf(A1.fixed_sale), wieVar, gb7Var, i2, new tc5(A1, context, i, wieVar, d28.j(A1), lzaVar), null);
        }
    }

    public final void Y0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        wie wieVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(imageView, i3, wieVar, mode);
        linearLayout.addView(imageView, nqh.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = aje.l5;
        cke.X(textView, i4, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, nqh.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            cke.s(imageView2, i4, this.K0, mode);
            linearLayout.addView(imageView2, nqh.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1(long j) {
        ym5 ym5Var = this.C3;
        if (ym5Var != null) {
            ym5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T == null || n6f.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == b6f.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void Z0(f7c f7cVar, ezc ezcVar, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (ezcVar == null) {
            o5b.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        zsc zscVar = ezcVar.update;
        if (zscVar instanceof gwc) {
            message = ((gwc) zscVar).message;
        } else {
            if (ezcVar.updates != null) {
                for (int i = 0; i < ezcVar.updates.size(); i++) {
                    zsc zscVar2 = ezcVar.updates.get(i);
                    if (zscVar2 instanceof gwc) {
                        message = ((gwc) zscVar2).message;
                        break;
                    }
                }
            }
            message = null;
        }
        if (message == null) {
            o5b.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        dmc dmcVar = this.C2;
        if (dmcVar != null && (!(f7cVar instanceof i7c) ? !(!(f7cVar instanceof g7c) ? !(f7cVar instanceof h7c) || (starGift = dmcVar.gift) == null || !TextUtils.equals(starGift.slug, ((h7c) f7cVar).slug) : dmcVar.saved_id != ((g7c) f7cVar).saved_id) : dmcVar.msg_id == ((i7c) f7cVar).msg_id)) {
            ibc ibcVar = message.action;
            if (ibcVar instanceof gec) {
                this.N2 = true;
                gec gecVar = (gec) ibcVar;
                dmc dmcVar2 = this.C2;
                dmcVar2.gift = gecVar.gift;
                int i2 = dmcVar2.flags | 8;
                dmcVar2.msg_id = message.id;
                dmcVar2.flags = i2 & (-2049);
                dmcVar2.saved_id = 0L;
                dmcVar2.unsaved = !gecVar.saved;
                dmcVar2.refunded = gecVar.refunded;
                dmcVar2.can_upgrade = false;
                dmcVar2.can_resell_at = gecVar.can_resell_at;
                dmcVar2.can_transfer_at = gecVar.can_transfer_at;
                dmcVar2.can_export_at = gecVar.can_export_at;
                m2(dmcVar2, this.D2);
                this.s3 = null;
                this.N2 = false;
                g5b g5bVar = this.D2;
                if (g5bVar != null) {
                    g5bVar.d();
                } else {
                    o5b.v(this.a, false).M(this.R1);
                }
                nm.h3(runnable);
                return;
            }
        }
        if (this.D2 == null) {
            o5b.v(this.a, false).M(p1());
        }
        this.N2 = true;
        this.C2 = null;
        this.B2 = false;
        xa7 xa7Var = new xa7(this.a, message, false, false);
        xa7Var.a6();
        l2(xa7Var, this.D2);
        this.s3 = null;
        this.N2 = false;
        nm.h3(runnable);
    }

    public final void Z1(boolean z, d21 d21Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        ii iiVar = new ii((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = iiVar;
        twoStepVerificationActivity.d0 = r1();
        twoStepVerificationActivity.F0(new xna(this, runnable, d21Var, twoStepVerificationActivity));
    }

    public final void a1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, f35 f35Var) {
        u41 i;
        g5b g5bVar = this.D2;
        if (f35Var != null) {
            uy0 uy0Var = f35Var.c;
            nm.x1(uy0Var.findFocus());
            i = new u41(uy0Var, this.K0);
        } else {
            i = i();
        }
        byte b = 0;
        d28.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.K0, new yza(this, f35Var, b), i, new zza(this, f35Var, b), new a0b(g5bVar, tL_starGiftUnique, b), null, null);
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
        ym5 ym5Var = this.C3;
        if (ym5Var != null) {
            ym5Var.f(true);
            this.C3 = null;
        }
        if (A2()) {
            return;
        }
        xa7 xa7Var = this.E2;
        if (xa7Var != null && (message3 = xa7Var.k) != null) {
            ibc ibcVar = message3.action;
            if (ibcVar instanceof gec) {
                i = ((gec) ibcVar).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    xa7 xa7Var2 = this.E2;
                    if (xa7Var2 != null && (message2 = xa7Var2.k) != null) {
                        ibc ibcVar2 = message2.action;
                        if (ibcVar2 instanceof gec) {
                            i3 = ((gec) ibcVar2).can_transfer_at;
                            z2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    dmc dmcVar = this.C2;
                    i3 = dmcVar != null ? dmcVar.can_transfer_at : 0;
                    z2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                    return;
                }
                dmc dmcVar2 = this.C2;
                if (dmcVar2 != null) {
                    TL_stars.StarGift starGift = dmcVar2.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        i2 = dmcVar2.can_export_at;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        int e = currentTime <= i2 ? 0 : g59.e(Math.max(0, i2 - currentTime), 86400.0f, 1);
                        x35 x35Var = new x35();
                        x35Var.a = ki6.M0(2131749780, null);
                        x35Var.c = true;
                        x35Var.d = e;
                        x35Var.e = new zh(this, currentTime, i2, e, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        z35 z35Var = new z35(context2, i4, false, ml0.a(i4).b(), null, x35Var, this.K0);
                        z35[] z35VarArr = {z35Var};
                        z35Var.show();
                        return;
                    }
                }
                xa7 xa7Var3 = this.E2;
                if (xa7Var3 == null || (message = xa7Var3.k) == null) {
                    return;
                }
                ibc ibcVar3 = message.action;
                if (ibcVar3 instanceof gec) {
                    gec gecVar = (gec) ibcVar3;
                    TL_stars.StarGift starGift2 = gecVar.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                        i2 = gecVar.can_export_at;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique;
                        int currentTime2 = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        if (currentTime2 <= i2) {
                        }
                        x35 x35Var2 = new x35();
                        x35Var2.a = ki6.M0(2131749780, null);
                        x35Var2.c = true;
                        x35Var2.d = e;
                        x35Var2.e = new zh(this, currentTime2, i2, e, z35VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        z35 z35Var2 = new z35(context22, i42, false, ml0.a(i42).b(), null, x35Var2, this.K0);
                        z35[] z35VarArr2 = {z35Var2};
                        z35Var2.show();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        dmc dmcVar3 = this.C2;
        i = dmcVar3 != null ? dmcVar3.can_transfer_at : 0;
        if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
        }
    }

    public final boolean b1() {
        cic cicVar;
        if (t1() == null) {
            return false;
        }
        xa7 xa7Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (xa7Var != null) {
            ibc ibcVar = xa7Var.k.action;
            if (ibcVar instanceof cec) {
                cec cecVar = (cec) ibcVar;
                return ((!(cecVar.peer != null) && (!xa7Var.b4() || ((xa7.E0(this.E2.k) > b6f.h(this.a).e() ? 1 : (xa7.E0(this.E2.k) == b6f.h(this.a).e() ? 0 : -1)) == 0))) || ((cicVar = cecVar.peer) != null && G1(this.a, fj3.n(cicVar)))) && !cecVar.converted && cecVar.convert_stars > 0 && ((int) gj7.w1(this.a).r4.L3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date) > 0;
            }
        } else {
            dmc dmcVar = this.C2;
            if (dmcVar != null) {
                int g = ((int) gj7.w1(this.a).r4.L3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - dmcVar.date);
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
    public final void b2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, d8f d8fVar) {
        String str;
        tub tubVar;
        SpannableStringBuilder X2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            str = n6f.l(b2);
            tubVar = b2;
        } else {
            tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
                tubVar = O0;
            } else {
                str = O0.title;
                tubVar = O0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new d2b(getContext(), A1, tubVar), nqh.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        cke.X(textView, aje.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            X2 = spannableStringBuilder;
        } else {
            X2 = nm.X2(j2 > 0 ? ki6.K("Gift2TransferPriceText", (int) j2, ',', r1(), fj3.s(j)) : ki6.a0(null, null, 2131749779, r1(), str));
        }
        textView.setText(X2);
        linearLayout.addView(textView, nqh.t(-1, -2, 48, 24, 4, 24, 4));
        nee neeVar = new nee(getContext(), this.K0);
        X0(neeVar, o5b.i(A1.attributes, tpc.class));
        X0(neeVar, o5b.i(A1.attributes, rpc.class));
        X0(neeVar, o5b.i(A1.attributes, xpc.class));
        if (!TextUtils.isEmpty(A1.slug) && (A1.flags & 256) != 0) {
            ck0.h();
            neeVar.g(ki6.M0(2131749251, null), h50.i("~", ck0.f(A1.value_currency, ck0.h().g(A1.value_currency), A1.value_amount, true)), null, null);
        }
        linearLayout.addView(neeVar, nqh.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? s7b.b1(ki6.a0(null, null, 2131749786, Integer.valueOf((int) j2))) : ki6.M0(2131749787, null), new s72(d8fVar, (byte) 3));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.Y0 = z;
        zeVar.show();
    }

    public final boolean c1() {
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || A1.crafted || d28.p(A1)) {
            return false;
        }
        if (gj7.w1(this.a).r4.C0.f) {
            TL_wallet.nftItem I2 = I2();
            c[] cVarArr = c.U;
            if (I2 != null) {
                TL_stars.StarGift starGift = I2.gift;
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                    return true;
                }
            }
        }
        if (!G1(this.a, fj3.n(A1.owner_id))) {
            return false;
        }
        xa7 xa7Var = this.E2;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if (message == null) {
                return false;
            }
            ibc ibcVar = message.action;
            if (!(ibcVar instanceof gec)) {
                return false;
            }
            i = ((gec) ibcVar).can_craft_at;
        } else {
            dmc dmcVar = this.C2;
            if (dmcVar == null || !(dmcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                return false;
            }
            i = dmcVar.can_craft_at;
        }
        return i > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= i;
    }

    public final void c2(long j, d8f d8fVar) {
        TLRPC.Message message;
        long j2;
        dmc dmcVar = this.C2;
        if (dmcVar == null || !(dmcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
            xa7 xa7Var = this.E2;
            if (xa7Var == null || (message = xa7Var.k) == null) {
                return;
            }
            ibc ibcVar = message.action;
            if (!(ibcVar instanceof gec)) {
                return;
            }
            gec gecVar = (gec) ibcVar;
            if (!(gecVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                return;
            } else {
                j2 = gecVar.transfer_stars;
            }
        } else {
            j2 = dmcVar.transfer_stars;
        }
        b2(j, j2, null, true, d8fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d1() {
        if (this.g3 == null && t1() != null) {
            xa7 xa7Var = this.E2;
            if (xa7Var != null) {
                TLRPC.Message message = xa7Var.k;
                if (message != null) {
                    ibc ibcVar = message.action;
                    if (ibcVar instanceof cec) {
                        cec cecVar = (cec) ibcVar;
                        TL_stars.StarGift starGift = cecVar.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !cecVar.converted && !cecVar.upgraded && !cecVar.refunded && cecVar.convert_stars > 0) {
                            boolean b4 = xa7Var.b4();
                            boolean z = xa7.E0(this.E2.k) == b6f.h(this.a).e();
                            cic cicVar = cecVar.peer;
                            if (cicVar != null) {
                                return G1(this.a, fj3.n(cicVar));
                            }
                            if (!b4 || z) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                dmc dmcVar = this.C2;
                if (dmcVar != null) {
                    TL_stars.StarGift starGift2 = dmcVar.gift;
                    if (!(starGift2 instanceof TL_stars.TL_starGift) || starGift2.limited || starGift2.availability_total > 0 || starGift2.auction || dmcVar.refunded || !G1(this.a, this.R1)) {
                    }
                }
            }
        }
        return false;
    }

    public final void d2() {
        f7c t1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        ym5 ym5Var = this.C3;
        if (ym5Var != null) {
            ym5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 != null || (t1 = t1()) == null) {
            return;
        }
        xa7 xa7Var = this.E2;
        long j4 = this.R1;
        if (xa7Var != null) {
            ibc ibcVar = xa7Var.k.action;
            if (!(ibcVar instanceof cec)) {
                return;
            }
            cec cecVar = (cec) ibcVar;
            j2 = cecVar.gift.id;
            j3 = cecVar.upgrade_stars;
            z = cecVar.name_hidden;
            TLRPC.TL_textWithEntities tL_textWithEntities = cecVar.message;
            z2 = (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) ? false : true;
            j = 0;
            z3 = cecVar.peer instanceof pic;
            str = cecVar.prepaid_upgrade_hash;
            z4 = cecVar.prepaid_upgrade ? fj3.n(cecVar.from_id) != this.E2.d1() : cecVar.upgrade_separate;
        } else {
            j = 0;
            dmc dmcVar = this.C2;
            if (dmcVar == null) {
                return;
            }
            TL_stars.StarGift starGift = dmcVar.gift;
            j2 = starGift.id;
            j3 = dmcVar.upgrade_stars;
            z = (starGift instanceof TL_stars.TL_starGift) && dmcVar.name_hidden;
            TLRPC.TL_textWithEntities tL_textWithEntities2 = dmcVar.message;
            z2 = (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? false : true;
            z3 = j4 < 0;
            dmc dmcVar2 = this.C2;
            str = dmcVar2.prepaid_upgrade_hash;
            z4 = dmcVar2.upgrade_separate;
        }
        TextView textView = this.u2;
        if (z) {
            textView.setText(ki6.M0(z3 ? 2131750278 : 2131750279, null));
        } else if (z2) {
            textView.setText(ki6.M0(2131750276, null));
        } else {
            textView.setText(ki6.M0(2131750277, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        ji2 ji2Var = this.t2;
        ji2Var.a(z5, false);
        if (this.s3 == null) {
            o5b.v(this.a, false).H(j2, new oza(this, (byte) 2));
        } else if (j3 > j || this.w3 != null) {
            e2();
            return;
        }
        if (j3 > j || this.w3 != null) {
            return;
        }
        this.v3 = true;
        q5e q5eVar = new q5e();
        if (TextUtils.isEmpty(str)) {
            y4c y4cVar = new y4c();
            y4cVar.keep_original_details = ji2Var.a.q;
            y4cVar.stargift = t1;
            q5eVar.invoice = y4cVar;
        } else {
            v4c v4cVar = new v4c();
            v4cVar.hash = str;
            v4cVar.peer = gj7.w1(this.a).n1(j4);
            q5eVar.invoice = v4cVar;
        }
        JSONObject u = ny0.u(this.K0, false);
        if (u != null) {
            vxb vxbVar = new vxb();
            q5eVar.theme_params = vxbVar;
            vxbVar.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(q5eVar, new b1b(this, (byte) 0));
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.M3;
        y2b y2bVar = this.Z1;
        if (i != i3) {
            if (i == yv7.i4) {
                y2bVar.setInWallet(this.j3 == null && this.g3 == null && B2(A1()));
                return;
            }
            return;
        }
        if (this.D2 == ((f5b) objArr[1])) {
            b2b b2bVar = y2bVar.Q;
            if (b2bVar == null || !b2bVar.m0) {
                G2();
            }
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        ml9 ml9Var = this.X2;
        if (ml9Var != null) {
            ml9Var.b();
            this.X2 = null;
        }
        n41.h(this.c);
        o2b o2bVar = this.M2;
        if (o2bVar != null) {
            o2bVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        ArrayList<TL_stars.StarsAmount> arrayList;
        String A;
        TL_stars.TL_starGiftUnique A1;
        cic cicVar;
        if (this.j3 == null) {
            int i = this.a;
            TL_stars.TL_starGiftUnique A12 = A1();
            boolean z = (this.g3 == null && !E1(A1()) && ((A1 = A1()) == null || (cicVar = A1.host_id) == null || fj3.n(cicVar) != b6f.h(this.a).e())) ? false : true;
            HashMap hashMap = l18.a;
            if (A12 != null && !TextUtils.isEmpty(A12.gift_address) && !TextUtils.isEmpty(A12.owner_address) && !TextUtils.isEmpty(A12.slug) && !z && A12.offer_min_amount > 0 && (((arrayList = A12.resell_amount) == null || arrayList.isEmpty()) && gj7.w1(i).r4.C0.f)) {
                long n = fj3.n(A12.owner_id);
                if ((n == 0 || n != b6f.h(i).e()) && (TextUtils.isEmpty(A12.owner_address) || (A = c.F(i).A()) == null || !c.b(A12.owner_address, A))) {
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
        jqc jqcVar;
        xa7 xa7Var = this.E2;
        if (xa7Var != null) {
            ibc ibcVar = xa7Var.k.action;
            if (!(ibcVar instanceof cec)) {
                return;
            }
            cec cecVar = (cec) ibcVar;
            j = cecVar.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        } else {
            dmc dmcVar = this.C2;
            if (dmcVar == null) {
                return;
            }
            j = dmcVar.upgrade_stars;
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
                o2b o2bVar = this.M2;
                y2b y2bVar = this.Z1;
                if (o2bVar == null) {
                    o2bVar = new o2b(y2bVar);
                    this.M2 = o2bVar;
                }
                ArrayList arrayList = this.s3;
                y2b y2bVar2 = o2bVar.a;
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
                ArrayList j3 = o5b.j(arrayList, tpc.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    m2b m2bVar = new m2b(y2bVar2.c, (tpc) obj2);
                    if (y2bVar2.isAttachedToWindow() && m2bVar.c) {
                        m2bVar.d.H();
                    }
                    arrayList4.add(m2bVar);
                }
                ArrayList j4 = o5b.j(arrayList, rpc.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new l2b((rpc) obj3));
                }
                ArrayList j5 = o5b.j(arrayList, xpc.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new n2b((xpc) obj4));
                }
                y2bVar.setPreviewingAttributes(this.s3);
                long j6 = this.R1;
                if (z) {
                    z2 = true;
                    y2bVar.i(1, ki6.M0(2131749939, null), ki6.a0(null, null, 2131749940, fj3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    y2bVar.i(1, ki6.M0(2131749717, null), ki6.M0(2131749718, null), null);
                }
                v61 v61Var = this.e2;
                v61Var.setFilled(z2);
                v61Var.g(null, z2);
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.u3 != null) {
                        for (int i7 = 0; i7 < this.u3.size(); i7++) {
                            jqcVar = (jqc) this.u3.get(i7);
                            if (jqcVar.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    jqcVar = null;
                    ArrayList arrayList5 = this.t3;
                    FrameLayout frameLayout = this.k2;
                    if (arrayList5 == null || jqcVar == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.j2.setText(nm.J2(nm.S2("**" + ki6.M0(2131749736, null) + "**", -1, 0, new lza(this, (byte) 4), null), false, nm.M(0.6666667f), nm.M(0.66f)));
                    }
                    F2();
                    so2[] so2VarArr = this.x3;
                    if (z) {
                        v61Var.i(s7b.c1(ki6.a0(null, null, 2131749944, Long.valueOf(j2)), 1.13f, so2VarArr), true, true);
                    } else {
                        v61Var.i(s7b.c1(ki6.a0(null, null, 2131749743, Long.valueOf(j2)), 1.13f, so2VarArr), true, true);
                    }
                } else {
                    v61Var.i(ki6.M0(2131751740, null), true, true);
                }
                v61Var.setOnClickListener(new hza(this, (byte) 15));
                View view = this.r2;
                cc[] ccVarArr = this.q2;
                LinearLayout linearLayout = this.s2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    cc ccVar = ccVarArr[0];
                    String M03 = ki6.M0(2131749731, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = ki6.a0(null, null, 2131749943, fj3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = ki6.M0(2131749733, null);
                    }
                    ccVar.a(R.drawable.menu_feature_unique, M03, M0);
                    cc ccVar2 = ccVarArr[i];
                    String M04 = ki6.M0(2131749728, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = fj3.r(this.a, j6);
                        M02 = ki6.a0(null, null, 2131749942, objArr);
                    } else {
                        M02 = ki6.M0(2131749730, null);
                    }
                    ccVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ccVarArr[b].a(R.drawable.menu_feature_tradable, ki6.M0(2131749725, null), z ? ki6.a0(null, null, 2131749941, fj3.r(this.a, j6)) : ki6.M0(2131749727, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ccVarArr[0].a(R.drawable.menu_feature_unique, ki6.M0(2131749731, null), ki6.M0(2131749234, null));
                    ccVarArr[1].a(R.drawable.menu_feature_tradable, ki6.M0(2131749725, null), ki6.M0(2131749232, null));
                    ccVarArr[2].a(R.drawable.menu_wear, ki6.M0(2131749229, null), ki6.M0(2131749230, null));
                }
                nm.h3(new nza(this, j2, b));
            }
        }
    }

    public final boolean f1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || TextUtils.isEmpty(A1.slug)) {
            return false;
        }
        if (this.g3 == null && !H1(A1) && !E1(A1) && (!d28.B(A1) || !F1(this.a, fj3.n(A1.owner_id)))) {
            return false;
        }
        ss ssVar = gj7.w1(this.a).r4;
        if (ssVar.C0.f) {
            return ssVar.s.f || ssVar.t.f || H1(A1);
        }
        return false;
    }

    public final void f2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A2() || I2() == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        x35 x35Var = new x35();
        x35Var.a = ki6.M0(2131749780, null);
        x35Var.b = true;
        x35Var.e = new x0b(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        z35 z35Var = new z35(context, i, false, ml0.a(i).b(), null, x35Var, this.K0);
        z35[] z35VarArr = {z35Var};
        z35Var.show();
    }

    public final boolean g1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        return (!this.g2 || !this.H2 || this.G2 == null || A1 == null || A1.resell_amount == null || z1() != b6f.h(this.a).e() || D1(this.a, A1) || H1(A1)) ? false : true;
    }

    public final void g2(ArrayList arrayList, int i, bg7 bg7Var) {
        if (i >= arrayList.size()) {
            return;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i);
        vq2 vq2Var = new vq2((dz0) this, (Object) arrayList, i, (Object) bg7Var, (byte) 8);
        bg7 bg7Var2 = new bg7((Object) this, (Object) tL_starGiftUnique, (Object) bg7Var, (byte) 14);
        int i2 = this.a;
        c F = c.F(i2);
        long e = b6f.h(i2).e();
        byte b = 0;
        r0b r0bVar = new r0b(vq2Var, bg7Var2, b);
        g5e g5eVar = new g5e();
        g5eVar.peer = gj7.w1(i2).n1(e);
        g5eVar.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(g5eVar, new lc(b), new ic5(this, r0bVar, F, i2, e, tL_starGiftUnique, vq2Var, bg7Var2));
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = ki6.M0(2131750144, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131750145, null);
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            alertDialog$Builder.j(ki6.M0(2131747370, null), new y0b(this, A1, (byte) 1));
        }
        vs8.z(null, 2131752532, alertDialog$Builder, null);
    }

    @Override // dz0, zh0
    public u41 i() {
        return new u41(this.m2, this.K0);
    }

    public final void i1(long j, rfd rfdVar, long j2, d21 d21Var, z35 z35Var) {
        TL_wallet.nftItem I2 = I2();
        TL_stars.TL_starGiftUnique A1 = A1();
        if (I2 == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.g3 != null;
        String r1 = r1();
        d21Var.d();
        d0b d0bVar = new d0b(this, j2, d21Var, j, A1, I2, z35Var, z, r1);
        if (rfdVar != null) {
            d0bVar.a(rfdVar);
            return;
        }
        g5e g5eVar = new g5e();
        g5eVar.peer = gj7.w1(this.a).n1(j);
        g5eVar.slug = A1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(g5eVar, new lc(b), new ew0((Object) this, (Object) d21Var, (Object) z35Var, (Object) d0bVar, (byte) 15));
    }

    public final SpannableStringBuilder i2(cic cicVar) {
        if (cicVar != null) {
            String q = fj3.q(gj7.w1(this.a).f2(fj3.n(cicVar)));
            if (!TextUtils.isEmpty(q)) {
                return nm.S2(ki6.a0(null, null, 2131749920, h50.i("@", q)), -1, 0, new iza(this, q, (byte) 2), null);
            }
        }
        return null;
    }

    public final void j1(long j, d8f d8fVar) {
        TLRPC.Message message;
        long n;
        long j2;
        f7c t1 = t1();
        if (t1 != null) {
            dmc dmcVar = this.C2;
            if (dmcVar == null || !(dmcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                xa7 xa7Var = this.E2;
                if (xa7Var == null || (message = xa7Var.k) == null) {
                    return;
                }
                ibc ibcVar = message.action;
                if (!(ibcVar instanceof gec)) {
                    return;
                }
                gec gecVar = (gec) ibcVar;
                n = fj3.n(gecVar.gift.owner_id);
                j2 = gecVar.transfer_stars;
            } else {
                j2 = dmcVar.transfer_stars;
                n = this.R1;
            }
            long j3 = n;
            if (j2 <= 0) {
                c7e c7eVar = new c7e();
                c7eVar.stargift = t1;
                c7eVar.to_id = gj7.w1(this.a).n1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(c7eVar, new yv6(this, d8fVar, j, j3, (byte) 2));
                return;
            }
            o5b v = o5b.v(this.a, false);
            if (!v.e) {
                v.o(new o99((Object) this, (Object) v, j, (Object) d8fVar, (byte) 3));
                return;
            }
            x4c x4cVar = new x4c();
            x4cVar.stargift = t1;
            x4cVar.to_id = gj7.w1(this.a).n1(j);
            q5e q5eVar = new q5e();
            q5eVar.invoice = x4cVar;
            JSONObject u = ny0.u(this.K0, false);
            if (u != null) {
                vxb vxbVar = new vxb();
                q5eVar.theme_params = vxbVar;
                vxbVar.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(q5eVar, new ah5(this, x4cVar, j, j3, d8fVar));
        }
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return i2(starGift.released_by);
    }

    public final void k1() {
        f7c t1;
        long j;
        v61 v61Var = this.e2;
        if (v61Var.U || (t1 = t1()) == null) {
            return;
        }
        xa7 xa7Var = this.E2;
        String str = null;
        long j2 = 0;
        if (xa7Var != null) {
            ibc ibcVar = xa7Var.k.action;
            if (!(ibcVar instanceof cec)) {
                return;
            }
            cec cecVar = (cec) ibcVar;
            j = cecVar.upgrade_stars;
            if (j <= 0) {
                str = cecVar.prepaid_upgrade_hash;
            }
        } else {
            dmc dmcVar = this.C2;
            if (dmcVar == null) {
                return;
            }
            j = dmcVar.upgrade_stars;
            if (j <= 0) {
                str = dmcVar.prepaid_upgrade_hash;
            }
        }
        if (j > 0 || this.w3 != null) {
            v61Var.setLoading(true);
            ji2 ji2Var = this.t2;
            if (j > 0) {
                g7e g7eVar = new g7e();
                g7eVar.keep_original_details = ji2Var.a.q;
                g7eVar.stargift = t1;
                ConnectionsManager.getInstance(this.a).sendRequest(g7eVar, new ata(this, t1, (byte) 3));
                return;
            }
            int i = 0;
            o5b v = o5b.v(this.a, false);
            if (!v.e) {
                v.o(new mda((Object) this, (Object) v, (byte) 28));
                return;
            }
            z6e z6eVar = new z6e();
            z6eVar.form_id = this.w3.form_id;
            if (TextUtils.isEmpty(str)) {
                y4c y4cVar = new y4c();
                y4cVar.keep_original_details = ji2Var.a.q;
                y4cVar.stargift = t1;
                z6eVar.invoice = y4cVar;
            } else {
                v4c v4cVar = new v4c();
                v4cVar.hash = str;
                v4cVar.peer = gj7.w1(this.a).n1(this.R1);
                z6eVar.invoice = v4cVar;
            }
            ArrayList<mac> arrayList = this.w3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                mac macVar = arrayList.get(i);
                i++;
                j2 += macVar.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(z6eVar, new wu0((Object) this, (Object) str, (Object) t1, j2, (byte) 5));
        }
    }

    @Override // dz0
    public final void l0() {
        ym5 ym5Var = this.C3;
        if (ym5Var != null) {
            ym5Var.f(true);
            this.C3 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:318:0x0352, code lost:
    
        if (G1(r58.a, fj3.n(r7)) != false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0361, code lost:
    
        if (r45 > 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x03a9, code lost:
    
        if (r8 == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x03ab, code lost:
    
        if (r30 == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x03af, code lost:
    
        if (r27 <= 0) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x03b1, code lost:
    
        r13 = null;
        r5 = ki6.a0(null, null, 2131750043, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x03c2, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x03c6, code lost:
    
        if (r47 == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x03c8, code lost:
    
        if (r23 != false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x03ca, code lost:
    
        r5 = ki6.a0(null, null, 2131750021, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x03d7, code lost:
    
        if (r23 == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x03d9, code lost:
    
        r5 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x03de, code lost:
    
        r5 = ki6.K(r5, (int) r10, ',', r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x03ec, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x03dc, code lost:
    
        r5 = "Gift2InfoOut";
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x03ee, code lost:
    
        if (r23 == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x03f0, code lost:
    
        if (r39 == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x03f2, code lost:
    
        r5 = "Gift2InfoChannelConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x03ff, code lost:
    
        r5 = ki6.H(',', r5, (int) r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x03f5, code lost:
    
        r5 = "Gift2InfoConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x03f8, code lost:
    
        if (r39 == false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x03fa, code lost:
    
        r5 = "Gift2Info3Channel";
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x03fd, code lost:
    
        r5 = "Gift2Info3";
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x03a7, code lost:
    
        if (r6 > 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d8, code lost:
    
        if (r12 != r10.id) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0779  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0942  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x08a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x07c9  */
    /* JADX WARN: Type inference failed for: r8v10, types: [mee[], r61[], so2[]] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l2(xa7 xa7Var, g5b g5bVar) {
        boolean z;
        cic cicVar;
        TL_stars.StarGift starGift;
        cic cicVar2;
        long j;
        long j2;
        int i;
        boolean z2;
        boolean z3;
        cic cicVar3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        boolean z4;
        boolean z5;
        String str;
        boolean z6;
        String M0;
        boolean z7;
        String str2;
        String M02;
        boolean z8;
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        int i3;
        boolean z9;
        nee neeVar;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        boolean z10;
        String str3;
        String str4;
        boolean z11;
        int i4;
        boolean z12;
        TL_stars.StarGift starGift2;
        TLRPC.Document document;
        TL_stars.StarGift starGift3;
        boolean z13;
        boolean z14;
        boolean z15;
        int i5;
        CharSequence charSequence2;
        String M03;
        ?? r8;
        boolean z16;
        boolean z17;
        String str5;
        String M04;
        o2b o2bVar;
        boolean z18;
        String str6;
        String str7;
        boolean z19;
        float f;
        String M05;
        kd6 kd6Var;
        int i6;
        int i7;
        TLObject f2;
        boolean z20;
        o2b o2bVar2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        f7c t1;
        if (xa7Var == null || xa7Var.k == null) {
            return;
        }
        boolean z21 = false;
        this.B2 = false;
        cic cicVar4 = null;
        this.C2 = null;
        this.E2 = xa7Var;
        this.D2 = g5bVar;
        this.Y1.set(xa7Var);
        long e = b6f.h(this.a).e();
        boolean z22 = xa7.E0(xa7Var.k) == e;
        ibc ibcVar = xa7Var.k.action;
        boolean z23 = ibcVar instanceof cec;
        byte b = 3;
        y2b y2bVar = this.Z1;
        v61 v61Var = this.e2;
        if (!z23) {
            if (!(ibcVar instanceof gec)) {
                return;
            }
            if (!(((gec) ibcVar).gift instanceof TL_stars.TL_starGift)) {
                gec gecVar = (gec) ibcVar;
                if (gecVar.gift instanceof TL_stars.TL_starGiftUnique) {
                    if (gecVar.name_hidden) {
                        f2 = null;
                    } else {
                        gj7 w1 = gj7.w1(this.a);
                        cic cicVar5 = gecVar.from_id;
                        f2 = w1.f2(cicVar5 != null ? fj3.n(cicVar5) : xa7Var.d1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) gecVar.gift;
                    z13 = gecVar.refunded;
                    o2(tL_starGiftUnique2, z13, f2, gecVar.message);
                    z15 = gecVar.saved;
                    starGift3 = gecVar.gift;
                    boolean z24 = (gecVar.upgrade ^ true) == xa7Var.b4();
                    if (xa7.E0(xa7Var.k) == e) {
                        z24 = false;
                    }
                    if (!this.K2 && !this.L2 && this.E2 != null && (t1 = t1()) != null) {
                        this.K2 = true;
                        o5b.v(this.a, false).J(t1, new oza(this, b));
                    }
                    if (this.N2 || (o2bVar2 = this.M2) == null || !o2bVar2.o || (tL_starGiftUnique = o2bVar2.l) == null) {
                        z20 = z24;
                    } else {
                        if (starGift3 != null) {
                            long j3 = tL_starGiftUnique.id;
                            z20 = z24;
                        } else {
                            z20 = z24;
                        }
                        o2bVar2.a();
                        this.M2 = null;
                        y2bVar.b.setAlpha(1.0f);
                        y2bVar.c.setAlpha(0.0f);
                    }
                    z2 = false;
                    tL_textWithEntities2 = null;
                    z14 = z20;
                    z18 = z22;
                    z11 = true;
                    str4 = null;
                    if (this.p3) {
                        v61Var.setFilled(z11);
                        v61Var.i(ki6.M0(2131749660, str4), false, z11);
                        v61Var.setOnClickListener(new hza(this, (byte) 21));
                    }
                    if (starGift3 != null) {
                        str6 = null;
                        str7 = null;
                    } else {
                        str6 = starGift3.owner_address;
                        str7 = starGift3.gift_address;
                    }
                    z19 = starGift3 == null && starGift3.host_id != null;
                    kd6 kd6Var2 = this.b2;
                    if (z13) {
                        f = 2.6666667f;
                        if (z19 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                            kd6Var2.setVisibility(0);
                            kd6Var2.setText(nm.J2(nm.S2(ki6.M0(2131750059, null), -1, 0, new iza(this, str7, (byte) 5), null), true, nm.M(2.6666667f), nm.M(0.66f)));
                            cke.X(kd6Var2, aje.k5, this.K0);
                        } else if (TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && z21 && !z18) {
                            kd6Var2.setVisibility(0);
                            if (z14) {
                                M05 = ki6.a0(null, null, (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131749965 : 2131749964, fj3.s(xa7.E0(xa7Var.k)));
                            } else {
                                M05 = ki6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750058 : 2131750057, null);
                            }
                            kd6Var2.setText(M05);
                            cke.X(kd6Var2, aje.k5, this.K0);
                        } else {
                            kd6Var2.setVisibility(8);
                        }
                    } else {
                        f = 2.6666667f;
                        kd6Var2.setVisibility(0);
                        kd6Var2.setText(ki6.M0(2131749922, null));
                        cke.X(kd6Var2, aje.k7, this.K0);
                    }
                    kd6Var = this.d2;
                    if (z19 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                        kd6Var.setVisibility(0);
                        kd6Var.setText(nm.J2(nm.S2(ki6.M0(2131750059, null), -1, 0, new iza(this, str7, (byte) 6), null), true, nm.M(f), nm.M(0.66f)));
                    } else if (z2 && !z13 && starGift3 != null && F1(this.a, p1()) && cicVar4 == null) {
                        kd6Var.setVisibility(0);
                        byte b2 = 12;
                        if (p1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z15) {
                                i6 = 0;
                                i7 = 2131749932;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i6 = 0;
                                spannableStringBuilder.setSpan(new so2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i7 = 2131749935;
                            }
                            spannableStringBuilder.append((CharSequence) nm.S2(ki6.M0(i7, null), -1, i6, new lza(this, b2), null));
                            kd6Var.setText(nm.J2(spannableStringBuilder, true, nm.M(f), nm.M(0.66f)));
                        } else {
                            kd6Var.setText(nm.J2(nm.S2(ki6.M0(z15 ? 2131750131 : 2131750132, null), -1, 0, new lza(this, b2), null), true, nm.M(f), nm.M(0.66f)));
                        }
                    } else {
                        kd6Var.setVisibility(8);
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
        if (!this.N2 && (o2bVar = this.M2) != null && o2bVar.o && o2bVar.l != null) {
            o2bVar.a();
            this.M2 = null;
            y2bVar.b.setVisibility(0);
            y2bVar.c.setVisibility(4);
        }
        boolean b4 = z22 ? false : xa7Var.b4();
        TLRPC.Message message = xa7Var.k;
        int i8 = message.date;
        ibc ibcVar2 = message.action;
        if (ibcVar2 instanceof cec) {
            cec cecVar = (cec) ibcVar2;
            boolean z25 = cecVar.converted;
            boolean z26 = cecVar.saved;
            boolean z27 = cecVar.refunded;
            boolean z28 = cecVar.name_hidden;
            TL_stars.StarGift starGift4 = cecVar.gift;
            boolean z29 = cecVar.can_upgrade;
            long j4 = cecVar.convert_stars;
            j2 = cecVar.upgrade_stars;
            TLRPC.TL_textWithEntities tL_textWithEntities3 = cecVar.message;
            cic cicVar6 = cecVar.from_id;
            tL_textWithEntities = tL_textWithEntities3;
            cic cicVar7 = cecVar.peer;
            z5 = cecVar.prepaid_upgrade;
            str = cecVar.prepaid_upgrade_hash;
            cic cicVar8 = cecVar.auction_acquired ? cecVar.to_id : null;
            cicVar2 = cicVar6;
            cicVar = cicVar7;
            z4 = z29;
            z = z27;
            i = cecVar.gift_num;
            z6 = z26;
            cicVar3 = cicVar8;
            z3 = z28;
            starGift = starGift4;
            z2 = z25;
            j = j4;
        } else {
            gec gecVar2 = (gec) ibcVar2;
            boolean z30 = gecVar2.saved;
            boolean z31 = gecVar2.refunded;
            TL_stars.StarGift starGift5 = gecVar2.gift;
            cic cicVar9 = gecVar2.from_id;
            z = z31;
            cicVar = gecVar2.peer;
            starGift = starGift5;
            cicVar2 = cicVar9;
            j = 0;
            j2 = 0;
            i = 0;
            z2 = false;
            z3 = false;
            cicVar3 = null;
            tL_textWithEntities = null;
            z4 = false;
            z5 = false;
            str = null;
            z6 = z30;
        }
        long j5 = this.R1;
        String s = fj3.s(j5);
        boolean v = n6f.v(gj7.w1(this.a).b2(Long.valueOf(j5)));
        boolean z32 = cicVar != null && fj3.n(cicVar) < 0;
        boolean I1 = I1(this.a, A1());
        u1();
        y2bVar.f(starGift, false, false, I1);
        y2bVar.setShowOptions(d1());
        CharSequence charSequence3 = "";
        byte b3 = 2;
        if (z22) {
            if (i == 0 || starGift.title == null) {
                z17 = z22;
                str5 = null;
                M04 = ki6.M0(2131749806, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z17 = z22;
                sb.append(starGift.title);
                sb.append(" #");
                M04 = ss6.m(i, ',', sb);
                str5 = null;
            }
            this.U2 = M04;
            CharSequence charSequence4 = str5;
            if (!z) {
                if (z4) {
                    charSequence4 = nm.X2(ki6.M0(2131749863, str5));
                } else if (j > 0) {
                    charSequence4 = nm.X2(ki6.H(',', z2 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = nm.X2(ki6.M0(2131749870, null));
                }
            }
            y2bVar.i(0, M04, charSequence4, j2(starGift));
            z16 = z17;
        } else {
            boolean z33 = z22;
            if (z32 && !this.B2) {
                y2bVar.i(0, ki6.M0(2131749808, null), null, j2(starGift));
                z16 = z33;
            } else {
                if ((!b4 && !z4) || j2 <= 0) {
                    if (i == 0 || starGift.title == null) {
                        M0 = ki6.M0(b4 ? 2131749803 : 2131749807, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift.title);
                        sb2.append(" #");
                        M0 = ss6.m(i, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z) {
                        z7 = z6;
                        concat = null;
                        i2 = 0;
                    } else {
                        if (!v && t1() != null) {
                            xa7 xa7Var2 = this.E2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (xa7Var2 != null) {
                                ibc ibcVar3 = xa7Var2.k.action;
                                if (ibcVar3 instanceof cec) {
                                    cec cecVar2 = (cec) ibcVar3;
                                    boolean z34 = cecVar2.peer != null;
                                    xa7Var2.b4();
                                    boolean z35 = z34;
                                    xa7.E0(this.E2.k);
                                    b6f.h(this.a).e();
                                    z7 = z6;
                                    int g = ((int) gj7.w1(this.a).r4.L3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
                                    if (z35) {
                                        cic cicVar10 = cecVar2.peer;
                                        if (cicVar10 != null) {
                                            i3 = g;
                                        }
                                        if (b4) {
                                            str2 = null;
                                            M02 = ki6.M0(!z7 ? z32 ? 2131750051 : 2131750056 : z32 ? 2131750050 : 2131750055, null);
                                        } else {
                                            str2 = null;
                                            M02 = ki6.a0(null, null, (!z4 || j2 <= 0) ? 2131750044 : 2131750043, s);
                                        }
                                    } else {
                                        i3 = g;
                                    }
                                    if (!cecVar2.converted) {
                                        if (cecVar2.convert_stars > 0) {
                                        }
                                    }
                                    if (b4) {
                                    }
                                }
                            } else {
                                z7 = z6;
                                dmc dmcVar = this.C2;
                                if (dmcVar != null) {
                                    int g2 = ((int) gj7.w1(this.a).r4.L3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - dmcVar.date);
                                    if (G1(this.a, j5)) {
                                        int i9 = this.C2.flags;
                                        if (((j5 < 0 ? 2048 : 8) & i9) != 0) {
                                            if ((i9 & 16) != 0) {
                                                if ((i9 & 2) != 0) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (b4) {
                                }
                            }
                            SpannableStringBuilder X2 = nm.X2(M02);
                            if (v && b1()) {
                                z8 = true;
                                charSequence = nm.I2(nm.U2(ki6.M0(2131749988, str2).replace(' ', (char) 160), new lza(this, (byte) 10)), true);
                            } else {
                                z8 = true;
                                charSequence = "";
                            }
                            boolean z36 = z8;
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            i2 = 0;
                            charSequenceArr[0] = X2;
                            charSequenceArr[z36 ? 1 : 0] = " ";
                            charSequenceArr[2] = charSequence;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        z7 = z6;
                        if (b4) {
                        }
                        SpannableStringBuilder X22 = nm.X2(M02);
                        if (v) {
                        }
                        z8 = true;
                        charSequence = "";
                        boolean z362 = z8;
                        CharSequence[] charSequenceArr2 = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr2[0] = X22;
                        charSequenceArr2[z362 ? 1 : 0] = " ";
                        charSequenceArr2[2] = charSequence;
                        concat = TextUtils.concat(charSequenceArr2);
                    }
                    y2bVar.i(i2, M0, concat, j2(starGift));
                    z9 = z33;
                    neeVar = this.c2;
                    neeVar.removeAllViews();
                    long n = cicVar2 == null ? fj3.n(cicVar2) : b4 ? e : j5;
                    if (cicVar == null) {
                        j5 = fj3.n(cicVar);
                    } else if (!b4) {
                        j5 = e;
                    }
                    qzc b22 = gj7.w1(this.a).b2(Long.valueOf(n));
                    if (cicVar3 == null) {
                        long n2 = fj3.n(cicVar3);
                        this.c2.n(ki6.M0(2131749802, null), this.a, n2, new nza(this, n2, (byte) 5), null, z32 ? null : new nza(this, n2, (byte) 6));
                        tL_textWithEntities2 = tL_textWithEntities;
                        z10 = b4;
                    } else {
                        tL_textWithEntities2 = tL_textWithEntities;
                        if (n != e || z5 || z32) {
                            String M06 = ki6.M0(2131750071, null);
                            int i10 = this.a;
                            nza nzaVar = new nza(this, n, (byte) 7);
                            if (n == e || n == 2666000 || n6f.z(b22) || v || z32) {
                                z10 = b4;
                                str3 = null;
                            } else {
                                z10 = b4;
                                str3 = ki6.M0(2131750162, null);
                            }
                            this.c2.n(M06, i10, n, nzaVar, str3, z32 ? null : new nza(this, n, (byte) 8));
                        } else {
                            z10 = b4;
                        }
                        if (j5 != e || z32) {
                            this.c2.n(ki6.M0(2131749802, null), this.a, j5, new nza(this, j5, (byte) 9), null, z32 ? null : new nza(this, j5, (byte) 10));
                        }
                    }
                    neeVar.h(i8, ki6.M0(2131744413, null));
                    if (starGift.stars > 0) {
                        String M07 = ki6.M0(2131749713, null);
                        String concat2 = "⭐️ ".concat(ki6.E(starGift.stars + j2, ','));
                        if (!b1() || z) {
                            r8 = 0;
                        } else {
                            r8 = 0;
                            charSequence3 = s61.b(ki6.H(',', "Gift2ButtonSell", (int) j), new lza(this, (byte) 14), this.K0, null);
                        }
                        neeVar.g(M07, s7b.j1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r8), r8, r8);
                    }
                    if (starGift.limited && !z) {
                        s7b.K0(neeVar, this.a, starGift, this.K0);
                    }
                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text) && !z) {
                        neeVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
                    }
                    if (z10 && z4 && !z) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                        so2 so2Var = this.e3;
                        if (so2Var == null) {
                            i5 = 0;
                            so2Var = new so2(0, new z2b(v61Var, aje.u0(aje.xi, this.K0)));
                            this.e3 = so2Var;
                        } else {
                            i5 = 0;
                        }
                        spannableStringBuilder2.setSpan(so2Var, i5, 1, 33);
                        if (j2 > 0) {
                            charSequence2 = null;
                            M03 = ki6.M0(2131749741, null);
                        } else {
                            charSequence2 = null;
                            M03 = ki6.M0(2131749740, null);
                        }
                        spannableStringBuilder2.append((CharSequence) M03);
                        v61Var.setFilled(true);
                        v61Var.i(spannableStringBuilder2, !this.f3, true);
                        v61Var.g(charSequence2, !this.f3);
                        v61Var.setOnClickListener(new hza(this, (byte) 23));
                    } else {
                        if (this.o2 || this.T1 == null || this.D2 == null || v1() < 0 || this.D2.b(v1()) < 0) {
                            if ((starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                                str4 = null;
                                z11 = true;
                                v61Var.setFilled(true);
                                v61Var.i(ki6.M0(2131747396, null), !this.f3, true);
                                v61Var.g(null, !this.f3);
                                v61Var.setOnClickListener(new hza(this, (byte) 20));
                            } else {
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                                so2 so2Var2 = this.e3;
                                if (so2Var2 == null) {
                                    i4 = 0;
                                    so2Var2 = new so2(0, new z2b(v61Var, aje.u0(aje.xi, this.K0)));
                                    this.e3 = so2Var2;
                                } else {
                                    i4 = 0;
                                }
                                z11 = true;
                                spannableStringBuilder3.setSpan(so2Var2, i4, 1, 33);
                                str4 = null;
                                spannableStringBuilder3.append((CharSequence) ki6.M0(2131750069, null));
                                v61Var.setFilled(true);
                                v61Var.i(spannableStringBuilder3, !this.f3, true);
                                v61Var.g(null, !this.f3);
                                v61Var.setOnClickListener(new hza(this, (byte) 19));
                            }
                            starGift3 = starGift;
                            z13 = z;
                            z21 = z3;
                            cicVar4 = cicVar3;
                            z14 = z10;
                            z15 = z7;
                            z18 = z9;
                            if (this.p3) {
                            }
                            if (starGift3 != null) {
                            }
                            if (starGift3 == null) {
                            }
                            kd6 kd6Var22 = this.b2;
                            if (z13) {
                            }
                            kd6Var = this.d2;
                            if (z19) {
                            }
                            if (z2) {
                            }
                            kd6Var.setVisibility(8);
                            if (this.f3) {
                            }
                            this.n1.setTitle(this.U2);
                            G2();
                        }
                        v61Var.setFilled(false);
                        int b5 = this.D2.b(v1());
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        spannableStringBuilder4.append((CharSequence) ki6.M0(2131749721, null));
                        Object obj = this.D2.get(b5);
                        if (!(obj instanceof dmc) || (starGift2 = ((dmc) obj).gift) == null || (document = starGift2.getDocument()) == null) {
                            z12 = true;
                        } else {
                            spannableStringBuilder4.append((CharSequence) " e");
                            z12 = true;
                            spannableStringBuilder4.setSpan(new nn(document, v61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                        }
                        v61Var.i(spannableStringBuilder4, this.f3 ^ z12, z12);
                        v61Var.g(null, this.f3 ^ z12);
                        v61Var.setOnClickListener(new kza(this, b5, b3));
                    }
                    str4 = null;
                    z11 = true;
                    starGift3 = starGift;
                    z13 = z;
                    z21 = z3;
                    cicVar4 = cicVar3;
                    z14 = z10;
                    z15 = z7;
                    z18 = z9;
                    if (this.p3) {
                    }
                    if (starGift3 != null) {
                    }
                    if (starGift3 == null) {
                    }
                    kd6 kd6Var222 = this.b2;
                    if (z13) {
                    }
                    kd6Var = this.d2;
                    if (z19) {
                    }
                    if (z2) {
                    }
                    kd6Var.setVisibility(8);
                    if (this.f3) {
                    }
                    this.n1.setTitle(this.U2);
                    G2();
                }
                String M08 = ki6.M0(b4 ? 2131749803 : 2131749807, null);
                this.U2 = M08;
                y2bVar.i(0, M08, z ? null : !b4 ? ki6.M0(2131750026, null) : ki6.a0(null, null, 2131750027, s), j2(starGift));
                z16 = z33;
            }
        }
        z7 = z6;
        z9 = z16;
        neeVar = this.c2;
        neeVar.removeAllViews();
        if (cicVar2 == null) {
        }
        if (cicVar == null) {
        }
        qzc b222 = gj7.w1(this.a).b2(Long.valueOf(n));
        if (cicVar3 == null) {
        }
        neeVar.h(i8, ki6.M0(2131744413, null));
        if (starGift.stars > 0) {
        }
        if (starGift.limited) {
            s7b.K0(neeVar, this.a, starGift, this.K0);
        }
        if (tL_textWithEntities2 != null) {
            neeVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
        }
        if (z10) {
        }
        if (this.o2) {
        }
        if (starGift instanceof TL_stars.TL_starGift) {
        }
        str4 = null;
        z11 = true;
        v61Var.setFilled(true);
        v61Var.i(ki6.M0(2131747396, null), !this.f3, true);
        v61Var.g(null, !this.f3);
        v61Var.setOnClickListener(new hza(this, (byte) 20));
        starGift3 = starGift;
        z13 = z;
        z21 = z3;
        cicVar4 = cicVar3;
        z14 = z10;
        z15 = z7;
        z18 = z9;
        if (this.p3) {
        }
        if (starGift3 != null) {
        }
        if (starGift3 == null) {
        }
        kd6 kd6Var2222 = this.b2;
        if (z13) {
        }
        kd6Var = this.d2;
        if (z19) {
        }
        if (z2) {
        }
        kd6Var.setVisibility(8);
        if (this.f3) {
        }
        this.n1.setTitle(this.U2);
        G2();
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        try {
            F(aje.b5);
            y2b y2bVar = this.Z1;
            if (y2bVar != null) {
                y2bVar.l();
            }
            so2 so2Var = this.e3;
            if (so2Var != null) {
                Drawable drawable = so2Var.c;
                if (drawable instanceof z2b) {
                    ((z2b) drawable).d.setColor(aje.u0(aje.xi, this.K0));
                    v61 v61Var = this.e2;
                    if (v61Var != null) {
                        v61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x047b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0313  */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28, types: [mee[], r61[], so2[]] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r14v45 */
    /* JADX WARN: Type inference failed for: r14v51, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v53 */
    /* JADX WARN: Type inference failed for: r14v57 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, nee] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [c3b, d01, dz0] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, v61] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2(dmc dmcVar, g5b g5bVar) {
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
        byte b;
        int i4;
        boolean z3;
        TL_stars.StarGift starGift3;
        TLRPC.Document document;
        byte b2;
        String str2;
        String str3;
        int i5;
        CharSequence charSequence2;
        String M02;
        String str4;
        String M03;
        TL_stars.StarGift starGift4;
        float f;
        float f2;
        ?? r14;
        boolean z4;
        o2b o2bVar;
        if (dmcVar == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.R1;
        this.B2 = F1(i6, j2);
        this.C2 = dmcVar;
        this.D2 = g5bVar;
        this.E2 = null;
        boolean z5 = this.N2;
        y2b y2bVar = this.Z1;
        if (!z5 && (o2bVar = this.M2) != null && o2bVar.o && o2bVar.l != null) {
            o2bVar.a();
            this.M2 = null;
            y2bVar.b.setVisibility(0);
            y2bVar.c.setVisibility(4);
        }
        this.Y1.a(this.a, dmcVar);
        String s = fj3.s(j2);
        long n = fj3.n(dmcVar.from_id);
        boolean v = n6f.v(gj7.w1(this.a).b2(Long.valueOf(n)));
        int g = ((int) gj7.w1(this.a).r4.L3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - dmcVar.date);
        long e = b6f.h(this.a).e();
        if ((dmcVar.flags & 2) == 0) {
            n = 2666000;
        }
        int i7 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        boolean z6 = i7 < 0;
        TLRPC.TL_textWithEntities tL_textWithEntities2 = dmcVar.message;
        boolean z7 = dmcVar.refunded;
        TL_stars.StarGift starGift5 = dmcVar.gift;
        if (starGift5 instanceof TL_stars.TL_starGiftUnique) {
            str2 = starGift5.owner_address;
            str3 = starGift5.gift_address;
            b2 = starGift5.host_id != null ? (byte) 1 : (byte) 0;
            o2((TL_stars.TL_starGiftUnique) starGift5, z7, !dmcVar.name_hidden ? gj7.w1(this.a).f2(fj3.n(dmcVar.from_id)) : null, dmcVar.message);
            i = i7;
            b = 0;
        } else {
            boolean z8 = this.B2 && e == n && i7 >= 0;
            boolean I1 = I1(this.a, A1());
            u1();
            y2bVar.f(starGift5, false, false, I1);
            y2bVar.setShowOptions(d1());
            ?? r2 = this.c2;
            r2.removeAllViews();
            ?? r34 = "";
            if (z8) {
                if (dmcVar.gift_num == 0 || (starGift4 = dmcVar.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = ki6.M0(2131749806, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(dmcVar.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = ss6.m(dmcVar.gift_num, ',', sb);
                    str4 = null;
                }
                this.U2 = M03;
                CharSequence charSequence3 = str4;
                if (!z7) {
                    if (dmcVar.can_upgrade) {
                        charSequence3 = nm.X2(ki6.M0(2131749863, str4));
                    } else {
                        long j3 = dmcVar.convert_stars;
                        charSequence3 = j3 > 0 ? nm.X2(ki6.H(',', "Gift2SelfInfoConvert", (int) j3)) : nm.X2(ki6.M0(2131749870, null));
                    }
                }
                y2bVar.i(0, M03, charSequence3, j2(dmcVar.gift));
            } else {
                j = e;
                if (!z6 || this.B2) {
                    boolean z9 = this.B2;
                    if (!z9 || dmcVar.can_upgrade) {
                        i = i7;
                        if (dmcVar.upgrade_stars > 0) {
                            String M04 = ki6.M0(z9 ? 2131749807 : 2131749808, null);
                            this.U2 = M04;
                            y2bVar.i(0, M04, z7 ? null : this.B2 ? ki6.M0(2131750026, null) : null, j2(dmcVar.gift));
                            if (j == n || z6) {
                                this.c2.n(ki6.M0(2131750071, null), this.a, n, new nza(this, n, (byte) 11), (n != j || n == 2666000 || v || n6f.z(gj7.w1(this.a).b2(Long.valueOf(n))) || z6) ? null : ki6.M0(2131750162, null), new nza(this, n, (byte) 12));
                            }
                            r2.g(ki6.M0(2131744413, null), ki6.a0(null, null, 2131742129, ki6.D0().r0().format(new Date(dmcVar.date * 1000)), ki6.D0().o0().format(new Date(dmcVar.date * 1000))), null, null);
                            String M05 = ki6.M0(2131749713, null);
                            String concat = "⭐️ ".concat(ki6.E(dmcVar.gift.stars + dmcVar.upgrade_stars, ','));
                            if (b1() || z7) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = s61.b(ki6.H(',', "Gift2ButtonSell", (int) dmcVar.convert_stars), new lza(this, (byte) 14), this.K0, null);
                            }
                            r2.g(M05, s7b.j1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            starGift2 = dmcVar.gift;
                            if (starGift2.limited && !z7) {
                                s7b.K0(r2, this.a, starGift2, this.K0);
                            }
                            tL_textWithEntities = dmcVar.message;
                            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !z7) {
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = dmcVar.message;
                                r2.c(tL_textWithEntities3.text, tL_textWithEntities3.entities);
                            }
                            z2 = this.B2;
                            r7 = this.e2;
                            if (!z2 && dmcVar.can_upgrade) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                                so2 so2Var = this.e3;
                                if (so2Var == null) {
                                    i5 = 0;
                                    so2Var = new so2(0, new z2b(r7, aje.u0(aje.xi, this.K0)));
                                    this.e3 = so2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(so2Var, i5, 1, 33);
                                if (dmcVar.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = ki6.M0(2131749741, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = ki6.M0(2131749740, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.f3, true);
                                r7.g(charSequence2, !this.f3);
                                r7.setOnClickListener(new v0b(this, (byte) 7));
                            } else if (!this.o2 && z2 && this.T1 != null && this.D2 != null && v1() >= 0 && this.D2.b(v1()) >= 0) {
                                r7.setFilled(false);
                                int b3 = this.D2.b(v1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) ki6.M0(2131749721, null));
                                Object obj = this.D2.get(b3);
                                if (!(obj instanceof dmc) || (starGift3 = ((dmc) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new nn(document, r7.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r7.i(spannableStringBuilder3, this.f3 ^ z3, z3);
                                r7.g(null, this.f3 ^ z3);
                                r7.setOnClickListener(new kza(this, b3, (byte) 3));
                            } else if ((dmcVar.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(dmcVar.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(ki6.M0(2131747396, null), !this.f3, true);
                                r7.g(null, !this.f3);
                                b = 0;
                                r7.setOnClickListener(new hza(this, b));
                                b2 = b;
                                str2 = null;
                                str3 = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                so2 so2Var2 = this.e3;
                                if (so2Var2 == null) {
                                    i4 = 0;
                                    so2Var2 = new so2(0, new z2b(r7, aje.u0(aje.xi, this.K0)));
                                    this.e3 = so2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(so2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) ki6.M0(2131750069, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new v0b(this, (byte) 8));
                            }
                            b = 0;
                            b2 = b;
                            str2 = null;
                            str3 = null;
                        }
                    } else {
                        i = i7;
                    }
                    if (dmcVar.gift_num == 0 || (starGift = dmcVar.gift) == null || starGift.title == null) {
                        M0 = ki6.M0(z9 ? 2131749807 : 2131749808, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(dmcVar.gift.title);
                        sb2.append(" #");
                        M0 = ss6.m(dmcVar.gift_num, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z7 || !this.B2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && b1()) {
                            if (this.B2) {
                                a0 = ki6.H(',', g <= 0 ? z6 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z6 ? "Gift2Info3Channel" : "Gift2Info3", (int) dmcVar.convert_stars);
                            } else {
                                a0 = ki6.K("Gift2Info2Out", (int) dmcVar.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.B2) {
                            if (dmcVar.unsaved) {
                                i3 = z6 ? 2131750051 : 2131750056;
                                str = null;
                            } else {
                                str = null;
                                i3 = z6 ? 2131750050 : 2131750055;
                            }
                            a0 = ki6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = ki6.a0(null, null, (!dmcVar.can_upgrade || dmcVar.upgrade_stars <= 0) ? 2131750044 : 2131750043, s);
                        }
                        SpannableStringBuilder X2 = nm.X2(a0);
                        if (v || !b1()) {
                            z = true;
                            spannableStringBuilder = r34;
                        } else {
                            z = true;
                            spannableStringBuilder = nm.I2(nm.U2(ki6.M0(2131749988, str).replace(' ', (char) 160), new w0b(this, (byte) 4)), true);
                        }
                        boolean z10 = z;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = X2;
                        charSequenceArr[z10 ? 1 : 0] = " ";
                        charSequenceArr[2] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    y2bVar.i(i2, M0, charSequence, j2(dmcVar.gift));
                    if (j == n) {
                    }
                    this.c2.n(ki6.M0(2131750071, null), this.a, n, new nza(this, n, (byte) 11), (n != j || n == 2666000 || v || n6f.z(gj7.w1(this.a).b2(Long.valueOf(n))) || z6) ? null : ki6.M0(2131750162, null), new nza(this, n, (byte) 12));
                    r2.g(ki6.M0(2131744413, null), ki6.a0(null, null, 2131742129, ki6.D0().r0().format(new Date(dmcVar.date * 1000)), ki6.D0().o0().format(new Date(dmcVar.date * 1000))), null, null);
                    String M052 = ki6.M0(2131749713, null);
                    String concat2 = "⭐️ ".concat(ki6.E(dmcVar.gift.stars + dmcVar.upgrade_stars, ','));
                    if (b1()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, s7b.j1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    starGift2 = dmcVar.gift;
                    if (starGift2.limited) {
                        s7b.K0(r2, this.a, starGift2, this.K0);
                    }
                    tL_textWithEntities = dmcVar.message;
                    if (tL_textWithEntities != null) {
                        TLRPC.TL_textWithEntities tL_textWithEntities32 = dmcVar.message;
                        r2.c(tL_textWithEntities32.text, tL_textWithEntities32.entities);
                    }
                    z2 = this.B2;
                    r7 = this.e2;
                    if (!z2) {
                    }
                    if (!this.o2) {
                    }
                    if (dmcVar.gift instanceof TL_stars.TL_starGift) {
                    }
                    r7.setFilled(true);
                    r7.i(ki6.M0(2131747396, null), !this.f3, true);
                    r7.g(null, !this.f3);
                    b = 0;
                    r7.setOnClickListener(new hza(this, b));
                    b2 = b;
                    str2 = null;
                    str3 = null;
                } else {
                    String M06 = ki6.M0(2131749808, null);
                    this.U2 = M06;
                    y2bVar.i(0, M06, null, i2(dmcVar.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.c2.n(ki6.M0(2131750071, null), this.a, n, new nza(this, n, (byte) 11), (n != j || n == 2666000 || v || n6f.z(gj7.w1(this.a).b2(Long.valueOf(n))) || z6) ? null : ki6.M0(2131750162, null), new nza(this, n, (byte) 12));
            r2.g(ki6.M0(2131744413, null), ki6.a0(null, null, 2131742129, ki6.D0().r0().format(new Date(dmcVar.date * 1000)), ki6.D0().o0().format(new Date(dmcVar.date * 1000))), null, null);
            String M0522 = ki6.M0(2131749713, null);
            String concat22 = "⭐️ ".concat(ki6.E(dmcVar.gift.stars + dmcVar.upgrade_stars, ','));
            if (b1()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, s7b.j1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
            starGift2 = dmcVar.gift;
            if (starGift2.limited) {
            }
            tL_textWithEntities = dmcVar.message;
            if (tL_textWithEntities != null) {
            }
            z2 = this.B2;
            r7 = this.e2;
            if (!z2) {
            }
            if (!this.o2) {
            }
            if (dmcVar.gift instanceof TL_stars.TL_starGift) {
            }
            r7.setFilled(true);
            r7.i(ki6.M0(2131747396, null), !this.f3, true);
            r7.g(null, !this.f3);
            b = 0;
            r7.setOnClickListener(new hza(this, b));
            b2 = b;
            str2 = null;
            str3 = null;
        }
        boolean z11 = dmcVar.refunded;
        kd6 kd6Var = this.b2;
        if (z11) {
            kd6Var.setVisibility(b);
            kd6Var.setText(ki6.M0(2131749922, null));
            cke.X(kd6Var, aje.k7, this.K0);
            f = 2.6666667f;
            f2 = 0.66f;
        } else if (b2 == 0 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 2.6666667f;
            f2 = 0.66f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.B2 && (dmcVar.gift instanceof TL_stars.TL_starGift) && dmcVar.name_hidden) {
                kd6Var.setVisibility(0);
                kd6Var.setText(ki6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750058 : 2131750057, null));
                cke.X(kd6Var, aje.k5, this.K0);
            } else {
                kd6Var.setVisibility(8);
            }
        } else {
            f2 = 0.66f;
            f = 2.6666667f;
            kd6Var.setText(nm.J2(nm.S2(ki6.M0(2131750059, null), -1, 0, new iza(this, str3, (byte) 0), null), true, nm.M(2.6666667f), nm.M(0.66f)));
            kd6Var.setVisibility(0);
            cke.X(kd6Var, aje.k5, this.K0);
        }
        kd6 kd6Var2 = this.d2;
        if (b2 == 0 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            kd6Var2.setText(nm.J2(nm.S2(ki6.M0(2131750059, null), -1, 0, new iza(this, str3, (byte) 1), null), true, nm.M(f), nm.M(f2)));
            kd6Var2.setVisibility(0);
            r14 = 0;
        } else if (this.B2 && F1(this.a, j2)) {
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (dmcVar.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new so2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) nm.S2(ki6.M0(!dmcVar.unsaved ? 2131749932 : 2131749935, null), -1, 0, new lza(this, (byte) 12), null));
                kd6Var2.setText(nm.J2(spannableStringBuilder5, true, nm.M(f), nm.M(f2)));
                z4 = false;
            } else {
                z4 = false;
                kd6Var2.setText(nm.J2(nm.S2(ki6.M0(!dmcVar.unsaved ? 2131750131 : 2131750132, null), -1, 0, new lza(this, (byte) 12), null), true, nm.M(f), nm.M(f2)));
            }
            kd6Var2.setVisibility(z4 ? 1 : 0);
            r14 = z4;
        } else {
            r14 = 0;
            kd6Var2.setVisibility(8);
        }
        if (this.f3) {
            D2(r14, r14, null);
            this.l1.m0(1);
            this.f3 = r14;
        }
        this.n1.setTitle(this.U2);
        G2();
    }

    public final void n2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, g5b g5bVar) {
        float f;
        o2b o2bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.F2 = str;
        this.G2 = tL_starGiftUnique;
        this.D2 = g5bVar;
        this.H2 = (this.j3 != null || tL_starGiftUnique.resell_amount == null || F1(this.a, fj3.n(tL_starGiftUnique.owner_id)) || D1(this.a, tL_starGiftUnique) || H1(tL_starGiftUnique)) ? false : true;
        if (!this.N2 && (o2bVar = this.M2) != null && o2bVar.o && (tL_starGiftUnique2 = o2bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            o2bVar.a();
            this.M2 = null;
            y2b y2bVar = this.Z1;
            y2bVar.b.setAlpha(1.0f);
            y2bVar.c.setAlpha(0.0f);
        }
        this.Y1.a(this.a, this.C2);
        o2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.j3;
        kd6 kd6Var = this.b2;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            kd6Var.setVisibility(8);
        } else {
            f = 0.66f;
            kd6Var.setText(nm.J2(nm.S2(ki6.M0(2131750059, null), -1, 0, new iza(this, str3, (byte) 3), null), true, nm.M(2.6666667f), nm.M(0.66f)));
            kd6Var.setVisibility(0);
            cke.X(kd6Var, aje.k5, this.K0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        kd6 kd6Var2 = this.d2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            kd6Var2.setVisibility(8);
        } else {
            kd6Var2.setText(nm.J2(nm.S2(ki6.M0(2131750059, null), -1, 0, new iza(this, str3, (byte) 4), null), true, nm.M(2.6666667f), nm.M(f)));
            kd6Var2.setVisibility(0);
        }
        H2();
        if (this.H2) {
            p2(tL_starGiftUnique);
            this.e2.setOnClickListener(new hza(this, (byte) 18));
        }
        boolean g1 = g1();
        v61 v61Var = this.f2;
        if ((v61Var.getVisibility() == 0) != g1) {
            v61Var.setVisibility(g1 ? 0 : 8);
            l1b l1bVar = this.a2;
            l1bVar.setPadding(l1bVar.getPaddingLeft(), l1bVar.getPaddingTop(), l1bVar.getPaddingRight(), nm.M(g1 ? 124.0f : 68.0f));
        }
        if (this.f3) {
            D2(0, false, null);
            this.l1.m0(1);
            this.f3 = false;
        }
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

    /* JADX WARN: Code restructure failed: missing block: B:330:0x0bc7, code lost:
    
        if (r4.owner_id != null) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x06bf, code lost:
    
        if (((gec) r7).drop_original_details_stars >= 0) goto L230;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0b23  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0cb9  */
    /* JADX WARN: Removed duplicated region for block: B:305:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0b32  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0b51  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0b15  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x024d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a3  */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [java.lang.String, mee[], r61[]] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27, types: [java.lang.String, mee[], r61[]] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v61 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v41 */
    /* JADX WARN: Type inference failed for: r15v42 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.lang.String, mee[], r61[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z, TLObject tLObject, TLRPC.TL_textWithEntities tL_textWithEntities) {
        y2b y2bVar;
        byte b;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        nee neeVar;
        ?? r12;
        Class cls;
        byte b2;
        ?? r15;
        String str;
        Class cls2;
        vpc vpcVar;
        float f;
        y2b y2bVar2;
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
        int i;
        ?? r112;
        int i2;
        SpannableString spannableString;
        Spannable spannable2;
        CharSequence V;
        CharSequence V2;
        TLRPC.Message message;
        String str2;
        xa7 xa7Var;
        nee neeVar2;
        nee neeVar3;
        final byte b3;
        Object obj;
        byte b4;
        int i3;
        TL_wallet.nftItem nftitem;
        String str3;
        TL_wallet.nftItem nftitem2;
        String str4;
        gqf gqfVar;
        o2b o2bVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = fj3.n(tL_starGiftUnique.owner_id);
        long n2 = fj3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.U2 = ss6.m(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.N2;
        y2b y2bVar3 = this.Z1;
        if (!z4 && (o2bVar3 = this.M2) != null && o2bVar3.o && (tL_starGiftUnique3 = o2bVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            o2bVar3.a();
            this.M2 = null;
            y2bVar3.b.setAlpha(1.0f);
            y2bVar3.c.setAlpha(0.0f);
        } else if (z4 && this.M2 == null) {
            this.M2 = new o2b(y2bVar3);
        }
        byte b5 = 1;
        boolean z5 = this.j3 == null;
        y2bVar3.setInWallet(z5 && this.g3 == null && B2(tL_starGiftUnique));
        TextPaint textPaint = y2bVar3.K;
        boolean z6 = z5 && G1(this.a, n);
        boolean z7 = z5 && G1(this.a, n2);
        boolean I1 = I1(this.a, A1());
        u1();
        y2bVar3.f(tL_starGiftUnique, z6, z7, I1);
        y2bVar3.setShowOptions(false);
        byte b6 = 10;
        byte b7 = 9;
        if (this.g3 != null) {
            if (this.i3 != null) {
                y2bVar3.j(new hza(this, b5), this.h3 == null ? null : new hza(this, (byte) 7), new hza(this, b7), true);
                lnf lnfVar = this.i3;
                hqf hqfVar = lnfVar.b.s0;
                y2bVar3.setWalletCard((hqfVar == null || (nftitem2 = lnfVar.a) == null || (str4 = nftitem2.address) == null || (gqfVar = (gqf) hqfVar.f.get(str4)) == null || !gqfVar.b()) ? false : true);
            } else {
                y2bVar3.j(new hza(this, b6), this.h3 == null ? null : new hza(this, (byte) 11), new hza(this, (byte) 12), tL_starGiftUnique.host_id != null);
            }
            knf knfVar = this.h3;
            if (knfVar != null) {
                i3 = ((e) knfVar.c).currentAccount;
                boolean G = hqf.G(i3, knfVar.a.slug);
                knf knfVar2 = this.h3;
                hqf hqfVar2 = knfVar2.c.s0;
                boolean z8 = (hqfVar2 == null || (nftitem = knfVar2.b) == null || (str3 = nftitem.address) == null || !str3.equals(hqfVar2.T0)) ? false : true;
                y69 y69Var = y2bVar3.N;
                y69Var.a(R.drawable.filled_card_color, ki6.M0(z8 ? 2131742545 : 2131742551, null), false);
                y69Var.setAlpha((G || z8) ? 1.0f : 0.5f);
            }
        }
        tpc tpcVar = (tpc) o5b.i(tL_starGiftUnique.attributes, tpc.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(ki6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        rpc rpcVar = (rpc) o5b.i(tL_starGiftUnique.attributes, rpc.class);
        if (!y2bVar3.S || rpcVar == null) {
            y2bVar = y2bVar3;
            spannableStringBuilder.setSpan(new yl((byte) 2, yv7.T2, false), length, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(rpcVar.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
            y2bVar = y2bVar3;
        }
        TL_wallet.walletTransaction wallettransaction = this.j3;
        if (wallettransaction == null || e28.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.j3;
            if (wallettransaction2 != null) {
                charSequence = ki6.M0(wallettransaction2.incoming ? 2131742517 : 2131742516, null);
            } else {
                if (tLObject != null) {
                    b = 1;
                    charSequence2 = nm.X2(ki6.a0(null, null, 2131743331, fj3.t(tLObject)));
                } else {
                    b = 1;
                    if (tL_starGiftUnique.released_by != null || tpcVar == null) {
                        charSequence = null;
                        if (tL_textWithEntities != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                            xa7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                            spannable = xa7.P5(nz3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                        }
                        y2b y2bVar4 = y2bVar;
                        y2bVar4.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.n3 = null;
                        nee neeVar4 = this.c2;
                        neeVar4.removeAllViews();
                        if (z) {
                            neeVar = neeVar4;
                            r12 = b;
                            cls = rpc.class;
                            b2 = 0;
                            r15 = 0;
                        } else {
                            cic cicVar = tL_starGiftUnique.host_id;
                            String str5 = tL_starGiftUnique.owner_address;
                            if (cicVar != null) {
                                if (TextUtils.isEmpty(str5)) {
                                    neeVar3 = neeVar4;
                                    b3 = 0;
                                } else {
                                    final String str6 = tL_starGiftUnique.owner_address;
                                    neeVar3 = neeVar4;
                                    b3 = 0;
                                    V0(neeVar3, ki6.M0(2131750060, null), str6, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: mza
                                        public final /* synthetic */ c3b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b8 = b3;
                                            String str7 = str6;
                                            c3b c3bVar = this.b;
                                            switch (b8) {
                                                case 0:
                                                    nm.g(str7);
                                                    c3bVar.i().Q(R.raw.copy, 36, ki6.M0(2131742646, null)).k(false);
                                                    break;
                                                case 1:
                                                    nm.g(str7);
                                                    c3bVar.i().Q(R.raw.copy, 36, ki6.M0(2131742646, null)).k(false);
                                                    break;
                                                default:
                                                    nm.g(str7);
                                                    c3bVar.i().Q(R.raw.copy, 36, ki6.M0(2131742646, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (n2 != 0) {
                                    b2 = b3;
                                    obj = null;
                                    byte b8 = b;
                                    this.n3 = ((kee) this.c2.p(ki6.M0(2131750061, null), this.a, n2, new nza(this, n2, b3)).getChildAt(b8)).getChildAt(b2);
                                    b4 = b8;
                                    cls = rpc.class;
                                } else {
                                    b2 = b3;
                                    obj = null;
                                    b4 = b;
                                    cls = rpc.class;
                                }
                                neeVar = neeVar3;
                                r12 = b4;
                                r15 = obj;
                            } else {
                                final byte b9 = b;
                                b2 = 0;
                                r15 = 0;
                                r15 = 0;
                                if (TextUtils.isEmpty(str5)) {
                                    nee neeVar5 = neeVar4;
                                    if (n == 0) {
                                        neeVar2 = neeVar5;
                                        if (tL_starGiftUnique.owner_name != null) {
                                            neeVar5.g(ki6.M0(2131749963, null), tL_starGiftUnique.owner_name, null, null);
                                            neeVar2 = neeVar5;
                                        }
                                    } else {
                                        cls = rpc.class;
                                        byte b10 = b9;
                                        this.n3 = ((kee) this.c2.p(ki6.M0(2131749963, null), this.a, n, new nza(this, n, b9)).getChildAt(b10 == true ? 1 : 0)).getChildAt(0);
                                        neeVar = neeVar5;
                                        r12 = b10;
                                    }
                                } else {
                                    final String str7 = tL_starGiftUnique.owner_address;
                                    neeVar2 = neeVar4;
                                    V0(neeVar4, ki6.M0(2131749963, null), str7, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: mza
                                        public final /* synthetic */ c3b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b82 = b9;
                                            String str72 = str7;
                                            c3b c3bVar = this.b;
                                            switch (b82) {
                                                case 0:
                                                    nm.g(str72);
                                                    c3bVar.i().Q(R.raw.copy, 36, ki6.M0(2131742646, null)).k(false);
                                                    break;
                                                case 1:
                                                    nm.g(str72);
                                                    c3bVar.i().Q(R.raw.copy, 36, ki6.M0(2131742646, null)).k(false);
                                                    break;
                                                default:
                                                    nm.g(str72);
                                                    c3bVar.i().Q(R.raw.copy, 36, ki6.M0(2131742646, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                r12 = b9;
                                cls = rpc.class;
                                neeVar = neeVar2;
                            }
                        }
                        W0(o5b.i(tL_starGiftUnique.attributes, tpc.class));
                        W0(o5b.i(tL_starGiftUnique.attributes, xpc.class));
                        W0(o5b.i(tL_starGiftUnique.attributes, cls));
                        String str8 = "+";
                        if (!z) {
                            if (this.E2 == null) {
                                neeVar.g(ki6.M0(2131749931, r15), ki6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(ki6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r15, r15);
                            } else if (this.J2) {
                                neeVar.g(ki6.M0(2131749931, r15), ki6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(ki6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r15, r15);
                            } else {
                                TextView textView = (TextView) ((kee) neeVar.g(ki6.M0(2131749931, r15), "", r15, r15).getChildAt(r12)).getChildAt(b2);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                th6 th6Var = new th6(textView, nm.M(90.0f), b2, this.K0);
                                int i4 = aje.A6;
                                th6Var.a(aje.q1(0.21f, aje.u0(i4, this.K0)), aje.q1(0.08f, aje.u0(i4, this.K0)));
                                spannableStringBuilder3.setSpan(th6Var, 0, r12, 33);
                                textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                if (!this.I2 && !this.J2 && (xa7Var = this.E2) != null) {
                                    this.I2 = r12;
                                    int j1 = xa7Var.j1();
                                    bzd bzdVar = new bzd();
                                    bzdVar.id.add(gj7.l1(j1));
                                    ConnectionsManager.getInstance(this.a).sendRequest(bzdVar, new i32(this, j1, (byte) 5));
                                }
                            }
                            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                                ck0.h();
                                String f2 = ck0.f(tL_starGiftUnique.value_currency, ck0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r12);
                                String e = ck0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency);
                                if (TLObject.hasFlag(tL_starGiftUnique.flags, TLObject.FLAG_22)) {
                                    long j = tL_starGiftUnique.value_week_ago_usd_amount;
                                    if (j > 0) {
                                        cls2 = cls;
                                        long round = Math.round(((tL_starGiftUnique.value_usd_amount - j) * 100.0d) / j);
                                        if (round == 0) {
                                            str = "+";
                                            str2 = null;
                                            String M0 = ki6.M0(2131749251, null);
                                            String str9 = str2;
                                            if (str2 == null) {
                                                str9 = h50.i("~", f2);
                                            }
                                            this.c2.f(M0, str9, ki6.M0(2131749250, null), new xna((byte) 10, (Object) this, (Object) tL_starGiftUnique, e), null);
                                            vpcVar = (vpc) o5b.i(tL_starGiftUnique.attributes, vpc.class);
                                            if (vpcVar == null) {
                                                if ((vpcVar.flags & 1) != 0) {
                                                    long n3 = fj3.n(vpcVar.sender_id);
                                                    f = 14.0f;
                                                    spannableString = new SpannableString(fj3.k(b6f.w0, n3));
                                                    spannableString.setSpan(new g1b(this, n3), 0, spannableString.length(), 33);
                                                } else {
                                                    f = 14.0f;
                                                    spannableString = null;
                                                }
                                                long n4 = fj3.n(vpcVar.recipient_id);
                                                SpannableString spannableString2 = new SpannableString(fj3.k(b6f.w0, n4));
                                                spannableString2.setSpan(new h1b(this, n4), 0, spannableString2.length(), 33);
                                                if (vpcVar.message != null) {
                                                    TextPaint textPaint2 = new TextPaint(1);
                                                    textPaint2.setTextSize(nm.M(f));
                                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(vpcVar.message.text);
                                                    xa7.b(spannableStringBuilder4, vpcVar.message.entities, false, false, false, false, 0);
                                                    spannable2 = xa7.P5(nz3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), false, null, 0), vpcVar.message.entities, textPaint2.getFontMetricsInt(), false);
                                                } else {
                                                    spannable2 = null;
                                                }
                                                String replaceAll = ki6.D0().B0().format(vpcVar.date * 1000).replaceAll("\\.", "/");
                                                if (vpcVar.sender_id != vpcVar.recipient_id) {
                                                    if (spannableString == null) {
                                                        V = spannable2 == null ? ki6.V(null, null, 2131750264, spannableString2, replaceAll) : ki6.V(null, null, 2131750263, spannableString2, replaceAll, spannable2);
                                                    } else if (spannable2 == null) {
                                                        V2 = ki6.V(null, null, 2131750266, spannableString, spannableString2, replaceAll);
                                                        V = V2;
                                                    } else {
                                                        V = ki6.V(null, null, 2131750265, spannableString, spannableString2, replaceAll, spannable2);
                                                    }
                                                    if (F1(this.a, fj3.n(tL_starGiftUnique.owner_id))) {
                                                    }
                                                    lee b11 = neeVar.b(V);
                                                    b11.setFilled(true);
                                                    vxa vxaVar = (vxa) b11.getChildAt(0);
                                                    vxaVar.setTextSize(1, 12.0f);
                                                    vxaVar.setGravity(17);
                                                } else if (spannable2 == null) {
                                                    V = ki6.V(null, null, 2131750262, spannableString, replaceAll);
                                                    if (F1(this.a, fj3.n(tL_starGiftUnique.owner_id))) {
                                                        dmc dmcVar = this.C2;
                                                        if (dmcVar == null || dmcVar.drop_original_details_stars < 0) {
                                                            xa7 xa7Var2 = this.E2;
                                                            if (xa7Var2 != null && (message = xa7Var2.k) != null) {
                                                                ibc ibcVar = message.action;
                                                                if (ibcVar instanceof gec) {
                                                                }
                                                            }
                                                        }
                                                        LinearLayout linearLayout = new LinearLayout(getContext());
                                                        linearLayout.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
                                                        linearLayout.setOrientation(0);
                                                        vxa vxaVar2 = new vxa(getContext());
                                                        cke.X(vxaVar2, aje.A6, this.K0);
                                                        cke.G(vxaVar2, aje.Rc, this.K0);
                                                        vxaVar2.setTextSize(1, 12.0f);
                                                        vxaVar2.setGravity(3);
                                                        vxaVar2.setText(V);
                                                        linearLayout.addView(vxaVar2, nqh.p(-1, -2, 1.0f, 19));
                                                        ImageView imageView = new ImageView(getContext());
                                                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                                                        int i5 = aje.xi;
                                                        wu9 W = aje.W(aje.q1(0.1f, aje.u0(i5, this.K0)), 6, 6);
                                                        yje K = cke.K(0.1f, i5);
                                                        wie wieVar = this.K0;
                                                        imageView.setBackground(W);
                                                        cke.j(imageView, W, null, K, wieVar);
                                                        imageView.setImageResource(R.drawable.menu_delete_old);
                                                        cke.s(imageView, i5, this.K0, PorterDuff.Mode.SRC_IN);
                                                        cxh.a(imageView);
                                                        imageView.setOnClickListener(new zx8(this, V, (byte) 20));
                                                        linearLayout.addView(imageView, nqh.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                                        TableRow tableRow = new TableRow(getContext());
                                                        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                                        layoutParams.span = 2;
                                                        tableRow.addView(new lee(neeVar, linearLayout, true), layoutParams);
                                                        neeVar.addView(tableRow);
                                                    }
                                                    lee b112 = neeVar.b(V);
                                                    b112.setFilled(true);
                                                    vxa vxaVar3 = (vxa) b112.getChildAt(0);
                                                    vxaVar3.setTextSize(1, 12.0f);
                                                    vxaVar3.setGravity(17);
                                                } else {
                                                    V2 = ki6.V(null, null, 2131750261, spannableString, replaceAll, spannable2);
                                                    V = V2;
                                                    if (F1(this.a, fj3.n(tL_starGiftUnique.owner_id))) {
                                                    }
                                                    lee b1122 = neeVar.b(V);
                                                    b1122.setFilled(true);
                                                    vxa vxaVar32 = (vxa) b1122.getChildAt(0);
                                                    vxaVar32.setTextSize(1, 12.0f);
                                                    vxaVar32.setGravity(17);
                                                }
                                            } else {
                                                f = 14.0f;
                                            }
                                            if (this.j3 == null) {
                                                this.n3 = null;
                                                nee neeVar6 = this.c2;
                                                neeVar6.removeAllViews();
                                                e28 c = e28.c(this.j3);
                                                int i6 = c != null ? 0 : 8;
                                                LinearLayout linearLayout2 = this.k3;
                                                linearLayout2.setVisibility(i6);
                                                if (c != null) {
                                                    long j2 = c.e;
                                                    int i7 = c.j;
                                                    byte b12 = c.a;
                                                    long j3 = c.g;
                                                    long j4 = c.f;
                                                    long abs = Math.abs(j2);
                                                    cls5 = cls2;
                                                    SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                                                    if (abs != 0) {
                                                        if (j2 <= 0) {
                                                            str = "–";
                                                        }
                                                        String str10 = str;
                                                        y2bVar2 = y2bVar4;
                                                        w.insert(0, (CharSequence) str10);
                                                    } else {
                                                        y2bVar2 = y2bVar4;
                                                    }
                                                    cls4 = xpc.class;
                                                    cls3 = tpc.class;
                                                    w.setSpan(new ForegroundColorSpan(aje.u0(j2 > 0 ? aje.dk : aje.A6, this.K0)), 0, w.length(), 33);
                                                    linearLayout2.setVisibility((abs == 0 || (b12 == 9 || b12 == 4)) ? 8 : 0);
                                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c.r("GramCapital", w, 2131749178));
                                                    int indexOf = TextUtils.indexOf(spannableStringBuilder5, w);
                                                    int length2 = w.length() + indexOf;
                                                    if (indexOf > 0) {
                                                        i = 33;
                                                        spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                                                    } else {
                                                        i = 33;
                                                    }
                                                    if (indexOf >= 0 && length2 < spannableStringBuilder5.length()) {
                                                        spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), length2, spannableStringBuilder5.length(), i);
                                                    }
                                                    this.l3.setText(spannableStringBuilder5);
                                                    this.m3.setText(c.F(this.a).s(abs, false));
                                                    boolean z9 = b12 == 0 || b12 == 1 || b12 == 2;
                                                    if (b12 == 0 && j4 > 0 && j3 > 0) {
                                                        neeVar6.g(ki6.M0(2131749394, null), d28.l(j4), null, null);
                                                    } else if (z9 && j4 > 0) {
                                                        neeVar6.g(ki6.M0(2131749396, null), d28.l(j4), null, null);
                                                    }
                                                    if (z9 && j3 > 0) {
                                                        CharSequence l = d28.l(j3);
                                                        if (j4 > 0) {
                                                            double d = (j3 * 100.0d) / j4;
                                                            SpannableString spannableString3 = new SpannableString(ss6.o("(", h50.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                                            spannableString3.setSpan(new at4(aje.t6, this.K0), 0, spannableString3.length(), 33);
                                                            l = TextUtils.concat(l, " ", spannableString3);
                                                        }
                                                        neeVar6.g(ki6.M0(2131749436, null), l, null, null);
                                                    }
                                                    long j5 = this.j3.fee;
                                                    if (j5 != 0) {
                                                        long abs2 = Math.abs(j5);
                                                        StringBuilder sb2 = new StringBuilder("⭐️ ");
                                                        BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                                        sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                                        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(s7b.j1(true, sb2.toString(), 0.8f, null));
                                                        CharSequence s = c.F(this.a).s(abs2, true);
                                                        if (!TextUtils.isEmpty(s)) {
                                                            int length3 = spannableStringBuilder6.length();
                                                            spannableStringBuilder6.append((CharSequence) " ~").append(s);
                                                            spannableStringBuilder6.setSpan(new at4(aje.t6, this.K0), length3, spannableStringBuilder6.length(), 33);
                                                        }
                                                        neeVar6.g(ki6.M0(2131749399, null), spannableStringBuilder6, null, null);
                                                    }
                                                    boolean z10 = b12 == 9;
                                                    if ((b12 == 3 || z10) && j4 > 0) {
                                                        r112 = 0;
                                                        neeVar6.g(ki6.M0(z10 ? 2131749398 : 2131749396, null), d28.l(j4), null, null);
                                                    } else {
                                                        r112 = 0;
                                                    }
                                                    if (z10 && c.i > 0) {
                                                        neeVar6.g(ki6.M0(2131749397, r112), d28.m(c.i), r112, r112);
                                                    }
                                                    if (b12 == 5 && i7 > 0) {
                                                        neeVar6.g(ki6.M0(2131749400, r112), n1(i7), r112, r112);
                                                    }
                                                    if (b12 == 6 && c.k) {
                                                        neeVar6.g(ki6.M0(2131749402, r112), d28.l(c.h), r112, r112);
                                                    }
                                                    final String str11 = c.l;
                                                    if (str11 != null && (i2 = c.m) != 0) {
                                                        final byte b13 = 2;
                                                        V0(neeVar6, ki6.M0(i2, r112), str11, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: mza
                                                            public final /* synthetic */ c3b b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view) {
                                                                byte b82 = b13;
                                                                String str72 = str11;
                                                                c3b c3bVar = this.b;
                                                                switch (b82) {
                                                                    case 0:
                                                                        nm.g(str72);
                                                                        c3bVar.i().Q(R.raw.copy, 36, ki6.M0(2131742646, null)).k(false);
                                                                        break;
                                                                    case 1:
                                                                        nm.g(str72);
                                                                        c3bVar.i().Q(R.raw.copy, 36, ki6.M0(2131742646, null)).k(false);
                                                                        break;
                                                                    default:
                                                                        nm.g(str72);
                                                                        c3bVar.i().Q(R.raw.copy, 36, ki6.M0(2131742646, null)).k(false);
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                    }
                                                    if (this.j3.date != 0) {
                                                        neeVar6.g(ki6.M0(2131742587, null), n1(this.j3.date), null, null);
                                                    }
                                                } else {
                                                    y2bVar2 = y2bVar4;
                                                    cls3 = tpc.class;
                                                    cls4 = xpc.class;
                                                    cls5 = cls2;
                                                    long e2 = b6f.h(this.a).e();
                                                    this.c2.o(ki6.M0(this.j3.incoming ? 2131742437 : 2131742462, null), this.a, e2, new nza(this, e2, (byte) 3));
                                                    long abs3 = Math.abs(this.j3.fee);
                                                    if (abs3 > 0) {
                                                        TextView textView2 = new TextView(getContext());
                                                        textView2.setGravity(16);
                                                        textView2.setIncludeFontPadding(false);
                                                        textView2.setTextSize(1, f);
                                                        cke.X(textView2, aje.A6, this.K0);
                                                        textView2.setText(cof.x0(this.a, abs3, this.K0));
                                                        r11 = 0;
                                                        neeVar6.d(textView2, ki6.M0(2131742563, null));
                                                    } else {
                                                        r11 = 0;
                                                    }
                                                    if (this.j3.date != 0) {
                                                        neeVar6.g(ki6.M0(2131742587, r11), ki6.Q(this.j3.date), r11, r11);
                                                    }
                                                }
                                            } else {
                                                y2bVar2 = y2bVar4;
                                                cls3 = tpc.class;
                                                cls4 = xpc.class;
                                                cls5 = cls2;
                                            }
                                            o2bVar = this.M2;
                                            v61 v61Var = this.e2;
                                            if (o2bVar != null || !o2bVar.o) {
                                                if (this.j3 == null) {
                                                    v61Var.setFilled(true);
                                                    v61Var.i(ki6.M0(2131747396, null), !this.f3, true);
                                                    v61Var.g(null, !this.f3);
                                                    v61Var.setOnClickListener(new hza(this, (byte) 2));
                                                } else {
                                                    if (!H1(tL_starGiftUnique) || !f1()) {
                                                        tL_starGiftUnique2 = tL_starGiftUnique;
                                                        if (F1(this.a, fj3.n(tL_starGiftUnique2.owner_id)) || tL_starGiftUnique2.resell_amount == null || D1(this.a, tL_starGiftUnique2)) {
                                                            if (this.P2) {
                                                                if (!e1()) {
                                                                    HashMap hashMap = l18.a;
                                                                    if (TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                                                        if (tL_starGiftUnique2.offer_min_stars > 0) {
                                                                        }
                                                                    }
                                                                }
                                                                v61Var.setFilled(true);
                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder("$ ");
                                                                spannableStringBuilder7.setSpan(new so2(R.drawable.settings_dollar_circle, 0), 0, 1, 33);
                                                                spannableStringBuilder7.append((CharSequence) ki6.M0(2131749535, null));
                                                                v61Var.i(spannableStringBuilder7, !this.f3, true);
                                                                v61Var.g(null, !this.f3);
                                                                v61Var.setOnClickListener(new hza(this, (byte) 5));
                                                            }
                                                            if (!this.o2 || this.T1 == null || this.D2 == null || v1() < 0 || this.D2.b(v1()) < 0) {
                                                                v61Var.setFilled(true);
                                                                v61Var.i(ki6.M0(2131747396, null), !this.f3, true);
                                                                v61Var.g(null, !this.f3);
                                                                v61Var.setOnClickListener(new hza(this, (byte) 6));
                                                            } else {
                                                                v61Var.setFilled(false);
                                                                int b14 = this.D2.b(v1());
                                                                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                                spannableStringBuilder8.append((CharSequence) ki6.M0(2131749721, null));
                                                                Object obj2 = this.D2.get(b14);
                                                                if (!(obj2 instanceof dmc) || (starGift = ((dmc) obj2).gift) == null || (document = starGift.getDocument()) == null) {
                                                                    z2 = true;
                                                                } else {
                                                                    spannableStringBuilder8.append((CharSequence) " e");
                                                                    z2 = true;
                                                                    spannableStringBuilder8.setSpan(new nn(document, v61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                                }
                                                                v61Var.i(spannableStringBuilder8, this.f3 ^ z2, z2);
                                                                v61Var.g(null, this.f3 ^ z2);
                                                                v61Var.setOnClickListener(new kza(this, b14, (byte) 0));
                                                            }
                                                        } else {
                                                            v61Var.setFilled(true);
                                                            p2(tL_starGiftUnique);
                                                            v61Var.setOnClickListener(new hza(this, (byte) 4));
                                                        }
                                                        this.n1.setTitle(this.U2);
                                                        o2bVar2 = this.M2;
                                                        if (o2bVar2 != null) {
                                                            boolean z11 = this.N2;
                                                            lza lzaVar = new lza(this, (byte) 0);
                                                            lza lzaVar2 = new lza(this, (byte) 1);
                                                            ArrayList arrayList = o2bVar2.f;
                                                            y2b y2bVar5 = o2bVar2.a;
                                                            TL_stars.TL_starGiftUnique tL_starGiftUnique4 = o2bVar2.l;
                                                            if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                                                z3 = o2bVar2.o;
                                                            } else if (z11) {
                                                                cg0 upgradeImageView = y2bVar5.getUpgradeImageView();
                                                                r2b r2bVar = y2bVar5.c;
                                                                tpc upgradeImageViewAttribute = y2bVar5.getUpgradeImageViewAttribute();
                                                                xpc upgradePatternAttribute = y2bVar5.getUpgradePatternAttribute();
                                                                rpc upgradeBackdropAttribute = y2bVar5.getUpgradeBackdropAttribute();
                                                                tpc tpcVar2 = (tpc) o5b.i(tL_starGiftUnique2.attributes, cls3);
                                                                xpc xpcVar = (xpc) o5b.i(tL_starGiftUnique2.attributes, cls4);
                                                                rpc rpcVar2 = (rpc) o5b.i(tL_starGiftUnique2.attributes, cls5);
                                                                o2bVar2.o = true;
                                                                o2bVar2.l = tL_starGiftUnique2;
                                                                o2bVar2.r = lzaVar;
                                                                o2bVar2.s = lzaVar2;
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
                                                                m2b m2bVar = new m2b(r2bVar, tpcVar2);
                                                                if (r2bVar.isAttachedToWindow() && m2bVar.c) {
                                                                    m2bVar.d.H();
                                                                }
                                                                o2bVar2.h = new k2b(new i2b(o2bVar2, (byte) 0), o2bVar2.e, new m2b(upgradeImageView, upgradeImageViewAttribute), m2bVar, 0.9f, o2bVar2.t > 0.5f ? 3 : 2);
                                                                k2b k2bVar2 = o2bVar2.i;
                                                                if (k2bVar2 != null) {
                                                                    k2bVar2.a();
                                                                }
                                                                o2bVar2.i = new k2b(new i2b(o2bVar2, (byte) 0), o2bVar2.g, new n2b(upgradePatternAttribute), new n2b(xpcVar), 1.0f, o2bVar2.t > 0.5f ? 2 : 1);
                                                                k2b k2bVar3 = o2bVar2.j;
                                                                if (k2bVar3 != null) {
                                                                    k2bVar3.a();
                                                                }
                                                                o2bVar2.j = new k2b(new i2b(o2bVar2, (byte) 0), arrayList, new l2b(upgradeBackdropAttribute), new l2b(rpcVar2), 0.5f, o2bVar2.t > 0.5f ? 2 : 1);
                                                                k2b k2bVar4 = o2bVar2.k;
                                                                if (k2bVar4 != null) {
                                                                    k2bVar4.a();
                                                                }
                                                                o2bVar2.k = new k2b(new i2b(o2bVar2, (byte) 0), arrayList, new l2b(upgradeBackdropAttribute), new l2b(rpcVar2), 1.25f, o2bVar2.t > 0.5f ? 2 : 1);
                                                                o2bVar2.b();
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            if (z3) {
                                                                y2b y2bVar6 = y2bVar2;
                                                                y2bVar6.b.setAlpha(0.0f);
                                                                y2bVar6.c.setAlpha(1.0f);
                                                                v61Var.i(ki6.M0(2131749296, null), true, true);
                                                                v61Var.setFilled(true);
                                                                v61Var.setOnClickListener(new hza(this, (byte) 8));
                                                                int length4 = ((c3b) this.S2.d).R2.length - 1;
                                                                kf9 kf9Var = this.m1;
                                                                kf9Var.B0(length4);
                                                                kf9Var.post(new lza(this, (byte) 2));
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    v61Var.setFilled(true);
                                                    v61Var.i(ki6.M0(2131750312, null), !this.f3, true);
                                                    v61Var.g(null, !this.f3);
                                                    v61Var.setOnClickListener(new hza(this, (byte) 3));
                                                }
                                            }
                                            tL_starGiftUnique2 = tL_starGiftUnique;
                                            this.n1.setTitle(this.U2);
                                            o2bVar2 = this.M2;
                                            if (o2bVar2 != null) {
                                            }
                                        } else {
                                            if (round > 0) {
                                                str = "+";
                                            } else {
                                                str = "+";
                                                str8 = "-";
                                            }
                                            SpannableString spannableString4 = new SpannableString(ki6.a0(null, null, 2131749236, str8 + ki6.E(Math.abs(round), ' ') + "%"));
                                            spannableString4.setSpan(new ForegroundColorSpan(aje.u0(round > 0 ? aje.dk : aje.k7, this.K0)), 0, spannableString4.length(), 33);
                                            str2 = spannableString4;
                                            String M02 = ki6.M0(2131749251, null);
                                            String str92 = str2;
                                            if (str2 == null) {
                                            }
                                            this.c2.f(M02, str92, ki6.M0(2131749250, null), new xna((byte) 10, (Object) this, (Object) tL_starGiftUnique, e), null);
                                            vpcVar = (vpc) o5b.i(tL_starGiftUnique.attributes, vpc.class);
                                            if (vpcVar == null) {
                                            }
                                            if (this.j3 == null) {
                                            }
                                            o2bVar = this.M2;
                                            v61 v61Var2 = this.e2;
                                            if (o2bVar != null) {
                                            }
                                            if (this.j3 == null) {
                                            }
                                            tL_starGiftUnique2 = tL_starGiftUnique;
                                            this.n1.setTitle(this.U2);
                                            o2bVar2 = this.M2;
                                            if (o2bVar2 != null) {
                                            }
                                        }
                                    }
                                }
                                str = "+";
                                cls2 = cls;
                                str2 = null;
                                String M022 = ki6.M0(2131749251, null);
                                String str922 = str2;
                                if (str2 == null) {
                                }
                                this.c2.f(M022, str922, ki6.M0(2131749250, null), new xna((byte) 10, (Object) this, (Object) tL_starGiftUnique, e), null);
                                vpcVar = (vpc) o5b.i(tL_starGiftUnique.attributes, vpc.class);
                                if (vpcVar == null) {
                                }
                                if (this.j3 == null) {
                                }
                                o2bVar = this.M2;
                                v61 v61Var22 = this.e2;
                                if (o2bVar != null) {
                                }
                                if (this.j3 == null) {
                                }
                                tL_starGiftUnique2 = tL_starGiftUnique;
                                this.n1.setTitle(this.U2);
                                o2bVar2 = this.M2;
                                if (o2bVar2 != null) {
                                }
                            }
                        }
                        str = "+";
                        cls2 = cls;
                        vpcVar = (vpc) o5b.i(tL_starGiftUnique.attributes, vpc.class);
                        if (vpcVar == null) {
                        }
                        if (this.j3 == null) {
                        }
                        o2bVar = this.M2;
                        v61 v61Var222 = this.e2;
                        if (o2bVar != null) {
                        }
                        if (this.j3 == null) {
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.n1.setTitle(this.U2);
                        o2bVar2 = this.M2;
                        if (o2bVar2 != null) {
                        }
                    } else {
                        charSequence2 = tpcVar.name;
                    }
                }
                charSequence = charSequence2;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                y2b y2bVar42 = y2bVar;
                y2bVar42.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.n3 = null;
                nee neeVar42 = this.c2;
                neeVar42.removeAllViews();
                if (z) {
                }
                W0(o5b.i(tL_starGiftUnique.attributes, tpc.class));
                W0(o5b.i(tL_starGiftUnique.attributes, xpc.class));
                W0(o5b.i(tL_starGiftUnique.attributes, cls));
                String str82 = "+";
                if (!z) {
                }
                str = "+";
                cls2 = cls;
                vpcVar = (vpc) o5b.i(tL_starGiftUnique.attributes, vpc.class);
                if (vpcVar == null) {
                }
                if (this.j3 == null) {
                }
                o2bVar = this.M2;
                v61 v61Var2222 = this.e2;
                if (o2bVar != null) {
                }
                if (this.j3 == null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.n1.setTitle(this.U2);
                o2bVar2 = this.M2;
                if (o2bVar2 != null) {
                }
            }
        } else {
            charSequence = e28.c(this.j3).e();
        }
        b = 1;
        if (tL_textWithEntities != null) {
        }
        spannable = null;
        y2b y2bVar422 = y2bVar;
        y2bVar422.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
        this.n3 = null;
        nee neeVar422 = this.c2;
        neeVar422.removeAllViews();
        if (z) {
        }
        W0(o5b.i(tL_starGiftUnique.attributes, tpc.class));
        W0(o5b.i(tL_starGiftUnique.attributes, xpc.class));
        W0(o5b.i(tL_starGiftUnique.attributes, cls));
        String str822 = "+";
        if (!z) {
        }
        str = "+";
        cls2 = cls;
        vpcVar = (vpc) o5b.i(tL_starGiftUnique.attributes, vpc.class);
        if (vpcVar == null) {
        }
        if (this.j3 == null) {
        }
        o2bVar = this.M2;
        v61 v61Var22222 = this.e2;
        if (o2bVar != null) {
        }
        if (this.j3 == null) {
        }
        tL_starGiftUnique2 = tL_starGiftUnique;
        this.n1.setTitle(this.U2);
        o2bVar2 = this.M2;
        if (o2bVar2 != null) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.a).b(this, yv7.M3);
        yv7.f(this.a).b(this, yv7.i4);
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        y2b y2bVar;
        b2b b2bVar;
        if (this.c3.c(4) && (y2bVar = this.Z1) != null && (b2bVar = y2bVar.Q) != null) {
            if (b2bVar.m0) {
                return;
            }
            if (b2bVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.x2 || this.c3.b <= 0 || this.e2.U || this.r3) {
            super.onBackPressed();
            return;
        }
        xa7 xa7Var = this.E2;
        if (xa7Var != null) {
            l2(xa7Var, null);
        } else {
            dmc dmcVar = this.C2;
            if (dmcVar != null) {
                m2(dmcVar, this.D2);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
                if (tL_starGiftUnique != null) {
                    n2(this.F2, tL_starGiftUnique, this.D2);
                }
            }
        }
        D2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.a).n(this, yv7.M3);
        yv7.f(this.a).n(this, yv7.i4);
    }

    public final long p1() {
        cic cicVar;
        xa7 xa7Var = this.E2;
        if (xa7Var == null) {
            dmc dmcVar = this.C2;
            if (dmcVar != null) {
                TL_stars.StarGift starGift = dmcVar.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? fj3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.R1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return fj3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = xa7Var.k;
        if (message == null) {
            return 0L;
        }
        ibc ibcVar = message.action;
        if (ibcVar instanceof cec) {
            cic cicVar2 = ((cec) ibcVar).peer;
            return cicVar2 != null ? fj3.n(cicVar2) : xa7Var.b4() ? xa7.E0(this.E2.k) : b6f.h(this.a).e();
        }
        if (!(ibcVar instanceof gec)) {
            return 0L;
        }
        gec gecVar = (gec) ibcVar;
        TL_stars.StarGift starGift2 = gecVar.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (cicVar = starGift2.owner_id) != null) {
            return fj3.n(cicVar);
        }
        cic cicVar3 = gecVar.peer;
        if (cicVar3 != null) {
            return fj3.n(cicVar3);
        }
        return 0L;
    }

    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        uk resellAmount = tL_starGiftUnique.getResellAmount(vk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        vk vkVar = vk.b;
        v61 v61Var = this.e2;
        if (z) {
            v61Var.i(s7b.B1(s7b.d1(ki6.a0(null, null, 2131745707, tL_starGiftUnique.getResellAmount(vkVar).d()), true), true), !this.f3, true);
            v61Var.g(d28.p(tL_starGiftUnique) ? null : s7b.b1(ki6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.f3);
            return;
        }
        v61Var.i(s7b.b1(ki6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.f3, true);
        uk resellAmount2 = tL_starGiftUnique.getResellAmount(vkVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && d28.g(this.a, tL_starGiftUnique, z1())) {
            r4 = s7b.B1(s7b.d1(ki6.a0(null, null, 2131745708, resellAmount2.d()), true), true);
        }
        v61Var.g(r4, !this.f3);
    }

    public final TL_stars.StarGift q1() {
        xa7 xa7Var = this.E2;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if (message == null) {
                return null;
            }
            ibc ibcVar = message.action;
            if (ibcVar instanceof cec) {
                return ((cec) ibcVar).gift;
            }
            if (ibcVar instanceof gec) {
                return ((gec) ibcVar).gift;
            }
        } else {
            dmc dmcVar = this.C2;
            if (dmcVar != null) {
                return dmcVar.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void q2() {
        y2b y2bVar = this.Z1;
        y2bVar.S = true;
        l1b l1bVar = this.a2;
        l1bVar.setPadding(l1bVar.getPaddingLeft(), nm.M(18.0f), l1bVar.getPaddingRight(), l1bVar.getPaddingBottom());
        nee neeVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) neeVar.getLayoutParams();
        marginLayoutParams.bottomMargin = nm.M(9.33f);
        neeVar.setLayoutParams(marginLayoutParams);
        y2bVar.d[0].setOnClickListener(new v0b(this, (byte) 5));
        kd6 kd6Var = y2bVar.H[0];
        if (kd6Var != null) {
            kd6Var.setTypeface(Typeface.DEFAULT);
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
        return ss6.m(r3.num, ',', sb);
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            tic ticVar = new tic();
            ticVar.user_id = b6f.h(this.a).e();
            tL_starGiftUnique.host_id = ticVar;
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
            g5b g5bVar = this.D2;
            Object obj = (g5bVar == null || i < 0 || i >= g5bVar.e()) ? null : this.D2.get(i);
            if (obj != null) {
                if ((z ? this.X1 : this.W1) != null) {
                    if (obj instanceof dmc) {
                        if (l1((z ? this.X1 : this.W1).C2, (dmc) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (m1((z ? this.X1 : this.W1).G2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                j45 j45Var = new j45(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    j45Var.q2();
                }
                mk9 mk9Var = this.Q2;
                if (mk9Var != null) {
                    j45Var.Q2 = mk9Var;
                }
                if (this.g2) {
                    j45Var.g2 = true;
                }
                if (obj instanceof dmc) {
                    j45Var.m2((dmc) obj, this.D2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    j45Var.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.D2);
                }
                nm.F2(j45Var.b);
                if (z) {
                    this.X1 = j45Var;
                } else {
                    this.W1 = j45Var;
                }
            }
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        xa7 xa7Var;
        TLRPC.Message message;
        String str;
        if (gj7.w1(this.a).B2()) {
            jog.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.g3;
        if (nftitem != null && (str = this.F2) != null && this.G2 != null) {
            p6e p6eVar = new p6e();
            p6eVar.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(p6eVar, new zv8(this, nftitem, str, (byte) 18));
        }
        if (this.F2 != null && this.G2 == null) {
            ze zeVar = new ze(3, null, getContext());
            zeVar.r(500L);
            p6e p6eVar2 = new p6e();
            p6eVar2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(p6eVar2, new ata(this, zeVar, (byte) 1));
        } else if (this.C2 == null && (xa7Var = this.E2) != null && (message = xa7Var.k) != null) {
            ibc ibcVar = message.action;
            if (ibcVar instanceof cec) {
                cec cecVar = (cec) ibcVar;
                if (cecVar.upgraded) {
                    if (cecVar.upgrade_msg_id != 0) {
                        ze zeVar2 = new ze(3, null, getContext());
                        zeVar2.r(500L);
                        bzd bzdVar = new bzd();
                        bzdVar.id.add(gj7.l1(cecVar.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(bzdVar, new zv8(this, cecVar, zeVar2, (byte) 17));
                        return;
                    }
                    if (t1() != null) {
                        ze zeVar3 = new ze(3, null, getContext());
                        zeVar3.r(500L);
                        o5b.v(this.a, false).J(t1(), new jl9(this, zeVar3, (byte) 14));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final f7c t1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.R1;
        if (j < 0) {
            g7c g7cVar = new g7c();
            g7cVar.peer = gj7.w1(this.a).n1(j);
            xa7 xa7Var = this.E2;
            if (xa7Var == null || (message3 = xa7Var.k) == null) {
                dmc dmcVar = this.C2;
                if (dmcVar != null) {
                    if ((dmcVar.flags & 2048) == 0) {
                        return null;
                    }
                    g7cVar.saved_id = dmcVar.saved_id;
                    return g7cVar;
                }
                if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
                    return g7cVar;
                }
                h7c h7cVar = new h7c();
                h7cVar.slug = this.F2;
                return h7cVar;
            }
            ibc ibcVar = message3.action;
            if (ibcVar instanceof cec) {
                cec cecVar = (cec) ibcVar;
                if ((cecVar.flags & TLObject.FLAG_12) == 0) {
                    return null;
                }
                g7cVar.saved_id = cecVar.saved_id;
                return g7cVar;
            }
            if (!(ibcVar instanceof gec)) {
                return null;
            }
            gec gecVar = (gec) ibcVar;
            if ((gecVar.flags & 128) == 0) {
                return null;
            }
            g7cVar.saved_id = gecVar.saved_id;
            return g7cVar;
        }
        xa7 xa7Var2 = this.E2;
        if (xa7Var2 != null && (message2 = xa7Var2.k) != null) {
            ibc ibcVar2 = message2.action;
            if ((ibcVar2 instanceof cec) && (ibcVar2.flags & TLObject.FLAG_12) != 0) {
                cec cecVar2 = (cec) ibcVar2;
                g7c g7cVar2 = new g7c();
                gj7 w1 = gj7.w1(this.a);
                cic cicVar = cecVar2.peer;
                g7cVar2.peer = w1.n1(cicVar != null ? fj3.n(cicVar) : xa7.E0(this.E2.k));
                g7cVar2.saved_id = cecVar2.saved_id;
                return g7cVar2;
            }
        }
        if (xa7Var2 != null && (message = xa7Var2.k) != null) {
            ibc ibcVar3 = message.action;
            if ((ibcVar3 instanceof gec) && (ibcVar3.flags & 128) != 0) {
                gec gecVar2 = (gec) ibcVar3;
                g7c g7cVar3 = new g7c();
                gj7 w12 = gj7.w1(this.a);
                cic cicVar2 = gecVar2.peer;
                g7cVar3.peer = w12.n1(cicVar2 != null ? fj3.n(cicVar2) : xa7.E0(this.E2.k));
                g7cVar3.saved_id = gecVar2.saved_id;
                return g7cVar3;
            }
        }
        i7c i7cVar = new i7c();
        xa7 xa7Var3 = this.E2;
        if (xa7Var3 != null) {
            TLRPC.Message message4 = xa7Var3.k;
            if (message4 != null) {
                ibc ibcVar4 = message4.action;
                if ((ibcVar4 instanceof cec) && (ibcVar4.flags & 32768) != 0) {
                    i7cVar.msg_id = ((cec) ibcVar4).gift_msg_id;
                    return i7cVar;
                }
            }
            i7cVar.msg_id = xa7Var3.j1();
            return i7cVar;
        }
        dmc dmcVar2 = this.C2;
        if (dmcVar2 != null) {
            i7cVar.msg_id = dmcVar2.msg_id;
            return i7cVar;
        }
        if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
            return i7cVar;
        }
        h7c h7cVar2 = new h7c();
        h7cVar2.slug = this.F2;
        return h7cVar2;
    }

    public final void t2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        cic cicVar = A1.owner_id;
        if (cicVar == null) {
            cicVar = A1.host_id;
        }
        long n = fj3.n(cicVar);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(ki6.a0(null, null, 2131749699, ss6.m(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131749701, null));
        if (n == b6f.h(this.a).e() && !b6f.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            so2 so2Var = this.Y2;
            if (so2Var == null) {
                so2Var = new so2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = so2Var;
            }
            spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        v61 v61Var = this.e2;
        v61Var.i(spannableStringBuilder, true, true);
        v61Var.g(null, true);
        v61Var.setOnClickListener(new hza(this, (byte) 14));
        this.Z1.setWearPreview(gj7.w1(this.a).f2(n));
        D2(2, false, null);
        this.x2 = true;
    }

    @Override // dz0
    public final void u0(int i) {
        super.u0(i);
        nm.t3(this, 0, false, null);
    }

    public final String u1() {
        TL_stars.StarGift q1 = q1();
        if (!(q1 instanceof TL_stars.TL_starGiftUnique) || q1.slug == null) {
            return null;
        }
        return gj7.w1(this.a).S2 + "/nft/" + q1.slug;
    }

    public final void u2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new x73(), getContext());
        String M0 = ki6.M0(2131749618, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(ki6.M0(2131749620, null));
        h50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final int v1() {
        int indexOf;
        g5b g5bVar = this.D2;
        if (g5bVar == null) {
            return -1;
        }
        dmc dmcVar = this.C2;
        if (dmcVar != null) {
            indexOf = g5bVar.indexOf(dmcVar);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = g5bVar.indexOf(tL_starGiftUnique);
        }
        if (indexOf >= 0) {
            return indexOf;
        }
        TL_stars.StarGift q1 = q1();
        for (int i = 0; i < this.D2.e(); i++) {
            Object obj = this.D2.get(i);
            if (obj instanceof dmc) {
                dmc dmcVar2 = this.C2;
                if (dmcVar2 != null) {
                    if (l1(dmcVar2, (dmc) obj)) {
                        return i;
                    }
                }
                if (q1 != null) {
                    TL_stars.StarGift starGift = ((dmc) obj).gift;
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
        f7c t1 = t1();
        if (t1 == null || A1 == null) {
            return;
        }
        u4c u4cVar = new u4c();
        u4cVar.stargift = t1;
        q5e q5eVar = new q5e();
        q5eVar.invoice = u4cVar;
        JSONObject u = ny0.u(this.K0, false);
        if (u != null) {
            vxb vxbVar = new vxb();
            q5eVar.theme_params = vxbVar;
            vxbVar.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(q5eVar, new rv0((Object) this, (Object) charSequence, (Object) A1, (Object) u4cVar, (byte) 20));
    }

    public final dmc w1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            g5b g5bVar = this.D2;
            Object obj = (g5bVar == null || i < 0 || i >= g5bVar.e()) ? null : this.D2.get(i);
            if (obj instanceof dmc) {
                return (dmc) obj;
            }
        }
        return null;
    }

    public final void w2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new n35(this.a, fj3.n(A1.owner_id), new lza(this, (byte) 6), this.K0, context, A1).show();
    }

    public final TL_stars.TL_starGiftUnique x1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            g5b g5bVar = this.D2;
            Object obj = (g5bVar == null || i < 0 || i >= g5bVar.e()) ? null : this.D2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void x2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        ym5 ym5Var = this.C3;
        if ((ym5Var != null && ym5Var.c0 && this.D3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof hua)) {
                return;
            } else {
                layout = ((hua) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            s61[] s61VarArr = (s61[]) spanned.getSpans(0, spanned.length(), s61.class);
            if (s61VarArr == null || s61VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(s61VarArr[s61VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof hua)) {
                return;
            }
            hua huaVar = (hua) view;
            primaryHorizontal = (huaVar.getRightDrawableWidth() / 2.0f) + huaVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        o1b o1bVar = this.S1;
        o1bVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        ym5 ym5Var2 = this.C3;
        if (ym5Var2 != null) {
            ym5Var2.f(true);
            this.C3 = null;
        }
        ym5 ym5Var3 = new ym5(getContext(), 3);
        ym5Var3.r(!z);
        ym5Var3.v(charSequence);
        ym5Var3.q(0.0f, (iArr[0] + primaryHorizontal) - (nm.M(16.0f) + this.v0));
        ym5Var3.setTranslationY(((iArr[1] - nm.M(100.0f)) - (view.getHeight() / 2.0f)) + nm.M((z ? 18 : 0) + 4.33f));
        ym5Var3.d = 3000L;
        ym5Var3.setPadding(nm.M(16.0f) + this.v0, 0, nm.M(16.0f) + this.v0, 0);
        ym5Var3.u0 = new ni(ym5Var3, (byte) 8);
        ym5Var3.y();
        o1bVar.addView(ym5Var3, nqh.c(100.0f, -1));
        this.C3 = ym5Var3;
        this.D3 = view;
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new i28(this.a, fj3.n(A1.owner_id), new lza(this, (byte) 3), this.K0, context, A1).show();
    }

    @Override // d01, dz0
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
        return b6f.h(this.a).e();
    }

    public final void z2(int i, Context context, boolean z) {
        LinearLayout j = g59.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = nm.M(64.0f);
        int i2 = aje.xi;
        ShapeDrawable I = aje.I(M, aje.u0(i2, this.K0));
        yje M2 = cke.M(i2);
        wie wieVar = this.K0;
        frameLayout.setBackground(I);
        cke.j(frameLayout, I, M2, null, wieVar);
        j.addView(frameLayout, nqh.t(64, 64, 49, 0, 6, 0, 0));
        sa9 sa9Var = new sa9(context);
        sa9Var.setScaleType(ImageView.ScaleType.CENTER);
        sa9Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(sa9Var, nqh.r(64, 64, 17));
        sa9Var.d();
        TextView b = c0i.b(context, 20.0f, aje.A6, true, null);
        b.setGravity(17);
        b.setText(ki6.M0(z ? 2131749871 : 2131749777, null));
        j.addView(b, nqh.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = c0i.b(context, 14.0f, aje.z6, false, null);
        b2.setGravity(17);
        b2.setText(ki6.a0(null, null, z ? 2131749872 : 2131749778, ki6.c0(Math.max(10, i))));
        j.addView(b2, nqh.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        alertDialog$Builder.o();
    }
}
