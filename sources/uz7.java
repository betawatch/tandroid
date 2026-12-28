// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AlignmentSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uz7 extends o61 {
    public dec g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public t45 k0;
    public final ArrayList l0;
    public ne m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public uz7(qe2 qe2Var, int i, wie wieVar) {
        super(qe2Var, i, wieVar);
        this.i0 = -1;
        this.l0 = new ArrayList();
        this.o0 = new int[]{R.attr.state_enabled, R.attr.state_pressed};
        this.p0 = new float[8];
        this.q0 = new Path();
        this.r0 = new Path();
        this.s0 = new float[8];
        this.t0 = new RectF();
    }

    public static SpannableStringBuilder V(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.K2(str, false, nm.M(6.0f), -nm.M(1.3f), 0.8f, org.telegram.messenger.beta.R.drawable.floating_check));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new vi3(nm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            aw1.p();
            spannableStringBuilder.setSpan(aw1.g(nm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // o61
    public final boolean A() {
        xa7 xa7Var = this.i;
        return xa7Var != null && xa7Var.D == 33;
    }

    @Override // o61
    public final boolean B() {
        xa7 xa7Var;
        dec decVar = this.g0;
        return ((decVar == null || decVar.buyer) && (xa7Var = this.i) != null && xa7Var.D == 33) ? false : true;
    }

    @Override // o61
    public final boolean D() {
        dec decVar = this.g0;
        return decVar != null && this.h0 && l18.l(this.c, decVar.offer_id);
    }

    @Override // o61
    public final boolean E(float f, float f2) {
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == 33 && this.s.contains(f, f2)) {
            return this.M == null || !this.t.contains(f, f2);
        }
        return false;
    }

    @Override // o61
    public final boolean F(xa7 xa7Var) {
        return true;
    }

    @Override // o61
    public final void I(xa7 xa7Var, lm1 lm1Var) {
        if (this.g0 == null) {
            return;
        }
        y92 y92Var = this.a;
        y92Var.playSoundEffect(0);
        e B = lm1Var != null ? lm1Var.B() : LaunchActivity.T();
        if (B != null) {
            final u41 b0 = u41.b0(B);
            if (this.g0.buyer) {
                final Context context = y92Var.getContext();
                int j1 = xa7Var.j1();
                final dec decVar = this.g0;
                HashMap hashMap = l18.a;
                final long j = decVar.offer_id;
                if (l18.b(j)) {
                    s4e s4eVar = new s4e();
                    s4eVar.offer_msg_id = j1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    lc lcVar = new lc((byte) 0);
                    final wie wieVar = this.d;
                    connectionsManager.sendRequestTyped(s4eVar, lcVar, new w7f() { // from class: k18
                        @Override // w7f
                        public final void a(Object obj, Object obj2) {
                            sfd sfdVar = (sfd) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            wie wieVar2 = wieVar;
                            u41 u41Var = b0;
                            if (sfdVar == null || sfdVar.message == null) {
                                l18.g(j2);
                                d28.w(context2, i2, wieVar2, u41Var, tL_error, null);
                                return;
                            }
                            ma5 p = l18.p(context2, wieVar2, u41Var, i2, sfdVar);
                            if (p == null) {
                                l18.g(j2);
                                return;
                            }
                            ez7 ez7Var = new ez7(context2, i2, decVar, sfdVar, p, wieVar2, u41Var);
                            int i3 = c18.y2;
                            boolean[] zArr = new boolean[1];
                            jg7 jg7Var = new jg7(zArr, new Runnable[]{c.F(i2).m(p, new p(zArr, jg7Var, ez7Var, (byte) 24))}, ez7Var, (byte) 27);
                            nm.i3(jg7Var, 5000L);
                        }
                    });
                }
            } else {
                final Context context2 = y92Var.getContext();
                final int j12 = xa7Var.j1();
                final dec decVar2 = this.g0;
                HashMap hashMap2 = l18.a;
                final long j2 = decVar2.offer_id;
                final int i2 = this.c;
                if (l18.k(i2, j2)) {
                    l18.r(b0);
                } else if (l18.b(j2)) {
                    n4e n4eVar = new n4e();
                    n4eVar.offer_msg_id = j12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    lc lcVar2 = new lc((byte) 0);
                    final wie wieVar2 = this.d;
                    connectionsManager2.sendRequestTyped(n4eVar, lcVar2, new w7f() { // from class: j18
                        @Override // w7f
                        public final void a(Object obj, Object obj2) {
                            sfd sfdVar = (sfd) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            wie wieVar3 = wieVar2;
                            int i3 = i2;
                            u41 u41Var = b0;
                            if (sfdVar == null || sfdVar.message == null) {
                                l18.g(j3);
                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                    d28.w(context3, i3, wieVar3, u41Var, tL_error, null);
                                    return;
                                } else {
                                    d28.u(context3, wieVar3, ki6.M0(2131749414, null), null);
                                    return;
                                }
                            }
                            ma5 p = l18.p(context3, wieVar3, u41Var, i3, sfdVar);
                            if (p == null) {
                                l18.g(j3);
                                return;
                            }
                            ufd ufdVar = sfdVar.gasless_message;
                            if (ufdVar != null) {
                                try {
                                    ma5 a = ma5.a(ufdVar);
                                    List list = a.g;
                                    if (list == null) {
                                        list = Collections.singletonList(a);
                                    }
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        } else if (((ma5) it.next()).e != 3) {
                                            a = null;
                                            break;
                                        }
                                    }
                                    p.f = a;
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                            }
                            dec decVar3 = decVar2;
                            TL_stars.StarGift starGift = decVar3.gift;
                            String j4 = starGift != null ? d28.j(starGift) : "";
                            c18 c18Var = new c18(context3, i3, decVar3.gift, wieVar3);
                            c18Var.c1(nm.X2(ki6.a0(null, null, 2131749430, j4, d28.n(decVar3.amount))), ki6.M0(2131749429, null));
                            String M0 = ki6.M0(2131749396, null);
                            SpannableStringBuilder o = d28.o(decVar3.amount);
                            nee neeVar = c18Var.X1;
                            neeVar.g(M0, o, null, null);
                            d28.c(c18Var, decVar3.amount, decVar3.fee_bps, wieVar3);
                            TL_stars.StarGift starGift2 = decVar3.gift;
                            if (starGift2 != null) {
                                d28.b(c18Var, starGift2);
                                if (decVar3.gift.availability_total > 0) {
                                    neeVar.g(ki6.M0(2131750180, null), ki6.H(',', "Gift2QuantityIssued1", decVar3.gift.availability_issued).concat(ki6.H(',', "Gift2QuantityIssued2", decVar3.gift.availability_total)), null, null);
                                }
                            }
                            TL_wallet.walletOnchainGiftActionOfferAccept walletonchaingiftactionofferaccept = new TL_wallet.walletOnchainGiftActionOfferAccept();
                            walletonchaingiftactionofferaccept.offer_address = decVar3.offer_address;
                            walletonchaingiftactionofferaccept.price = decVar3.amount;
                            TL_stars.StarGift starGift3 = decVar3.gift;
                            p.h = walletonchaingiftactionofferaccept;
                            p.i = starGift3;
                            long j5 = decVar3.offer_id;
                            boolean[] zArr = new boolean[1];
                            l18.j(j5, Long.MAX_VALUE);
                            c18Var.setOnDismissListener(new g18(zArr, j5, (byte) 1));
                            c18Var.u2.setVisibility(0);
                            String M02 = ki6.M0(2131749466, null);
                            z01 z01Var = new z01(context3, i3, j12, decVar3, wieVar3, c18Var);
                            v61 v61Var = c18Var.a2;
                            v61Var.i(M02, false, true);
                            v61Var.setOnClickListener(new vy5(c18Var, z01Var, (byte) 16));
                            int i4 = decVar3.expires_at - 10;
                            yt6 yt6Var = new yt6((byte) 7);
                            c18Var.l2 = i4;
                            c18Var.m2 = yt6Var;
                            c18Var.X0();
                            c18Var.Z0(ki6.M0(2131749433, null));
                            c18Var.o2 = 2131749476;
                            c18Var.a1(p);
                            String str = j4;
                            c18Var.Y0(new xd7(zArr, j5, i3, str, (byte) 15), new hv0(str, j5, i3, decVar3), new d18(context3, i3, wieVar3, c18Var, (byte) 0));
                            c18Var.show();
                        }
                    });
                }
            }
        }
        y92Var.invalidate();
    }

    @Override // o61
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        es0 es0Var;
        TLRPC.Message message;
        TLRPC.Message message2;
        long j;
        long j2;
        int i2;
        e eVar;
        TLObject O0;
        wie wieVar;
        int i3;
        SpannableStringBuilder X2;
        boolean z;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return false;
        }
        float f3 = 4.0f;
        float M = nm.M(4.0f) + this.p;
        float M2 = (this.n - nm.M(4.0f)) / 2.0f;
        int action = motionEvent.getAction();
        wie wieVar2 = this.d;
        int i4 = -1;
        y92 y92Var = this.a;
        if (action == 0) {
            this.n0 = -1;
            int i5 = 0;
            while (i5 < arrayList.size()) {
                sq0 sq0Var = (sq0) arrayList.get(i5);
                float M3 = (nm.M(f3) + M2) * i5;
                RectF rectF = nm.P;
                rectF.set(M3, M, M3 + M2, sq0Var.f + M);
                if (rectF.contains(f, f2)) {
                    this.n0 = i5;
                    y92Var.X();
                    if (sq0Var.s == null) {
                        wu9 W = aje.W(aje.u0(aje.Yc, wieVar2), 6, 6);
                        sq0Var.s = W;
                        W.setCallback(y92Var);
                    }
                    sq0Var.s.setHotspot(f, f2);
                    sq0Var.s.setState(this.o0);
                    sq0Var.c(!sq0Var.m);
                    return true;
                }
                i5++;
                f3 = 4.0f;
            }
            return false;
        }
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() != 3 || (i = this.n0) == -1) {
                return false;
            }
            sq0 sq0Var2 = (sq0) arrayList.get(i);
            wu9 wu9Var = sq0Var2.s;
            if (wu9Var != null) {
                wu9Var.setState(StateSet.NOTHING);
            }
            sq0Var2.c(false);
            this.n0 = -1;
            y92Var.X();
            return false;
        }
        if (this.n0 == -1) {
            return false;
        }
        y92Var.playSoundEffect(0);
        sq0 sq0Var3 = (sq0) arrayList.get(this.n0);
        wu9 wu9Var2 = sq0Var3.s;
        if (wu9Var2 != null) {
            wu9Var2.setState(StateSet.NOTHING);
        }
        sq0Var3.c(false);
        if (y92Var.getDelegate() != null && !sq0Var3.m && (es0Var = sq0Var3.j) != null) {
            final xa7 xa7Var = this.i;
            if (xa7Var != null) {
                lm1 delegate = y92Var.getDelegate();
                byte b = es0Var.a;
                if (b == 5) {
                    e B = delegate != null ? delegate.B() : null;
                    if (B != null) {
                        qk.s0(B, ki6.M0(2131749555, null), nm.X2(ki6.a0(null, null, 2131749556, fj3.s(xa7.E0(xa7Var.k)))), ki6.M0(2131749557, null), true, new jg7(this, xa7Var, B, (byte) 26));
                    }
                } else if (b == 6) {
                    TLRPC.Message message3 = xa7Var.k;
                    if (message3 != null) {
                        ibc ibcVar = message3.action;
                        if (ibcVar instanceof eec) {
                            eec eecVar = (eec) ibcVar;
                            e R = LaunchActivity.R();
                            Context context = y92Var.getContext();
                            long E0 = xa7.E0(xa7Var.k);
                            int j1 = xa7Var.j1();
                            int[] iArr = n35.F1;
                            uk n = uk.n(eecVar.price);
                            vk vkVar = n.a;
                            int i6 = this.c;
                            vk vkVar2 = vk.a;
                            uk j3 = uk.j((n.b * (vkVar == vkVar2 ? gj7.w1(i6).r4.m.f() : gj7.w1(i6).r4.n.f())) / 1000, vkVar);
                            TL_stars.StarGift starGift = eecVar.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String m = ss6.m(starGift.num, ',', sb);
                            if (E0 >= 0) {
                                j = 0;
                                O0 = gj7.w1(i6).b2(Long.valueOf(E0));
                                j2 = E0;
                                i2 = j1;
                                eVar = R;
                            } else {
                                j = 0;
                                j2 = E0;
                                i2 = j1;
                                eVar = R;
                                O0 = gj7.w1(i6).O0(Long.valueOf(-j2));
                            }
                            TLObject tLObject = O0;
                            String d = n.d();
                            String d2 = j3.d();
                            boolean z2 = vkVar == vk.b;
                            LinearLayout j4 = g59.j(context, 1);
                            boolean z3 = z2;
                            j4.addView(new d2b(context, starGift, tLObject), nqh.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            cke.X(textView, aje.d5, wieVar2);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(nm.X2(vkVar == vkVar2 ? ki6.a0(null, null, 2131749533, d, fj3.s(j2), m, d2) : ki6.a0(null, null, 2131749532, d, fj3.s(j2), m, d2)));
                            j4.addView(textView, nqh.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            nee neeVar = new nee(context, wieVar2);
                            frameLayout.addView(neeVar, nqh.e(-1, -1, yv7.D1));
                            c3b.X0(neeVar, o5b.i(starGift.attributes, tpc.class));
                            c3b.X0(neeVar, o5b.i(starGift.attributes, rpc.class));
                            c3b.X0(neeVar, o5b.i(starGift.attributes, xpc.class));
                            j4.addView(frameLayout, nqh.t(-1, -2, 48, 23, 16, 23, 4));
                            uk k = uk.k(starGift.value_usd_amount / Math.pow(10.0d, ck0.h().g("USD")), vkVar);
                            if (k.c() <= 0.0d || starGift.value_usd_amount <= j) {
                                wieVar = wieVar2;
                            } else {
                                wieVar = wieVar2;
                                if (k.b >= j3.b) {
                                    int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                    X2 = nm.X2(ki6.a0(null, null, 2131749582, mq1.o(round, "%"), starGift.title));
                                    z = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    X2 = nm.X2(ki6.a0(null, null, 2131749585, mq1.o((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                    z = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(X2);
                                cke.X(textView2, z ? aje.j7 : aje.s6, wieVar);
                                j4.addView(textView2, nqh.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
                            alertDialog$Builder.n(j4);
                            alertDialog$Builder.j(s7b.d1(ki6.a0(null, null, 2131749550, d2), z3), new lv3(i2, i6, eVar));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        e B2 = delegate != null ? delegate.B() : null;
                        if (B2 != null && (message2 = xa7Var.k) != null) {
                            ibc ibcVar2 = message2.action;
                            if (ibcVar2 instanceof ddc) {
                                final ddc ddcVar = (ddc) ibcVar2;
                                final byte b2 = 0;
                                qk.s0(B2, ki6.M0(ddcVar.prev_value ? 2131744941 : 2131744930, null), ki6.M0(ddcVar.prev_value ? 2131744942 : 2131744931, null), ki6.M0(2131744947, null), false, new Runnable(this) { // from class: tz7
                                    public final /* synthetic */ uz7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        ddc ddcVar2 = ddcVar;
                                        xa7 xa7Var2 = xa7Var;
                                        uz7 uz7Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                gj7.w1(uz7Var.c).y5(xa7.E0(xa7Var2.k), xa7Var2.j1(), ddcVar2.prev_value, null);
                                                break;
                                            default:
                                                gj7.w1(uz7Var.c).y5(xa7.E0(xa7Var2.k), xa7Var2.j1(), ddcVar2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        e B3 = delegate != null ? delegate.B() : null;
                        if (B3 != null && (message = xa7Var.k) != null) {
                            ibc ibcVar3 = message.action;
                            if (ibcVar3 instanceof ddc) {
                                final ddc ddcVar2 = (ddc) ibcVar3;
                                final byte b3 = 1;
                                qk.s0(B3, ki6.M0(ddcVar2.new_value ? 2131744941 : 2131744930, null), ki6.M0(ddcVar2.new_value ? 2131744940 : 2131744929, null), ki6.M0(2131744947, null), false, new Runnable(this) { // from class: tz7
                                    public final /* synthetic */ uz7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        ddc ddcVar22 = ddcVar2;
                                        xa7 xa7Var2 = xa7Var;
                                        uz7 uz7Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                gj7.w1(uz7Var.c).y5(xa7.E0(xa7Var2.k), xa7Var2.j1(), ddcVar22.prev_value, null);
                                                break;
                                            default:
                                                gj7.w1(uz7Var.c).y5(xa7.E0(xa7Var2.k), xa7Var2.j1(), ddcVar22.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
            }
            i4 = -1;
        }
        this.n0 = i4;
        y92Var.X();
        return false;
    }

    @Override // o61
    public final void K(xa7 xa7Var, lm1 lm1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = xa7Var.D;
        y92 y92Var = this.a;
        if (i != 33) {
            if (lm1Var != null) {
                lm1Var.q(y92Var);
                y92Var.playSoundEffect(0);
                return;
            }
            return;
        }
        xa7 xa7Var2 = this.i;
        if (xa7Var2 == null || (message = xa7Var2.k) == null) {
            return;
        }
        ibc ibcVar = message.action;
        if (ibcVar instanceof dec) {
            starGift = ((dec) ibcVar).gift;
        } else if (!(ibcVar instanceof eec)) {
            return;
        } else {
            starGift = ((eec) ibcVar).gift;
        }
        if (!(starGift instanceof TL_stars.TL_starGiftUnique) || TextUtils.isEmpty(starGift.slug)) {
            return;
        }
        y92Var.playSoundEffect(0);
        c3b c3bVar = new c3b(y92Var.getContext(), this.c, 0L, this.d, null);
        c3bVar.n2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
        c3bVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // o61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(xa7 xa7Var, boolean z) {
        ImageReceiver imageReceiver;
        TLRPC.Document document;
        TLRPC.Document document2;
        ne neVar;
        boolean z2;
        ArrayList arrayList = this.l0;
        arrayList.clear();
        this.m0 = null;
        this.g0 = null;
        ibc ibcVar = xa7Var.k.action;
        int i = xa7Var.D;
        ImageReceiver imageReceiver2 = this.e;
        if (i == 34) {
            imageReceiver2.y0 = true;
            imageReceiver2.k1 = null;
            imageReceiver2.e0(null);
            return;
        }
        boolean z3 = ibcVar instanceof ddc;
        char c = '\b';
        y92 y92Var = this.a;
        int i2 = this.c;
        int i3 = 0;
        if (!z3) {
            imageReceiver = imageReceiver2;
            if (ibcVar instanceof eec) {
                eec eecVar = (eec) ibcVar;
                TL_stars.StarGift starGift = eecVar.gift;
                if (starGift != null) {
                    document2 = goe.e(starGift);
                    N(eecVar.gift);
                } else {
                    document2 = null;
                }
                boolean z4 = eecVar.expires_at < ConnectionsManager.getInstance(i2).getCurrentTime();
                if (!xa7Var.a4() && !eecVar.accepted && !eecVar.declined && !z4) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new cs0[]{new es0(5, 2131749579, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new es0(6, 2131749589, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new ne((cs0[][]) arrayList2.toArray(new cs0[arrayList2.size()][]), 0, (byte) 2);
                }
            } else if (ibcVar instanceof dec) {
                dec decVar = (dec) ibcVar;
                TL_stars.StarGift starGift2 = decVar.gift;
                if (starGift2 != null) {
                    document = goe.e(starGift2);
                    N(starGift2);
                } else {
                    document = null;
                }
                this.g0 = decVar;
                this.h0 = l18.i(i2, decVar);
                this.i0 = -1;
                if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                    t45 t45Var = this.k0;
                    if (t45Var == null) {
                        t45Var = new t45(y92Var, 0.85f);
                        this.k0 = t45Var;
                    }
                    if (decVar.buyer || !(decVar.accepted || decVar.settled)) {
                        t45Var.e((rpc) o5b.i(starGift2.attributes, rpc.class), false, false);
                        this.k0.h(9, "#".concat(ki6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                    } else {
                        t45Var.f(-698031);
                        this.k0.h(10, ki6.M0(2131749438, null), false);
                    }
                }
                document2 = document;
            }
            neVar = this.m0;
            if (neVar != null) {
                int length = ((cs0[][]) neVar.c).length;
                int i4 = 0;
                while (i4 < length) {
                    int length2 = ((cs0[][]) this.m0.c)[i4].length;
                    int i5 = i3;
                    while (i5 < length2) {
                        cs0 cs0Var = ((cs0[][]) this.m0.c)[i4][i5];
                        char c2 = c;
                        sq0 sq0Var = new sq0(new su7(y92Var, (byte) 5));
                        sq0Var.j = (es0) cs0Var;
                        int c3 = cs0Var.c();
                        if (c3 != 0) {
                            Drawable drawable = y92Var.getResources().getDrawable(c3);
                            sq0Var.t = drawable;
                            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        }
                        sq0Var.f = nm.M(40.0f);
                        int i6 = sq0Var.g | 8;
                        sq0Var.g = i6;
                        int b = esg.b(i6, 1, i5 == 0);
                        sq0Var.g = b;
                        sq0Var.g = esg.b(b, 2, i5 == 1);
                        sq0Var.h = new qfe(cs0Var.d(), (TextPaint) y92Var.S("paintChatBotButton"));
                        arrayList.add(sq0Var);
                        i5++;
                        c = c2;
                    }
                    i4++;
                    i3 = 0;
                }
            }
            ImageReceiver imageReceiver3 = imageReceiver;
            imageReceiver3.o0(i3);
            imageReceiver3.k1 = null;
            if (document2 == null) {
                O(xa7Var, document2, null);
                return;
            }
            return;
        }
        long g = gj7.w1(i2).r4.U.g(TimeUnit.SECONDS);
        if (((ddc) ibcVar).expired) {
            imageReceiver = imageReceiver2;
        } else {
            long j = xa7Var.k.date + g;
            imageReceiver = imageReceiver2;
            if (j >= ConnectionsManager.getInstance(i2).getCurrentTime()) {
                z2 = false;
                if (!xa7Var.a4() && !z2) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(new cs0[]{new es0(7, 2131751337, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new es0(8, 2131751338, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new ne((cs0[][]) arrayList3.toArray(new cs0[arrayList3.size()][]), 0, (byte) 2);
                }
            }
        }
        z2 = true;
        if (!xa7Var.a4()) {
            ArrayList arrayList32 = new ArrayList();
            arrayList32.add(new cs0[]{new es0(7, 2131751337, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new es0(8, 2131751338, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
            this.m0 = new ne((cs0[][]) arrayList32.toArray(new cs0[arrayList32.size()][]), 0, (byte) 2);
        }
        document2 = null;
        neVar = this.m0;
        if (neVar != null) {
        }
        ImageReceiver imageReceiver32 = imageReceiver;
        imageReceiver32.o0(i3);
        imageReceiver32.k1 = null;
        if (document2 == null) {
        }
    }

    @Override // o61
    public final void T(xa7 xa7Var) {
        if (xa7Var.D == 33) {
            this.n = Math.min(this.n, nm.M(220.0f));
            this.o = nm.M(78.0f);
        }
    }

    public final boolean W() {
        dec decVar = this.g0;
        if (decVar == null || !this.h0) {
            return false;
        }
        long j = decVar.offer_id;
        Long l = (Long) l18.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && l18.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.c;
        return l18.k(i, j) || l18.m(i, j);
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, dec decVar) {
        HashMap hashMap = l18.a;
        CharSequence charSequence = null;
        if (decVar.settled && !decVar.accepted) {
            charSequence = ki6.M0(2131749420, null);
        } else if (!decVar.accepted && !decVar.declined) {
            if (decVar.cancelled) {
                charSequence = ki6.M0(2131749419, null);
            } else if (decVar.cancelling) {
                charSequence = ki6.M0(2131749424, null);
            } else {
                int max = Math.max(0, decVar.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = decVar.expired ? ki6.M0(2131749422, null) : max == 0 ? ki6.M0(2131749421, null) : nm.X2(ki6.a0(null, null, 2131749458, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
            }
        }
        if (charSequence == null) {
            return spannableStringBuilder;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        spannableStringBuilder2.append((CharSequence) "\n\n");
        spannableStringBuilder2.append(charSequence);
        return spannableStringBuilder2;
    }

    @Override // o61, o8
    public final int j() {
        return super.j() + (this.m0 != null ? nm.M(44.0f) : 0);
    }

    @Override // o61, o8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        if (this.m0 == null) {
            super.k(canvas, rectF, paint, paint2);
            return;
        }
        float M = nm.M(16.0f);
        float[] fArr = this.s0;
        Arrays.fill(fArr, M);
        float M2 = nm.M(6.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        this.r0.rewind();
        this.r0.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.r0, paint);
    }

    @Override // o61
    public final void l(CharSequence charSequence) {
        String G;
        xa7 xa7Var = this.i;
        ibc ibcVar = xa7Var.k.action;
        boolean z = ibcVar instanceof dec;
        int i = this.c;
        CharSequence charSequence2 = null;
        if (z) {
            dec decVar = (dec) ibcVar;
            HashMap hashMap = l18.a;
            this.i0 = Math.max(0, decVar.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    charSequence2 = ki6.M0(2131748418, null);
                } else {
                    charSequence2 = ki6.M0(decVar.buyer ? 2131749413 : 2131749439, null);
                }
            }
            n(null, null, X(l18.d(decVar), decVar), false, charSequence2, 11, null, this.n, this.h0 && !decVar.buyer);
            return;
        }
        int i2 = xa7Var.D;
        if (i2 == 33) {
            eec eecVar = (eec) ibcVar;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (eecVar.accepted) {
                spannableStringBuilder.append((CharSequence) nm.X2(ki6.M0(2131749543, null)));
            } else if (eecVar.declined) {
                spannableStringBuilder.append((CharSequence) nm.X2(ki6.M0(2131749540, null)));
            } else {
                int max = Math.max(0, eecVar.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) nm.X2(ki6.M0(2131749542, null)));
                } else {
                    int i3 = max / 60;
                    int i4 = max / 3600;
                    if (i4 > 0) {
                        G = ki6.G(i4, "ShortHoursAgo", new Object[0]) + " " + ki6.G(i3 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = ki6.G(i3, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = du2.n(1, 0, G);
                    }
                    ss6.v(null, null, 2131749541, new Object[]{G}, spannableStringBuilder);
                }
            }
            n(null, null, spannableStringBuilder, false, null, 11, null, this.n, false);
            return;
        }
        if (i2 == 34) {
            n(null, null, charSequence, false, null, 11, null, this.n, false);
            return;
        }
        if (i2 == 35) {
            ddc ddcVar = (ddc) ibcVar;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = fj3.t(gj7.w1(i).b2(Long.valueOf(xa7.E0(xa7Var.k))));
            if (ddcVar.new_value) {
                spannableStringBuilder2.append(xa7Var.a4() ? ki6.M0(2131744936, null) : nm.X2(ki6.a0(null, null, 2131744939, t)));
            } else {
                spannableStringBuilder2.append(xa7Var.a4() ? ki6.M0(2131744925, null) : nm.X2(ki6.a0(null, null, 2131744928, t)));
            }
            if (ddcVar.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744946, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744945, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744944, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744943, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744935, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744934, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744933, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744932, null)));
            }
            n(null, null, spannableStringBuilder2, false, null, 11, null, this.n, false);
        }
    }

    @Override // o61
    public final void o(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return;
        }
        float f3 = this.k;
        float f4 = this.l;
        y92 y92Var = this.a;
        y92Var.f0(f3, f4);
        float f5 = 4.0f;
        float M = nm.M(4.0f) + this.p;
        float f6 = 2.0f;
        float M2 = (this.n - nm.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            sq0 sq0Var = (sq0) arrayList.get(i);
            float b = sq0Var.b();
            float M3 = (nm.M(f5) + M2) * i;
            float f7 = M3 + M2;
            RectF rectF = this.t0;
            rectF.set(M3, M, f7, sq0Var.f + M);
            canvas.save();
            if (b != 1.0f) {
                f = f5;
                canvas.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f5;
            }
            float M4 = nm.M(Math.min(6.75f, fna.U0));
            float[] fArr = this.p0;
            Arrays.fill(fArr, M4);
            if ((sq0Var.g & 9) == 9) {
                float M5 = nm.M(fna.U0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((sq0Var.g & 10) == 10) {
                float M6 = nm.M(fna.U0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.q0.rewind();
            this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.q0, y92Var.Q(1.0f, 1));
            canvas.save();
            canvas.clipPath(this.q0);
            wu9 wu9Var = sq0Var.s;
            if (wu9Var != null) {
                int i2 = (int) M;
                wu9Var.setBounds((int) M3, i2, (int) f7, sq0Var.f + i2);
                sq0Var.s.setAlpha(yv7.d4);
                sq0Var.s.draw(canvas);
            }
            canvas.restore();
            canvas.save();
            float M7 = sq0Var.t != null ? nm.M(26.0f) : 0;
            float x = mq1.x(M2 - (sq0Var.h.j() + (sq0Var.t != null ? nm.M(f) : 0)), M7, f6, M3);
            Drawable drawable = sq0Var.t;
            if (drawable != null) {
                int i3 = (int) x;
                f2 = f6;
                drawable.setBounds(i3, (int) (((sq0Var.f - nm.M(24.0f)) / f6) + M), nm.M(24.0f) + i3, nm.M(24.0f) + ((int) (((sq0Var.f - nm.M(24.0f)) / f2) + M)));
                sq0Var.t.setAlpha(sq0Var.m ? 128 : yv7.d4);
                sq0Var.t.draw(canvas);
                x += M7;
            } else {
                f2 = f6;
            }
            sq0Var.h.p = Math.max(1, (((int) M2) - nm.M(15.0f)) - r4);
            sq0Var.h.f(canvas, x, (nm.M(40.0f) / f2) + M, sq0Var.m ? 0.5f : 1.0f);
            canvas.restore();
            canvas.restore();
            i++;
            f5 = f;
            f6 = f2;
        }
    }

    @Override // o61
    public final void r(Canvas canvas, xa7 xa7Var) {
        dec decVar = this.g0;
        if (decVar != null && this.k0 != null && (decVar.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + nm.M(10.0f) + nm.M(1.9805f);
            int M2 = (int) ((M + nm.M(48.0f)) - nm.M(40.800003f));
            int M3 = (int) ((this.v - nm.M(10.0f)) - nm.M(1.7f));
            this.k0.setBounds(M2 - nm.M(39.0f), M3, M2, nm.M(42.6f) + M3);
            this.k0.draw(canvas);
        }
        dec decVar2 = this.g0;
        y92 y92Var = this.a;
        if (decVar2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                y92Var.post(new wu7(this, this.i, (byte) 10));
            }
        }
        dec decVar3 = this.g0;
        if (decVar3 == null || !this.h0 || this.i == null || this.H == null) {
            return;
        }
        HashMap hashMap = l18.a;
        int i = decVar3.expires_at;
        int i2 = this.c;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.i0;
        if (max <= 0) {
            if (i3 != 0) {
                this.i0 = 0;
                this.h0 = l18.i(i2, this.g0);
                y92Var.post(new wu7(this, this.i, (byte) 10));
                return;
            }
            return;
        }
        if (max != i3) {
            this.i0 = max;
            this.H.a(this.H.c, this.g, X(l18.d(this.g0), this.g0));
        }
        y92Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // o61
    public final int t(xa7 xa7Var) {
        if (xa7Var.D == 33) {
            return nm.M(78.0f);
        }
        return 0;
    }

    @Override // o61
    public final float w(xa7 xa7Var) {
        return xa7Var.D == 35 ? 1.2f : 1.0f;
    }

    @Override // o61
    public final float y() {
        if (this.g0 != null) {
            return this.a.S("paintChatActionText").getTextSize();
        }
        xa7 xa7Var = this.i;
        return (xa7Var == null || xa7Var.D != 35) ? super.y() : nm.M(14.3f);
    }
}
