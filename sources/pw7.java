// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw7 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ pw7(KeyEvent.Callback callback, long j, int i, byte b) {
        this.a = b;
        this.d = callback;
        this.b = j;
        this.c = i;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                rw7 rw7Var = (rw7) callback;
                Long l = (Long) obj;
                if (!rw7Var.J) {
                    final Context context = rw7Var.getContext();
                    final int i2 = rw7Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = rw7Var.l1;
                    final long j = rw7Var.m1;
                    long longValue = l.longValue();
                    final trb trbVar = rw7Var.J0;
                    d51 d51Var = rw7Var.v1;
                    Objects.requireNonNull(d51Var);
                    final uk7 uk7Var = new uk7(d51Var, (byte) 7);
                    final e31 e31Var = new e31(rw7Var.c, rw7Var.J0);
                    final ow7 ow7Var = new ow7(rw7Var, (byte) 1);
                    final ow7 ow7Var2 = new ow7(rw7Var, (byte) 2);
                    HashMap hashMap = yv7.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j2 = this.b;
                    sendstargiftonchainoffer.amount = j2;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    lw7.i(tL_starGiftUnique);
                    uk7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new ic((byte) 0), new ggc() { // from class: uv7
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r13v0 */
                        /* JADX WARN: Type inference failed for: r13v1, types: [enb[], java.lang.String, z41[]] */
                        /* JADX WARN: Type inference failed for: r13v5 */
                        @Override // ggc
                        public final void a(Object obj2, Object obj3) {
                            pv7 pv7Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                            uk7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            trb trbVar2 = trbVar;
                            e31 e31Var2 = e31Var;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                    String str = tL_starGiftUnique2.slug;
                                    uh7 a0 = uh7.a0(i3);
                                    a0.a.c(new ya7(a0, str, (byte) 24));
                                }
                                lw7.u(context2, i3, trbVar2, e31Var2, tL_error, null);
                                return;
                            }
                            s45 p = yv7.p(context2, trbVar2, e31Var2, i3, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                return;
                            }
                            String i4 = lw7.i(tL_starGiftUnique2);
                            pv7 pv7Var2 = new pv7(context2, i3, tL_starGiftUnique2, trbVar2);
                            long j3 = j;
                            String r = j3 != 0 ? ig3.r(i3, j3) : null;
                            pv7Var2.h1(hl.T2(!TextUtils.isEmpty(r) ? xd6.a0(null, null, 2131749560, r, i4) : xd6.a0(null, null, 2131749561, i4)), xd6.M0(2131749559, null));
                            int g = lw7.g(tL_starGiftUnique2);
                            long j4 = j2;
                            long p2 = lw7.p(g, j4);
                            long j5 = p.b;
                            long j6 = ((j5 + 99999) / 100000) * 100000;
                            long max = Math.max(0L, j6 - j4);
                            ?? r13 = 0;
                            String M0 = xd6.M0(2131749526, null);
                            SpannableStringBuilder j7 = lw7.j(j4 - p2);
                            fnb fnbVar = pv7Var2.Y1;
                            fnbVar.g(M0, j7, null, null);
                            if (p2 > 0) {
                                r13 = 0;
                                fnbVar.g(xd6.M0(2131749528, null), TextUtils.concat(lw7.j(p2), " ", a51.b(lw7.h(g), null, trbVar2, null)), null, null);
                            }
                            if (j5 > j4) {
                                fnbVar.g(xd6.M0(2131749493, r13), lw7.j(max), r13, r13);
                            }
                            fnbVar.g(xd6.M0(2131749527, r13), lw7.j(j6), r13, r13);
                            fnbVar.g(xd6.M0(2131749485, r13), i4, r13, r13);
                            int i5 = tL_payments_starGiftOnchainOfferTx.expires_at;
                            if (i5 > 0) {
                                pv7Var = pv7Var2;
                                fnbVar.g(xd6.M0(2131749529, r13), xd6.x(i5, true), r13, r13);
                            } else {
                                pv7Var = pv7Var2;
                            }
                            TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                            walletonchaingiftactionoffercreate.offer_address = tL_payments_starGiftOnchainOfferTx.offer_address;
                            if (!TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                walletonchaingiftactionoffercreate.flags |= 1;
                                walletonchaingiftactionoffercreate.counterparty_address = tL_starGiftUnique2.owner_address;
                            }
                            walletonchaingiftactionoffercreate.price = j4;
                            walletonchaingiftactionoffercreate.amount = j5;
                            walletonchaingiftactionoffercreate.service_fee = p2;
                            if (i5 > 0) {
                                walletonchaingiftactionoffercreate.flags |= 2;
                                walletonchaingiftactionoffercreate.expires_at = i5;
                            }
                            p.h = walletonchaingiftactionoffercreate;
                            p.i = tL_starGiftUnique2;
                            pv7 pv7Var3 = pv7Var;
                            pv7Var3.g1(hl.T2(xd6.M0(2131749532, null)));
                            pv7Var3.p2 = 2131749567;
                            pv7Var3.f1(p);
                            pv7Var3.s2 = new m85(ow7Var2, p, i5, (byte) 18);
                            pv7Var3.d1(new qg7(ow7Var, (byte) 15), new uk7(tL_starGiftUnique2, (byte) 6), new qv7(context2, i3, trbVar2, pv7Var3, (byte) 1));
                            pv7Var3.show();
                        }
                    });
                    break;
                }
                break;
            default:
                ((yma) callback).D0(i, this.b, (ArrayList) obj);
                break;
        }
    }
}
