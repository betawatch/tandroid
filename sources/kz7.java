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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kz7 extends h61 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public k35 k0;
    public final ArrayList l0;
    public qd m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public kz7(cf2 cf2Var, int i, rxb rxbVar) {
        super(cf2Var, i, rxbVar);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.I2(str, false, bm.M(6.0f), -bm.M(1.3f), 0.8f, org.telegram.messenger.beta.R.drawable.floating_check));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new hi3(bm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            iw1.p();
            spannableStringBuilder.setSpan(iw1.g(bm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // h61
    public final boolean A() {
        xa7 xa7Var = this.i;
        return xa7Var != null && xa7Var.D == 33;
    }

    @Override // h61
    public final boolean B() {
        xa7 xa7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (xa7Var = this.i) != null && xa7Var.D == 33) ? false : true;
    }

    @Override // h61
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return tL_messageActionStarGiftOnchainOffer != null && this.h0 && a18.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id);
    }

    @Override // h61
    public final boolean E(float f, float f2) {
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == 33 && this.s.contains(f, f2)) {
            return this.M == null || !this.t.contains(f, f2);
        }
        return false;
    }

    @Override // h61
    public final boolean F(xa7 xa7Var) {
        return true;
    }

    @Override // h61
    public final void I(xa7 xa7Var, im1 im1Var) {
        if (this.g0 == null) {
            return;
        }
        ea2 ea2Var = this.a;
        ea2Var.playSoundEffect(0);
        e v = im1Var != null ? im1Var.v() : LaunchActivity.S();
        if (v != null) {
            final m41 b0 = m41.b0(v);
            if (this.g0.buyer) {
                final Context context = ea2Var.getContext();
                int f1 = xa7Var.f1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = a18.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (a18.b(j)) {
                    TL_stars.cancelStarGiftOnchainOffer cancelstargiftonchainoffer = new TL_stars.cancelStarGiftOnchainOffer();
                    cancelstargiftonchainoffer.offer_msg_id = f1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    tc tcVar = new tc((byte) 0);
                    final rxb rxbVar = this.d;
                    connectionsManager.sendRequestTyped(cancelstargiftonchainoffer, tcVar, new jmc() { // from class: y08
                        @Override // jmc
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            rxb rxbVar2 = rxbVar;
                            m41 m41Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                a18.g(j2);
                                s18.w(context2, i2, rxbVar2, m41Var, tL_error, null);
                                return;
                            }
                            u85 p = a18.p(context2, rxbVar2, m41Var, i2, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                a18.g(j2);
                                return;
                            }
                            ty7 ty7Var = new ty7(context2, i2, tL_messageActionStarGiftOnchainOffer, tL_payments_starGiftOnchainOfferTx, p, rxbVar2, m41Var);
                            int i3 = r08.u2;
                            boolean[] zArr = new boolean[1];
                            cj7 cj7Var = new cj7(zArr, new Runnable[]{c.D(i2).k(p, new p(zArr, cj7Var, ty7Var, (byte) 23))}, ty7Var, (byte) 22);
                            bm.g3(cj7Var, 5000L);
                        }
                    });
                }
            } else {
                final Context context2 = ea2Var.getContext();
                final int f12 = xa7Var.f1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = a18.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (a18.k(i2, j2)) {
                    a18.r(b0);
                } else if (a18.b(j2)) {
                    TL_stars.acceptStarGiftOnchainOffer acceptstargiftonchainoffer = new TL_stars.acceptStarGiftOnchainOffer();
                    acceptstargiftonchainoffer.offer_msg_id = f12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    tc tcVar2 = new tc((byte) 0);
                    final rxb rxbVar2 = this.d;
                    connectionsManager2.sendRequestTyped(acceptstargiftonchainoffer, tcVar2, new jmc() { // from class: x08
                        @Override // jmc
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            rxb rxbVar3 = rxbVar2;
                            int i3 = i2;
                            m41 m41Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                a18.g(j3);
                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                    s18.w(context3, i3, rxbVar3, m41Var, tL_error, null);
                                    return;
                                } else {
                                    s18.u(context3, rxbVar3, fi6.M0(2131749481, null), null);
                                    return;
                                }
                            }
                            u85 p = a18.p(context3, rxbVar3, m41Var, i3, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                a18.g(j3);
                                return;
                            }
                            TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                            if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                try {
                                    u85 b = u85.b(tL_payments_starGiftOnchainOfferTxMessage);
                                    List list = b.g;
                                    if (list == null) {
                                        list = Collections.singletonList(b);
                                    }
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        } else if (((u85) it.next()).e != 3) {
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
                            String j4 = starGift != null ? s18.j(starGift) : "";
                            r08 r08Var = new r08(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, rxbVar3);
                            r08Var.b1(bm.V2(fi6.a0(null, null, 2131749497, j4, s18.n(tL_messageActionStarGiftOnchainOffer3.amount))), fi6.M0(2131749496, null));
                            String M0 = fi6.M0(2131749463, null);
                            SpannableStringBuilder o = s18.o(tL_messageActionStarGiftOnchainOffer3.amount);
                            ctb ctbVar = r08Var.U1;
                            ctbVar.g(M0, o, null, null);
                            s18.c(r08Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, rxbVar3);
                            TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                            if (starGift2 != null) {
                                s18.b(r08Var, starGift2);
                                if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                    ctbVar.g(fi6.M0(2131750251, null), fi6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(fi6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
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
                            a18.j(j5, Long.MAX_VALUE);
                            r08Var.setOnDismissListener(new u08(zArr, j5, (byte) 1));
                            r08Var.q2.setVisibility(0);
                            String M02 = fi6.M0(2131749533, null);
                            r01 r01Var = new r01(context3, i3, f12, tL_messageActionStarGiftOnchainOffer3, rxbVar3, r08Var);
                            o61 o61Var = r08Var.X1;
                            o61Var.i(M02, false, true);
                            o61Var.setOnClickListener(new cy5(r08Var, r01Var, (byte) 16));
                            int i4 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                            in6 in6Var = new in6((byte) 9);
                            r08Var.i2 = i4;
                            r08Var.j2 = in6Var;
                            r08Var.W0();
                            r08Var.Y0(fi6.M0(2131749500, null));
                            r08Var.l2 = 2131749543;
                            r08Var.Z0(p);
                            String str = j4;
                            r08Var.X0(new de7((Object) zArr, j5, i3, (Object) str, (byte) 15), new zu0(str, j5, i3, tL_messageActionStarGiftOnchainOffer3), new s08(context3, i3, rxbVar3, r08Var, (byte) 0));
                            r08Var.show();
                        }
                    });
                }
            }
        }
        ea2Var.invalidate();
    }

    @Override // h61
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        rr0 rr0Var;
        TLRPC.Message message;
        TLRPC.Message message2;
        long j;
        long j2;
        int i2;
        e eVar;
        TLObject M0;
        rxb rxbVar;
        int i3;
        SpannableStringBuilder V2;
        boolean z;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return false;
        }
        float f3 = 4.0f;
        float M = bm.M(4.0f) + this.p;
        float M2 = (this.n - bm.M(4.0f)) / 2.0f;
        int action = motionEvent.getAction();
        rxb rxbVar2 = this.d;
        int i4 = -1;
        ea2 ea2Var = this.a;
        if (action == 0) {
            this.n0 = -1;
            int i5 = 0;
            while (i5 < arrayList.size()) {
                fq0 fq0Var = (fq0) arrayList.get(i5);
                float M3 = (bm.M(f3) + M2) * i5;
                RectF rectF = bm.P;
                rectF.set(M3, M, M3 + M2, fq0Var.f + M);
                if (rectF.contains(f, f2)) {
                    this.n0 = i5;
                    ea2Var.Y();
                    if (fq0Var.s == null) {
                        tv9 V = vxb.V(vxb.u0(vxb.Yc, rxbVar2), 6, 6);
                        fq0Var.s = V;
                        V.setCallback(ea2Var);
                    }
                    fq0Var.s.setHotspot(f, f2);
                    fq0Var.s.setState(this.o0);
                    fq0Var.c(!fq0Var.m);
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
            fq0 fq0Var2 = (fq0) arrayList.get(i);
            tv9 tv9Var = fq0Var2.s;
            if (tv9Var != null) {
                tv9Var.setState(StateSet.NOTHING);
            }
            fq0Var2.c(false);
            this.n0 = -1;
            ea2Var.Y();
            return false;
        }
        if (this.n0 == -1) {
            return false;
        }
        ea2Var.playSoundEffect(0);
        fq0 fq0Var3 = (fq0) arrayList.get(this.n0);
        tv9 tv9Var2 = fq0Var3.s;
        if (tv9Var2 != null) {
            tv9Var2.setState(StateSet.NOTHING);
        }
        fq0Var3.c(false);
        if (ea2Var.getDelegate() != null && !fq0Var3.m && (rr0Var = fq0Var3.j) != null) {
            final xa7 xa7Var = this.i;
            if (xa7Var != null) {
                im1 delegate = ea2Var.getDelegate();
                byte b = rr0Var.a;
                if (b == 5) {
                    e v = delegate != null ? delegate.v() : null;
                    if (v != null) {
                        dk.s0(v, fi6.M0(2131749622, null), bm.V2(fi6.a0(null, null, 2131749623, ri3.s(xa7.B0(xa7Var.k)))), fi6.M0(2131749624, null), true, new cj7(this, xa7Var, v, (byte) 21));
                    }
                } else if (b == 6) {
                    TLRPC.Message message3 = xa7Var.k;
                    if (message3 != null) {
                        TLRPC.MessageAction messageAction = message3.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                            e Q = LaunchActivity.Q();
                            Context context = ea2Var.getContext();
                            long B0 = xa7.B0(xa7Var.k);
                            int f1 = xa7Var.f1();
                            int[] iArr = e25.C1;
                            ik n = ik.n(tL_messageActionStarGiftPurchaseOffer.price);
                            jk jkVar = n.a;
                            int i6 = this.c;
                            jk jkVar2 = jk.a;
                            ik j3 = ik.j((n.b * (jkVar == jkVar2 ? ij7.s1(i6).n4.m.f() : ij7.s1(i6).n4.n.f())) / 1000, jkVar);
                            TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String m = a37.m(starGift.num, ',', sb);
                            if (B0 >= 0) {
                                j = 0;
                                M0 = ij7.s1(i6).X1(Long.valueOf(B0));
                                j2 = B0;
                                i2 = f1;
                                eVar = Q;
                            } else {
                                j = 0;
                                j2 = B0;
                                i2 = f1;
                                eVar = Q;
                                M0 = ij7.s1(i6).M0(Long.valueOf(-j2));
                            }
                            TLObject tLObject = M0;
                            String d = n.d();
                            String d2 = j3.d();
                            boolean z2 = jkVar == jk.b;
                            LinearLayout i7 = ms9.i(context, 1);
                            boolean z3 = z2;
                            i7.addView(new p3b(context, starGift, tLObject), x2f.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            xyb.X(textView, vxb.d5, rxbVar2);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(bm.V2(jkVar == jkVar2 ? fi6.a0(null, null, 2131749600, d, ri3.s(j2), m, d2) : fi6.a0(null, null, 2131749599, d, ri3.s(j2), m, d2)));
                            i7.addView(textView, x2f.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            ctb ctbVar = new ctb(context, rxbVar2);
                            frameLayout.addView(ctbVar, x2f.e(-1, -1, ov7.D1));
                            p4b.U0(ctbVar, a7b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                            p4b.U0(ctbVar, a7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                            p4b.U0(ctbVar, a7b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                            i7.addView(frameLayout, x2f.t(-1, -2, 48, 23, 16, 23, 4));
                            ik k = ik.k(starGift.value_usd_amount / Math.pow(10.0d, mj0.h().g("USD")), jkVar);
                            if (k.c() <= 0.0d || starGift.value_usd_amount <= j) {
                                rxbVar = rxbVar2;
                            } else {
                                rxbVar = rxbVar2;
                                if (k.b >= j3.b) {
                                    int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                    V2 = bm.V2(fi6.a0(null, null, 2131749649, ds1.q(round, "%"), starGift.title));
                                    z = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    V2 = bm.V2(fi6.a0(null, null, 2131749652, ds1.q((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                    z = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(V2);
                                xyb.X(textView2, z ? vxb.j7 : vxb.s6, rxbVar);
                                i7.addView(textView2, x2f.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                            alertDialog$Builder.n(i7);
                            alertDialog$Builder.j(g9b.W0(fi6.a0(null, null, 2131749617, d2), z3), new uu3(i2, i6, eVar));
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        e v2 = delegate != null ? delegate.v() : null;
                        if (v2 != null && (message2 = xa7Var.k) != null) {
                            TLRPC.MessageAction messageAction2 = message2.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                final byte b2 = 0;
                                dk.s0(v2, fi6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131745019 : 2131745008, null), fi6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131745020 : 2131745009, null), fi6.M0(2131745025, null), false, new Runnable(this) { // from class: jz7
                                    public final /* synthetic */ kz7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                        xa7 xa7Var2 = xa7Var;
                                        kz7 kz7Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                ij7.s1(kz7Var.c).s5(xa7.B0(xa7Var2.k), xa7Var2.f1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                break;
                                            default:
                                                ij7.s1(kz7Var.c).s5(xa7.B0(xa7Var2.k), xa7Var2.f1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        e v3 = delegate != null ? delegate.v() : null;
                        if (v3 != null && (message = xa7Var.k) != null) {
                            TLRPC.MessageAction messageAction3 = message.action;
                            if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                final byte b3 = 1;
                                dk.s0(v3, fi6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131745019 : 2131745008, null), fi6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131745018 : 2131745007, null), fi6.M0(2131745025, null), false, new Runnable(this) { // from class: jz7
                                    public final /* synthetic */ kz7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                        xa7 xa7Var2 = xa7Var;
                                        kz7 kz7Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                ij7.s1(kz7Var.c).s5(xa7.B0(xa7Var2.k), xa7Var2.f1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                break;
                                            default:
                                                ij7.s1(kz7Var.c).s5(xa7.B0(xa7Var2.k), xa7Var2.f1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
        ea2Var.Y();
        return false;
    }

    @Override // h61
    public final void K(xa7 xa7Var, im1 im1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = xa7Var.D;
        ea2 ea2Var = this.a;
        if (i != 33) {
            if (im1Var != null) {
                im1Var.s(ea2Var);
                ea2Var.playSoundEffect(0);
                return;
            }
            return;
        }
        xa7 xa7Var2 = this.i;
        if (xa7Var2 == null || (message = xa7Var2.k) == null) {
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
        ea2Var.playSoundEffect(0);
        p4b p4bVar = new p4b(ea2Var.getContext(), this.c, 0L, this.d, null);
        p4bVar.i2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
        p4bVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // h61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(xa7 xa7Var, boolean z) {
        TLRPC.Document document;
        boolean z2;
        TLRPC.Document document2;
        qd qdVar;
        ArrayList arrayList = this.l0;
        arrayList.clear();
        this.m0 = null;
        this.g0 = null;
        TLRPC.MessageAction messageAction = xa7Var.k.action;
        int i = xa7Var.D;
        ImageReceiver imageReceiver = this.e;
        if (i == 34) {
            imageReceiver.v0 = true;
            imageReceiver.h1 = null;
            imageReceiver.g0(null);
            return;
        }
        boolean z3 = messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest;
        int i2 = -1;
        ea2 ea2Var = this.a;
        int i3 = this.c;
        int i4 = 0;
        if (!z3) {
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                if (starGift != null) {
                    document2 = b3c.e(starGift);
                    N(tL_messageActionStarGiftPurchaseOffer.gift);
                } else {
                    document2 = null;
                }
                boolean z4 = tL_messageActionStarGiftPurchaseOffer.expires_at < ConnectionsManager.getInstance(i3).getCurrentTime();
                if (!xa7Var.P3() && !tL_messageActionStarGiftPurchaseOffer.accepted && !tL_messageActionStarGiftPurchaseOffer.declined && !z4) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new pr0[]{new rr0(5, 2131749646, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new rr0(6, 2131749656, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new qd((pr0[][]) arrayList2.toArray(new pr0[arrayList2.size()][]), 0, (byte) 2);
                }
                z2 = 8;
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer.gift;
                if (starGift2 != null) {
                    document = b3c.e(starGift2);
                    N(starGift2);
                } else {
                    document = null;
                }
                this.g0 = tL_messageActionStarGiftOnchainOffer;
                this.h0 = a18.i(i3, tL_messageActionStarGiftOnchainOffer);
                this.i0 = -1;
                if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                    k35 k35Var = this.k0;
                    if (k35Var == null) {
                        k35Var = new k35(ea2Var, 0.85f);
                        this.k0 = k35Var;
                    }
                    if (tL_messageActionStarGiftOnchainOffer.buyer || !(tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled)) {
                        k35Var.e((TL_stars.starGiftAttributeBackdrop) a7b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class), false, false);
                        z2 = 8;
                        this.k0.h(9, "#".concat(fi6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                        document2 = document;
                    } else {
                        k35Var.f(-698031);
                        this.k0.h(10, fi6.M0(2131749505, null), false);
                    }
                }
                z2 = 8;
                document2 = document;
            }
            qdVar = this.m0;
            if (qdVar != null) {
                int length = ((pr0[][]) qdVar.c).length;
                int i5 = 0;
                while (i5 < length) {
                    int length2 = ((pr0[][]) this.m0.c)[i5].length;
                    int i6 = i4;
                    while (i6 < length2) {
                        pr0 pr0Var = ((pr0[][]) this.m0.c)[i5][i6];
                        boolean z5 = z2;
                        fq0 fq0Var = new fq0(new z97(ea2Var, (byte) 25));
                        fq0Var.j = (rr0) pr0Var;
                        int c = pr0Var.c();
                        if (c != 0) {
                            Drawable drawable = ea2Var.getResources().getDrawable(c);
                            fq0Var.t = drawable;
                            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                        }
                        fq0Var.f = bm.M(40.0f);
                        int i7 = fq0Var.g | 8;
                        fq0Var.g = i7;
                        int b = z3e.b(i7, 1, i6 == 0);
                        fq0Var.g = b;
                        fq0Var.g = z3e.b(b, 2, i6 == 1);
                        fq0Var.h = new mub(pr0Var.d(), (TextPaint) ea2Var.U("paintChatBotButton"));
                        arrayList.add(fq0Var);
                        i6++;
                        z2 = z5;
                        i2 = -1;
                    }
                    i5++;
                    i2 = -1;
                    i4 = 0;
                }
            }
            imageReceiver.q0(i4);
            imageReceiver.h1 = null;
            if (document2 == null) {
                O(xa7Var, document2, null);
                return;
            }
            return;
        }
        boolean z6 = ((TLRPC.TL_messageActionNoForwardsRequest) messageAction).expired || ((long) xa7Var.k.date) + ij7.s1(i3).n4.Q.g(TimeUnit.SECONDS) < ((long) ConnectionsManager.getInstance(i3).getCurrentTime());
        if (!xa7Var.P3() && !z6) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new pr0[]{new rr0(7, 2131751373, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new rr0(8, 2131751374, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
            this.m0 = new qd((pr0[][]) arrayList3.toArray(new pr0[arrayList3.size()][]), 0, (byte) 2);
        }
        z2 = 8;
        document2 = null;
        qdVar = this.m0;
        if (qdVar != null) {
        }
        imageReceiver.q0(i4);
        imageReceiver.h1 = null;
        if (document2 == null) {
        }
    }

    @Override // h61
    public final void T(xa7 xa7Var) {
        if (xa7Var.D == 33) {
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
        Long l = (Long) a18.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && a18.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.c;
        return a18.k(i, j) || a18.m(i, j);
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = a18.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = fi6.M0(2131749487, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = fi6.M0(2131749486, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = fi6.M0(2131749491, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? fi6.M0(2131749489, null) : max == 0 ? fi6.M0(2131749488, null) : bm.V2(fi6.a0(null, null, 2131749525, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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

    @Override // h61, q8
    public final int j() {
        return super.j() + (this.m0 != null ? bm.M(44.0f) : 0);
    }

    @Override // h61, q8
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

    @Override // h61
    public final void l(CharSequence charSequence) {
        String G;
        xa7 xa7Var = this.i;
        TLRPC.MessageAction messageAction = xa7Var.k.action;
        boolean z = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i = this.c;
        CharSequence charSequence2 = null;
        if (z) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = a18.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    charSequence2 = fi6.M0(2131748497, null);
                } else {
                    charSequence2 = fi6.M0(tL_messageActionStarGiftOnchainOffer.buyer ? 2131749480 : 2131749506, null);
                }
            }
            n(null, null, X(a18.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer), false, charSequence2, 11, null, this.n, this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer);
            return;
        }
        int i2 = xa7Var.D;
        if (i2 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.M0(2131749610, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.M0(2131749607, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) bm.V2(fi6.M0(2131749609, null)));
                } else {
                    int i3 = max / 60;
                    int i4 = max / 3600;
                    if (i4 > 0) {
                        G = fi6.G(i4, "ShortHoursAgo", new Object[0]) + " " + fi6.G(i3 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = fi6.G(i3, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = zu2.l(1, 0, G);
                    }
                    a37.s(null, null, 2131749608, new Object[]{G}, spannableStringBuilder);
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
            String t = ri3.t(ij7.s1(i).X1(Long.valueOf(xa7.B0(xa7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append(xa7Var.P3() ? fi6.M0(2131745014, null) : bm.V2(fi6.a0(null, null, 2131745017, t)));
            } else {
                spannableStringBuilder2.append(xa7Var.P3() ? fi6.M0(2131745003, null) : bm.V2(fi6.a0(null, null, 2131745006, t)));
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745024, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745023, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745022, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745021, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745013, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745012, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745011, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745010, null)));
            }
            n(null, null, spannableStringBuilder2, false, null, 11, null, this.n, false);
        }
    }

    @Override // h61
    public final void o(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return;
        }
        float f3 = this.k;
        float f4 = this.l;
        ea2 ea2Var = this.a;
        ea2Var.f0(f3, f4);
        float f5 = 4.0f;
        float M = bm.M(4.0f) + this.p;
        float f6 = 2.0f;
        float M2 = (this.n - bm.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            fq0 fq0Var = (fq0) arrayList.get(i);
            float b = fq0Var.b();
            float M3 = (bm.M(f5) + M2) * i;
            float f7 = M3 + M2;
            RectF rectF = this.t0;
            rectF.set(M3, M, f7, fq0Var.f + M);
            canvas.save();
            if (b != 1.0f) {
                f = f5;
                canvas.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f5;
            }
            float M4 = bm.M(Math.min(6.75f, doa.U0));
            float[] fArr = this.p0;
            Arrays.fill(fArr, M4);
            if ((fq0Var.g & 9) == 9) {
                float M5 = bm.M(doa.U0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((fq0Var.g & 10) == 10) {
                float M6 = bm.M(doa.U0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.q0.rewind();
            this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.q0, ea2Var.S(1.0f, 1));
            canvas.save();
            canvas.clipPath(this.q0);
            tv9 tv9Var = fq0Var.s;
            if (tv9Var != null) {
                int i2 = (int) M;
                tv9Var.setBounds((int) M3, i2, (int) f7, fq0Var.f + i2);
                fq0Var.s.setAlpha(ov7.d4);
                fq0Var.s.draw(canvas);
            }
            canvas.restore();
            canvas.save();
            float M7 = fq0Var.t != null ? bm.M(26.0f) : 0;
            float y = ds1.y(M2 - (fq0Var.h.j() + (fq0Var.t != null ? bm.M(f) : 0)), M7, f6, M3);
            Drawable drawable = fq0Var.t;
            if (drawable != null) {
                int i3 = (int) y;
                f2 = f6;
                drawable.setBounds(i3, (int) (((fq0Var.f - bm.M(24.0f)) / f6) + M), bm.M(24.0f) + i3, bm.M(24.0f) + ((int) (((fq0Var.f - bm.M(24.0f)) / f2) + M)));
                fq0Var.t.setAlpha(fq0Var.m ? 128 : ov7.d4);
                fq0Var.t.draw(canvas);
                y += M7;
            } else {
                f2 = f6;
            }
            fq0Var.h.p = Math.max(1, (((int) M2) - bm.M(15.0f)) - r4);
            fq0Var.h.f(canvas, y, (bm.M(40.0f) / f2) + M, fq0Var.m ? 0.5f : 1.0f);
            canvas.restore();
            canvas.restore();
            i++;
            f5 = f;
            f6 = f2;
        }
    }

    @Override // h61
    public final void r(Canvas canvas, xa7 xa7Var) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.k0 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + bm.M(10.0f) + bm.M(1.9805f);
            int M2 = (int) ((M + bm.M(48.0f)) - bm.M(40.800003f));
            int M3 = (int) ((this.v - bm.M(10.0f)) - bm.M(1.7f));
            this.k0.setBounds(M2 - bm.M(39.0f), M3, M2, bm.M(42.6f) + M3);
            this.k0.draw(canvas);
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
        ea2 ea2Var = this.a;
        if (tL_messageActionStarGiftOnchainOffer2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                ea2Var.post(new cl7(this, this.i, (byte) 27));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 == null || !this.h0 || this.i == null || this.H == null) {
            return;
        }
        HashMap hashMap = a18.a;
        int i = tL_messageActionStarGiftOnchainOffer3.expires_at;
        int i2 = this.c;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.i0;
        if (max <= 0) {
            if (i3 != 0) {
                this.i0 = 0;
                this.h0 = a18.i(i2, this.g0);
                ea2Var.post(new cl7(this, this.i, (byte) 27));
                return;
            }
            return;
        }
        if (max != i3) {
            this.i0 = max;
            this.H.a(this.H.c, this.g, X(a18.d(this.g0), this.g0));
        }
        ea2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // h61
    public final int t(xa7 xa7Var) {
        if (xa7Var.D == 33) {
            return bm.M(78.0f);
        }
        return 0;
    }

    @Override // h61
    public final float w(xa7 xa7Var) {
        return xa7Var.D == 35 ? 1.2f : 1.0f;
    }

    @Override // h61
    public final float y() {
        if (this.g0 != null) {
            return this.a.U("paintChatActionText").getTextSize();
        }
        xa7 xa7Var = this.i;
        return (xa7Var == null || xa7Var.D != 35) ? super.y() : bm.M(14.3f);
    }
}
