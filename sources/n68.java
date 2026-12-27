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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n68 extends r71 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public t85 k0;
    public final ArrayList l0;
    public re m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public n68(yg2 yg2Var, int i, bqd bqdVar) {
        super(yg2Var, i, bqdVar);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.K2(str, false, an.M(6.0f), -an.M(1.3f), 0.8f, org.telegram.messenger.beta.R.drawable.floating_check));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new sl3(an.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            sx1.p();
            spannableStringBuilder.setSpan(sx1.g(an.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // r71
    public final boolean A() {
        hh7 hh7Var = this.i;
        return hh7Var != null && hh7Var.D == 33;
    }

    @Override // r71
    public final boolean B() {
        hh7 hh7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (hh7Var = this.i) != null && hh7Var.D == 33) ? false : true;
    }

    @Override // r71
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return tL_messageActionStarGiftOnchainOffer != null && this.h0 && e88.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id);
    }

    @Override // r71
    public final boolean E(float f, float f2) {
        hh7 hh7Var = this.i;
        if (hh7Var != null && hh7Var.D == 33 && this.s.contains(f, f2)) {
            return this.M == null || !this.t.contains(f, f2);
        }
        return false;
    }

    @Override // r71
    public final boolean F(hh7 hh7Var) {
        return true;
    }

    @Override // r71
    public final void I(hh7 hh7Var, vn1 vn1Var) {
        if (this.g0 == null) {
            return;
        }
        zb2 zb2Var = this.a;
        zb2Var.playSoundEffect(0);
        e y = vn1Var != null ? vn1Var.y() : LaunchActivity.T();
        if (y != null) {
            final w51 b0 = w51.b0(y);
            if (this.g0.buyer) {
                final Context context = zb2Var.getContext();
                int i1 = hh7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = e88.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (e88.b(j)) {
                    kbd kbdVar = new kbd();
                    kbdVar.offer_msg_id = i1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    oc ocVar = new oc((byte) 0);
                    final bqd bqdVar = this.d;
                    connectionsManager.sendRequestTyped(kbdVar, ocVar, new xfe() { // from class: c88
                        @Override // xfe
                        public final void a(Object obj, Object obj2) {
                            jnc jncVar = (jnc) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            bqd bqdVar2 = bqdVar;
                            w51 w51Var = b0;
                            if (jncVar == null || jncVar.message == null) {
                                e88.g(j2);
                                w88.w(context2, i2, bqdVar2, w51Var, tL_error, null);
                                return;
                            }
                            oe5 p = e88.p(context2, bqdVar2, w51Var, i2, jncVar);
                            if (p == null) {
                                e88.g(j2);
                                return;
                            }
                            w58 w58Var = new w58(context2, i2, tL_messageActionStarGiftOnchainOffer, jncVar, p, bqdVar2, w51Var);
                            int i3 = v78.y2;
                            boolean[] zArr = new boolean[1];
                            cn7 cn7Var = new cn7(zArr, new Runnable[]{c.F(i2).m(p, new o(zArr, cn7Var, w58Var, (byte) 24))}, w58Var, (byte) 27);
                            an.i3(cn7Var, 5000L);
                        }
                    });
                }
            } else {
                final Context context2 = zb2Var.getContext();
                final int i12 = hh7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = e88.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (e88.k(i2, j2)) {
                    e88.r(b0);
                } else if (e88.b(j2)) {
                    fbd fbdVar = new fbd();
                    fbdVar.offer_msg_id = i12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    oc ocVar2 = new oc((byte) 0);
                    final bqd bqdVar2 = this.d;
                    connectionsManager2.sendRequestTyped(fbdVar, ocVar2, new xfe() { // from class: b88
                        @Override // xfe
                        public final void a(Object obj, Object obj2) {
                            jnc jncVar = (jnc) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            bqd bqdVar3 = bqdVar2;
                            int i3 = i2;
                            w51 w51Var = b0;
                            if (jncVar == null || jncVar.message == null) {
                                e88.g(j3);
                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                    w88.w(context3, i3, bqdVar3, w51Var, tL_error, null);
                                    return;
                                } else {
                                    w88.u(context3, bqdVar3, oo6.M0(2131749414, null), null);
                                    return;
                                }
                            }
                            oe5 p = e88.p(context3, bqdVar3, w51Var, i3, jncVar);
                            if (p == null) {
                                e88.g(j3);
                                return;
                            }
                            lnc lncVar = jncVar.gasless_message;
                            if (lncVar != null) {
                                try {
                                    oe5 a = oe5.a(lncVar);
                                    List list = a.g;
                                    if (list == null) {
                                        list = Collections.singletonList(a);
                                    }
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        } else if (((oe5) it.next()).e != 3) {
                                            a = null;
                                            break;
                                        }
                                    }
                                    p.f = a;
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                }
                            }
                            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = tL_messageActionStarGiftOnchainOffer2;
                            TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer3.gift;
                            String j4 = starGift != null ? w88.j(starGift) : "";
                            v78 v78Var = new v78(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, bqdVar3);
                            v78Var.c1(an.X2(oo6.a0(null, null, 2131749430, j4, w88.n(tL_messageActionStarGiftOnchainOffer3.amount))), oo6.M0(2131749429, null));
                            String M0 = oo6.M0(2131749396, null);
                            SpannableStringBuilder o = w88.o(tL_messageActionStarGiftOnchainOffer3.amount);
                            nld nldVar = v78Var.X1;
                            nldVar.g(M0, o, null, null);
                            w88.c(v78Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, bqdVar3);
                            TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                            if (starGift2 != null) {
                                w88.b(v78Var, starGift2);
                                if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                    nldVar.g(oo6.M0(2131750180, null), oo6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(oo6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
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
                            e88.j(j5, Long.MAX_VALUE);
                            v78Var.setOnDismissListener(new x78(zArr, j5, (byte) 1));
                            v78Var.u2.setVisibility(0);
                            String M02 = oo6.M0(2131749466, null);
                            a21 a21Var = new a21(context3, i3, i12, tL_messageActionStarGiftOnchainOffer3, bqdVar3, v78Var);
                            y71 y71Var = v78Var.a2;
                            y71Var.i(M02, false, true);
                            y71Var.setOnClickListener(new h46(v78Var, a21Var, (byte) 16));
                            int i4 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                            i07 i07Var = new i07((byte) 7);
                            v78Var.l2 = i4;
                            v78Var.m2 = i07Var;
                            v78Var.X0();
                            v78Var.Z0(oo6.M0(2131749433, null));
                            v78Var.o2 = 2131749476;
                            v78Var.a1(p);
                            String str = j4;
                            v78Var.Y0(new kk7((Object) zArr, j5, i3, (Object) str, (byte) 15), new hw0(str, j5, i3, tL_messageActionStarGiftOnchainOffer3), new w78(context3, i3, bqdVar3, v78Var, (byte) 0));
                            v78Var.show();
                        }
                    });
                }
            }
        }
        zb2Var.invalidate();
    }

    @Override // r71
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        ct0 ct0Var;
        TLRPC.Message message;
        TLRPC.Message message2;
        long j;
        long j2;
        int i2;
        e eVar;
        TLObject O0;
        bqd bqdVar;
        int i3;
        SpannableStringBuilder X2;
        boolean z;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return false;
        }
        float f3 = 4.0f;
        float M = an.M(4.0f) + this.p;
        float M2 = (this.n - an.M(4.0f)) / 2.0f;
        int action = motionEvent.getAction();
        bqd bqdVar2 = this.d;
        int i4 = -1;
        zb2 zb2Var = this.a;
        if (action == 0) {
            this.n0 = -1;
            int i5 = 0;
            while (i5 < arrayList.size()) {
                qr0 qr0Var = (qr0) arrayList.get(i5);
                float M3 = (an.M(f3) + M2) * i5;
                RectF rectF = an.P;
                rectF.set(M3, M, M3 + M2, qr0Var.f + M);
                if (rectF.contains(f, f2)) {
                    this.n0 = i5;
                    zb2Var.V();
                    if (qr0Var.s == null) {
                        f3a W = fqd.W(fqd.u0(fqd.Yc, bqdVar2), 6, 6);
                        qr0Var.s = W;
                        W.setCallback(zb2Var);
                    }
                    qr0Var.s.setHotspot(f, f2);
                    qr0Var.s.setState(this.o0);
                    qr0Var.c(!qr0Var.m);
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
            qr0 qr0Var2 = (qr0) arrayList.get(i);
            f3a f3aVar = qr0Var2.s;
            if (f3aVar != null) {
                f3aVar.setState(StateSet.NOTHING);
            }
            qr0Var2.c(false);
            this.n0 = -1;
            zb2Var.V();
            return false;
        }
        if (this.n0 == -1) {
            return false;
        }
        zb2Var.playSoundEffect(0);
        qr0 qr0Var3 = (qr0) arrayList.get(this.n0);
        f3a f3aVar2 = qr0Var3.s;
        if (f3aVar2 != null) {
            f3aVar2.setState(StateSet.NOTHING);
        }
        qr0Var3.c(false);
        if (zb2Var.getDelegate() != null && !qr0Var3.m && (ct0Var = qr0Var3.j) != null) {
            final hh7 hh7Var = this.i;
            if (hh7Var != null) {
                vn1 delegate = zb2Var.getDelegate();
                byte b = ct0Var.a;
                if (b == 5) {
                    e y = delegate != null ? delegate.y() : null;
                    if (y != null) {
                        dl.s0(y, oo6.M0(2131749555, null), an.X2(oo6.a0(null, null, 2131749556, cm3.s(hh7.E0(hh7Var.k)))), oo6.M0(2131749557, null), true, new cn7(this, hh7Var, y, (byte) 26));
                    }
                } else if (b == 6) {
                    TLRPC.Message message3 = hh7Var.k;
                    if (message3 != null) {
                        TLRPC.MessageAction messageAction = message3.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                            e R = LaunchActivity.R();
                            Context context = zb2Var.getContext();
                            long E0 = hh7.E0(hh7Var.k);
                            int i1 = hh7Var.i1();
                            int[] iArr = n75.F1;
                            hl n = hl.n(tL_messageActionStarGiftPurchaseOffer.price);
                            il ilVar = n.a;
                            int i6 = this.c;
                            il ilVar2 = il.a;
                            hl j3 = hl.j((n.b * (ilVar == ilVar2 ? wp7.w1(i6).r4.m.f() : wp7.w1(i6).r4.n.f())) / 1000, ilVar);
                            TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String l = cz6.l(starGift.num, ',', sb);
                            if (E0 >= 0) {
                                j = 0;
                                O0 = wp7.w1(i6).b2(Long.valueOf(E0));
                                j2 = E0;
                                i2 = i1;
                                eVar = R;
                            } else {
                                j = 0;
                                j2 = E0;
                                i2 = i1;
                                eVar = R;
                                O0 = wp7.w1(i6).O0(Long.valueOf(-j2));
                            }
                            TLObject tLObject = O0;
                            String d = n.d();
                            String d2 = j3.d();
                            boolean z2 = ilVar == il.b;
                            LinearLayout j4 = dd9.j(context, 1);
                            boolean z3 = z2;
                            j4.addView(new icb(context, starGift, tLObject), hyg.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            hrd.X(textView, fqd.d5, bqdVar2);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(an.X2(ilVar == ilVar2 ? oo6.a0(null, null, 2131749533, d, cm3.s(j2), l, d2) : oo6.a0(null, null, 2131749532, d, cm3.s(j2), l, d2)));
                            j4.addView(textView, hyg.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            nld nldVar = new nld(context, bqdVar2);
                            frameLayout.addView(nldVar, hyg.e(-1, -1, q28.D1));
                            hdb.W0(nldVar, tfb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                            hdb.W0(nldVar, tfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                            hdb.W0(nldVar, tfb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                            j4.addView(frameLayout, hyg.t(-1, -2, 48, 23, 16, 23, 4));
                            hl k = hl.k(starGift.value_usd_amount / Math.pow(10.0d, vk0.h().g("USD")), ilVar);
                            if (k.c() <= 0.0d || starGift.value_usd_amount <= j) {
                                bqdVar = bqdVar2;
                            } else {
                                bqdVar = bqdVar2;
                                if (k.b >= j3.b) {
                                    int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                    X2 = an.X2(oo6.a0(null, null, 2131749582, wr1.o(round, "%"), starGift.title));
                                    z = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    X2 = an.X2(oo6.a0(null, null, 2131749585, wr1.o((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                    z = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(X2);
                                hrd.X(textView2, z ? fqd.j7 : fqd.s6, bqdVar);
                                j4.addView(textView2, hyg.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
                            alertDialog$Builder.n(j4);
                            alertDialog$Builder.j(xhb.d1(oo6.a0(null, null, 2131749550, d2), z3), new ly3(i2, i6, eVar));
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        e y2 = delegate != null ? delegate.y() : null;
                        if (y2 != null && (message2 = hh7Var.k) != null) {
                            TLRPC.MessageAction messageAction2 = message2.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                final byte b2 = 0;
                                dl.s0(y2, oo6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131744941 : 2131744930, null), oo6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131744942 : 2131744931, null), oo6.M0(2131744947, null), false, new Runnable(this) { // from class: m68
                                    public final /* synthetic */ n68 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                        hh7 hh7Var2 = hh7Var;
                                        n68 n68Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                wp7.w1(n68Var.c).y5(hh7.E0(hh7Var2.k), hh7Var2.i1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                break;
                                            default:
                                                wp7.w1(n68Var.c).y5(hh7.E0(hh7Var2.k), hh7Var2.i1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        e y3 = delegate != null ? delegate.y() : null;
                        if (y3 != null && (message = hh7Var.k) != null) {
                            TLRPC.MessageAction messageAction3 = message.action;
                            if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                final byte b3 = 1;
                                dl.s0(y3, oo6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131744941 : 2131744930, null), oo6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131744940 : 2131744929, null), oo6.M0(2131744947, null), false, new Runnable(this) { // from class: m68
                                    public final /* synthetic */ n68 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                        hh7 hh7Var2 = hh7Var;
                                        n68 n68Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                wp7.w1(n68Var.c).y5(hh7.E0(hh7Var2.k), hh7Var2.i1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                break;
                                            default:
                                                wp7.w1(n68Var.c).y5(hh7.E0(hh7Var2.k), hh7Var2.i1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
        zb2Var.V();
        return false;
    }

    @Override // r71
    public final void K(hh7 hh7Var, vn1 vn1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = hh7Var.D;
        zb2 zb2Var = this.a;
        if (i != 33) {
            if (vn1Var != null) {
                vn1Var.p(zb2Var);
                zb2Var.playSoundEffect(0);
                return;
            }
            return;
        }
        hh7 hh7Var2 = this.i;
        if (hh7Var2 == null || (message = hh7Var2.k) == null) {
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
        zb2Var.playSoundEffect(0);
        hdb hdbVar = new hdb(zb2Var.getContext(), this.c, 0L, this.d, null);
        hdbVar.m2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
        hdbVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // r71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(hh7 hh7Var, boolean z) {
        TLRPC.Document document;
        boolean z2;
        TLRPC.Document document2;
        re reVar;
        ArrayList arrayList = this.l0;
        arrayList.clear();
        this.m0 = null;
        this.g0 = null;
        TLRPC.MessageAction messageAction = hh7Var.k.action;
        int i = hh7Var.D;
        ImageReceiver imageReceiver = this.e;
        if (i == 34) {
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            imageReceiver.f0(null);
            return;
        }
        boolean z3 = messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest;
        int i2 = -1;
        zb2 zb2Var = this.a;
        int i3 = this.c;
        int i4 = 0;
        if (!z3) {
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                if (starGift != null) {
                    document2 = svd.e(starGift);
                    N(tL_messageActionStarGiftPurchaseOffer.gift);
                } else {
                    document2 = null;
                }
                boolean z4 = tL_messageActionStarGiftPurchaseOffer.expires_at < ConnectionsManager.getInstance(i3).getCurrentTime();
                if (!hh7Var.Z3() && !tL_messageActionStarGiftPurchaseOffer.accepted && !tL_messageActionStarGiftPurchaseOffer.declined && !z4) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new at0[]{new ct0(5, 2131749579, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new ct0(6, 2131749589, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new re((at0[][]) arrayList2.toArray(new at0[arrayList2.size()][]), 0, (byte) 2);
                }
                z2 = 8;
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer.gift;
                if (starGift2 != null) {
                    document = svd.e(starGift2);
                    N(starGift2);
                } else {
                    document = null;
                }
                this.g0 = tL_messageActionStarGiftOnchainOffer;
                this.h0 = e88.i(i3, tL_messageActionStarGiftOnchainOffer);
                this.i0 = -1;
                if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                    t85 t85Var = this.k0;
                    if (t85Var == null) {
                        t85Var = new t85(zb2Var, 0.85f);
                        this.k0 = t85Var;
                    }
                    if (tL_messageActionStarGiftOnchainOffer.buyer || !(tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled)) {
                        t85Var.e((TL_stars.starGiftAttributeBackdrop) tfb.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class), false, false);
                        z2 = 8;
                        this.k0.h(9, "#".concat(oo6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                        document2 = document;
                    } else {
                        t85Var.f(-698031);
                        this.k0.h(10, oo6.M0(2131749438, null), false);
                    }
                }
                z2 = 8;
                document2 = document;
            }
            reVar = this.m0;
            if (reVar != null) {
                int length = ((at0[][]) reVar.c).length;
                int i5 = 0;
                while (i5 < length) {
                    int length2 = ((at0[][]) this.m0.c)[i5].length;
                    int i6 = i4;
                    while (i6 < length2) {
                        at0 at0Var = ((at0[][]) this.m0.c)[i5][i6];
                        boolean z5 = z2;
                        qr0 qr0Var = new qr0(new e28(zb2Var, (byte) 3));
                        qr0Var.j = (ct0) at0Var;
                        int c = at0Var.c();
                        if (c != 0) {
                            Drawable drawable = zb2Var.getResources().getDrawable(c);
                            qr0Var.t = drawable;
                            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                        }
                        qr0Var.f = an.M(40.0f);
                        int i7 = qr0Var.g | 8;
                        qr0Var.g = i7;
                        int b = wzf.b(i7, 1, i6 == 0);
                        qr0Var.g = b;
                        qr0Var.g = wzf.b(b, 2, i6 == 1);
                        qr0Var.h = new vmd(at0Var.d(), (TextPaint) zb2Var.Q("paintChatBotButton"));
                        arrayList.add(qr0Var);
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
                O(hh7Var, document2, null);
                return;
            }
            return;
        }
        boolean z6 = ((TLRPC.TL_messageActionNoForwardsRequest) messageAction).expired || ((long) hh7Var.k.date) + wp7.w1(i3).r4.U.g(TimeUnit.SECONDS) < ((long) ConnectionsManager.getInstance(i3).getCurrentTime());
        if (!hh7Var.Z3() && !z6) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new at0[]{new ct0(7, 2131751337, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new ct0(8, 2131751338, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
            this.m0 = new re((at0[][]) arrayList3.toArray(new at0[arrayList3.size()][]), 0, (byte) 2);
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

    @Override // r71
    public final void T(hh7 hh7Var) {
        if (hh7Var.D == 33) {
            this.n = Math.min(this.n, an.M(220.0f));
            this.o = an.M(78.0f);
        }
    }

    public final boolean W() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer == null || !this.h0) {
            return false;
        }
        long j = tL_messageActionStarGiftOnchainOffer.offer_id;
        Long l = (Long) e88.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && e88.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.c;
        return e88.k(i, j) || e88.m(i, j);
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = e88.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = oo6.M0(2131749420, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = oo6.M0(2131749419, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = oo6.M0(2131749424, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? oo6.M0(2131749422, null) : max == 0 ? oo6.M0(2131749421, null) : an.X2(oo6.a0(null, null, 2131749458, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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

    @Override // r71, q8
    public final int j() {
        return super.j() + (this.m0 != null ? an.M(44.0f) : 0);
    }

    @Override // r71, q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        if (this.m0 == null) {
            super.k(canvas, rectF, paint, paint2);
            return;
        }
        float M = an.M(16.0f);
        float[] fArr = this.s0;
        Arrays.fill(fArr, M);
        float M2 = an.M(6.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        this.r0.rewind();
        this.r0.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.r0, paint);
    }

    @Override // r71
    public final void l(CharSequence charSequence) {
        String G;
        hh7 hh7Var = this.i;
        TLRPC.MessageAction messageAction = hh7Var.k.action;
        boolean z = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i = this.c;
        CharSequence charSequence2 = null;
        if (z) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = e88.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    charSequence2 = oo6.M0(2131748418, null);
                } else {
                    charSequence2 = oo6.M0(tL_messageActionStarGiftOnchainOffer.buyer ? 2131749413 : 2131749439, null);
                }
            }
            n(null, null, X(e88.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer), false, charSequence2, 11, null, this.n, this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer);
            return;
        }
        int i2 = hh7Var.D;
        if (i2 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) an.X2(oo6.M0(2131749543, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) an.X2(oo6.M0(2131749540, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) an.X2(oo6.M0(2131749542, null)));
                } else {
                    int i3 = max / 60;
                    int i4 = max / 3600;
                    if (i4 > 0) {
                        G = oo6.G(i4, "ShortHoursAgo", new Object[0]) + " " + oo6.G(i3 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = oo6.G(i3, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = rw2.n(1, 0, G);
                    }
                    cz6.u(null, null, 2131749541, new Object[]{G}, spannableStringBuilder);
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
            String t = cm3.t(wp7.w1(i).b2(Long.valueOf(hh7.E0(hh7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append(hh7Var.Z3() ? oo6.M0(2131744936, null) : an.X2(oo6.a0(null, null, 2131744939, t)));
            } else {
                spannableStringBuilder2.append(hh7Var.Z3() ? oo6.M0(2131744925, null) : an.X2(oo6.a0(null, null, 2131744928, t)));
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(oo6.M0(2131744946, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(oo6.M0(2131744945, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(oo6.M0(2131744944, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(oo6.M0(2131744943, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(oo6.M0(2131744935, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(oo6.M0(2131744934, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(oo6.M0(2131744933, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(oo6.M0(2131744932, null)));
            }
            n(null, null, spannableStringBuilder2, false, null, 11, null, this.n, false);
        }
    }

    @Override // r71
    public final void o(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return;
        }
        float f3 = this.k;
        float f4 = this.l;
        zb2 zb2Var = this.a;
        zb2Var.d0(f3, f4);
        float f5 = 4.0f;
        float M = an.M(4.0f) + this.p;
        float f6 = 2.0f;
        float M2 = (this.n - an.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            qr0 qr0Var = (qr0) arrayList.get(i);
            float b = qr0Var.b();
            float M3 = (an.M(f5) + M2) * i;
            float f7 = M3 + M2;
            RectF rectF = this.t0;
            rectF.set(M3, M, f7, qr0Var.f + M);
            canvas.save();
            if (b != 1.0f) {
                f = f5;
                canvas.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f5;
            }
            float M4 = an.M(Math.min(6.75f, pwa.U0));
            float[] fArr = this.p0;
            Arrays.fill(fArr, M4);
            if ((qr0Var.g & 9) == 9) {
                float M5 = an.M(pwa.U0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((qr0Var.g & 10) == 10) {
                float M6 = an.M(pwa.U0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.q0.rewind();
            this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.q0, zb2Var.M(1.0f, 1));
            canvas.save();
            canvas.clipPath(this.q0);
            f3a f3aVar = qr0Var.s;
            if (f3aVar != null) {
                int i2 = (int) M;
                f3aVar.setBounds((int) M3, i2, (int) f7, qr0Var.f + i2);
                qr0Var.s.setAlpha(q28.d4);
                qr0Var.s.draw(canvas);
            }
            canvas.restore();
            canvas.save();
            float M7 = qr0Var.t != null ? an.M(26.0f) : 0;
            float x = wr1.x(M2 - (qr0Var.h.j() + (qr0Var.t != null ? an.M(f) : 0)), M7, f6, M3);
            Drawable drawable = qr0Var.t;
            if (drawable != null) {
                int i3 = (int) x;
                f2 = f6;
                drawable.setBounds(i3, (int) (((qr0Var.f - an.M(24.0f)) / f6) + M), an.M(24.0f) + i3, an.M(24.0f) + ((int) (((qr0Var.f - an.M(24.0f)) / f2) + M)));
                qr0Var.t.setAlpha(qr0Var.m ? 128 : q28.d4);
                qr0Var.t.draw(canvas);
                x += M7;
            } else {
                f2 = f6;
            }
            qr0Var.h.p = Math.max(1, (((int) M2) - an.M(15.0f)) - r4);
            qr0Var.h.f(canvas, x, (an.M(40.0f) / f2) + M, qr0Var.m ? 0.5f : 1.0f);
            canvas.restore();
            canvas.restore();
            i++;
            f5 = f;
            f6 = f2;
        }
    }

    @Override // r71
    public final void r(Canvas canvas, hh7 hh7Var) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.k0 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + an.M(10.0f) + an.M(1.9805f);
            int M2 = (int) ((M + an.M(48.0f)) - an.M(40.800003f));
            int M3 = (int) ((this.v - an.M(10.0f)) - an.M(1.7f));
            this.k0.setBounds(M2 - an.M(39.0f), M3, M2, an.M(42.6f) + M3);
            this.k0.draw(canvas);
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
        zb2 zb2Var = this.a;
        if (tL_messageActionStarGiftOnchainOffer2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                zb2Var.post(new n18(this, this.i, (byte) 10));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 == null || !this.h0 || this.i == null || this.H == null) {
            return;
        }
        HashMap hashMap = e88.a;
        int i = tL_messageActionStarGiftOnchainOffer3.expires_at;
        int i2 = this.c;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.i0;
        if (max <= 0) {
            if (i3 != 0) {
                this.i0 = 0;
                this.h0 = e88.i(i2, this.g0);
                zb2Var.post(new n18(this, this.i, (byte) 10));
                return;
            }
            return;
        }
        if (max != i3) {
            this.i0 = max;
            this.H.a(this.H.c, this.g, X(e88.d(this.g0), this.g0));
        }
        zb2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // r71
    public final int t(hh7 hh7Var) {
        if (hh7Var.D == 33) {
            return an.M(78.0f);
        }
        return 0;
    }

    @Override // r71
    public final float w(hh7 hh7Var) {
        return hh7Var.D == 35 ? 1.2f : 1.0f;
    }

    @Override // r71
    public final float y() {
        if (this.g0 != null) {
            return this.a.Q("paintChatActionText").getTextSize();
        }
        hh7 hh7Var = this.i;
        return (hh7Var == null || hh7Var.D != 35) ? super.y() : an.M(14.3f);
    }
}
