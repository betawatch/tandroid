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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs7 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qs7(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        int i = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((ss7) obj2).f0(i, j, (TLRPC.TL_error) obj);
                break;
            case 1:
                v08 v08Var = (v08) obj2;
                Long l = (Long) obj;
                if (!v08Var.I) {
                    final Context context = v08Var.getContext();
                    final int i2 = v08Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = v08Var.h1;
                    final long j2 = v08Var.i1;
                    long longValue = l.longValue();
                    final ewb ewbVar = v08Var.H0;
                    l61 l61Var = v08Var.r1;
                    Objects.requireNonNull(l61Var);
                    final vn7 vn7Var = new vn7(l61Var, (byte) 6);
                    final m41 m41Var = new m41(v08Var.c, v08Var.H0);
                    final t08 t08Var = new t08(v08Var, (byte) 1);
                    final t08 t08Var2 = new t08(v08Var, (byte) 2);
                    HashMap hashMap = b08.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    sendstargiftonchainoffer.amount = j3;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    q08.j(tL_starGiftUnique);
                    vn7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new sc((byte) 0), new qkc() { // from class: xz7
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r9v11 */
                        /* JADX WARN: Type inference failed for: r9v5 */
                        /* JADX WARN: Type inference failed for: r9v6, types: [h61[], java.lang.String, prb[]] */
                        @Override // qkc
                        public final void a(Object obj3, Object obj4) {
                            ?? r9;
                            ewb ewbVar2;
                            long j4;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            vn7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            ewb ewbVar3 = ewbVar;
                            m41 m41Var2 = m41Var;
                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                    String str = tL_starGiftUnique2.slug;
                                    zk7 a0 = zk7.a0(i3);
                                    a0.a.b(new fk7(a0, str, (byte) 1));
                                }
                                q08.w(context2, i3, ewbVar3, m41Var2, tL_error, null);
                                return;
                            }
                            e85 p = b08.p(context2, ewbVar3, m41Var2, i3, tL_payments_starGiftOnchainOfferTx);
                            if (p == null) {
                                return;
                            }
                            String j5 = q08.j(tL_starGiftUnique2);
                            sz7 sz7Var = new sz7(context2, i3, tL_starGiftUnique2, ewbVar3);
                            long j6 = j2;
                            String r = j6 != 0 ? fi3.r(i3, j6) : null;
                            sz7Var.b1(am.V2(!TextUtils.isEmpty(r) ? jh6.a0(null, null, 2131749544, r, j5) : jh6.a0(null, null, 2131749545, j5)), jh6.M0(2131749543, null));
                            int h = q08.h(tL_starGiftUnique2);
                            long j7 = j3;
                            long r2 = q08.r(h, j7);
                            long j8 = p.b;
                            long j9 = ((j8 + 99999) / 100000) * 100000;
                            long max = Math.max(0L, j9 - j7);
                            String M0 = jh6.M0(2131749510, null);
                            SpannableStringBuilder l2 = q08.l(j7 - r2);
                            qrb qrbVar = sz7Var.U1;
                            qrbVar.g(M0, l2, null, null);
                            if (r2 > 0) {
                                ewbVar2 = ewbVar3;
                                r9 = 0;
                                qrbVar.g(jh6.M0(2131749512, null), TextUtils.concat(q08.l(r2), " ", i61.b(q08.i(h), null, ewbVar2, null)), null, null);
                            } else {
                                r9 = 0;
                                ewbVar2 = ewbVar3;
                            }
                            if (j8 > j7) {
                                qrbVar.g(jh6.M0(2131749477, r9), q08.l(max), r9, r9);
                            }
                            qrbVar.g(jh6.M0(2131749511, r9), q08.l(j9), r9, r9);
                            qrbVar.g(jh6.M0(2131749469, r9), j5, r9, r9);
                            int i4 = tL_payments_starGiftOnchainOfferTx.expires_at;
                            if (i4 > 0) {
                                j4 = r2;
                                qrbVar.g(jh6.M0(2131749513, r9), jh6.x(i4, true), r9, r9);
                            } else {
                                j4 = r2;
                            }
                            TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                            walletonchaingiftactionoffercreate.offer_address = tL_payments_starGiftOnchainOfferTx.offer_address;
                            if (!TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                walletonchaingiftactionoffercreate.flags |= 1;
                                walletonchaingiftactionoffercreate.counterparty_address = tL_starGiftUnique2.owner_address;
                            }
                            walletonchaingiftactionoffercreate.price = j7;
                            walletonchaingiftactionoffercreate.amount = j8;
                            walletonchaingiftactionoffercreate.service_fee = j4;
                            if (i4 > 0) {
                                walletonchaingiftactionoffercreate.flags |= 2;
                                walletonchaingiftactionoffercreate.expires_at = i4;
                            }
                            p.h = walletonchaingiftactionoffercreate;
                            p.i = tL_starGiftUnique2;
                            sz7Var.a1(am.V2(jh6.M0(2131749516, null)));
                            sz7Var.l2 = 2131749551;
                            sz7Var.Z0(p);
                            sz7Var.o2 = new yb5(t08Var2, p, i4, (byte) 21);
                            sz7Var.X0(new qa7(t08Var, (byte) 25), new vn7(tL_starGiftUnique2, (byte) 5), new tz7(context2, i3, ewbVar2, sz7Var, (byte) 1));
                            sz7Var.show();
                        }
                    });
                    break;
                }
                break;
            default:
                ((era) obj2).H0(i, j, (ArrayList) obj);
                break;
        }
    }
}
