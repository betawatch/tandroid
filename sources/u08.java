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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class u08 extends e61 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public x35 k0;
    public final ArrayList l0;
    public qd m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public u08(cf2 cf2Var, int i, k0c k0cVar) {
        super(cf2Var, i, k0cVar);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.J2(str, false, bm.M(6.0f), -bm.M(1.3f), 0.8f, org.telegram.messenger.beta.R.drawable.floating_check));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new gi3(bm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            bw1.p();
            spannableStringBuilder.setSpan(bw1.g(bm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // e61
    public final boolean A() {
        fc7 fc7Var = this.i;
        return fc7Var != null && fc7Var.D == 33;
    }

    @Override // e61
    public final boolean B() {
        fc7 fc7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (fc7Var = this.i) != null && fc7Var.D == 33) ? false : true;
    }

    @Override // e61
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return tL_messageActionStarGiftOnchainOffer != null && this.h0 && t28.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id);
    }

    @Override // e61
    public final boolean E(float f, float f2) {
        fc7 fc7Var = this.i;
        if (fc7Var != null && fc7Var.D == 33 && this.s.contains(f, f2)) {
            return this.M == null || !this.t.contains(f, f2);
        }
        return false;
    }

    @Override // e61
    public final boolean F(fc7 fc7Var) {
        return true;
    }

    @Override // e61
    public final void I(fc7 fc7Var, fm1 fm1Var) {
        if (this.g0 == null) {
            return;
        }
        da2 da2Var = this.a;
        da2Var.playSoundEffect(0);
        e q = fm1Var != null ? fm1Var.q() : LaunchActivity.T();
        if (q != null) {
            final j41 b0 = j41.b0(q);
            if (this.g0.buyer) {
                final Context context = da2Var.getContext();
                int i1 = fc7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = t28.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (t28.b(j)) {
                    TLMethod_payments_cancelStarGiftOnchainOffer tLMethod_payments_cancelStarGiftOnchainOffer = new TLMethod_payments_cancelStarGiftOnchainOffer();
                    tLMethod_payments_cancelStarGiftOnchainOffer.offer_msg_id = i1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    tc tcVar = new tc((byte) 0);
                    final k0c k0cVar = this.d;
                    connectionsManager.sendRequestTyped(tLMethod_payments_cancelStarGiftOnchainOffer, tcVar, new vpc() { // from class: r28
                        @Override // vpc
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            k0c k0cVar2 = k0cVar;
                            j41 j41Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                t28.g(j2);
                                l38.w(context2, i2, k0cVar2, j41Var, tL_error, null);
                                return;
                            }
                            h95 p = t28.p(context2, k0cVar2, j41Var, i2, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                t28.g(j2);
                                return;
                            }
                            d08 d08Var = new d08(context2, i2, tL_messageActionStarGiftOnchainOffer, tL_payments_starGiftOnchainOfferTx, p, k0cVar2, j41Var);
                            int i3 = k28.v2;
                            boolean[] zArr = new boolean[1];
                            ki7 ki7Var = new ki7(zArr, new Runnable[]{c.F(i2).m(p, new p(zArr, ki7Var, d08Var, (byte) 24))}, d08Var, (byte) 27);
                            bm.h3(ki7Var, 5000L);
                        }
                    });
                }
            } else {
                final Context context2 = da2Var.getContext();
                final int i12 = fc7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = t28.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (t28.k(i2, j2)) {
                    t28.r(b0);
                } else if (t28.b(j2)) {
                    TLMethod_payments_acceptStarGiftOnchainOffer tLMethod_payments_acceptStarGiftOnchainOffer = new TLMethod_payments_acceptStarGiftOnchainOffer();
                    tLMethod_payments_acceptStarGiftOnchainOffer.offer_msg_id = i12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    tc tcVar2 = new tc((byte) 0);
                    final k0c k0cVar2 = this.d;
                    connectionsManager2.sendRequestTyped(tLMethod_payments_acceptStarGiftOnchainOffer, tcVar2, new vpc() { // from class: q28
                        @Override // vpc
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            k0c k0cVar3 = k0cVar2;
                            int i3 = i2;
                            j41 j41Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                t28.g(j3);
                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                    l38.w(context3, i3, k0cVar3, j41Var, tL_error, null);
                                    return;
                                } else {
                                    l38.u(context3, k0cVar3, wi6.M0(2131749444, null), null);
                                    return;
                                }
                            }
                            h95 p = t28.p(context3, k0cVar3, j41Var, i3, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                t28.g(j3);
                                return;
                            }
                            TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                            if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                try {
                                    h95 b = h95.b(tL_payments_starGiftOnchainOfferTxMessage);
                                    List list = b.g;
                                    if (list == null) {
                                        list = Collections.singletonList(b);
                                    }
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        } else if (((h95) it.next()).e != 3) {
                                            b = null;
                                            break;
                                        }
                                    }
                                    p.f = b;
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                            }
                            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = tL_messageActionStarGiftOnchainOffer2;
                            TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer3.gift;
                            String j4 = starGift != null ? l38.j(starGift) : "";
                            k28 k28Var = new k28(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, k0cVar3);
                            k28Var.c1(bm.W2(wi6.a0(null, null, 2131749460, j4, l38.n(tL_messageActionStarGiftOnchainOffer3.amount))), wi6.M0(2131749459, null));
                            String M0 = wi6.M0(2131749426, null);
                            SpannableStringBuilder o = l38.o(tL_messageActionStarGiftOnchainOffer3.amount);
                            vvb vvbVar = k28Var.U1;
                            vvbVar.g(M0, o, null, null);
                            l38.c(k28Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, k0cVar3);
                            TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                            if (starGift2 != null) {
                                l38.b(k28Var, starGift2);
                                if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                    vvbVar.g(wi6.M0(2131750214, null), wi6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(wi6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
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
                            t28.j(j5, Long.MAX_VALUE);
                            k28Var.setOnDismissListener(new n28(zArr, j5, (byte) 1));
                            k28Var.r2.setVisibility(0);
                            String M02 = wi6.M0(2131749496, null);
                            o01 o01Var = new o01(context3, i3, i12, tL_messageActionStarGiftOnchainOffer3, k0cVar3, k28Var);
                            l61 l61Var = k28Var.X1;
                            l61Var.i(M02, false, true);
                            l61Var.setOnClickListener(new sy5(k28Var, o01Var, (byte) 16));
                            int i4 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                            ft6 ft6Var = new ft6((byte) 8);
                            k28Var.i2 = i4;
                            k28Var.j2 = ft6Var;
                            k28Var.X0();
                            k28Var.Z0(wi6.M0(2131749463, null));
                            k28Var.l2 = 2131749506;
                            k28Var.a1(p);
                            String str = j4;
                            k28Var.Y0(new kf7((Object) zArr, j5, i3, (Object) str, (byte) 15), new vu0(str, j5, i3, tL_messageActionStarGiftOnchainOffer3), new l28(context3, i3, k0cVar3, k28Var, (byte) 0));
                            k28Var.show();
                        }
                    });
                }
            }
        }
        da2Var.invalidate();
    }

    @Override // e61
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        pr0 pr0Var;
        TLRPC.Message message;
        TLRPC.Message message2;
        long j;
        long j2;
        int i2;
        e eVar;
        TLObject M0;
        k0c k0cVar;
        int i3;
        SpannableStringBuilder W2;
        boolean z;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return false;
        }
        float f3 = 4.0f;
        float M = bm.M(4.0f) + this.p;
        float M2 = (this.n - bm.M(4.0f)) / 2.0f;
        int action = motionEvent.getAction();
        k0c k0cVar2 = this.d;
        int i4 = -1;
        da2 da2Var = this.a;
        if (action == 0) {
            this.n0 = -1;
            int i5 = 0;
            while (i5 < arrayList.size()) {
                dq0 dq0Var = (dq0) arrayList.get(i5);
                float M3 = (bm.M(f3) + M2) * i5;
                RectF rectF = bm.P;
                rectF.set(M3, M, M3 + M2, dq0Var.f + M);
                if (rectF.contains(f, f2)) {
                    this.n0 = i5;
                    da2Var.X();
                    if (dq0Var.s == null) {
                        tx9 W = p0c.W(p0c.u0(p0c.Yc, k0cVar2), 6, 6);
                        dq0Var.s = W;
                        W.setCallback(da2Var);
                    }
                    dq0Var.s.setHotspot(f, f2);
                    dq0Var.s.setState(this.o0);
                    dq0Var.c(!dq0Var.m);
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
            dq0 dq0Var2 = (dq0) arrayList.get(i);
            tx9 tx9Var = dq0Var2.s;
            if (tx9Var != null) {
                tx9Var.setState(StateSet.NOTHING);
            }
            dq0Var2.c(false);
            this.n0 = -1;
            da2Var.X();
            return false;
        }
        if (this.n0 == -1) {
            return false;
        }
        da2Var.playSoundEffect(0);
        dq0 dq0Var3 = (dq0) arrayList.get(this.n0);
        tx9 tx9Var2 = dq0Var3.s;
        if (tx9Var2 != null) {
            tx9Var2.setState(StateSet.NOTHING);
        }
        dq0Var3.c(false);
        if (da2Var.getDelegate() != null && !dq0Var3.m && (pr0Var = dq0Var3.j) != null) {
            final fc7 fc7Var = this.i;
            if (fc7Var != null) {
                fm1 delegate = da2Var.getDelegate();
                byte b = pr0Var.a;
                if (b == 5) {
                    e q = delegate != null ? delegate.q() : null;
                    if (q != null) {
                        dk.s0(q, wi6.M0(2131749585, null), bm.W2(wi6.a0(null, null, 2131749586, qi3.s(fc7.E0(fc7Var.k)))), wi6.M0(2131749587, null), true, new ki7((Object) this, (Object) fc7Var, (Object) q, (byte) 25));
                    }
                } else if (b == 6) {
                    TLRPC.Message message3 = fc7Var.k;
                    if (message3 != null) {
                        TLRPC.MessageAction messageAction = message3.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                            e R = LaunchActivity.R();
                            Context context = da2Var.getContext();
                            long E0 = fc7.E0(fc7Var.k);
                            int i1 = fc7Var.i1();
                            int[] iArr = s25.C1;
                            ik n = ik.n(tL_messageActionStarGiftPurchaseOffer.price);
                            jk jkVar = n.a;
                            int i6 = this.c;
                            jk jkVar2 = jk.a;
                            ik j3 = ik.j((n.b * (jkVar == jkVar2 ? pk7.u1(i6).n4.m.f() : pk7.u1(i6).n4.n.f())) / 1000, jkVar);
                            TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String m = j47.m(starGift.num, ',', sb);
                            if (E0 >= 0) {
                                j = 0;
                                M0 = pk7.u1(i6).Z1(Long.valueOf(E0));
                                j2 = E0;
                                i2 = i1;
                                eVar = R;
                            } else {
                                j = 0;
                                j2 = E0;
                                i2 = i1;
                                eVar = R;
                                M0 = pk7.u1(i6).M0(Long.valueOf(-j2));
                            }
                            TLObject tLObject = M0;
                            String d = n.d();
                            String d2 = j3.d();
                            boolean z2 = jkVar == jk.b;
                            LinearLayout i7 = nu9.i(context, 1);
                            boolean z3 = z2;
                            i7.addView(new p5b(context, starGift, tLObject), o6f.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            r1c.X(textView, p0c.d5, k0cVar2);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(bm.W2(jkVar == jkVar2 ? wi6.a0(null, null, 2131749563, d, qi3.s(j2), m, d2) : wi6.a0(null, null, 2131749562, d, qi3.s(j2), m, d2)));
                            i7.addView(textView, o6f.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            vvb vvbVar = new vvb(context, k0cVar2);
                            frameLayout.addView(vvbVar, o6f.e(-1, -1, xw7.D1));
                            o6b.W0(vvbVar, a9b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                            o6b.W0(vvbVar, a9b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                            o6b.W0(vvbVar, a9b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                            i7.addView(frameLayout, o6f.t(-1, -2, 48, 23, 16, 23, 4));
                            ik k = ik.k(starGift.value_usd_amount / Math.pow(10.0d, mj0.h().g("USD")), jkVar);
                            if (k.c() <= 0.0d || starGift.value_usd_amount <= j) {
                                k0cVar = k0cVar2;
                            } else {
                                k0cVar = k0cVar2;
                                if (k.b >= j3.b) {
                                    int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                    W2 = bm.W2(wi6.a0(null, null, 2131749612, xr1.q(round, "%"), starGift.title));
                                    z = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    W2 = bm.W2(wi6.a0(null, null, 2131749615, xr1.q((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                    z = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(W2);
                                r1c.X(textView2, z ? p0c.j7 : p0c.s6, k0cVar);
                                i7.addView(textView2, o6f.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                            alertDialog$Builder.n(i7);
                            alertDialog$Builder.j(fbb.W0(wi6.a0(null, null, 2131749580, d2), z3), new yu3(i2, i6, eVar));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        e q2 = delegate != null ? delegate.q() : null;
                        if (q2 != null && (message2 = fc7Var.k) != null) {
                            TLRPC.MessageAction messageAction2 = message2.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                final byte b2 = 0;
                                dk.s0(q2, wi6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131744969 : 2131744958, null), wi6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131744970 : 2131744959, null), wi6.M0(2131744975, null), false, new Runnable(this) { // from class: t08
                                    public final /* synthetic */ u08 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                        fc7 fc7Var2 = fc7Var;
                                        u08 u08Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                pk7.u1(u08Var.c).u5(fc7.E0(fc7Var2.k), fc7Var2.i1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                break;
                                            default:
                                                pk7.u1(u08Var.c).u5(fc7.E0(fc7Var2.k), fc7Var2.i1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        e q3 = delegate != null ? delegate.q() : null;
                        if (q3 != null && (message = fc7Var.k) != null) {
                            TLRPC.MessageAction messageAction3 = message.action;
                            if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                final byte b3 = 1;
                                dk.s0(q3, wi6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131744969 : 2131744958, null), wi6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131744968 : 2131744957, null), wi6.M0(2131744975, null), false, new Runnable(this) { // from class: t08
                                    public final /* synthetic */ u08 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                        fc7 fc7Var2 = fc7Var;
                                        u08 u08Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                pk7.u1(u08Var.c).u5(fc7.E0(fc7Var2.k), fc7Var2.i1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                break;
                                            default:
                                                pk7.u1(u08Var.c).u5(fc7.E0(fc7Var2.k), fc7Var2.i1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
        da2Var.X();
        return false;
    }

    @Override // e61
    public final void K(fc7 fc7Var, fm1 fm1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = fc7Var.D;
        da2 da2Var = this.a;
        if (i != 33) {
            if (fm1Var != null) {
                fm1Var.n(da2Var);
                da2Var.playSoundEffect(0);
                return;
            }
            return;
        }
        fc7 fc7Var2 = this.i;
        if (fc7Var2 == null || (message = fc7Var2.k) == null) {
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
        da2Var.playSoundEffect(0);
        o6b o6bVar = new o6b(da2Var.getContext(), this.c, 0L, this.d, null);
        o6bVar.m2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
        o6bVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // e61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(fc7 fc7Var, boolean z) {
        TLRPC.Document document;
        boolean z2;
        TLRPC.Document document2;
        qd qdVar;
        ArrayList arrayList = this.l0;
        arrayList.clear();
        this.m0 = null;
        this.g0 = null;
        TLRPC.MessageAction messageAction = fc7Var.k.action;
        int i = fc7Var.D;
        ImageReceiver imageReceiver = this.e;
        if (i == 34) {
            imageReceiver.v0 = true;
            imageReceiver.h1 = null;
            imageReceiver.e0(null);
            return;
        }
        boolean z3 = messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest;
        int i2 = -1;
        da2 da2Var = this.a;
        int i3 = this.c;
        int i4 = 0;
        if (!z3) {
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                if (starGift != null) {
                    document2 = c6c.e(starGift);
                    N(tL_messageActionStarGiftPurchaseOffer.gift);
                } else {
                    document2 = null;
                }
                boolean z4 = tL_messageActionStarGiftPurchaseOffer.expires_at < ConnectionsManager.getInstance(i3).getCurrentTime();
                if (!fc7Var.X3() && !tL_messageActionStarGiftPurchaseOffer.accepted && !tL_messageActionStarGiftPurchaseOffer.declined && !z4) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new nr0[]{new pr0(5, 2131749609, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new pr0(6, 2131749619, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new qd((nr0[][]) arrayList2.toArray(new nr0[arrayList2.size()][]), 0, (byte) 2);
                }
                z2 = 8;
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer.gift;
                if (starGift2 != null) {
                    document = c6c.e(starGift2);
                    N(starGift2);
                } else {
                    document = null;
                }
                this.g0 = tL_messageActionStarGiftOnchainOffer;
                this.h0 = t28.i(i3, tL_messageActionStarGiftOnchainOffer);
                this.i0 = -1;
                if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                    x35 x35Var = this.k0;
                    if (x35Var == null) {
                        x35Var = new x35(da2Var, 0.85f);
                        this.k0 = x35Var;
                    }
                    if (tL_messageActionStarGiftOnchainOffer.buyer || !(tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled)) {
                        x35Var.e((TL_stars.starGiftAttributeBackdrop) a9b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class), false, false);
                        z2 = 8;
                        this.k0.h(9, "#".concat(wi6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                        document2 = document;
                    } else {
                        x35Var.f(-698031);
                        this.k0.h(10, wi6.M0(2131749468, null), false);
                    }
                }
                z2 = 8;
                document2 = document;
            }
            qdVar = this.m0;
            if (qdVar != null) {
                int length = ((nr0[][]) qdVar.c).length;
                int i5 = 0;
                while (i5 < length) {
                    int length2 = ((nr0[][]) this.m0.c)[i5].length;
                    int i6 = i4;
                    while (i6 < length2) {
                        nr0 nr0Var = ((nr0[][]) this.m0.c)[i5][i6];
                        boolean z5 = z2;
                        dq0 dq0Var = new dq0(new hb7(da2Var, (byte) 25));
                        dq0Var.j = (pr0) nr0Var;
                        int c = nr0Var.c();
                        if (c != 0) {
                            Drawable drawable = da2Var.getResources().getDrawable(c);
                            dq0Var.t = drawable;
                            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                        }
                        dq0Var.f = bm.M(40.0f);
                        int i7 = dq0Var.g | 8;
                        dq0Var.g = i7;
                        int b = q7e.b(i7, 1, i6 == 0);
                        dq0Var.g = b;
                        dq0Var.g = q7e.b(b, 2, i6 == 1);
                        dq0Var.h = new dxb(nr0Var.d(), (TextPaint) da2Var.T("paintChatBotButton"));
                        arrayList.add(dq0Var);
                        i6++;
                        z2 = z5;
                        i2 = -1;
                    }
                    i5++;
                    i2 = -1;
                    i4 = 0;
                }
            }
            imageReceiver.o0(i4);
            imageReceiver.h1 = null;
            if (document2 == null) {
                O(fc7Var, document2, null);
                return;
            }
            return;
        }
        boolean z6 = ((TLRPC.TL_messageActionNoForwardsRequest) messageAction).expired || ((long) fc7Var.k.date) + pk7.u1(i3).n4.V.g(TimeUnit.SECONDS) < ((long) ConnectionsManager.getInstance(i3).getCurrentTime());
        if (!fc7Var.X3() && !z6) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new nr0[]{new pr0(7, 2131751370, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new pr0(8, 2131751371, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
            this.m0 = new qd((nr0[][]) arrayList3.toArray(new nr0[arrayList3.size()][]), 0, (byte) 2);
        }
        z2 = 8;
        document2 = null;
        qdVar = this.m0;
        if (qdVar != null) {
        }
        imageReceiver.o0(i4);
        imageReceiver.h1 = null;
        if (document2 == null) {
        }
    }

    @Override // e61
    public final void T(fc7 fc7Var) {
        if (fc7Var.D == 33) {
            this.n = Math.min(this.n, bm.M(220.0f));
            this.o = bm.M(78.0f);
        }
    }

    public final boolean W() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer == null || !this.h0) {
            return false;
        }
        long j = tL_messageActionStarGiftOnchainOffer.offer_id;
        Long l = (Long) t28.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && t28.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.c;
        return t28.k(i, j) || t28.m(i, j);
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = t28.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = wi6.M0(2131749450, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = wi6.M0(2131749449, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = wi6.M0(2131749454, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? wi6.M0(2131749452, null) : max == 0 ? wi6.M0(2131749451, null) : bm.W2(wi6.a0(null, null, 2131749488, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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

    @Override // e61, q8
    public final int j() {
        return super.j() + (this.m0 != null ? bm.M(44.0f) : 0);
    }

    @Override // e61, q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        if (this.m0 == null) {
            super.k(canvas, rectF, paint, paint2);
            return;
        }
        float M = bm.M(16.0f);
        float[] fArr = this.s0;
        Arrays.fill(fArr, M);
        float M2 = bm.M(6.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        this.r0.rewind();
        this.r0.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.r0, paint);
    }

    @Override // e61
    public final void l(CharSequence charSequence) {
        String G;
        fc7 fc7Var = this.i;
        TLRPC.MessageAction messageAction = fc7Var.k.action;
        boolean z = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i = this.c;
        CharSequence charSequence2 = null;
        if (z) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = t28.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    charSequence2 = wi6.M0(2131748448, null);
                } else {
                    charSequence2 = wi6.M0(tL_messageActionStarGiftOnchainOffer.buyer ? 2131749443 : 2131749469, null);
                }
            }
            n(null, null, X(t28.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer), false, charSequence2, 11, null, this.n, this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer);
            return;
        }
        int i2 = fc7Var.D;
        if (i2 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.M0(2131749573, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.M0(2131749570, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) bm.W2(wi6.M0(2131749572, null)));
                } else {
                    int i3 = max / 60;
                    int i4 = max / 3600;
                    if (i4 > 0) {
                        G = wi6.G(i4, "ShortHoursAgo", new Object[0]) + " " + wi6.G(i3 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = wi6.G(i3, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = xu2.l(1, 0, G);
                    }
                    j47.s(null, null, 2131749571, new Object[]{G}, spannableStringBuilder);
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
            String t = qi3.t(pk7.u1(i).Z1(Long.valueOf(fc7.E0(fc7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append(fc7Var.X3() ? wi6.M0(2131744964, null) : bm.W2(wi6.a0(null, null, 2131744967, t)));
            } else {
                spannableStringBuilder2.append(fc7Var.X3() ? wi6.M0(2131744953, null) : bm.W2(wi6.a0(null, null, 2131744956, t)));
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744974, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744973, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744972, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744971, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744963, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744962, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744961, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744960, null)));
            }
            n(null, null, spannableStringBuilder2, false, null, 11, null, this.n, false);
        }
    }

    @Override // e61
    public final void o(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return;
        }
        float f3 = this.k;
        float f4 = this.l;
        da2 da2Var = this.a;
        da2Var.e0(f3, f4);
        float f5 = 4.0f;
        float M = bm.M(4.0f) + this.p;
        float f6 = 2.0f;
        float M2 = (this.n - bm.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            dq0 dq0Var = (dq0) arrayList.get(i);
            float b = dq0Var.b();
            float M3 = (bm.M(f5) + M2) * i;
            float f7 = M3 + M2;
            RectF rectF = this.t0;
            rectF.set(M3, M, f7, dq0Var.f + M);
            canvas.save();
            if (b != 1.0f) {
                f = f5;
                canvas.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f5;
            }
            float M4 = bm.M(Math.min(6.75f, hqa.V0));
            float[] fArr = this.p0;
            Arrays.fill(fArr, M4);
            if ((dq0Var.g & 9) == 9) {
                float M5 = bm.M(hqa.V0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((dq0Var.g & 10) == 10) {
                float M6 = bm.M(hqa.V0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.q0.rewind();
            this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.q0, da2Var.R(1.0f, 1));
            canvas.save();
            canvas.clipPath(this.q0);
            tx9 tx9Var = dq0Var.s;
            if (tx9Var != null) {
                int i2 = (int) M;
                tx9Var.setBounds((int) M3, i2, (int) f7, dq0Var.f + i2);
                dq0Var.s.setAlpha(xw7.d4);
                dq0Var.s.draw(canvas);
            }
            canvas.restore();
            canvas.save();
            float M7 = dq0Var.t != null ? bm.M(26.0f) : 0;
            float y = xr1.y(M2 - (dq0Var.h.j() + (dq0Var.t != null ? bm.M(f) : 0)), M7, f6, M3);
            Drawable drawable = dq0Var.t;
            if (drawable != null) {
                int i3 = (int) y;
                f2 = f6;
                drawable.setBounds(i3, (int) (((dq0Var.f - bm.M(24.0f)) / f6) + M), bm.M(24.0f) + i3, bm.M(24.0f) + ((int) (((dq0Var.f - bm.M(24.0f)) / f2) + M)));
                dq0Var.t.setAlpha(dq0Var.m ? 128 : xw7.d4);
                dq0Var.t.draw(canvas);
                y += M7;
            } else {
                f2 = f6;
            }
            dq0Var.h.p = Math.max(1, (((int) M2) - bm.M(15.0f)) - r4);
            dq0Var.h.f(canvas, y, (bm.M(40.0f) / f2) + M, dq0Var.m ? 0.5f : 1.0f);
            canvas.restore();
            canvas.restore();
            i++;
            f5 = f;
            f6 = f2;
        }
    }

    @Override // e61
    public final void r(Canvas canvas, fc7 fc7Var) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.k0 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + bm.M(10.0f) + bm.M(1.9805f);
            int M2 = (int) ((M + bm.M(48.0f)) - bm.M(40.800003f));
            int M3 = (int) ((this.v - bm.M(10.0f)) - bm.M(1.7f));
            this.k0.setBounds(M2 - bm.M(39.0f), M3, M2, bm.M(42.6f) + M3);
            this.k0.draw(canvas);
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
        byte b = 1;
        da2 da2Var = this.a;
        if (tL_messageActionStarGiftOnchainOffer2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                da2Var.post(new b08(this, this.i, b));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 == null || !this.h0 || this.i == null || this.H == null) {
            return;
        }
        HashMap hashMap = t28.a;
        int i = tL_messageActionStarGiftOnchainOffer3.expires_at;
        int i2 = this.c;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.i0;
        if (max <= 0) {
            if (i3 != 0) {
                this.i0 = 0;
                this.h0 = t28.i(i2, this.g0);
                da2Var.post(new b08(this, this.i, b));
                return;
            }
            return;
        }
        if (max != i3) {
            this.i0 = max;
            this.H.a(this.H.c, this.g, X(t28.d(this.g0), this.g0));
        }
        da2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // e61
    public final int t(fc7 fc7Var) {
        if (fc7Var.D == 33) {
            return bm.M(78.0f);
        }
        return 0;
    }

    @Override // e61
    public final float w(fc7 fc7Var) {
        return fc7Var.D == 35 ? 1.2f : 1.0f;
    }

    @Override // e61
    public final float y() {
        if (this.g0 != null) {
            return this.a.T("paintChatActionText").getTextSize();
        }
        fc7 fc7Var = this.i;
        return (fc7Var == null || fc7Var.D != 35) ? super.y() : bm.M(14.3f);
    }
}
