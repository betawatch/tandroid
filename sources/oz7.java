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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oz7 extends h61 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public n35 k0;
    public final ArrayList l0;
    public qd m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public oz7(cf2 cf2Var, int i, ayb aybVar) {
        super(cf2Var, i, aybVar);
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
        spannableStringBuilder.setSpan(new ii3(bm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            iw1.p();
            spannableStringBuilder.setSpan(iw1.g(bm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // h61
    public final boolean A() {
        bb7 bb7Var = this.i;
        return bb7Var != null && bb7Var.D == 33;
    }

    @Override // h61
    public final boolean B() {
        bb7 bb7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (bb7Var = this.i) != null && bb7Var.D == 33) ? false : true;
    }

    @Override // h61
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return tL_messageActionStarGiftOnchainOffer != null && this.h0 && e18.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id);
    }

    @Override // h61
    public final boolean E(float f, float f2) {
        bb7 bb7Var = this.i;
        if (bb7Var != null && bb7Var.D == 33 && this.s.contains(f, f2)) {
            return this.M == null || !this.t.contains(f, f2);
        }
        return false;
    }

    @Override // h61
    public final boolean F(bb7 bb7Var) {
        return true;
    }

    @Override // h61
    public final void I(bb7 bb7Var, im1 im1Var) {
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
                int f1 = bb7Var.f1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = e18.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (e18.b(j)) {
                    TL_stars.cancelStarGiftOnchainOffer cancelstargiftonchainoffer = new TL_stars.cancelStarGiftOnchainOffer();
                    cancelstargiftonchainoffer.offer_msg_id = f1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    tc tcVar = new tc((byte) 0);
                    final ayb aybVar = this.d;
                    connectionsManager.sendRequestTyped(cancelstargiftonchainoffer, tcVar, new smc() { // from class: c18
                        @Override // smc
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            ayb aybVar2 = aybVar;
                            m41 m41Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                e18.g(j2);
                                w18.w(context2, i2, aybVar2, m41Var, tL_error, null);
                                return;
                            }
                            x85 p = e18.p(context2, aybVar2, m41Var, i2, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                e18.g(j2);
                                return;
                            }
                            xy7 xy7Var = new xy7(context2, i2, tL_messageActionStarGiftOnchainOffer, tL_payments_starGiftOnchainOfferTx, p, aybVar2, m41Var);
                            int i3 = v08.u2;
                            boolean[] zArr = new boolean[1];
                            gj7 gj7Var = new gj7(zArr, new Runnable[]{c.D(i2).k(p, new p(zArr, gj7Var, xy7Var, (byte) 23))}, xy7Var, (byte) 22);
                            bm.g3(gj7Var, 5000L);
                        }
                    });
                }
            } else {
                final Context context2 = ea2Var.getContext();
                final int f12 = bb7Var.f1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = e18.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (e18.k(i2, j2)) {
                    e18.r(b0);
                } else if (e18.b(j2)) {
                    TL_stars.acceptStarGiftOnchainOffer acceptstargiftonchainoffer = new TL_stars.acceptStarGiftOnchainOffer();
                    acceptstargiftonchainoffer.offer_msg_id = f12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    tc tcVar2 = new tc((byte) 0);
                    final ayb aybVar2 = this.d;
                    connectionsManager2.sendRequestTyped(acceptstargiftonchainoffer, tcVar2, new smc() { // from class: b18
                        @Override // smc
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            ayb aybVar3 = aybVar2;
                            int i3 = i2;
                            m41 m41Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                e18.g(j3);
                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                    w18.w(context3, i3, aybVar3, m41Var, tL_error, null);
                                    return;
                                } else {
                                    w18.u(context3, aybVar3, ii6.M0(2131749481, null), null);
                                    return;
                                }
                            }
                            x85 p = e18.p(context3, aybVar3, m41Var, i3, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                e18.g(j3);
                                return;
                            }
                            TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                            if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                try {
                                    x85 b = x85.b(tL_payments_starGiftOnchainOfferTxMessage);
                                    List list = b.g;
                                    if (list == null) {
                                        list = Collections.singletonList(b);
                                    }
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        } else if (((x85) it.next()).e != 3) {
                                            b = null;
                                            break;
                                        }
                                    }
                                    p.f = b;
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                            }
                            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = tL_messageActionStarGiftOnchainOffer2;
                            TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer3.gift;
                            String j4 = starGift != null ? w18.j(starGift) : "";
                            v08 v08Var = new v08(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, aybVar3);
                            v08Var.b1(bm.V2(ii6.a0(null, null, 2131749497, j4, w18.n(tL_messageActionStarGiftOnchainOffer3.amount))), ii6.M0(2131749496, null));
                            String M0 = ii6.M0(2131749463, null);
                            SpannableStringBuilder o = w18.o(tL_messageActionStarGiftOnchainOffer3.amount);
                            mtb mtbVar = v08Var.U1;
                            mtbVar.g(M0, o, null, null);
                            w18.c(v08Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, aybVar3);
                            TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                            if (starGift2 != null) {
                                w18.b(v08Var, starGift2);
                                if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                    mtbVar.g(ii6.M0(2131750251, null), ii6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(ii6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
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
                            e18.j(j5, Long.MAX_VALUE);
                            v08Var.setOnDismissListener(new y08(zArr, j5, (byte) 1));
                            v08Var.q2.setVisibility(0);
                            String M02 = ii6.M0(2131749533, null);
                            r01 r01Var = new r01(context3, i3, f12, tL_messageActionStarGiftOnchainOffer3, aybVar3, v08Var);
                            o61 o61Var = v08Var.X1;
                            o61Var.i(M02, false, true);
                            o61Var.setOnClickListener(new fy5(v08Var, r01Var, (byte) 16));
                            int i4 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                            ln6 ln6Var = new ln6((byte) 9);
                            v08Var.i2 = i4;
                            v08Var.j2 = ln6Var;
                            v08Var.W0();
                            v08Var.Y0(ii6.M0(2131749500, null));
                            v08Var.l2 = 2131749543;
                            v08Var.Z0(p);
                            String str = j4;
                            v08Var.X0(new he7((Object) zArr, j5, i3, (Object) str, (byte) 15), new zu0(str, j5, i3, tL_messageActionStarGiftOnchainOffer3), new w08(context3, i3, aybVar3, v08Var, (byte) 0));
                            v08Var.show();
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
        ayb aybVar;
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
        ayb aybVar2 = this.d;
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
                        xv9 V = eyb.V(eyb.u0(eyb.Yc, aybVar2), 6, 6);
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
            xv9 xv9Var = fq0Var2.s;
            if (xv9Var != null) {
                xv9Var.setState(StateSet.NOTHING);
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
        xv9 xv9Var2 = fq0Var3.s;
        if (xv9Var2 != null) {
            xv9Var2.setState(StateSet.NOTHING);
        }
        fq0Var3.c(false);
        if (ea2Var.getDelegate() != null && !fq0Var3.m && (rr0Var = fq0Var3.j) != null) {
            final bb7 bb7Var = this.i;
            if (bb7Var != null) {
                im1 delegate = ea2Var.getDelegate();
                byte b = rr0Var.a;
                if (b == 5) {
                    e v = delegate != null ? delegate.v() : null;
                    if (v != null) {
                        dk.s0(v, ii6.M0(2131749622, null), bm.V2(ii6.a0(null, null, 2131749623, si3.s(bb7.B0(bb7Var.k)))), ii6.M0(2131749624, null), true, new gj7(this, bb7Var, v, (byte) 21));
                    }
                } else if (b == 6) {
                    TLRPC.Message message3 = bb7Var.k;
                    if (message3 != null) {
                        TLRPC.MessageAction messageAction = message3.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                            e Q = LaunchActivity.Q();
                            Context context = ea2Var.getContext();
                            long B0 = bb7.B0(bb7Var.k);
                            int f1 = bb7Var.f1();
                            int[] iArr = h25.C1;
                            ik n = ik.n(tL_messageActionStarGiftPurchaseOffer.price);
                            jk jkVar = n.a;
                            int i6 = this.c;
                            jk jkVar2 = jk.a;
                            ik j3 = ik.j((n.b * (jkVar == jkVar2 ? mj7.s1(i6).n4.m.f() : mj7.s1(i6).n4.n.f())) / 1000, jkVar);
                            TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String m = e37.m(starGift.num, ',', sb);
                            if (B0 >= 0) {
                                j = 0;
                                M0 = mj7.s1(i6).X1(Long.valueOf(B0));
                                j2 = B0;
                                i2 = f1;
                                eVar = Q;
                            } else {
                                j = 0;
                                j2 = B0;
                                i2 = f1;
                                eVar = Q;
                                M0 = mj7.s1(i6).M0(Long.valueOf(-j2));
                            }
                            TLObject tLObject = M0;
                            String d = n.d();
                            String d2 = j3.d();
                            boolean z2 = jkVar == jk.b;
                            LinearLayout i7 = qs9.i(context, 1);
                            boolean z3 = z2;
                            i7.addView(new t3b(context, starGift, tLObject), j3f.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            gzb.X(textView, eyb.d5, aybVar2);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(bm.V2(jkVar == jkVar2 ? ii6.a0(null, null, 2131749600, d, si3.s(j2), m, d2) : ii6.a0(null, null, 2131749599, d, si3.s(j2), m, d2)));
                            i7.addView(textView, j3f.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            mtb mtbVar = new mtb(context, aybVar2);
                            frameLayout.addView(mtbVar, j3f.e(-1, -1, sv7.D1));
                            t4b.U0(mtbVar, e7b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                            t4b.U0(mtbVar, e7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                            t4b.U0(mtbVar, e7b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                            i7.addView(frameLayout, j3f.t(-1, -2, 48, 23, 16, 23, 4));
                            ik k = ik.k(starGift.value_usd_amount / Math.pow(10.0d, mj0.h().g("USD")), jkVar);
                            if (k.c() <= 0.0d || starGift.value_usd_amount <= j) {
                                aybVar = aybVar2;
                            } else {
                                aybVar = aybVar2;
                                if (k.b >= j3.b) {
                                    int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                    V2 = bm.V2(ii6.a0(null, null, 2131749649, ds1.q(round, "%"), starGift.title));
                                    z = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    V2 = bm.V2(ii6.a0(null, null, 2131749652, ds1.q((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                    z = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(V2);
                                gzb.X(textView2, z ? eyb.j7 : eyb.s6, aybVar);
                                i7.addView(textView2, j3f.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
                            alertDialog$Builder.n(i7);
                            alertDialog$Builder.j(k9b.W0(ii6.a0(null, null, 2131749617, d2), z3), new xu3(i2, i6, eVar));
                            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        e v2 = delegate != null ? delegate.v() : null;
                        if (v2 != null && (message2 = bb7Var.k) != null) {
                            TLRPC.MessageAction messageAction2 = message2.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                final byte b2 = 0;
                                dk.s0(v2, ii6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131745019 : 2131745008, null), ii6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131745020 : 2131745009, null), ii6.M0(2131745025, null), false, new Runnable(this) { // from class: nz7
                                    public final /* synthetic */ oz7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                        bb7 bb7Var2 = bb7Var;
                                        oz7 oz7Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                mj7.s1(oz7Var.c).s5(bb7.B0(bb7Var2.k), bb7Var2.f1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                break;
                                            default:
                                                mj7.s1(oz7Var.c).s5(bb7.B0(bb7Var2.k), bb7Var2.f1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        e v3 = delegate != null ? delegate.v() : null;
                        if (v3 != null && (message = bb7Var.k) != null) {
                            TLRPC.MessageAction messageAction3 = message.action;
                            if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                final byte b3 = 1;
                                dk.s0(v3, ii6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131745019 : 2131745008, null), ii6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131745018 : 2131745007, null), ii6.M0(2131745025, null), false, new Runnable(this) { // from class: nz7
                                    public final /* synthetic */ oz7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                        bb7 bb7Var2 = bb7Var;
                                        oz7 oz7Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                mj7.s1(oz7Var.c).s5(bb7.B0(bb7Var2.k), bb7Var2.f1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                break;
                                            default:
                                                mj7.s1(oz7Var.c).s5(bb7.B0(bb7Var2.k), bb7Var2.f1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
    public final void K(bb7 bb7Var, im1 im1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = bb7Var.D;
        ea2 ea2Var = this.a;
        if (i != 33) {
            if (im1Var != null) {
                im1Var.s(ea2Var);
                ea2Var.playSoundEffect(0);
                return;
            }
            return;
        }
        bb7 bb7Var2 = this.i;
        if (bb7Var2 == null || (message = bb7Var2.k) == null) {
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
        t4b t4bVar = new t4b(ea2Var.getContext(), this.c, 0L, this.d, null);
        t4bVar.i2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
        t4bVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // h61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(bb7 bb7Var, boolean z) {
        TLRPC.Document document;
        boolean z2;
        TLRPC.Document document2;
        qd qdVar;
        ArrayList arrayList = this.l0;
        arrayList.clear();
        this.m0 = null;
        this.g0 = null;
        TLRPC.MessageAction messageAction = bb7Var.k.action;
        int i = bb7Var.D;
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
                    document2 = l3c.e(starGift);
                    N(tL_messageActionStarGiftPurchaseOffer.gift);
                } else {
                    document2 = null;
                }
                boolean z4 = tL_messageActionStarGiftPurchaseOffer.expires_at < ConnectionsManager.getInstance(i3).getCurrentTime();
                if (!bb7Var.P3() && !tL_messageActionStarGiftPurchaseOffer.accepted && !tL_messageActionStarGiftPurchaseOffer.declined && !z4) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new pr0[]{new rr0(5, 2131749646, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new rr0(6, 2131749656, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new qd((pr0[][]) arrayList2.toArray(new pr0[arrayList2.size()][]), 0, (byte) 2);
                }
                z2 = 8;
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer.gift;
                if (starGift2 != null) {
                    document = l3c.e(starGift2);
                    N(starGift2);
                } else {
                    document = null;
                }
                this.g0 = tL_messageActionStarGiftOnchainOffer;
                this.h0 = e18.i(i3, tL_messageActionStarGiftOnchainOffer);
                this.i0 = -1;
                if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                    n35 n35Var = this.k0;
                    if (n35Var == null) {
                        n35Var = new n35(ea2Var, 0.85f);
                        this.k0 = n35Var;
                    }
                    if (tL_messageActionStarGiftOnchainOffer.buyer || !(tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled)) {
                        n35Var.e((TL_stars.starGiftAttributeBackdrop) e7b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class), false, false);
                        z2 = 8;
                        this.k0.h(9, "#".concat(ii6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                        document2 = document;
                    } else {
                        n35Var.f(-698031);
                        this.k0.h(10, ii6.M0(2131749505, null), false);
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
                        fq0 fq0Var = new fq0(new da7(ea2Var, (byte) 25));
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
                        int b = l4e.b(i7, 1, i6 == 0);
                        fq0Var.g = b;
                        fq0Var.g = l4e.b(b, 2, i6 == 1);
                        fq0Var.h = new vub(pr0Var.d(), (TextPaint) ea2Var.U("paintChatBotButton"));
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
                O(bb7Var, document2, null);
                return;
            }
            return;
        }
        boolean z6 = ((TLRPC.TL_messageActionNoForwardsRequest) messageAction).expired || ((long) bb7Var.k.date) + mj7.s1(i3).n4.Q.g(TimeUnit.SECONDS) < ((long) ConnectionsManager.getInstance(i3).getCurrentTime());
        if (!bb7Var.P3() && !z6) {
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
    public final void T(bb7 bb7Var) {
        if (bb7Var.D == 33) {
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
        Long l = (Long) e18.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && e18.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.c;
        return e18.k(i, j) || e18.m(i, j);
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = e18.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = ii6.M0(2131749487, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = ii6.M0(2131749486, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = ii6.M0(2131749491, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? ii6.M0(2131749489, null) : max == 0 ? ii6.M0(2131749488, null) : bm.V2(ii6.a0(null, null, 2131749525, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
        bb7 bb7Var = this.i;
        TLRPC.MessageAction messageAction = bb7Var.k.action;
        boolean z = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i = this.c;
        CharSequence charSequence2 = null;
        if (z) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = e18.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    charSequence2 = ii6.M0(2131748497, null);
                } else {
                    charSequence2 = ii6.M0(tL_messageActionStarGiftOnchainOffer.buyer ? 2131749480 : 2131749506, null);
                }
            }
            n(null, null, X(e18.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer), false, charSequence2, 11, null, this.n, this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer);
            return;
        }
        int i2 = bb7Var.D;
        if (i2 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) bm.V2(ii6.M0(2131749610, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) bm.V2(ii6.M0(2131749607, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) bm.V2(ii6.M0(2131749609, null)));
                } else {
                    int i3 = max / 60;
                    int i4 = max / 3600;
                    if (i4 > 0) {
                        G = ii6.G(i4, "ShortHoursAgo", new Object[0]) + " " + ii6.G(i3 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = ii6.G(i3, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = zu2.l(1, 0, G);
                    }
                    e37.s(null, null, 2131749608, new Object[]{G}, spannableStringBuilder);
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
            String t = si3.t(mj7.s1(i).X1(Long.valueOf(bb7.B0(bb7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append(bb7Var.P3() ? ii6.M0(2131745014, null) : bm.V2(ii6.a0(null, null, 2131745017, t)));
            } else {
                spannableStringBuilder2.append(bb7Var.P3() ? ii6.M0(2131745003, null) : bm.V2(ii6.a0(null, null, 2131745006, t)));
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ii6.M0(2131745024, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ii6.M0(2131745023, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ii6.M0(2131745022, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ii6.M0(2131745021, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ii6.M0(2131745013, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ii6.M0(2131745012, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ii6.M0(2131745011, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ii6.M0(2131745010, null)));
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
            float M4 = bm.M(Math.min(6.75f, hoa.U0));
            float[] fArr = this.p0;
            Arrays.fill(fArr, M4);
            if ((fq0Var.g & 9) == 9) {
                float M5 = bm.M(hoa.U0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((fq0Var.g & 10) == 10) {
                float M6 = bm.M(hoa.U0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.q0.rewind();
            this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.q0, ea2Var.S(1.0f, 1));
            canvas.save();
            canvas.clipPath(this.q0);
            xv9 xv9Var = fq0Var.s;
            if (xv9Var != null) {
                int i2 = (int) M;
                xv9Var.setBounds((int) M3, i2, (int) f7, fq0Var.f + i2);
                fq0Var.s.setAlpha(sv7.d4);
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
                fq0Var.t.setAlpha(fq0Var.m ? 128 : sv7.d4);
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
    public final void r(Canvas canvas, bb7 bb7Var) {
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
                ea2Var.post(new gl7(this, this.i, (byte) 28));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 == null || !this.h0 || this.i == null || this.H == null) {
            return;
        }
        HashMap hashMap = e18.a;
        int i = tL_messageActionStarGiftOnchainOffer3.expires_at;
        int i2 = this.c;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.i0;
        if (max <= 0) {
            if (i3 != 0) {
                this.i0 = 0;
                this.h0 = e18.i(i2, this.g0);
                ea2Var.post(new gl7(this, this.i, (byte) 28));
                return;
            }
            return;
        }
        if (max != i3) {
            this.i0 = max;
            this.H.a(this.H.c, this.g, X(e18.d(this.g0), this.g0));
        }
        ea2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // h61
    public final int t(bb7 bb7Var) {
        if (bb7Var.D == 33) {
            return bm.M(78.0f);
        }
        return 0;
    }

    @Override // h61
    public final float w(bb7 bb7Var) {
        return bb7Var.D == 35 ? 1.2f : 1.0f;
    }

    @Override // h61
    public final float y() {
        if (this.g0 != null) {
            return this.a.U("paintChatActionText").getTextSize();
        }
        bb7 bb7Var = this.i;
        return (bb7Var == null || bb7Var.D != 35) ? super.y() : bm.M(14.3f);
    }
}
