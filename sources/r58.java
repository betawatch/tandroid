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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r58 extends y61 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public r75 k0;
    public final ArrayList l0;
    public rd m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public r58(eg2 eg2Var, int i, f6c f6cVar) {
        super(eg2Var, i, f6cVar);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cm.I2(str, false, cm.M(6.0f), -cm.M(1.3f), 0.8f, org.telegram.messenger.beta.R.drawable.floating_check));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new wk3(cm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            bx1.p();
            spannableStringBuilder.setSpan(bx1.g(cm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // y61
    public final boolean A() {
        ug7 ug7Var = this.i;
        return ug7Var != null && ug7Var.D == 33;
    }

    @Override // y61
    public final boolean B() {
        ug7 ug7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (ug7Var = this.i) != null && ug7Var.D == 33) ? false : true;
    }

    @Override // y61
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return tL_messageActionStarGiftOnchainOffer != null && this.h0 && r78.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id);
    }

    @Override // y61
    public final boolean E(float f, float f2) {
        ug7 ug7Var = this.i;
        if (ug7Var != null && ug7Var.D == 33 && this.s.contains(f, f2)) {
            return this.M == null || !this.t.contains(f, f2);
        }
        return false;
    }

    @Override // y61
    public final boolean F(ug7 ug7Var) {
        return true;
    }

    @Override // y61
    public final void I(ug7 ug7Var, en1 en1Var) {
        if (this.g0 == null) {
            return;
        }
        hb2 hb2Var = this.a;
        hb2Var.playSoundEffect(0);
        e B = en1Var != null ? en1Var.B() : LaunchActivity.S();
        if (B != null) {
            final d51 b0 = d51.b0(B);
            if (this.g0.buyer) {
                final Context context = hb2Var.getContext();
                int f1 = ug7Var.f1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = r78.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (r78.b(j)) {
                    TL_stars.cancelStarGiftOnchainOffer cancelstargiftonchainoffer = new TL_stars.cancelStarGiftOnchainOffer();
                    cancelstargiftonchainoffer.offer_msg_id = f1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    tc tcVar = new tc((byte) 0);
                    final f6c f6cVar = this.d;
                    connectionsManager.sendRequestTyped(cancelstargiftonchainoffer, tcVar, new rvc() { // from class: p78
                        @Override // rvc
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            f6c f6cVar2 = f6cVar;
                            d51 d51Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                r78.g(j2);
                                j88.w(context2, i2, f6cVar2, d51Var, tL_error, null);
                                return;
                            }
                            nd5 p = r78.p(context2, f6cVar2, d51Var, i2, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                r78.g(j2);
                                return;
                            }
                            a58 a58Var = new a58(context2, i2, tL_messageActionStarGiftOnchainOffer, tL_payments_starGiftOnchainOfferTx, p, f6cVar2, d51Var);
                            int i3 = i78.x2;
                            boolean[] zArr = new boolean[1];
                            ln7 ln7Var = new ln7(zArr, new Runnable[]{c.D(i2).k(p, new o(zArr, ln7Var, a58Var, (byte) 23))}, a58Var, (byte) 24);
                            cm.g3(ln7Var, 5000L);
                        }
                    });
                }
            } else {
                final Context context2 = hb2Var.getContext();
                final int f12 = ug7Var.f1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = r78.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (r78.k(i2, j2)) {
                    r78.r(b0);
                } else if (r78.b(j2)) {
                    TL_stars.acceptStarGiftOnchainOffer acceptstargiftonchainoffer = new TL_stars.acceptStarGiftOnchainOffer();
                    acceptstargiftonchainoffer.offer_msg_id = f12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    tc tcVar2 = new tc((byte) 0);
                    final f6c f6cVar2 = this.d;
                    connectionsManager2.sendRequestTyped(acceptstargiftonchainoffer, tcVar2, new rvc() { // from class: o78
                        @Override // rvc
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            f6c f6cVar3 = f6cVar2;
                            int i3 = i2;
                            d51 d51Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                r78.g(j3);
                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                    j88.w(context3, i3, f6cVar3, d51Var, tL_error, null);
                                    return;
                                } else {
                                    j88.u(context3, f6cVar3, on6.M0(2131749457, null), null);
                                    return;
                                }
                            }
                            nd5 p = r78.p(context3, f6cVar3, d51Var, i3, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                r78.g(j3);
                                return;
                            }
                            TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                            if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                try {
                                    nd5 b = nd5.b(tL_payments_starGiftOnchainOfferTxMessage);
                                    List list = b.g;
                                    if (list == null) {
                                        list = Collections.singletonList(b);
                                    }
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        } else if (((nd5) it.next()).e != 3) {
                                            b = null;
                                            break;
                                        }
                                    }
                                    p.f = b;
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                            }
                            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = tL_messageActionStarGiftOnchainOffer2;
                            TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer3.gift;
                            String j4 = starGift != null ? j88.j(starGift) : "";
                            i78 i78Var = new i78(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, f6cVar3);
                            i78Var.b1(cm.V2(on6.a0(null, null, 2131749473, j4, j88.n(tL_messageActionStarGiftOnchainOffer3.amount))), on6.M0(2131749472, null));
                            String M0 = on6.M0(2131749439, null);
                            SpannableStringBuilder o = j88.o(tL_messageActionStarGiftOnchainOffer3.amount);
                            q1c q1cVar = i78Var.X1;
                            q1cVar.g(M0, o, null, null);
                            j88.c(i78Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, f6cVar3);
                            TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                            if (starGift2 != null) {
                                j88.b(i78Var, starGift2);
                                if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                    q1cVar.g(on6.M0(2131750227, null), on6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(on6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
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
                            r78.j(j5, Long.MAX_VALUE);
                            i78Var.setOnDismissListener(new l78(zArr, j5, (byte) 1));
                            i78Var.t2.setVisibility(0);
                            String M02 = on6.M0(2131749509, null);
                            h11 h11Var = new h11(context3, i3, f12, tL_messageActionStarGiftOnchainOffer3, f6cVar3, i78Var);
                            f71 f71Var = i78Var.a2;
                            f71Var.i(M02, false, true);
                            f71Var.setOnClickListener(new k36(i78Var, h11Var, (byte) 16));
                            int i4 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                            us6 us6Var = new us6((byte) 9);
                            i78Var.l2 = i4;
                            i78Var.m2 = us6Var;
                            i78Var.W0();
                            i78Var.Y0(on6.M0(2131749476, null));
                            i78Var.o2 = 2131749519;
                            i78Var.Z0(p);
                            String str = j4;
                            i78Var.X0(new zj7((Object) zArr, j5, i3, (Object) str, (byte) 15), new nv0(str, j5, i3, tL_messageActionStarGiftOnchainOffer3), new j78(context3, i3, f6cVar3, i78Var, (byte) 0));
                            i78Var.show();
                        }
                    });
                }
            }
        }
        hb2Var.invalidate();
    }

    @Override // y61
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        hs0 hs0Var;
        TLRPC.Message message;
        TLRPC.Message message2;
        long j;
        long j2;
        int i2;
        e eVar;
        TLObject M0;
        f6c f6cVar;
        int i3;
        SpannableStringBuilder V2;
        boolean z;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return false;
        }
        float f3 = 4.0f;
        float M = cm.M(4.0f) + this.p;
        float M2 = (this.n - cm.M(4.0f)) / 2.0f;
        int action = motionEvent.getAction();
        f6c f6cVar2 = this.d;
        int i4 = -1;
        hb2 hb2Var = this.a;
        if (action == 0) {
            this.n0 = -1;
            int i5 = 0;
            while (i5 < arrayList.size()) {
                vq0 vq0Var = (vq0) arrayList.get(i5);
                float M3 = (cm.M(f3) + M2) * i5;
                RectF rectF = cm.P;
                rectF.set(M3, M, M3 + M2, vq0Var.f + M);
                if (rectF.contains(f, f2)) {
                    this.n0 = i5;
                    hb2Var.X();
                    if (vq0Var.s == null) {
                        w2a V = j6c.V(j6c.u0(j6c.Yc, f6cVar2), 6, 6);
                        vq0Var.s = V;
                        V.setCallback(hb2Var);
                    }
                    vq0Var.s.setHotspot(f, f2);
                    vq0Var.s.setState(this.o0);
                    vq0Var.c(!vq0Var.m);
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
            vq0 vq0Var2 = (vq0) arrayList.get(i);
            w2a w2aVar = vq0Var2.s;
            if (w2aVar != null) {
                w2aVar.setState(StateSet.NOTHING);
            }
            vq0Var2.c(false);
            this.n0 = -1;
            hb2Var.X();
            return false;
        }
        if (this.n0 == -1) {
            return false;
        }
        hb2Var.playSoundEffect(0);
        vq0 vq0Var3 = (vq0) arrayList.get(this.n0);
        w2a w2aVar2 = vq0Var3.s;
        if (w2aVar2 != null) {
            w2aVar2.setState(StateSet.NOTHING);
        }
        vq0Var3.c(false);
        if (hb2Var.getDelegate() != null && !vq0Var3.m && (hs0Var = vq0Var3.j) != null) {
            final ug7 ug7Var = this.i;
            if (ug7Var != null) {
                en1 delegate = hb2Var.getDelegate();
                byte b = hs0Var.a;
                if (b == 5) {
                    e B = delegate != null ? delegate.B() : null;
                    if (B != null) {
                        ek.s0(B, on6.M0(2131749598, null), cm.V2(on6.a0(null, null, 2131749599, gl3.s(ug7.B0(ug7Var.k)))), on6.M0(2131749600, null), true, new ln7(this, ug7Var, B, (byte) 22));
                    }
                } else if (b == 6) {
                    TLRPC.Message message3 = ug7Var.k;
                    if (message3 != null) {
                        TLRPC.MessageAction messageAction = message3.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                            e Q = LaunchActivity.Q();
                            Context context = hb2Var.getContext();
                            long B0 = ug7.B0(ug7Var.k);
                            int f1 = ug7Var.f1();
                            int[] iArr = l65.F1;
                            jk n = jk.n(tL_messageActionStarGiftPurchaseOffer.price);
                            kk kkVar = n.a;
                            int i6 = this.c;
                            kk kkVar2 = kk.a;
                            jk j3 = jk.j((n.b * (kkVar == kkVar2 ? ep7.s1(i6).q4.m.f() : ep7.s1(i6).q4.n.f())) / 1000, kkVar);
                            TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String k = ny6.k(starGift.num, ',', sb);
                            if (B0 >= 0) {
                                j = 0;
                                M0 = ep7.s1(i6).X1(Long.valueOf(B0));
                                j2 = B0;
                                i2 = f1;
                                eVar = Q;
                            } else {
                                j = 0;
                                j2 = B0;
                                i2 = f1;
                                eVar = Q;
                                M0 = ep7.s1(i6).M0(Long.valueOf(-j2));
                            }
                            TLObject tLObject = M0;
                            String d = n.d();
                            String d2 = j3.d();
                            boolean z2 = kkVar == kk.b;
                            LinearLayout k2 = le9.k(context, 1);
                            boolean z3 = z2;
                            k2.addView(new qbb(context, starGift, tLObject), zdf.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            m7c.X(textView, j6c.d5, f6cVar2);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(cm.V2(kkVar == kkVar2 ? on6.a0(null, null, 2131749576, d, gl3.s(j2), k, d2) : on6.a0(null, null, 2131749575, d, gl3.s(j2), k, d2)));
                            k2.addView(textView, zdf.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            q1c q1cVar = new q1c(context, f6cVar2);
                            frameLayout.addView(q1cVar, zdf.e(-1, -1, v18.D1));
                            pcb.U0(q1cVar, afb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                            pcb.U0(q1cVar, afb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                            pcb.U0(q1cVar, afb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                            k2.addView(frameLayout, zdf.t(-1, -2, 48, 23, 16, 23, 4));
                            jk k3 = jk.k(starGift.value_usd_amount / Math.pow(10.0d, yj0.h().g("USD")), kkVar);
                            if (k3.c() <= 0.0d || starGift.value_usd_amount <= j) {
                                f6cVar = f6cVar2;
                            } else {
                                f6cVar = f6cVar2;
                                if (k3.b >= j3.b) {
                                    int round = (int) Math.round((1.0d - (j3.c() / k3.c())) * 100.0d);
                                    V2 = cm.V2(on6.a0(null, null, 2131749625, fr1.o(round, "%"), starGift.title));
                                    z = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    V2 = cm.V2(on6.a0(null, null, 2131749628, fr1.o((int) Math.round(((j3.c() / k3.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                    z = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(V2);
                                m7c.X(textView2, z ? j6c.j7 : j6c.s6, f6cVar);
                                k2.addView(textView2, zdf.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                            alertDialog$Builder.n(k2);
                            alertDialog$Builder.j(fhb.d1(on6.a0(null, null, 2131749593, d2), z3), new kx3(i2, i6, eVar));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        e B2 = delegate != null ? delegate.B() : null;
                        if (B2 != null && (message2 = ug7Var.k) != null) {
                            TLRPC.MessageAction messageAction2 = message2.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                final byte b2 = 0;
                                ek.s0(B2, on6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131744983 : 2131744972, null), on6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131744984 : 2131744973, null), on6.M0(2131744989, null), false, new Runnable(this) { // from class: q58
                                    public final /* synthetic */ r58 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                        ug7 ug7Var2 = ug7Var;
                                        r58 r58Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                ep7.s1(r58Var.c).s5(ug7.B0(ug7Var2.k), ug7Var2.f1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                break;
                                            default:
                                                ep7.s1(r58Var.c).s5(ug7.B0(ug7Var2.k), ug7Var2.f1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        e B3 = delegate != null ? delegate.B() : null;
                        if (B3 != null && (message = ug7Var.k) != null) {
                            TLRPC.MessageAction messageAction3 = message.action;
                            if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                final byte b3 = 1;
                                ek.s0(B3, on6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131744983 : 2131744972, null), on6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131744982 : 2131744971, null), on6.M0(2131744989, null), false, new Runnable(this) { // from class: q58
                                    public final /* synthetic */ r58 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                        ug7 ug7Var2 = ug7Var;
                                        r58 r58Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                ep7.s1(r58Var.c).s5(ug7.B0(ug7Var2.k), ug7Var2.f1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                break;
                                            default:
                                                ep7.s1(r58Var.c).s5(ug7.B0(ug7Var2.k), ug7Var2.f1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
        hb2Var.X();
        return false;
    }

    @Override // y61
    public final void K(ug7 ug7Var, en1 en1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = ug7Var.D;
        hb2 hb2Var = this.a;
        if (i != 33) {
            if (en1Var != null) {
                en1Var.q(hb2Var);
                hb2Var.playSoundEffect(0);
                return;
            }
            return;
        }
        ug7 ug7Var2 = this.i;
        if (ug7Var2 == null || (message = ug7Var2.k) == null) {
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
        hb2Var.playSoundEffect(0);
        pcb pcbVar = new pcb(hb2Var.getContext(), this.c, 0L, this.d, null);
        pcbVar.j2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
        pcbVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // y61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(ug7 ug7Var, boolean z) {
        TLRPC.Document document;
        boolean z2;
        TLRPC.Document document2;
        rd rdVar;
        ArrayList arrayList = this.l0;
        arrayList.clear();
        this.m0 = null;
        this.g0 = null;
        TLRPC.MessageAction messageAction = ug7Var.k.action;
        int i = ug7Var.D;
        ImageReceiver imageReceiver = this.e;
        if (i == 34) {
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            imageReceiver.f0(null);
            return;
        }
        boolean z3 = messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest;
        int i2 = -1;
        hb2 hb2Var = this.a;
        int i3 = this.c;
        int i4 = 0;
        if (!z3) {
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                if (starGift != null) {
                    document2 = vbc.e(starGift);
                    N(tL_messageActionStarGiftPurchaseOffer.gift);
                } else {
                    document2 = null;
                }
                boolean z4 = tL_messageActionStarGiftPurchaseOffer.expires_at < ConnectionsManager.getInstance(i3).getCurrentTime();
                if (!ug7Var.S3() && !tL_messageActionStarGiftPurchaseOffer.accepted && !tL_messageActionStarGiftPurchaseOffer.declined && !z4) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new fs0[]{new hs0(5, 2131749622, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new hs0(6, 2131749632, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new rd((fs0[][]) arrayList2.toArray(new fs0[arrayList2.size()][]), 0, (byte) 2);
                }
                z2 = 8;
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer.gift;
                if (starGift2 != null) {
                    document = vbc.e(starGift2);
                    N(starGift2);
                } else {
                    document = null;
                }
                this.g0 = tL_messageActionStarGiftOnchainOffer;
                this.h0 = r78.i(i3, tL_messageActionStarGiftOnchainOffer);
                this.i0 = -1;
                if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                    r75 r75Var = this.k0;
                    if (r75Var == null) {
                        r75Var = new r75(hb2Var, 0.85f);
                        this.k0 = r75Var;
                    }
                    if (tL_messageActionStarGiftOnchainOffer.buyer || !(tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled)) {
                        r75Var.e((TL_stars.starGiftAttributeBackdrop) afb.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class), false, false);
                        z2 = 8;
                        this.k0.h(9, "#".concat(on6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                        document2 = document;
                    } else {
                        r75Var.f(-698031);
                        this.k0.h(10, on6.M0(2131749481, null), false);
                    }
                }
                z2 = 8;
                document2 = document;
            }
            rdVar = this.m0;
            if (rdVar != null) {
                int length = ((fs0[][]) rdVar.c).length;
                int i5 = 0;
                while (i5 < length) {
                    int length2 = ((fs0[][]) this.m0.c)[i5].length;
                    int i6 = i4;
                    while (i6 < length2) {
                        fs0 fs0Var = ((fs0[][]) this.m0.c)[i5][i6];
                        boolean z5 = z2;
                        vq0 vq0Var = new vq0(new vf7(hb2Var, (byte) 27));
                        vq0Var.j = (hs0) fs0Var;
                        int c = fs0Var.c();
                        if (c != 0) {
                            Drawable drawable = hb2Var.getResources().getDrawable(c);
                            vq0Var.t = drawable;
                            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                        }
                        vq0Var.f = cm.M(40.0f);
                        int i7 = vq0Var.g | 8;
                        vq0Var.g = i7;
                        int b = dfe.b(i7, 1, i6 == 0);
                        vq0Var.g = b;
                        vq0Var.g = dfe.b(b, 2, i6 == 1);
                        vq0Var.h = new y2c(fs0Var.d(), (TextPaint) hb2Var.T("paintChatBotButton"));
                        arrayList.add(vq0Var);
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
                O(ug7Var, document2, null);
                return;
            }
            return;
        }
        boolean z6 = ((TLRPC.TL_messageActionNoForwardsRequest) messageAction).expired || ((long) ug7Var.k.date) + ep7.s1(i3).q4.R.g(TimeUnit.SECONDS) < ((long) ConnectionsManager.getInstance(i3).getCurrentTime());
        if (!ug7Var.S3() && !z6) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new fs0[]{new hs0(7, 2131751373, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new hs0(8, 2131751374, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
            this.m0 = new rd((fs0[][]) arrayList3.toArray(new fs0[arrayList3.size()][]), 0, (byte) 2);
        }
        z2 = 8;
        document2 = null;
        rdVar = this.m0;
        if (rdVar != null) {
        }
        imageReceiver.p0(i4);
        imageReceiver.k1 = null;
        if (document2 == null) {
        }
    }

    @Override // y61
    public final void T(ug7 ug7Var) {
        if (ug7Var.D == 33) {
            this.n = Math.min(this.n, cm.M(220.0f));
            this.o = cm.M(78.0f);
        }
    }

    public final boolean W() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer == null || !this.h0) {
            return false;
        }
        long j = tL_messageActionStarGiftOnchainOffer.offer_id;
        Long l = (Long) r78.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && r78.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.c;
        return r78.k(i, j) || r78.m(i, j);
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = r78.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = on6.M0(2131749463, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = on6.M0(2131749462, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = on6.M0(2131749467, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? on6.M0(2131749465, null) : max == 0 ? on6.M0(2131749464, null) : cm.V2(on6.a0(null, null, 2131749501, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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

    @Override // y61, q8
    public final int j() {
        return super.j() + (this.m0 != null ? cm.M(44.0f) : 0);
    }

    @Override // y61, q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        if (this.m0 == null) {
            super.k(canvas, rectF, paint, paint2);
            return;
        }
        float M = cm.M(16.0f);
        float[] fArr = this.s0;
        Arrays.fill(fArr, M);
        float M2 = cm.M(6.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        this.r0.rewind();
        this.r0.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.r0, paint);
    }

    @Override // y61
    public final void l(CharSequence charSequence) {
        String G;
        ug7 ug7Var = this.i;
        TLRPC.MessageAction messageAction = ug7Var.k.action;
        boolean z = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i = this.c;
        CharSequence charSequence2 = null;
        if (z) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = r78.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    charSequence2 = on6.M0(2131748461, null);
                } else {
                    charSequence2 = on6.M0(tL_messageActionStarGiftOnchainOffer.buyer ? 2131749456 : 2131749482, null);
                }
            }
            n(null, null, X(r78.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer), false, charSequence2, 11, null, this.n, this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer);
            return;
        }
        int i2 = ug7Var.D;
        if (i2 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) cm.V2(on6.M0(2131749586, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) cm.V2(on6.M0(2131749583, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) cm.V2(on6.M0(2131749585, null)));
                } else {
                    int i3 = max / 60;
                    int i4 = max / 3600;
                    if (i4 > 0) {
                        G = on6.G(i4, "ShortHoursAgo", new Object[0]) + " " + on6.G(i3 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = on6.G(i3, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = xv2.n(1, 0, G);
                    }
                    ny6.t(null, null, 2131749584, new Object[]{G}, spannableStringBuilder);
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
            String t = gl3.t(ep7.s1(i).X1(Long.valueOf(ug7.B0(ug7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append(ug7Var.S3() ? on6.M0(2131744978, null) : cm.V2(on6.a0(null, null, 2131744981, t)));
            } else {
                spannableStringBuilder2.append(ug7Var.S3() ? on6.M0(2131744967, null) : cm.V2(on6.a0(null, null, 2131744970, t)));
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744988, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744987, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744986, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744985, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744977, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744976, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744975, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744974, null)));
            }
            n(null, null, spannableStringBuilder2, false, null, 11, null, this.n, false);
        }
    }

    @Override // y61
    public final void o(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return;
        }
        float f3 = this.k;
        float f4 = this.l;
        hb2 hb2Var = this.a;
        hb2Var.e0(f3, f4);
        float f5 = 4.0f;
        float M = cm.M(4.0f) + this.p;
        float f6 = 2.0f;
        float M2 = (this.n - cm.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            vq0 vq0Var = (vq0) arrayList.get(i);
            float b = vq0Var.b();
            float M3 = (cm.M(f5) + M2) * i;
            float f7 = M3 + M2;
            RectF rectF = this.t0;
            rectF.set(M3, M, f7, vq0Var.f + M);
            canvas.save();
            if (b != 1.0f) {
                f = f5;
                canvas.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f5;
            }
            float M4 = cm.M(Math.min(6.75f, hwa.U0));
            float[] fArr = this.p0;
            Arrays.fill(fArr, M4);
            if ((vq0Var.g & 9) == 9) {
                float M5 = cm.M(hwa.U0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((vq0Var.g & 10) == 10) {
                float M6 = cm.M(hwa.U0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.q0.rewind();
            this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.q0, hb2Var.Q(1.0f, 1));
            canvas.save();
            canvas.clipPath(this.q0);
            w2a w2aVar = vq0Var.s;
            if (w2aVar != null) {
                int i2 = (int) M;
                w2aVar.setBounds((int) M3, i2, (int) f7, vq0Var.f + i2);
                vq0Var.s.setAlpha(v18.d4);
                vq0Var.s.draw(canvas);
            }
            canvas.restore();
            canvas.save();
            float M7 = vq0Var.t != null ? cm.M(26.0f) : 0;
            float x = fr1.x(M2 - (vq0Var.h.j() + (vq0Var.t != null ? cm.M(f) : 0)), M7, f6, M3);
            Drawable drawable = vq0Var.t;
            if (drawable != null) {
                int i3 = (int) x;
                f2 = f6;
                drawable.setBounds(i3, (int) (((vq0Var.f - cm.M(24.0f)) / f6) + M), cm.M(24.0f) + i3, cm.M(24.0f) + ((int) (((vq0Var.f - cm.M(24.0f)) / f2) + M)));
                vq0Var.t.setAlpha(vq0Var.m ? 128 : v18.d4);
                vq0Var.t.draw(canvas);
                x += M7;
            } else {
                f2 = f6;
            }
            vq0Var.h.p = Math.max(1, (((int) M2) - cm.M(15.0f)) - r4);
            vq0Var.h.f(canvas, x, (cm.M(40.0f) / f2) + M, vq0Var.m ? 0.5f : 1.0f);
            canvas.restore();
            canvas.restore();
            i++;
            f5 = f;
            f6 = f2;
        }
    }

    @Override // y61
    public final void r(Canvas canvas, ug7 ug7Var) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.k0 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + cm.M(10.0f) + cm.M(1.9805f);
            int M2 = (int) ((M + cm.M(48.0f)) - cm.M(40.800003f));
            int M3 = (int) ((this.v - cm.M(10.0f)) - cm.M(1.7f));
            this.k0.setBounds(M2 - cm.M(39.0f), M3, M2, cm.M(42.6f) + M3);
            this.k0.draw(canvas);
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
        hb2 hb2Var = this.a;
        if (tL_messageActionStarGiftOnchainOffer2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                hb2Var.post(new j18(this, this.i, (byte) 8));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 == null || !this.h0 || this.i == null || this.H == null) {
            return;
        }
        HashMap hashMap = r78.a;
        int i = tL_messageActionStarGiftOnchainOffer3.expires_at;
        int i2 = this.c;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.i0;
        if (max <= 0) {
            if (i3 != 0) {
                this.i0 = 0;
                this.h0 = r78.i(i2, this.g0);
                hb2Var.post(new j18(this, this.i, (byte) 8));
                return;
            }
            return;
        }
        if (max != i3) {
            this.i0 = max;
            this.H.a(this.H.c, this.g, X(r78.d(this.g0), this.g0));
        }
        hb2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // y61
    public final int t(ug7 ug7Var) {
        if (ug7Var.D == 33) {
            return cm.M(78.0f);
        }
        return 0;
    }

    @Override // y61
    public final float w(ug7 ug7Var) {
        return ug7Var.D == 35 ? 1.2f : 1.0f;
    }

    @Override // y61
    public final float y() {
        if (this.g0 != null) {
            return this.a.T("paintChatActionText").getTextSize();
        }
        ug7 ug7Var = this.i;
        return (ug7Var == null || ug7Var.D != 35) ? super.y() : cm.M(14.3f);
    }
}
