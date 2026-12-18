// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tz7 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tz7(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        int i = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((vz7) obj2).l0(i, j, (TLRPC.TL_error) obj);
                break;
            case 1:
                o88 o88Var = (o88) obj2;
                Long l = (Long) obj;
                if (!o88Var.L) {
                    final Context context = o88Var.getContext();
                    final int i2 = o88Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = o88Var.k1;
                    final long j2 = o88Var.l1;
                    long longValue = l.longValue();
                    final f6c f6cVar = o88Var.K0;
                    f71 f71Var = o88Var.u1;
                    Objects.requireNonNull(f71Var);
                    final hi7 hi7Var = new hi7(f71Var, (byte) 7);
                    final d51 d51Var = new d51(o88Var.c, o88Var.K0);
                    final m88 m88Var = new m88(o88Var, (byte) 1);
                    final m88 m88Var2 = new m88(o88Var, (byte) 2);
                    HashMap hashMap = r78.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    sendstargiftonchainoffer.amount = j3;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    j88.j(tL_starGiftUnique);
                    hi7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new tc((byte) 0), new rvc() { // from class: n78
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r13v0 */
                        /* JADX WARN: Type inference failed for: r13v1, types: [b71[], java.lang.String, p1c[]] */
                        /* JADX WARN: Type inference failed for: r13v5 */
                        @Override // rvc
                        public final void a(Object obj3, Object obj4) {
                            i78 i78Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            hi7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            f6c f6cVar2 = f6cVar;
                            d51 d51Var2 = d51Var;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                    String str = tL_starGiftUnique2.slug;
                                    sr7 a0 = sr7.a0(i3);
                                    a0.a.b(new dq7(a0, str, (byte) 10));
                                }
                                j88.w(context2, i3, f6cVar2, d51Var2, tL_error, null);
                                return;
                            }
                            nd5 p = r78.p(context2, f6cVar2, d51Var2, i3, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                return;
                            }
                            String j4 = j88.j(tL_starGiftUnique2);
                            i78 i78Var2 = new i78(context2, i3, tL_starGiftUnique2, f6cVar2);
                            long j5 = j2;
                            String r = j5 != 0 ? gl3.r(i3, j5) : null;
                            i78Var2.b1(cm.V2(!TextUtils.isEmpty(r) ? on6.a0(null, null, 2131749511, r, j4) : on6.a0(null, null, 2131749512, j4)), on6.M0(2131749510, null));
                            int h = j88.h(tL_starGiftUnique2);
                            long j6 = j3;
                            long r2 = j88.r(h, j6);
                            long j7 = p.b;
                            long j8 = ((j7 + 99999) / 100000) * 100000;
                            long max = Math.max(0L, j8 - j6);
                            ?? r13 = 0;
                            String M0 = on6.M0(2131749477, null);
                            SpannableStringBuilder l2 = j88.l(j6 - r2);
                            q1c q1cVar = i78Var2.X1;
                            q1cVar.g(M0, l2, null, null);
                            if (r2 > 0) {
                                r13 = 0;
                                q1cVar.g(on6.M0(2131749479, null), TextUtils.concat(j88.l(r2), " ", c71.b(j88.i(h), null, f6cVar2, null)), null, null);
                            }
                            if (j7 > j6) {
                                q1cVar.g(on6.M0(2131749444, r13), j88.l(max), r13, r13);
                            }
                            q1cVar.g(on6.M0(2131749478, r13), j88.l(j8), r13, r13);
                            q1cVar.g(on6.M0(2131749436, r13), j4, r13, r13);
                            int i4 = tL_payments_starGiftOnchainOfferTx.expires_at;
                            if (i4 > 0) {
                                i78Var = i78Var2;
                                q1cVar.g(on6.M0(2131749480, r13), on6.x(i4, true), r13, r13);
                            } else {
                                i78Var = i78Var2;
                            }
                            TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                            walletonchaingiftactionoffercreate.offer_address = tL_payments_starGiftOnchainOfferTx.offer_address;
                            if (!TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                walletonchaingiftactionoffercreate.flags |= 1;
                                walletonchaingiftactionoffercreate.counterparty_address = tL_starGiftUnique2.owner_address;
                            }
                            walletonchaingiftactionoffercreate.price = j6;
                            walletonchaingiftactionoffercreate.amount = j7;
                            walletonchaingiftactionoffercreate.service_fee = r2;
                            if (i4 > 0) {
                                walletonchaingiftactionoffercreate.flags |= 2;
                                walletonchaingiftactionoffercreate.expires_at = i4;
                            }
                            p.h = walletonchaingiftactionoffercreate;
                            p.i = tL_starGiftUnique2;
                            i78 i78Var3 = i78Var;
                            i78Var3.a1(cm.V2(on6.M0(2131749483, null)));
                            i78Var3.o2 = 2131749518;
                            i78Var3.Z0(p);
                            i78Var3.r2 = new rh5(m88Var2, p, i4, (byte) 22);
                            i78Var3.X0(new vf7(m88Var, (byte) 29), new hi7(tL_starGiftUnique2, (byte) 6), new j78(context2, i3, f6cVar2, i78Var3, (byte) 1));
                            i78Var3.show();
                        }
                    });
                    break;
                }
                break;
            default:
                ((m0b) obj2).I0(i, j, (ArrayList) obj);
                break;
        }
    }
}
