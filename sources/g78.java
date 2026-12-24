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
import org.telegram.tlgen.TLMethod_payments_acceptStarGiftOnchainOffer;
import org.telegram.tlgen.TLMethod_payments_cancelStarGiftOnchainOffer;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g78 extends y71 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public z85 k0;
    public final ArrayList l0;
    public re m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public g78(ih2 ih2Var, int i, h8c h8cVar) {
        super(ih2Var, i, h8cVar);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.J2(str, false, cn.M(6.0f), -cn.M(1.3f), 0.8f, org.telegram.messenger.beta.R.drawable.floating_check));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new am3(cn.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            ay1.p();
            spannableStringBuilder.setSpan(ay1.g(cn.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // y71
    public final boolean A() {
        fi7 fi7Var = this.i;
        return fi7Var != null && fi7Var.D == 33;
    }

    @Override // y71
    public final boolean B() {
        fi7 fi7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (fi7Var = this.i) != null && fi7Var.D == 33) ? false : true;
    }

    @Override // y71
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return tL_messageActionStarGiftOnchainOffer != null && this.h0 && g98.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id);
    }

    @Override // y71
    public final boolean E(float f, float f2) {
        fi7 fi7Var = this.i;
        if (fi7Var != null && fi7Var.D == 33 && this.s.contains(f, f2)) {
            return this.M == null || !this.t.contains(f, f2);
        }
        return false;
    }

    @Override // y71
    public final boolean F(fi7 fi7Var) {
        return true;
    }

    @Override // y71
    public final void I(fi7 fi7Var, co1 co1Var) {
        if (this.g0 == null) {
            return;
        }
        ic2 ic2Var = this.a;
        ic2Var.playSoundEffect(0);
        e x = co1Var != null ? co1Var.x() : LaunchActivity.T();
        if (x != null) {
            final d61 b0 = d61.b0(x);
            if (this.g0.buyer) {
                final Context context = ic2Var.getContext();
                int i1 = fi7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = g98.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (g98.b(j)) {
                    TLMethod_payments_cancelStarGiftOnchainOffer tLMethod_payments_cancelStarGiftOnchainOffer = new TLMethod_payments_cancelStarGiftOnchainOffer();
                    tLMethod_payments_cancelStarGiftOnchainOffer.offer_msg_id = i1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    oc ocVar = new oc((byte) 0);
                    final h8c h8cVar = this.d;
                    connectionsManager.sendRequestTyped(tLMethod_payments_cancelStarGiftOnchainOffer, ocVar, new dyc() { // from class: e98
                        @Override // dyc
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            h8c h8cVar2 = h8cVar;
                            d61 d61Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                g98.g(j2);
                                z98.w(context2, i2, h8cVar2, d61Var, tL_error, null);
                                return;
                            }
                            we5 p = g98.p(context2, h8cVar2, d61Var, i2, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                g98.g(j2);
                                return;
                            }
                            p68 p68Var = new p68(context2, i2, tL_messageActionStarGiftOnchainOffer, tL_payments_starGiftOnchainOfferTx, p, h8cVar2, d61Var);
                            int i3 = x88.y2;
                            boolean[] zArr = new boolean[1];
                            vn7 vn7Var = new vn7(zArr, new Runnable[]{c.F(i2).m(p, new o(zArr, vn7Var, p68Var, (byte) 24))}, p68Var, (byte) 28);
                            cn.h3(vn7Var, 5000L);
                        }
                    });
                }
            } else {
                final Context context2 = ic2Var.getContext();
                final int i12 = fi7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = g98.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (g98.k(i2, j2)) {
                    g98.r(b0);
                } else if (g98.b(j2)) {
                    TLMethod_payments_acceptStarGiftOnchainOffer tLMethod_payments_acceptStarGiftOnchainOffer = new TLMethod_payments_acceptStarGiftOnchainOffer();
                    tLMethod_payments_acceptStarGiftOnchainOffer.offer_msg_id = i12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    oc ocVar2 = new oc((byte) 0);
                    final h8c h8cVar2 = this.d;
                    connectionsManager2.sendRequestTyped(tLMethod_payments_acceptStarGiftOnchainOffer, ocVar2, new dyc() { // from class: d98
                        @Override // dyc
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            h8c h8cVar3 = h8cVar2;
                            int i3 = i2;
                            d61 d61Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                g98.g(j3);
                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                    z98.w(context3, i3, h8cVar3, d61Var, tL_error, null);
                                    return;
                                } else {
                                    z98.u(context3, h8cVar3, xo6.M0(2131749411, null), null);
                                    return;
                                }
                            }
                            we5 p = g98.p(context3, h8cVar3, d61Var, i3, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                g98.g(j3);
                                return;
                            }
                            TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                            if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                try {
                                    we5 b = we5.b(tL_payments_starGiftOnchainOfferTxMessage);
                                    List list = b.g;
                                    if (list == null) {
                                        list = Collections.singletonList(b);
                                    }
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        } else if (((we5) it.next()).e != 3) {
                                            b = null;
                                            break;
                                        }
                                    }
                                    p.f = b;
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                }
                            }
                            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = tL_messageActionStarGiftOnchainOffer2;
                            TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer3.gift;
                            String j4 = starGift != null ? z98.j(starGift) : "";
                            x88 x88Var = new x88(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, h8cVar3);
                            x88Var.c1(cn.W2(xo6.a0(null, null, 2131749427, j4, z98.n(tL_messageActionStarGiftOnchainOffer3.amount))), xo6.M0(2131749426, null));
                            String M0 = xo6.M0(2131749393, null);
                            SpannableStringBuilder o = z98.o(tL_messageActionStarGiftOnchainOffer3.amount);
                            r3c r3cVar = x88Var.X1;
                            r3cVar.g(M0, o, null, null);
                            z98.c(x88Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, h8cVar3);
                            TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                            if (starGift2 != null) {
                                z98.b(x88Var, starGift2);
                                if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                    r3cVar.g(xo6.M0(2131750181, null), xo6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(xo6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
                                }
                            }
                            TL_wallet.walletOnchainGiftActionOfferAccept walletonchaingiftactionofferaccept = new TL_wallet.walletOnchainGiftActionOfferAccept();
                            walletonchaingiftactionofferaccept.offer_address = tL_messageActionStarGiftOnchainOffer3.offer_address;
                            walletonchaingiftactionofferaccept.price = tL_messageActionStarGiftOnchainOffer3.amount;
                            TL_stars.StarGift starGift3 = tL_messageActionStarGiftOnchainOffer3.gift;
                            p.h = walletonchaingiftactionofferaccept;
                            p.i = starGift3;
                            long j5 = tL_messageActionStarGiftOnchainOffer3.offer_id;
                            boolean[] zArr = new boolean[1];
                            g98.j(j5, Long.MAX_VALUE);
                            x88Var.setOnDismissListener(new a98(zArr, j5, (byte) 1));
                            x88Var.u2.setVisibility(0);
                            String M02 = xo6.M0(2131749463, null);
                            h21 h21Var = new h21(context3, i3, i12, tL_messageActionStarGiftOnchainOffer3, h8cVar3, x88Var);
                            f81 f81Var = x88Var.a2;
                            f81Var.i(M02, false, true);
                            f81Var.setOnClickListener(new r46(x88Var, h21Var, (byte) 16));
                            int i4 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                            hz6 hz6Var = new hz6((byte) 8);
                            x88Var.l2 = i4;
                            x88Var.m2 = hz6Var;
                            x88Var.X0();
                            x88Var.Z0(xo6.M0(2131749430, null));
                            x88Var.o2 = 2131749473;
                            x88Var.a1(p);
                            String str = j4;
                            x88Var.Y0(new ll7((Object) zArr, j5, i3, (Object) str, (byte) 15), new mw0(str, j5, i3, tL_messageActionStarGiftOnchainOffer3), new y88(context3, i3, h8cVar3, x88Var, (byte) 0));
                            x88Var.show();
                        }
                    });
                }
            }
        }
        ic2Var.invalidate();
    }

    @Override // y71
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        ht0 ht0Var;
        TLRPC.Message message;
        TLRPC.Message message2;
        long j;
        long j2;
        int i2;
        e eVar;
        TLObject N0;
        h8c h8cVar;
        int i3;
        SpannableStringBuilder W2;
        boolean z;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return false;
        }
        float f3 = 4.0f;
        float M = cn.M(4.0f) + this.p;
        float M2 = (this.n - cn.M(4.0f)) / 2.0f;
        int action = motionEvent.getAction();
        h8c h8cVar2 = this.d;
        int i4 = -1;
        ic2 ic2Var = this.a;
        if (action == 0) {
            this.n0 = -1;
            int i5 = 0;
            while (i5 < arrayList.size()) {
                vr0 vr0Var = (vr0) arrayList.get(i5);
                float M3 = (cn.M(f3) + M2) * i5;
                RectF rectF = cn.P;
                rectF.set(M3, M, M3 + M2, vr0Var.f + M);
                if (rectF.contains(f, f2)) {
                    this.n0 = i5;
                    ic2Var.V();
                    if (vr0Var.s == null) {
                        l4a W = l8c.W(l8c.u0(l8c.Yc, h8cVar2), 6, 6);
                        vr0Var.s = W;
                        W.setCallback(ic2Var);
                    }
                    vr0Var.s.setHotspot(f, f2);
                    vr0Var.s.setState(this.o0);
                    vr0Var.c(!vr0Var.m);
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
            vr0 vr0Var2 = (vr0) arrayList.get(i);
            l4a l4aVar = vr0Var2.s;
            if (l4aVar != null) {
                l4aVar.setState(StateSet.NOTHING);
            }
            vr0Var2.c(false);
            this.n0 = -1;
            ic2Var.V();
            return false;
        }
        if (this.n0 == -1) {
            return false;
        }
        ic2Var.playSoundEffect(0);
        vr0 vr0Var3 = (vr0) arrayList.get(this.n0);
        l4a l4aVar2 = vr0Var3.s;
        if (l4aVar2 != null) {
            l4aVar2.setState(StateSet.NOTHING);
        }
        vr0Var3.c(false);
        if (ic2Var.getDelegate() != null && !vr0Var3.m && (ht0Var = vr0Var3.j) != null) {
            final fi7 fi7Var = this.i;
            if (fi7Var != null) {
                co1 delegate = ic2Var.getDelegate();
                byte b = ht0Var.a;
                if (b == 5) {
                    e x = delegate != null ? delegate.x() : null;
                    if (x != null) {
                        el.s0(x, xo6.M0(2131749552, null), cn.W2(xo6.a0(null, null, 2131749553, km3.s(fi7.E0(fi7Var.k)))), xo6.M0(2131749554, null), true, new vn7(this, fi7Var, x, (byte) 26));
                    }
                } else if (b == 6) {
                    TLRPC.Message message3 = fi7Var.k;
                    if (message3 != null) {
                        TLRPC.MessageAction messageAction = message3.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                            e R = LaunchActivity.R();
                            Context context = ic2Var.getContext();
                            long E0 = fi7.E0(fi7Var.k);
                            int i1 = fi7Var.i1();
                            int[] iArr = u75.F1;
                            jl n = jl.n(tL_messageActionStarGiftPurchaseOffer.price);
                            kl klVar = n.a;
                            int i6 = this.c;
                            kl klVar2 = kl.a;
                            jl j3 = jl.j((n.b * (klVar == klVar2 ? pq7.v1(i6).r4.m.f() : pq7.v1(i6).r4.n.f())) / 1000, klVar);
                            TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String k = yz6.k(starGift.num, ',', sb);
                            if (E0 >= 0) {
                                j = 0;
                                N0 = pq7.v1(i6).a2(Long.valueOf(E0));
                                j2 = E0;
                                i2 = i1;
                                eVar = R;
                            } else {
                                j = 0;
                                j2 = E0;
                                i2 = i1;
                                eVar = R;
                                N0 = pq7.v1(i6).N0(Long.valueOf(-j2));
                            }
                            TLObject tLObject = N0;
                            String d = n.d();
                            String d2 = j3.d();
                            boolean z2 = klVar == kl.b;
                            LinearLayout j4 = dg9.j(context, 1);
                            boolean z3 = z2;
                            j4.addView(new ndb(context, starGift, tLObject), mgf.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            n9c.X(textView, l8c.d5, h8cVar2);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(cn.W2(klVar == klVar2 ? xo6.a0(null, null, 2131749530, d, km3.s(j2), k, d2) : xo6.a0(null, null, 2131749529, d, km3.s(j2), k, d2)));
                            j4.addView(textView, mgf.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            r3c r3cVar = new r3c(context, h8cVar2);
                            frameLayout.addView(r3cVar, mgf.e(-1, -1, j38.D1));
                            meb.W0(r3cVar, ygb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                            meb.W0(r3cVar, ygb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                            meb.W0(r3cVar, ygb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                            j4.addView(frameLayout, mgf.t(-1, -2, 48, 23, 16, 23, 4));
                            jl k2 = jl.k(starGift.value_usd_amount / Math.pow(10.0d, yk0.h().g("USD")), klVar);
                            if (k2.c() <= 0.0d || starGift.value_usd_amount <= j) {
                                h8cVar = h8cVar2;
                            } else {
                                h8cVar = h8cVar2;
                                if (k2.b >= j3.b) {
                                    int round = (int) Math.round((1.0d - (j3.c() / k2.c())) * 100.0d);
                                    W2 = cn.W2(xo6.a0(null, null, 2131749579, ds1.o(round, "%"), starGift.title));
                                    z = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    W2 = cn.W2(xo6.a0(null, null, 2131749582, ds1.o((int) Math.round(((j3.c() / k2.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                    z = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(W2);
                                n9c.X(textView2, z ? l8c.j7 : l8c.s6, h8cVar);
                                j4.addView(textView2, mgf.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
                            alertDialog$Builder.n(j4);
                            alertDialog$Builder.j(djb.d1(xo6.a0(null, null, 2131749547, d2), z3), new sy3(i2, i6, eVar));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        e x2 = delegate != null ? delegate.x() : null;
                        if (x2 != null && (message2 = fi7Var.k) != null) {
                            TLRPC.MessageAction messageAction2 = message2.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                final byte b2 = 0;
                                el.s0(x2, xo6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131744938 : 2131744927, null), xo6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131744939 : 2131744928, null), xo6.M0(2131744944, null), false, new Runnable(this) { // from class: f78
                                    public final /* synthetic */ g78 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                        fi7 fi7Var2 = fi7Var;
                                        g78 g78Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                pq7.v1(g78Var.c).w5(fi7.E0(fi7Var2.k), fi7Var2.i1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                break;
                                            default:
                                                pq7.v1(g78Var.c).w5(fi7.E0(fi7Var2.k), fi7Var2.i1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        e x3 = delegate != null ? delegate.x() : null;
                        if (x3 != null && (message = fi7Var.k) != null) {
                            TLRPC.MessageAction messageAction3 = message.action;
                            if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                final byte b3 = 1;
                                el.s0(x3, xo6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131744938 : 2131744927, null), xo6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131744937 : 2131744926, null), xo6.M0(2131744944, null), false, new Runnable(this) { // from class: f78
                                    public final /* synthetic */ g78 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                        fi7 fi7Var2 = fi7Var;
                                        g78 g78Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                pq7.v1(g78Var.c).w5(fi7.E0(fi7Var2.k), fi7Var2.i1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                break;
                                            default:
                                                pq7.v1(g78Var.c).w5(fi7.E0(fi7Var2.k), fi7Var2.i1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
        ic2Var.V();
        return false;
    }

    @Override // y71
    public final void K(fi7 fi7Var, co1 co1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = fi7Var.D;
        ic2 ic2Var = this.a;
        if (i != 33) {
            if (co1Var != null) {
                co1Var.r(ic2Var);
                ic2Var.playSoundEffect(0);
                return;
            }
            return;
        }
        fi7 fi7Var2 = this.i;
        if (fi7Var2 == null || (message = fi7Var2.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
            starGift = ((TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction).gift;
        } else if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer)) {
            return;
        } else {
            starGift = ((TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction).gift;
        }
        if (!(starGift instanceof TL_stars.TL_starGiftUnique) || TextUtils.isEmpty(starGift.slug)) {
            return;
        }
        ic2Var.playSoundEffect(0);
        meb mebVar = new meb(ic2Var.getContext(), this.c, 0L, this.d, null);
        mebVar.m2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
        mebVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // y71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(fi7 fi7Var, boolean z) {
        TLRPC.Document document;
        boolean z2;
        TLRPC.Document document2;
        re reVar;
        ArrayList arrayList = this.l0;
        arrayList.clear();
        this.m0 = null;
        this.g0 = null;
        TLRPC.MessageAction messageAction = fi7Var.k.action;
        int i = fi7Var.D;
        ImageReceiver imageReceiver = this.e;
        if (i == 34) {
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            imageReceiver.f0(null);
            return;
        }
        boolean z3 = messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest;
        int i2 = -1;
        ic2 ic2Var = this.a;
        int i3 = this.c;
        int i4 = 0;
        if (!z3) {
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                if (starGift != null) {
                    document2 = aec.e(starGift);
                    N(tL_messageActionStarGiftPurchaseOffer.gift);
                } else {
                    document2 = null;
                }
                boolean z4 = tL_messageActionStarGiftPurchaseOffer.expires_at < ConnectionsManager.getInstance(i3).getCurrentTime();
                if (!fi7Var.Z3() && !tL_messageActionStarGiftPurchaseOffer.accepted && !tL_messageActionStarGiftPurchaseOffer.declined && !z4) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new ft0[]{new ht0(5, 2131749576, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new ht0(6, 2131749586, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new re((ft0[][]) arrayList2.toArray(new ft0[arrayList2.size()][]), 0, (byte) 2);
                }
                z2 = 8;
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer.gift;
                if (starGift2 != null) {
                    document = aec.e(starGift2);
                    N(starGift2);
                } else {
                    document = null;
                }
                this.g0 = tL_messageActionStarGiftOnchainOffer;
                this.h0 = g98.i(i3, tL_messageActionStarGiftOnchainOffer);
                this.i0 = -1;
                if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                    z85 z85Var = this.k0;
                    if (z85Var == null) {
                        z85Var = new z85(ic2Var, 0.85f);
                        this.k0 = z85Var;
                    }
                    if (tL_messageActionStarGiftOnchainOffer.buyer || !(tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled)) {
                        z85Var.e((TL_stars.starGiftAttributeBackdrop) ygb.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class), false, false);
                        z2 = 8;
                        this.k0.h(9, "#".concat(xo6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                        document2 = document;
                    } else {
                        z85Var.f(-698031);
                        this.k0.h(10, xo6.M0(2131749435, null), false);
                    }
                }
                z2 = 8;
                document2 = document;
            }
            reVar = this.m0;
            if (reVar != null) {
                int length = ((ft0[][]) reVar.c).length;
                int i5 = 0;
                while (i5 < length) {
                    int length2 = ((ft0[][]) this.m0.c)[i5].length;
                    int i6 = i4;
                    while (i6 < length2) {
                        ft0 ft0Var = ((ft0[][]) this.m0.c)[i5][i6];
                        boolean z5 = z2;
                        vr0 vr0Var = new vr0(new x28(ic2Var, (byte) 3));
                        vr0Var.j = (ht0) ft0Var;
                        int c = ft0Var.c();
                        if (c != 0) {
                            Drawable drawable = ic2Var.getResources().getDrawable(c);
                            vr0Var.t = drawable;
                            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                        }
                        vr0Var.f = cn.M(40.0f);
                        int i7 = vr0Var.g | 8;
                        vr0Var.g = i7;
                        int b = the.b(i7, 1, i6 == 0);
                        vr0Var.g = b;
                        vr0Var.g = the.b(b, 2, i6 == 1);
                        vr0Var.h = new z4c(ft0Var.d(), (TextPaint) ic2Var.Q("paintChatBotButton"));
                        arrayList.add(vr0Var);
                        i6++;
                        z2 = z5;
                        i2 = -1;
                    }
                    i5++;
                    i2 = -1;
                    i4 = 0;
                }
            }
            imageReceiver.p0(i4);
            imageReceiver.k1 = null;
            if (document2 == null) {
                O(fi7Var, document2, null);
                return;
            }
            return;
        }
        boolean z6 = ((TLRPC.TL_messageActionNoForwardsRequest) messageAction).expired || ((long) fi7Var.k.date) + pq7.v1(i3).r4.V.g(TimeUnit.SECONDS) < ((long) ConnectionsManager.getInstance(i3).getCurrentTime());
        if (!fi7Var.Z3() && !z6) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new ft0[]{new ht0(7, 2131751337, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new ht0(8, 2131751338, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
            this.m0 = new re((ft0[][]) arrayList3.toArray(new ft0[arrayList3.size()][]), 0, (byte) 2);
        }
        z2 = 8;
        document2 = null;
        reVar = this.m0;
        if (reVar != null) {
        }
        imageReceiver.p0(i4);
        imageReceiver.k1 = null;
        if (document2 == null) {
        }
    }

    @Override // y71
    public final void T(fi7 fi7Var) {
        if (fi7Var.D == 33) {
            this.n = Math.min(this.n, cn.M(220.0f));
            this.o = cn.M(78.0f);
        }
    }

    public final boolean W() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer == null || !this.h0) {
            return false;
        }
        long j = tL_messageActionStarGiftOnchainOffer.offer_id;
        Long l = (Long) g98.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && g98.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.c;
        return g98.k(i, j) || g98.m(i, j);
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = g98.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = xo6.M0(2131749417, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = xo6.M0(2131749416, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = xo6.M0(2131749421, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? xo6.M0(2131749419, null) : max == 0 ? xo6.M0(2131749418, null) : cn.W2(xo6.a0(null, null, 2131749455, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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

    @Override // y71, q8
    public final int j() {
        return super.j() + (this.m0 != null ? cn.M(44.0f) : 0);
    }

    @Override // y71, q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        if (this.m0 == null) {
            super.k(canvas, rectF, paint, paint2);
            return;
        }
        float M = cn.M(16.0f);
        float[] fArr = this.s0;
        Arrays.fill(fArr, M);
        float M2 = cn.M(6.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        this.r0.rewind();
        this.r0.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.r0, paint);
    }

    @Override // y71
    public final void l(CharSequence charSequence) {
        String G;
        fi7 fi7Var = this.i;
        TLRPC.MessageAction messageAction = fi7Var.k.action;
        boolean z = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i = this.c;
        CharSequence charSequence2 = null;
        if (z) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = g98.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    charSequence2 = xo6.M0(2131748415, null);
                } else {
                    charSequence2 = xo6.M0(tL_messageActionStarGiftOnchainOffer.buyer ? 2131749410 : 2131749436, null);
                }
            }
            n(null, null, X(g98.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer), false, charSequence2, 11, null, this.n, this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer);
            return;
        }
        int i2 = fi7Var.D;
        if (i2 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) cn.W2(xo6.M0(2131749540, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) cn.W2(xo6.M0(2131749537, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) cn.W2(xo6.M0(2131749539, null)));
                } else {
                    int i3 = max / 60;
                    int i4 = max / 3600;
                    if (i4 > 0) {
                        G = xo6.G(i4, "ShortHoursAgo", new Object[0]) + " " + xo6.G(i3 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = xo6.G(i3, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = ax2.n(1, 0, G);
                    }
                    yz6.t(null, null, 2131749538, new Object[]{G}, spannableStringBuilder);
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
            TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = km3.t(pq7.v1(i).a2(Long.valueOf(fi7.E0(fi7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append(fi7Var.Z3() ? xo6.M0(2131744933, null) : cn.W2(xo6.a0(null, null, 2131744936, t)));
            } else {
                spannableStringBuilder2.append(fi7Var.Z3() ? xo6.M0(2131744922, null) : cn.W2(xo6.a0(null, null, 2131744925, t)));
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744943, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744942, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744941, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744940, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744932, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744931, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744930, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744929, null)));
            }
            n(null, null, spannableStringBuilder2, false, null, 11, null, this.n, false);
        }
    }

    @Override // y71
    public final void o(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return;
        }
        float f3 = this.k;
        float f4 = this.l;
        ic2 ic2Var = this.a;
        ic2Var.d0(f3, f4);
        float f5 = 4.0f;
        float M = cn.M(4.0f) + this.p;
        float f6 = 2.0f;
        float M2 = (this.n - cn.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            vr0 vr0Var = (vr0) arrayList.get(i);
            float b = vr0Var.b();
            float M3 = (cn.M(f5) + M2) * i;
            float f7 = M3 + M2;
            RectF rectF = this.t0;
            rectF.set(M3, M, f7, vr0Var.f + M);
            canvas.save();
            if (b != 1.0f) {
                f = f5;
                canvas.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f5;
            }
            float M4 = cn.M(Math.min(6.75f, yxa.U0));
            float[] fArr = this.p0;
            Arrays.fill(fArr, M4);
            if ((vr0Var.g & 9) == 9) {
                float M5 = cn.M(yxa.U0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((vr0Var.g & 10) == 10) {
                float M6 = cn.M(yxa.U0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.q0.rewind();
            this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.q0, ic2Var.O(1.0f, 1));
            canvas.save();
            canvas.clipPath(this.q0);
            l4a l4aVar = vr0Var.s;
            if (l4aVar != null) {
                int i2 = (int) M;
                l4aVar.setBounds((int) M3, i2, (int) f7, vr0Var.f + i2);
                vr0Var.s.setAlpha(j38.d4);
                vr0Var.s.draw(canvas);
            }
            canvas.restore();
            canvas.save();
            float M7 = vr0Var.t != null ? cn.M(26.0f) : 0;
            float x = ds1.x(M2 - (vr0Var.h.j() + (vr0Var.t != null ? cn.M(f) : 0)), M7, f6, M3);
            Drawable drawable = vr0Var.t;
            if (drawable != null) {
                int i3 = (int) x;
                f2 = f6;
                drawable.setBounds(i3, (int) (((vr0Var.f - cn.M(24.0f)) / f6) + M), cn.M(24.0f) + i3, cn.M(24.0f) + ((int) (((vr0Var.f - cn.M(24.0f)) / f2) + M)));
                vr0Var.t.setAlpha(vr0Var.m ? 128 : j38.d4);
                vr0Var.t.draw(canvas);
                x += M7;
            } else {
                f2 = f6;
            }
            vr0Var.h.p = Math.max(1, (((int) M2) - cn.M(15.0f)) - r4);
            vr0Var.h.f(canvas, x, (cn.M(40.0f) / f2) + M, vr0Var.m ? 0.5f : 1.0f);
            canvas.restore();
            canvas.restore();
            i++;
            f5 = f;
            f6 = f2;
        }
    }

    @Override // y71
    public final void r(Canvas canvas, fi7 fi7Var) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.k0 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + cn.M(10.0f) + cn.M(1.9805f);
            int M2 = (int) ((M + cn.M(48.0f)) - cn.M(40.800003f));
            int M3 = (int) ((this.v - cn.M(10.0f)) - cn.M(1.7f));
            this.k0.setBounds(M2 - cn.M(39.0f), M3, M2, cn.M(42.6f) + M3);
            this.k0.draw(canvas);
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
        ic2 ic2Var = this.a;
        if (tL_messageActionStarGiftOnchainOffer2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                ic2Var.post(new d28(this, this.i, (byte) 11));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 == null || !this.h0 || this.i == null || this.H == null) {
            return;
        }
        HashMap hashMap = g98.a;
        int i = tL_messageActionStarGiftOnchainOffer3.expires_at;
        int i2 = this.c;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.i0;
        if (max <= 0) {
            if (i3 != 0) {
                this.i0 = 0;
                this.h0 = g98.i(i2, this.g0);
                ic2Var.post(new d28(this, this.i, (byte) 11));
                return;
            }
            return;
        }
        if (max != i3) {
            this.i0 = max;
            this.H.a(this.H.c, this.g, X(g98.d(this.g0), this.g0));
        }
        ic2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // y71
    public final int t(fi7 fi7Var) {
        if (fi7Var.D == 33) {
            return cn.M(78.0f);
        }
        return 0;
    }

    @Override // y71
    public final float w(fi7 fi7Var) {
        return fi7Var.D == 35 ? 1.2f : 1.0f;
    }

    @Override // y71
    public final float y() {
        if (this.g0 != null) {
            return this.a.Q("paintChatActionText").getTextSize();
        }
        fi7 fi7Var = this.i;
        return (fi7Var == null || fi7Var.D != 35) ? super.y() : cn.M(14.3f);
    }
}
