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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c18 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c18(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        int i = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((e18) obj2).m0(i, j, (TLRPC.TL_error) obj);
                break;
            case 1:
                z98 z98Var = (z98) obj2;
                Long l = (Long) obj;
                if (!z98Var.L) {
                    final Context context = z98Var.getContext();
                    final int i2 = z98Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = z98Var.k1;
                    final long j2 = z98Var.l1;
                    long longValue = l.longValue();
                    final krd krdVar = z98Var.K0;
                    z71 z71Var = z98Var.u1;
                    Objects.requireNonNull(z71Var);
                    final gi7 gi7Var = new gi7(z71Var, (byte) 8);
                    final x51 x51Var = new x51(z98Var.c, z98Var.K0);
                    final x98 x98Var = new x98(z98Var, (byte) 1);
                    final x98 x98Var2 = new x98(z98Var, (byte) 2);
                    HashMap hashMap = b98.a;
                    afd afdVar = new afd();
                    afdVar.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    afdVar.amount = j3;
                    afdVar.duration = i;
                    afdVar.random_id = longValue;
                    u98.j(tL_starGiftUnique);
                    gi7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(afdVar, new oc((byte) 0), new jhe() { // from class: x88
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r13v0 */
                        /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.String, v71[], vmd[]] */
                        /* JADX WARN: Type inference failed for: r13v5 */
                        @Override // jhe
                        public final void a(Object obj3, Object obj4) {
                            s88 s88Var;
                            roc rocVar = (roc) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            gi7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            krd krdVar2 = krdVar;
                            x51 x51Var2 = x51Var;
                            if (rocVar == null || rocVar.message == null) {
                                if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                    String str = tL_starGiftUnique2.slug;
                                    at7 b0 = at7.b0(i3);
                                    b0.a.b(new vq7(b0, str, (byte) 12));
                                }
                                u98.w(context2, i3, krdVar2, x51Var2, tL_error, null);
                                return;
                            }
                            pe5 p = b98.p(context2, krdVar2, x51Var2, i3, rocVar);
                            if (p == null) {
                                return;
                            }
                            String j4 = u98.j(tL_starGiftUnique2);
                            s88 s88Var2 = new s88(context2, i3, tL_starGiftUnique2, krdVar2);
                            long j5 = j2;
                            String r = j5 != 0 ? dm3.r(i3, j5) : null;
                            s88Var2.c1(an.X2(!TextUtils.isEmpty(r) ? qo6.a0(null, null, 2131749468, r, j4) : qo6.a0(null, null, 2131749469, j4)), qo6.M0(2131749467, null));
                            int h = u98.h(tL_starGiftUnique2);
                            long j6 = j3;
                            long r2 = u98.r(h, j6);
                            long j7 = p.b;
                            long j8 = ((j7 + 99999) / 100000) * 100000;
                            long max = Math.max(0L, j8 - j6);
                            ?? r13 = 0;
                            String M0 = qo6.M0(2131749434, null);
                            SpannableStringBuilder l2 = u98.l(j6 - r2);
                            wmd wmdVar = s88Var2.X1;
                            wmdVar.g(M0, l2, null, null);
                            if (r2 > 0) {
                                r13 = 0;
                                wmdVar.g(qo6.M0(2131749436, null), TextUtils.concat(u98.l(r2), " ", w71.b(u98.i(h), null, krdVar2, null)), null, null);
                            }
                            if (j7 > j6) {
                                wmdVar.g(qo6.M0(2131749401, r13), u98.l(max), r13, r13);
                            }
                            wmdVar.g(qo6.M0(2131749435, r13), u98.l(j8), r13, r13);
                            wmdVar.g(qo6.M0(2131749393, r13), j4, r13, r13);
                            int i4 = rocVar.expires_at;
                            if (i4 > 0) {
                                s88Var = s88Var2;
                                wmdVar.g(qo6.M0(2131749437, r13), qo6.x(i4, true), r13, r13);
                            } else {
                                s88Var = s88Var2;
                            }
                            TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                            walletonchaingiftactionoffercreate.offer_address = rocVar.offer_address;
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
                            s88 s88Var3 = s88Var;
                            s88Var3.b1(an.X2(qo6.M0(2131749440, null)));
                            s88Var3.o2 = 2131749475;
                            s88Var3.a1(p);
                            s88Var3.s2 = new pf5(x98Var2, p, i4, (byte) 21);
                            s88Var3.Y0(new s28(x98Var, (byte) 5), new gi7(tL_starGiftUnique2, (byte) 7), new t88(context2, i3, krdVar2, s88Var3, (byte) 1));
                            s88Var3.show();
                        }
                    });
                    break;
                }
                break;
            default:
                ((s1b) obj2).J0(i, j, (ArrayList) obj);
                break;
        }
    }
}
