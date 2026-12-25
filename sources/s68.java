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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s68 extends w71 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public y85 k0;
    public final ArrayList l0;
    public re m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public s68(gh2 gh2Var, int i, z6c z6cVar) {
        super(gh2Var, i, z6cVar);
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
        spannableStringBuilder.setSpan(new yl3(cn.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            yx1.p();
            spannableStringBuilder.setSpan(yx1.g(cn.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // w71
    public final boolean A() {
        qh7 qh7Var = this.i;
        return qh7Var != null && qh7Var.D == 33;
    }

    @Override // w71
    public final boolean B() {
        qh7 qh7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (qh7Var = this.i) != null && qh7Var.D == 33) ? false : true;
    }

    @Override // w71
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return tL_messageActionStarGiftOnchainOffer != null && this.h0 && j88.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id);
    }

    @Override // w71
    public final boolean E(float f, float f2) {
        qh7 qh7Var = this.i;
        if (qh7Var != null && qh7Var.D == 33 && this.s.contains(f, f2)) {
            return this.M == null || !this.t.contains(f, f2);
        }
        return false;
    }

    @Override // w71
    public final boolean F(qh7 qh7Var) {
        return true;
    }

    @Override // w71
    public final void I(qh7 qh7Var, ao1 ao1Var) {
        if (this.g0 == null) {
            return;
        }
        gc2 gc2Var = this.a;
        gc2Var.playSoundEffect(0);
        e x = ao1Var != null ? ao1Var.x() : LaunchActivity.T();
        if (x != null) {
            final b61 b0 = b61.b0(x);
            if (this.g0.buyer) {
                final Context context = gc2Var.getContext();
                int i1 = qh7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = j88.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (j88.b(j)) {
                    TLMethod_payments_cancelStarGiftOnchainOffer tLMethod_payments_cancelStarGiftOnchainOffer = new TLMethod_payments_cancelStarGiftOnchainOffer();
                    tLMethod_payments_cancelStarGiftOnchainOffer.offer_msg_id = i1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    oc ocVar = new oc((byte) 0);
                    final z6c z6cVar = this.d;
                    connectionsManager.sendRequestTyped(tLMethod_payments_cancelStarGiftOnchainOffer, ocVar, new vwc() { // from class: h88
                        @Override // vwc
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            z6c z6cVar2 = z6cVar;
                            b61 b61Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                j88.g(j2);
                                b98.w(context2, i2, z6cVar2, b61Var, tL_error, null);
                                return;
                            }
                            se5 p = j88.p(context2, z6cVar2, b61Var, i2, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                j88.g(j2);
                                return;
                            }
                            b68 b68Var = new b68(context2, i2, tL_messageActionStarGiftOnchainOffer, tL_payments_starGiftOnchainOfferTx, p, z6cVar2, b61Var);
                            int i3 = a88.y2;
                            boolean[] zArr = new boolean[1];
                            gn7 gn7Var = new gn7(zArr, new Runnable[]{c.F(i2).m(p, new o(zArr, gn7Var, b68Var, (byte) 24))}, b68Var, (byte) 27);
                            cn.h3(gn7Var, 5000L);
                        }
                    });
                }
            } else {
                final Context context2 = gc2Var.getContext();
                final int i12 = qh7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = j88.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (j88.k(i2, j2)) {
                    j88.r(b0);
                } else if (j88.b(j2)) {
                    TLMethod_payments_acceptStarGiftOnchainOffer tLMethod_payments_acceptStarGiftOnchainOffer = new TLMethod_payments_acceptStarGiftOnchainOffer();
                    tLMethod_payments_acceptStarGiftOnchainOffer.offer_msg_id = i12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    oc ocVar2 = new oc((byte) 0);
                    final z6c z6cVar2 = this.d;
                    connectionsManager2.sendRequestTyped(tLMethod_payments_acceptStarGiftOnchainOffer, ocVar2, new vwc() { // from class: g88
                        @Override // vwc
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            z6c z6cVar3 = z6cVar2;
                            int i3 = i2;
                            b61 b61Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                j88.g(j3);
                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                    b98.w(context3, i3, z6cVar3, b61Var, tL_error, null);
                                    return;
                                } else {
                                    b98.u(context3, z6cVar3, uo6.M0(2131749414, null), null);
                                    return;
                                }
                            }
                            se5 p = j88.p(context3, z6cVar3, b61Var, i3, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                j88.g(j3);
                                return;
                            }
                            TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                            if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                try {
                                    se5 b = se5.b(tL_payments_starGiftOnchainOfferTxMessage);
                                    List list = b.g;
                                    if (list == null) {
                                        list = Collections.singletonList(b);
                                    }
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        } else if (((se5) it.next()).e != 3) {
                                            b = null;
                                            break;
                                        }
                                    }
                                    p.f = b;
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                }
                            }
                            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = tL_messageActionStarGiftOnchainOffer2;
                            TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer3.gift;
                            String j4 = starGift != null ? b98.j(starGift) : "";
                            a88 a88Var = new a88(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, z6cVar3);
                            a88Var.c1(cn.W2(uo6.a0(null, null, 2131749430, j4, b98.n(tL_messageActionStarGiftOnchainOffer3.amount))), uo6.M0(2131749429, null));
                            String M0 = uo6.M0(2131749396, null);
                            SpannableStringBuilder o = b98.o(tL_messageActionStarGiftOnchainOffer3.amount);
                            l2c l2cVar = a88Var.X1;
                            l2cVar.g(M0, o, null, null);
                            b98.c(a88Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, z6cVar3);
                            TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                            if (starGift2 != null) {
                                b98.b(a88Var, starGift2);
                                if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                    l2cVar.g(uo6.M0(2131750180, null), uo6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(uo6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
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
                            j88.j(j5, Long.MAX_VALUE);
                            a88Var.setOnDismissListener(new d88(zArr, j5, (byte) 1));
                            a88Var.u2.setVisibility(0);
                            String M02 = uo6.M0(2131749466, null);
                            f21 f21Var = new f21(context3, i3, i12, tL_messageActionStarGiftOnchainOffer3, z6cVar3, a88Var);
                            d81 d81Var = a88Var.a2;
                            d81Var.i(M02, false, true);
                            d81Var.setOnClickListener(new o46(a88Var, f21Var, (byte) 16));
                            int i4 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                            sy6 sy6Var = new sy6((byte) 8);
                            a88Var.l2 = i4;
                            a88Var.m2 = sy6Var;
                            a88Var.X0();
                            a88Var.Z0(uo6.M0(2131749433, null));
                            a88Var.o2 = 2131749476;
                            a88Var.a1(p);
                            String str = j4;
                            a88Var.Y0(new vk7((Object) zArr, j5, i3, (Object) str, (byte) 15), new lw0(str, j5, i3, tL_messageActionStarGiftOnchainOffer3), new b88(context3, i3, z6cVar3, a88Var, (byte) 0));
                            a88Var.show();
                        }
                    });
                }
            }
        }
        gc2Var.invalidate();
    }

    @Override // w71
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        gt0 gt0Var;
        TLRPC.Message message;
        TLRPC.Message message2;
        long j;
        long j2;
        int i2;
        e eVar;
        TLObject O0;
        z6c z6cVar;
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
        z6c z6cVar2 = this.d;
        int i4 = -1;
        gc2 gc2Var = this.a;
        if (action == 0) {
            this.n0 = -1;
            int i5 = 0;
            while (i5 < arrayList.size()) {
                ur0 ur0Var = (ur0) arrayList.get(i5);
                float M3 = (cn.M(f3) + M2) * i5;
                RectF rectF = cn.P;
                rectF.set(M3, M, M3 + M2, ur0Var.f + M);
                if (rectF.contains(f, f2)) {
                    this.n0 = i5;
                    gc2Var.V();
                    if (ur0Var.s == null) {
                        k3a W = d7c.W(d7c.u0(d7c.Yc, z6cVar2), 6, 6);
                        ur0Var.s = W;
                        W.setCallback(gc2Var);
                    }
                    ur0Var.s.setHotspot(f, f2);
                    ur0Var.s.setState(this.o0);
                    ur0Var.c(!ur0Var.m);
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
            ur0 ur0Var2 = (ur0) arrayList.get(i);
            k3a k3aVar = ur0Var2.s;
            if (k3aVar != null) {
                k3aVar.setState(StateSet.NOTHING);
            }
            ur0Var2.c(false);
            this.n0 = -1;
            gc2Var.V();
            return false;
        }
        if (this.n0 == -1) {
            return false;
        }
        gc2Var.playSoundEffect(0);
        ur0 ur0Var3 = (ur0) arrayList.get(this.n0);
        k3a k3aVar2 = ur0Var3.s;
        if (k3aVar2 != null) {
            k3aVar2.setState(StateSet.NOTHING);
        }
        ur0Var3.c(false);
        if (gc2Var.getDelegate() != null && !ur0Var3.m && (gt0Var = ur0Var3.j) != null) {
            final qh7 qh7Var = this.i;
            if (qh7Var != null) {
                ao1 delegate = gc2Var.getDelegate();
                byte b = gt0Var.a;
                if (b == 5) {
                    e x = delegate != null ? delegate.x() : null;
                    if (x != null) {
                        el.s0(x, uo6.M0(2131749555, null), cn.W2(uo6.a0(null, null, 2131749556, im3.s(qh7.E0(qh7Var.k)))), uo6.M0(2131749557, null), true, new gn7(this, qh7Var, x, (byte) 26));
                    }
                } else if (b == 6) {
                    TLRPC.Message message3 = qh7Var.k;
                    if (message3 != null) {
                        TLRPC.MessageAction messageAction = message3.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                            e R = LaunchActivity.R();
                            Context context = gc2Var.getContext();
                            long E0 = qh7.E0(qh7Var.k);
                            int i1 = qh7Var.i1();
                            int[] iArr = r75.F1;
                            jl n = jl.n(tL_messageActionStarGiftPurchaseOffer.price);
                            kl klVar = n.a;
                            int i6 = this.c;
                            kl klVar2 = kl.a;
                            jl j3 = jl.j((n.b * (klVar == klVar2 ? cq7.w1(i6).r4.m.f() : cq7.w1(i6).r4.n.f())) / 1000, klVar);
                            TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String l = jz6.l(starGift.num, ',', sb);
                            if (E0 >= 0) {
                                j = 0;
                                O0 = cq7.w1(i6).b2(Long.valueOf(E0));
                                j2 = E0;
                                i2 = i1;
                                eVar = R;
                            } else {
                                j = 0;
                                j2 = E0;
                                i2 = i1;
                                eVar = R;
                                O0 = cq7.w1(i6).O0(Long.valueOf(-j2));
                            }
                            TLObject tLObject = O0;
                            String d = n.d();
                            String d2 = j3.d();
                            boolean z2 = klVar == kl.b;
                            LinearLayout j4 = hd9.j(context, 1);
                            boolean z3 = z2;
                            j4.addView(new ocb(context, starGift, tLObject), eff.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            f8c.X(textView, d7c.d5, z6cVar2);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(cn.W2(klVar == klVar2 ? uo6.a0(null, null, 2131749533, d, im3.s(j2), l, d2) : uo6.a0(null, null, 2131749532, d, im3.s(j2), l, d2)));
                            j4.addView(textView, eff.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            l2c l2cVar = new l2c(context, z6cVar2);
                            frameLayout.addView(l2cVar, eff.e(-1, -1, v28.D1));
                            ndb.W0(l2cVar, zfb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                            ndb.W0(l2cVar, zfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                            ndb.W0(l2cVar, zfb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                            j4.addView(frameLayout, eff.t(-1, -2, 48, 23, 16, 23, 4));
                            jl k = jl.k(starGift.value_usd_amount / Math.pow(10.0d, yk0.h().g("USD")), klVar);
                            if (k.c() <= 0.0d || starGift.value_usd_amount <= j) {
                                z6cVar = z6cVar2;
                            } else {
                                z6cVar = z6cVar2;
                                if (k.b >= j3.b) {
                                    int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                    W2 = cn.W2(uo6.a0(null, null, 2131749582, bs1.o(round, "%"), starGift.title));
                                    z = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    W2 = cn.W2(uo6.a0(null, null, 2131749585, bs1.o((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                    z = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(W2);
                                f8c.X(textView2, z ? d7c.j7 : d7c.s6, z6cVar);
                                j4.addView(textView2, eff.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
                            alertDialog$Builder.n(j4);
                            alertDialog$Builder.j(eib.d1(uo6.a0(null, null, 2131749550, d2), z3), new qy3(i2, i6, eVar));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        e x2 = delegate != null ? delegate.x() : null;
                        if (x2 != null && (message2 = qh7Var.k) != null) {
                            TLRPC.MessageAction messageAction2 = message2.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                final byte b2 = 0;
                                el.s0(x2, uo6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131744941 : 2131744930, null), uo6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131744942 : 2131744931, null), uo6.M0(2131744947, null), false, new Runnable(this) { // from class: r68
                                    public final /* synthetic */ s68 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                        qh7 qh7Var2 = qh7Var;
                                        s68 s68Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                cq7.w1(s68Var.c).x5(qh7.E0(qh7Var2.k), qh7Var2.i1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                break;
                                            default:
                                                cq7.w1(s68Var.c).x5(qh7.E0(qh7Var2.k), qh7Var2.i1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        e x3 = delegate != null ? delegate.x() : null;
                        if (x3 != null && (message = qh7Var.k) != null) {
                            TLRPC.MessageAction messageAction3 = message.action;
                            if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                final byte b3 = 1;
                                el.s0(x3, uo6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131744941 : 2131744930, null), uo6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131744940 : 2131744929, null), uo6.M0(2131744947, null), false, new Runnable(this) { // from class: r68
                                    public final /* synthetic */ s68 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                        qh7 qh7Var2 = qh7Var;
                                        s68 s68Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                cq7.w1(s68Var.c).x5(qh7.E0(qh7Var2.k), qh7Var2.i1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                break;
                                            default:
                                                cq7.w1(s68Var.c).x5(qh7.E0(qh7Var2.k), qh7Var2.i1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
        gc2Var.V();
        return false;
    }

    @Override // w71
    public final void K(qh7 qh7Var, ao1 ao1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = qh7Var.D;
        gc2 gc2Var = this.a;
        if (i != 33) {
            if (ao1Var != null) {
                ao1Var.r(gc2Var);
                gc2Var.playSoundEffect(0);
                return;
            }
            return;
        }
        qh7 qh7Var2 = this.i;
        if (qh7Var2 == null || (message = qh7Var2.k) == null) {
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
        gc2Var.playSoundEffect(0);
        ndb ndbVar = new ndb(gc2Var.getContext(), this.c, 0L, this.d, null);
        ndbVar.m2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
        ndbVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // w71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(qh7 qh7Var, boolean z) {
        ImageReceiver imageReceiver;
        TLRPC.Document document;
        TLRPC.Document document2;
        re reVar;
        boolean z2;
        ArrayList arrayList = this.l0;
        arrayList.clear();
        this.m0 = null;
        this.g0 = null;
        TLRPC.MessageAction messageAction = qh7Var.k.action;
        int i = qh7Var.D;
        ImageReceiver imageReceiver2 = this.e;
        if (i == 34) {
            imageReceiver2.y0 = true;
            imageReceiver2.k1 = null;
            imageReceiver2.f0(null);
            return;
        }
        boolean z3 = messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest;
        char c = '\b';
        gc2 gc2Var = this.a;
        int i2 = this.c;
        int i3 = 0;
        if (!z3) {
            imageReceiver = imageReceiver2;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                if (starGift != null) {
                    document2 = qcc.e(starGift);
                    N(tL_messageActionStarGiftPurchaseOffer.gift);
                } else {
                    document2 = null;
                }
                boolean z4 = tL_messageActionStarGiftPurchaseOffer.expires_at < ConnectionsManager.getInstance(i2).getCurrentTime();
                if (!qh7Var.Z3() && !tL_messageActionStarGiftPurchaseOffer.accepted && !tL_messageActionStarGiftPurchaseOffer.declined && !z4) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new et0[]{new gt0(5, 2131749579, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new gt0(6, 2131749589, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new re((et0[][]) arrayList2.toArray(new et0[arrayList2.size()][]), 0, (byte) 2);
                }
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer.gift;
                if (starGift2 != null) {
                    document = qcc.e(starGift2);
                    N(starGift2);
                } else {
                    document = null;
                }
                this.g0 = tL_messageActionStarGiftOnchainOffer;
                this.h0 = j88.i(i2, tL_messageActionStarGiftOnchainOffer);
                this.i0 = -1;
                if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                    y85 y85Var = this.k0;
                    if (y85Var == null) {
                        y85Var = new y85(gc2Var, 0.85f);
                        this.k0 = y85Var;
                    }
                    if (tL_messageActionStarGiftOnchainOffer.buyer || !(tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled)) {
                        y85Var.e((TL_stars.starGiftAttributeBackdrop) zfb.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class), false, false);
                        this.k0.h(9, "#".concat(uo6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                    } else {
                        y85Var.f(-698031);
                        this.k0.h(10, uo6.M0(2131749438, null), false);
                    }
                }
                document2 = document;
            }
            reVar = this.m0;
            if (reVar != null) {
                int length = ((et0[][]) reVar.c).length;
                int i4 = 0;
                while (i4 < length) {
                    int length2 = ((et0[][]) this.m0.c)[i4].length;
                    int i5 = i3;
                    while (i5 < length2) {
                        et0 et0Var = ((et0[][]) this.m0.c)[i4][i5];
                        char c2 = c;
                        ur0 ur0Var = new ur0(new p18(gc2Var, (byte) 5));
                        ur0Var.j = (gt0) et0Var;
                        int c3 = et0Var.c();
                        if (c3 != 0) {
                            Drawable drawable = gc2Var.getResources().getDrawable(c3);
                            ur0Var.t = drawable;
                            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        }
                        ur0Var.f = cn.M(40.0f);
                        int i6 = ur0Var.g | 8;
                        ur0Var.g = i6;
                        int b = pge.b(i6, 1, i5 == 0);
                        ur0Var.g = b;
                        ur0Var.g = pge.b(b, 2, i5 == 1);
                        ur0Var.h = new t3c(et0Var.d(), (TextPaint) gc2Var.Q("paintChatBotButton"));
                        arrayList.add(ur0Var);
                        i5++;
                        c = c2;
                    }
                    i4++;
                    i3 = 0;
                }
            }
            ImageReceiver imageReceiver3 = imageReceiver;
            imageReceiver3.p0(i3);
            imageReceiver3.k1 = null;
            if (document2 == null) {
                O(qh7Var, document2, null);
                return;
            }
            return;
        }
        long g = cq7.w1(i2).r4.V.g(TimeUnit.SECONDS);
        if (((TLRPC.TL_messageActionNoForwardsRequest) messageAction).expired) {
            imageReceiver = imageReceiver2;
        } else {
            long j = qh7Var.k.date + g;
            imageReceiver = imageReceiver2;
            if (j >= ConnectionsManager.getInstance(i2).getCurrentTime()) {
                z2 = false;
                if (!qh7Var.Z3() && !z2) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(new et0[]{new gt0(7, 2131751337, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new gt0(8, 2131751338, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new re((et0[][]) arrayList3.toArray(new et0[arrayList3.size()][]), 0, (byte) 2);
                }
            }
        }
        z2 = true;
        if (!qh7Var.Z3()) {
            ArrayList arrayList32 = new ArrayList();
            arrayList32.add(new et0[]{new gt0(7, 2131751337, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new gt0(8, 2131751338, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
            this.m0 = new re((et0[][]) arrayList32.toArray(new et0[arrayList32.size()][]), 0, (byte) 2);
        }
        document2 = null;
        reVar = this.m0;
        if (reVar != null) {
        }
        ImageReceiver imageReceiver32 = imageReceiver;
        imageReceiver32.p0(i3);
        imageReceiver32.k1 = null;
        if (document2 == null) {
        }
    }

    @Override // w71
    public final void T(qh7 qh7Var) {
        if (qh7Var.D == 33) {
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
        Long l = (Long) j88.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && j88.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.c;
        return j88.k(i, j) || j88.m(i, j);
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = j88.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = uo6.M0(2131749420, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = uo6.M0(2131749419, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = uo6.M0(2131749424, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? uo6.M0(2131749422, null) : max == 0 ? uo6.M0(2131749421, null) : cn.W2(uo6.a0(null, null, 2131749458, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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

    @Override // w71, q8
    public final int j() {
        return super.j() + (this.m0 != null ? cn.M(44.0f) : 0);
    }

    @Override // w71, q8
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

    @Override // w71
    public final void l(CharSequence charSequence) {
        String G;
        qh7 qh7Var = this.i;
        TLRPC.MessageAction messageAction = qh7Var.k.action;
        boolean z = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i = this.c;
        CharSequence charSequence2 = null;
        if (z) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = j88.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    charSequence2 = uo6.M0(2131748418, null);
                } else {
                    charSequence2 = uo6.M0(tL_messageActionStarGiftOnchainOffer.buyer ? 2131749413 : 2131749439, null);
                }
            }
            n(null, null, X(j88.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer), false, charSequence2, 11, null, this.n, this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer);
            return;
        }
        int i2 = qh7Var.D;
        if (i2 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) cn.W2(uo6.M0(2131749543, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) cn.W2(uo6.M0(2131749540, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) cn.W2(uo6.M0(2131749542, null)));
                } else {
                    int i3 = max / 60;
                    int i4 = max / 3600;
                    if (i4 > 0) {
                        G = uo6.G(i4, "ShortHoursAgo", new Object[0]) + " " + uo6.G(i3 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = uo6.G(i3, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = yw2.n(1, 0, G);
                    }
                    jz6.u(null, null, 2131749541, new Object[]{G}, spannableStringBuilder);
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
            String t = im3.t(cq7.w1(i).b2(Long.valueOf(qh7.E0(qh7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append(qh7Var.Z3() ? uo6.M0(2131744936, null) : cn.W2(uo6.a0(null, null, 2131744939, t)));
            } else {
                spannableStringBuilder2.append(qh7Var.Z3() ? uo6.M0(2131744925, null) : cn.W2(uo6.a0(null, null, 2131744928, t)));
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(uo6.M0(2131744946, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(uo6.M0(2131744945, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(uo6.M0(2131744944, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(uo6.M0(2131744943, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(uo6.M0(2131744935, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(uo6.M0(2131744934, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(uo6.M0(2131744933, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(uo6.M0(2131744932, null)));
            }
            n(null, null, spannableStringBuilder2, false, null, 11, null, this.n, false);
        }
    }

    @Override // w71
    public final void o(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return;
        }
        float f3 = this.k;
        float f4 = this.l;
        gc2 gc2Var = this.a;
        gc2Var.d0(f3, f4);
        float f5 = 4.0f;
        float M = cn.M(4.0f) + this.p;
        float f6 = 2.0f;
        float M2 = (this.n - cn.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            ur0 ur0Var = (ur0) arrayList.get(i);
            float b = ur0Var.b();
            float M3 = (cn.M(f5) + M2) * i;
            float f7 = M3 + M2;
            RectF rectF = this.t0;
            rectF.set(M3, M, f7, ur0Var.f + M);
            canvas.save();
            if (b != 1.0f) {
                f = f5;
                canvas.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f5;
            }
            float M4 = cn.M(Math.min(6.75f, xwa.U0));
            float[] fArr = this.p0;
            Arrays.fill(fArr, M4);
            if ((ur0Var.g & 9) == 9) {
                float M5 = cn.M(xwa.U0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((ur0Var.g & 10) == 10) {
                float M6 = cn.M(xwa.U0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.q0.rewind();
            this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.q0, gc2Var.O(1.0f, 1));
            canvas.save();
            canvas.clipPath(this.q0);
            k3a k3aVar = ur0Var.s;
            if (k3aVar != null) {
                int i2 = (int) M;
                k3aVar.setBounds((int) M3, i2, (int) f7, ur0Var.f + i2);
                ur0Var.s.setAlpha(v28.d4);
                ur0Var.s.draw(canvas);
            }
            canvas.restore();
            canvas.save();
            float M7 = ur0Var.t != null ? cn.M(26.0f) : 0;
            float x = bs1.x(M2 - (ur0Var.h.j() + (ur0Var.t != null ? cn.M(f) : 0)), M7, f6, M3);
            Drawable drawable = ur0Var.t;
            if (drawable != null) {
                int i3 = (int) x;
                f2 = f6;
                drawable.setBounds(i3, (int) (((ur0Var.f - cn.M(24.0f)) / f6) + M), cn.M(24.0f) + i3, cn.M(24.0f) + ((int) (((ur0Var.f - cn.M(24.0f)) / f2) + M)));
                ur0Var.t.setAlpha(ur0Var.m ? 128 : v28.d4);
                ur0Var.t.draw(canvas);
                x += M7;
            } else {
                f2 = f6;
            }
            ur0Var.h.p = Math.max(1, (((int) M2) - cn.M(15.0f)) - r4);
            ur0Var.h.f(canvas, x, (cn.M(40.0f) / f2) + M, ur0Var.m ? 0.5f : 1.0f);
            canvas.restore();
            canvas.restore();
            i++;
            f5 = f;
            f6 = f2;
        }
    }

    @Override // w71
    public final void r(Canvas canvas, qh7 qh7Var) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.k0 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + cn.M(10.0f) + cn.M(1.9805f);
            int M2 = (int) ((M + cn.M(48.0f)) - cn.M(40.800003f));
            int M3 = (int) ((this.v - cn.M(10.0f)) - cn.M(1.7f));
            this.k0.setBounds(M2 - cn.M(39.0f), M3, M2, cn.M(42.6f) + M3);
            this.k0.draw(canvas);
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
        gc2 gc2Var = this.a;
        if (tL_messageActionStarGiftOnchainOffer2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                gc2Var.post(new t18(this, this.i, (byte) 10));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 == null || !this.h0 || this.i == null || this.H == null) {
            return;
        }
        HashMap hashMap = j88.a;
        int i = tL_messageActionStarGiftOnchainOffer3.expires_at;
        int i2 = this.c;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.i0;
        if (max <= 0) {
            if (i3 != 0) {
                this.i0 = 0;
                this.h0 = j88.i(i2, this.g0);
                gc2Var.post(new t18(this, this.i, (byte) 10));
                return;
            }
            return;
        }
        if (max != i3) {
            this.i0 = max;
            this.H.a(this.H.c, this.g, X(j88.d(this.g0), this.g0));
        }
        gc2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // w71
    public final int t(qh7 qh7Var) {
        if (qh7Var.D == 33) {
            return cn.M(78.0f);
        }
        return 0;
    }

    @Override // w71
    public final float w(qh7 qh7Var) {
        return qh7Var.D == 35 ? 1.2f : 1.0f;
    }

    @Override // w71
    public final float y() {
        if (this.g0 != null) {
            return this.a.Q("paintChatActionText").getTextSize();
        }
        qh7 qh7Var = this.i;
        return (qh7Var == null || qh7Var.D != 35) ? super.y() : cn.M(14.3f);
    }
}
