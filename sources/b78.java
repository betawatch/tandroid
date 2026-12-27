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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b78 extends s71 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public u85 k0;
    public final ArrayList l0;
    public re m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public b78(zg2 zg2Var, int i, krd krdVar) {
        super(zg2Var, i, krdVar);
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
        spannableStringBuilder.setSpan(new tl3(an.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            tx1.p();
            spannableStringBuilder.setSpan(tx1.g(an.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // s71
    public final boolean A() {
        vh7 vh7Var = this.i;
        return vh7Var != null && vh7Var.D == 33;
    }

    @Override // s71
    public final boolean B() {
        vh7 vh7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (vh7Var = this.i) != null && vh7Var.D == 33) ? false : true;
    }

    @Override // s71
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        return tL_messageActionStarGiftOnchainOffer != null && this.h0 && b98.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id);
    }

    @Override // s71
    public final boolean E(float f, float f2) {
        vh7 vh7Var = this.i;
        if (vh7Var != null && vh7Var.D == 33 && this.s.contains(f, f2)) {
            return this.M == null || !this.t.contains(f, f2);
        }
        return false;
    }

    @Override // s71
    public final boolean F(vh7 vh7Var) {
        return true;
    }

    @Override // s71
    public final void I(vh7 vh7Var, wn1 wn1Var) {
        if (this.g0 == null) {
            return;
        }
        ac2 ac2Var = this.a;
        ac2Var.playSoundEffect(0);
        e y = wn1Var != null ? wn1Var.y() : LaunchActivity.T();
        if (y != null) {
            final x51 b0 = x51.b0(y);
            if (this.g0.buyer) {
                final Context context = ac2Var.getContext();
                int i1 = vh7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = b98.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (b98.b(j)) {
                    ucd ucdVar = new ucd();
                    ucdVar.offer_msg_id = i1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    oc ocVar = new oc((byte) 0);
                    final krd krdVar = this.d;
                    connectionsManager.sendRequestTyped(ucdVar, ocVar, new jhe() { // from class: z88
                        @Override // jhe
                        public final void a(Object obj, Object obj2) {
                            roc rocVar = (roc) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            krd krdVar2 = krdVar;
                            x51 x51Var = b0;
                            if (rocVar == null || rocVar.message == null) {
                                b98.g(j2);
                                u98.w(context2, i2, krdVar2, x51Var, tL_error, null);
                                return;
                            }
                            pe5 p = b98.p(context2, krdVar2, x51Var, i2, rocVar);
                            if (p == null) {
                                b98.g(j2);
                                return;
                            }
                            k68 k68Var = new k68(context2, i2, tL_messageActionStarGiftOnchainOffer, rocVar, p, krdVar2, x51Var);
                            int i3 = s88.y2;
                            boolean[] zArr = new boolean[1];
                            rn7 rn7Var = new rn7(zArr, new Runnable[]{c.F(i2).m(p, new o(zArr, rn7Var, k68Var, (byte) 24))}, k68Var, (byte) 28);
                            an.i3(rn7Var, 5000L);
                        }
                    });
                }
            } else {
                final Context context2 = ac2Var.getContext();
                final int i12 = vh7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = b98.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (b98.k(i2, j2)) {
                    b98.r(b0);
                } else if (b98.b(j2)) {
                    pcd pcdVar = new pcd();
                    pcdVar.offer_msg_id = i12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    oc ocVar2 = new oc((byte) 0);
                    final krd krdVar2 = this.d;
                    connectionsManager2.sendRequestTyped(pcdVar, ocVar2, new jhe() { // from class: y88
                        @Override // jhe
                        public final void a(Object obj, Object obj2) {
                            roc rocVar = (roc) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            krd krdVar3 = krdVar2;
                            int i3 = i2;
                            x51 x51Var = b0;
                            if (rocVar == null || rocVar.message == null) {
                                b98.g(j3);
                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                    u98.w(context3, i3, krdVar3, x51Var, tL_error, null);
                                    return;
                                } else {
                                    u98.u(context3, krdVar3, qo6.M0(2131749414, null), null);
                                    return;
                                }
                            }
                            pe5 p = b98.p(context3, krdVar3, x51Var, i3, rocVar);
                            if (p == null) {
                                b98.g(j3);
                                return;
                            }
                            toc tocVar = rocVar.gasless_message;
                            if (tocVar != null) {
                                try {
                                    pe5 a = pe5.a(tocVar);
                                    List list = a.g;
                                    if (list == null) {
                                        list = Collections.singletonList(a);
                                    }
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        } else if (((pe5) it.next()).e != 3) {
                                            a = null;
                                            break;
                                        }
                                    }
                                    p.f = a;
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                }
                            }
                            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = tL_messageActionStarGiftOnchainOffer2;
                            TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer3.gift;
                            String j4 = starGift != null ? u98.j(starGift) : "";
                            s88 s88Var = new s88(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, krdVar3);
                            s88Var.c1(an.X2(qo6.a0(null, null, 2131749430, j4, u98.n(tL_messageActionStarGiftOnchainOffer3.amount))), qo6.M0(2131749429, null));
                            String M0 = qo6.M0(2131749396, null);
                            SpannableStringBuilder o = u98.o(tL_messageActionStarGiftOnchainOffer3.amount);
                            wmd wmdVar = s88Var.X1;
                            wmdVar.g(M0, o, null, null);
                            u98.c(s88Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, krdVar3);
                            TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                            if (starGift2 != null) {
                                u98.b(s88Var, starGift2);
                                if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                    wmdVar.g(qo6.M0(2131750180, null), qo6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(qo6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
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
                            b98.j(j5, Long.MAX_VALUE);
                            s88Var.setOnDismissListener(new u88(zArr, j5, (byte) 1));
                            s88Var.u2.setVisibility(0);
                            String M02 = qo6.M0(2131749466, null);
                            b21 b21Var = new b21(context3, i3, i12, tL_messageActionStarGiftOnchainOffer3, krdVar3, s88Var);
                            z71 z71Var = s88Var.a2;
                            z71Var.i(M02, false, true);
                            z71Var.setOnClickListener(new j46(s88Var, b21Var, (byte) 16));
                            int i4 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                            w07 w07Var = new w07((byte) 7);
                            s88Var.l2 = i4;
                            s88Var.m2 = w07Var;
                            s88Var.X0();
                            s88Var.Z0(qo6.M0(2131749433, null));
                            s88Var.o2 = 2131749476;
                            s88Var.a1(p);
                            String str = j4;
                            s88Var.Y0(new zk7((Object) zArr, j5, i3, (Object) str, (byte) 15), new hw0(str, j5, i3, tL_messageActionStarGiftOnchainOffer3), new t88(context3, i3, krdVar3, s88Var, (byte) 0));
                            s88Var.show();
                        }
                    });
                }
            }
        }
        ac2Var.invalidate();
    }

    @Override // s71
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
        krd krdVar;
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
        krd krdVar2 = this.d;
        int i4 = -1;
        ac2 ac2Var = this.a;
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
                    ac2Var.V();
                    if (qr0Var.s == null) {
                        e4a W = ord.W(ord.u0(ord.Yc, krdVar2), 6, 6);
                        qr0Var.s = W;
                        W.setCallback(ac2Var);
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
            e4a e4aVar = qr0Var2.s;
            if (e4aVar != null) {
                e4aVar.setState(StateSet.NOTHING);
            }
            qr0Var2.c(false);
            this.n0 = -1;
            ac2Var.V();
            return false;
        }
        if (this.n0 == -1) {
            return false;
        }
        ac2Var.playSoundEffect(0);
        qr0 qr0Var3 = (qr0) arrayList.get(this.n0);
        e4a e4aVar2 = qr0Var3.s;
        if (e4aVar2 != null) {
            e4aVar2.setState(StateSet.NOTHING);
        }
        qr0Var3.c(false);
        if (ac2Var.getDelegate() != null && !qr0Var3.m && (ct0Var = qr0Var3.j) != null) {
            final vh7 vh7Var = this.i;
            if (vh7Var != null) {
                wn1 delegate = ac2Var.getDelegate();
                byte b = ct0Var.a;
                if (b == 5) {
                    e y = delegate != null ? delegate.y() : null;
                    if (y != null) {
                        dl.s0(y, qo6.M0(2131749555, null), an.X2(qo6.a0(null, null, 2131749556, dm3.s(vh7.E0(vh7Var.k)))), qo6.M0(2131749557, null), true, new rn7(this, vh7Var, y, (byte) 26));
                    }
                } else if (b == 6) {
                    TLRPC.Message message3 = vh7Var.k;
                    if (message3 != null) {
                        TLRPC.MessageAction messageAction = message3.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                            e R = LaunchActivity.R();
                            Context context = ac2Var.getContext();
                            long E0 = vh7.E0(vh7Var.k);
                            int i1 = vh7Var.i1();
                            int[] iArr = o75.F1;
                            hl n = hl.n(tL_messageActionStarGiftPurchaseOffer.price);
                            il ilVar = n.a;
                            int i6 = this.c;
                            il ilVar2 = il.a;
                            hl j3 = hl.j((n.b * (ilVar == ilVar2 ? kq7.w1(i6).r4.m.f() : kq7.w1(i6).r4.n.f())) / 1000, ilVar);
                            TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String l = qz6.l(starGift.num, ',', sb);
                            if (E0 >= 0) {
                                j = 0;
                                O0 = kq7.w1(i6).b2(Long.valueOf(E0));
                                j2 = E0;
                                i2 = i1;
                                eVar = R;
                            } else {
                                j = 0;
                                j2 = E0;
                                i2 = i1;
                                eVar = R;
                                O0 = kq7.w1(i6).O0(Long.valueOf(-j2));
                            }
                            TLObject tLObject = O0;
                            String d = n.d();
                            String d2 = j3.d();
                            boolean z2 = ilVar == il.b;
                            LinearLayout j4 = de9.j(context, 1);
                            boolean z3 = z2;
                            j4.addView(new hdb(context, starGift, tLObject), tzg.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            qsd.X(textView, ord.d5, krdVar2);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(an.X2(ilVar == ilVar2 ? qo6.a0(null, null, 2131749533, d, dm3.s(j2), l, d2) : qo6.a0(null, null, 2131749532, d, dm3.s(j2), l, d2)));
                            j4.addView(textView, tzg.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            wmd wmdVar = new wmd(context, krdVar2);
                            frameLayout.addView(wmdVar, tzg.e(-1, -1, e38.D1));
                            geb.W0(wmdVar, sgb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                            geb.W0(wmdVar, sgb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                            geb.W0(wmdVar, sgb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                            j4.addView(frameLayout, tzg.t(-1, -2, 48, 23, 16, 23, 4));
                            hl k = hl.k(starGift.value_usd_amount / Math.pow(10.0d, vk0.h().g("USD")), ilVar);
                            if (k.c() <= 0.0d || starGift.value_usd_amount <= j) {
                                krdVar = krdVar2;
                            } else {
                                krdVar = krdVar2;
                                if (k.b >= j3.b) {
                                    int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                    X2 = an.X2(qo6.a0(null, null, 2131749582, xr1.o(round, "%"), starGift.title));
                                    z = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    X2 = an.X2(qo6.a0(null, null, 2131749585, xr1.o((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                    z = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(X2);
                                qsd.X(textView2, z ? ord.j7 : ord.s6, krdVar);
                                j4.addView(textView2, tzg.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                            alertDialog$Builder.n(j4);
                            alertDialog$Builder.j(wib.d1(qo6.a0(null, null, 2131749550, d2), z3), new my3(i2, i6, eVar));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        e y2 = delegate != null ? delegate.y() : null;
                        if (y2 != null && (message2 = vh7Var.k) != null) {
                            TLRPC.MessageAction messageAction2 = message2.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                final byte b2 = 0;
                                dl.s0(y2, qo6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131744941 : 2131744930, null), qo6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131744942 : 2131744931, null), qo6.M0(2131744947, null), false, new Runnable(this) { // from class: a78
                                    public final /* synthetic */ b78 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                        vh7 vh7Var2 = vh7Var;
                                        b78 b78Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                kq7.w1(b78Var.c).y5(vh7.E0(vh7Var2.k), vh7Var2.i1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                break;
                                            default:
                                                kq7.w1(b78Var.c).y5(vh7.E0(vh7Var2.k), vh7Var2.i1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        e y3 = delegate != null ? delegate.y() : null;
                        if (y3 != null && (message = vh7Var.k) != null) {
                            TLRPC.MessageAction messageAction3 = message.action;
                            if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                final byte b3 = 1;
                                dl.s0(y3, qo6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131744941 : 2131744930, null), qo6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131744940 : 2131744929, null), qo6.M0(2131744947, null), false, new Runnable(this) { // from class: a78
                                    public final /* synthetic */ b78 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                        vh7 vh7Var2 = vh7Var;
                                        b78 b78Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                kq7.w1(b78Var.c).y5(vh7.E0(vh7Var2.k), vh7Var2.i1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                break;
                                            default:
                                                kq7.w1(b78Var.c).y5(vh7.E0(vh7Var2.k), vh7Var2.i1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
        ac2Var.V();
        return false;
    }

    @Override // s71
    public final void K(vh7 vh7Var, wn1 wn1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = vh7Var.D;
        ac2 ac2Var = this.a;
        if (i != 33) {
            if (wn1Var != null) {
                wn1Var.p(ac2Var);
                ac2Var.playSoundEffect(0);
                return;
            }
            return;
        }
        vh7 vh7Var2 = this.i;
        if (vh7Var2 == null || (message = vh7Var2.k) == null) {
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
        ac2Var.playSoundEffect(0);
        geb gebVar = new geb(ac2Var.getContext(), this.c, 0L, this.d, null);
        gebVar.m2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
        gebVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // s71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(vh7 vh7Var, boolean z) {
        TLRPC.Document document;
        boolean z2;
        TLRPC.Document document2;
        re reVar;
        ArrayList arrayList = this.l0;
        arrayList.clear();
        this.m0 = null;
        this.g0 = null;
        TLRPC.MessageAction messageAction = vh7Var.k.action;
        int i = vh7Var.D;
        ImageReceiver imageReceiver = this.e;
        if (i == 34) {
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            imageReceiver.f0(null);
            return;
        }
        boolean z3 = messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest;
        int i2 = -1;
        ac2 ac2Var = this.a;
        int i3 = this.c;
        int i4 = 0;
        if (!z3) {
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                if (starGift != null) {
                    document2 = fxd.e(starGift);
                    N(tL_messageActionStarGiftPurchaseOffer.gift);
                } else {
                    document2 = null;
                }
                boolean z4 = tL_messageActionStarGiftPurchaseOffer.expires_at < ConnectionsManager.getInstance(i3).getCurrentTime();
                if (!vh7Var.Z3() && !tL_messageActionStarGiftPurchaseOffer.accepted && !tL_messageActionStarGiftPurchaseOffer.declined && !z4) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new at0[]{new ct0(5, 2131749579, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new ct0(6, 2131749589, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new re((at0[][]) arrayList2.toArray(new at0[arrayList2.size()][]), 0, (byte) 2);
                }
                z2 = 8;
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer.gift;
                if (starGift2 != null) {
                    document = fxd.e(starGift2);
                    N(starGift2);
                } else {
                    document = null;
                }
                this.g0 = tL_messageActionStarGiftOnchainOffer;
                this.h0 = b98.i(i3, tL_messageActionStarGiftOnchainOffer);
                this.i0 = -1;
                if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                    u85 u85Var = this.k0;
                    if (u85Var == null) {
                        u85Var = new u85(ac2Var, 0.85f);
                        this.k0 = u85Var;
                    }
                    if (tL_messageActionStarGiftOnchainOffer.buyer || !(tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled)) {
                        u85Var.e((TL_stars.starGiftAttributeBackdrop) sgb.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class), false, false);
                        z2 = 8;
                        this.k0.h(9, "#".concat(qo6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                        document2 = document;
                    } else {
                        u85Var.f(-698031);
                        this.k0.h(10, qo6.M0(2131749438, null), false);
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
                        qr0 qr0Var = new qr0(new s28(ac2Var, (byte) 3));
                        qr0Var.j = (ct0) at0Var;
                        int c = at0Var.c();
                        if (c != 0) {
                            Drawable drawable = ac2Var.getResources().getDrawable(c);
                            qr0Var.t = drawable;
                            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                        }
                        qr0Var.f = an.M(40.0f);
                        int i7 = qr0Var.g | 8;
                        qr0Var.g = i7;
                        int b = e1g.b(i7, 1, i6 == 0);
                        qr0Var.g = b;
                        qr0Var.g = e1g.b(b, 2, i6 == 1);
                        qr0Var.h = new eod(at0Var.d(), (TextPaint) ac2Var.Q("paintChatBotButton"));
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
                O(vh7Var, document2, null);
                return;
            }
            return;
        }
        boolean z6 = ((TLRPC.TL_messageActionNoForwardsRequest) messageAction).expired || ((long) vh7Var.k.date) + kq7.w1(i3).r4.V.g(TimeUnit.SECONDS) < ((long) ConnectionsManager.getInstance(i3).getCurrentTime());
        if (!vh7Var.Z3() && !z6) {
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

    @Override // s71
    public final void T(vh7 vh7Var) {
        if (vh7Var.D == 33) {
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
        Long l = (Long) b98.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && b98.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.c;
        return b98.k(i, j) || b98.m(i, j);
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = b98.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = qo6.M0(2131749420, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = qo6.M0(2131749419, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = qo6.M0(2131749424, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? qo6.M0(2131749422, null) : max == 0 ? qo6.M0(2131749421, null) : an.X2(qo6.a0(null, null, 2131749458, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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

    @Override // s71, q8
    public final int j() {
        return super.j() + (this.m0 != null ? an.M(44.0f) : 0);
    }

    @Override // s71, q8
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

    @Override // s71
    public final void l(CharSequence charSequence) {
        String G;
        vh7 vh7Var = this.i;
        TLRPC.MessageAction messageAction = vh7Var.k.action;
        boolean z = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i = this.c;
        CharSequence charSequence2 = null;
        if (z) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = b98.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    charSequence2 = qo6.M0(2131748418, null);
                } else {
                    charSequence2 = qo6.M0(tL_messageActionStarGiftOnchainOffer.buyer ? 2131749413 : 2131749439, null);
                }
            }
            n(null, null, X(b98.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer), false, charSequence2, 11, null, this.n, this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer);
            return;
        }
        int i2 = vh7Var.D;
        if (i2 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) an.X2(qo6.M0(2131749543, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) an.X2(qo6.M0(2131749540, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) an.X2(qo6.M0(2131749542, null)));
                } else {
                    int i3 = max / 60;
                    int i4 = max / 3600;
                    if (i4 > 0) {
                        G = qo6.G(i4, "ShortHoursAgo", new Object[0]) + " " + qo6.G(i3 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = qo6.G(i3, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = sw2.n(1, 0, G);
                    }
                    qz6.u(null, null, 2131749541, new Object[]{G}, spannableStringBuilder);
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
            String t = dm3.t(kq7.w1(i).b2(Long.valueOf(vh7.E0(vh7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append(vh7Var.Z3() ? qo6.M0(2131744936, null) : an.X2(qo6.a0(null, null, 2131744939, t)));
            } else {
                spannableStringBuilder2.append(vh7Var.Z3() ? qo6.M0(2131744925, null) : an.X2(qo6.a0(null, null, 2131744928, t)));
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744946, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744945, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744944, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744943, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744935, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744934, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744933, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744932, null)));
            }
            n(null, null, spannableStringBuilder2, false, null, 11, null, this.n, false);
        }
    }

    @Override // s71
    public final void o(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return;
        }
        float f3 = this.k;
        float f4 = this.l;
        ac2 ac2Var = this.a;
        ac2Var.d0(f3, f4);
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
            float M4 = an.M(Math.min(6.75f, pxa.U0));
            float[] fArr = this.p0;
            Arrays.fill(fArr, M4);
            if ((qr0Var.g & 9) == 9) {
                float M5 = an.M(pxa.U0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((qr0Var.g & 10) == 10) {
                float M6 = an.M(pxa.U0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.q0.rewind();
            this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.q0, ac2Var.M(1.0f, 1));
            canvas.save();
            canvas.clipPath(this.q0);
            e4a e4aVar = qr0Var.s;
            if (e4aVar != null) {
                int i2 = (int) M;
                e4aVar.setBounds((int) M3, i2, (int) f7, qr0Var.f + i2);
                qr0Var.s.setAlpha(e38.d4);
                qr0Var.s.draw(canvas);
            }
            canvas.restore();
            canvas.save();
            float M7 = qr0Var.t != null ? an.M(26.0f) : 0;
            float x = xr1.x(M2 - (qr0Var.h.j() + (qr0Var.t != null ? an.M(f) : 0)), M7, f6, M3);
            Drawable drawable = qr0Var.t;
            if (drawable != null) {
                int i3 = (int) x;
                f2 = f6;
                drawable.setBounds(i3, (int) (((qr0Var.f - an.M(24.0f)) / f6) + M), an.M(24.0f) + i3, an.M(24.0f) + ((int) (((qr0Var.f - an.M(24.0f)) / f2) + M)));
                qr0Var.t.setAlpha(qr0Var.m ? 128 : e38.d4);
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

    @Override // s71
    public final void r(Canvas canvas, vh7 vh7Var) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.k0 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + an.M(10.0f) + an.M(1.9805f);
            int M2 = (int) ((M + an.M(48.0f)) - an.M(40.800003f));
            int M3 = (int) ((this.v - an.M(10.0f)) - an.M(1.7f));
            this.k0.setBounds(M2 - an.M(39.0f), M3, M2, an.M(42.6f) + M3);
            this.k0.draw(canvas);
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
        ac2 ac2Var = this.a;
        if (tL_messageActionStarGiftOnchainOffer2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                ac2Var.post(new y18(this, this.i, (byte) 11));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 == null || !this.h0 || this.i == null || this.H == null) {
            return;
        }
        HashMap hashMap = b98.a;
        int i = tL_messageActionStarGiftOnchainOffer3.expires_at;
        int i2 = this.c;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.i0;
        if (max <= 0) {
            if (i3 != 0) {
                this.i0 = 0;
                this.h0 = b98.i(i2, this.g0);
                ac2Var.post(new y18(this, this.i, (byte) 11));
                return;
            }
            return;
        }
        if (max != i3) {
            this.i0 = max;
            this.H.a(this.H.c, this.g, X(b98.d(this.g0), this.g0));
        }
        ac2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // s71
    public final int t(vh7 vh7Var) {
        if (vh7Var.D == 33) {
            return an.M(78.0f);
        }
        return 0;
    }

    @Override // s71
    public final float w(vh7 vh7Var) {
        return vh7Var.D == 35 ? 1.2f : 1.0f;
    }

    @Override // s71
    public final float y() {
        if (this.g0 != null) {
            return this.a.Q("paintChatActionText").getTextSize();
        }
        vh7 vh7Var = this.i;
        return (vh7Var == null || vh7Var.D != 35) ? super.y() : an.M(14.3f);
    }
}
