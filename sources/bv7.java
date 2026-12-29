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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv7 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bv7(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        int i = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((dv7) obj2).m0(i, j, (TLRPC.TL_error) obj);
                break;
            case 1:
                a48 a48Var = (a48) obj2;
                Long l = (Long) obj;
                if (!a48Var.L) {
                    final Context context = a48Var.getContext();
                    final int i2 = a48Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = a48Var.k1;
                    final long j2 = a48Var.l1;
                    long longValue = l.longValue();
                    final ule uleVar = a48Var.K0;
                    w61 w61Var = a48Var.u1;
                    Objects.requireNonNull(w61Var);
                    final mc7 mc7Var = new mc7(w61Var, (byte) 8);
                    final v41 v41Var = new v41(a48Var.c, a48Var.K0);
                    final y38 y38Var = new y38(a48Var, (byte) 1);
                    final y38 y38Var2 = new y38(a48Var, (byte) 2);
                    HashMap hashMap = d38.a;
                    v9e v9eVar = new v9e();
                    v9eVar.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    v9eVar.amount = j3;
                    v9eVar.duration = i;
                    v9eVar.random_id = longValue;
                    v38.j(tL_starGiftUnique);
                    mc7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(v9eVar, new lc((byte) 0), new nbf() { // from class: a38
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r13v0 */
                        /* JADX WARN: Type inference failed for: r13v1, types: [ihe[], java.lang.String, s61[]] */
                        /* JADX WARN: Type inference failed for: r13v5 */
                        @Override // nbf
                        public final void a(Object obj3, Object obj4) {
                            u28 u28Var;
                            mid midVar = (mid) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            mc7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            ule uleVar2 = uleVar;
                            v41 v41Var2 = v41Var;
                            if (midVar == null || midVar.message == null) {
                                if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                    String str = tL_starGiftUnique2.slug;
                                    cn7 c0 = cn7.c0(i3);
                                    c0.a.b(new fk7(c0, str, (byte) 14));
                                }
                                v38.w(context2, i3, uleVar2, v41Var2, tL_error, null);
                                return;
                            }
                            na5 p = d38.p(context2, uleVar2, v41Var2, i3, midVar);
                            if (p == null) {
                                return;
                            }
                            String j4 = v38.j(tL_starGiftUnique2);
                            u28 u28Var2 = new u28(context2, i3, tL_starGiftUnique2, uleVar2);
                            long j5 = j2;
                            String r = j5 != 0 ? gj3.r(i3, j5) : null;
                            u28Var2.c1(nm.X2(!TextUtils.isEmpty(r) ? fj6.a0(null, null, 2131749468, r, j4) : fj6.a0(null, null, 2131749469, j4)), fj6.M0(2131749467, null));
                            int h = v38.h(tL_starGiftUnique2);
                            long j6 = j3;
                            long r2 = v38.r(h, j6);
                            long j7 = p.b;
                            long j8 = ((j7 + 99999) / 100000) * 100000;
                            long max = Math.max(0L, j8 - j6);
                            ?? r13 = 0;
                            String M0 = fj6.M0(2131749434, null);
                            SpannableStringBuilder l2 = v38.l(j6 - r2);
                            jhe jheVar = u28Var2.X1;
                            jheVar.g(M0, l2, null, null);
                            if (r2 > 0) {
                                r13 = 0;
                                jheVar.g(fj6.M0(2131749436, null), TextUtils.concat(v38.l(r2), " ", t61.b(v38.i(h), null, uleVar2, null)), null, null);
                            }
                            if (j7 > j6) {
                                jheVar.g(fj6.M0(2131749401, r13), v38.l(max), r13, r13);
                            }
                            jheVar.g(fj6.M0(2131749435, r13), v38.l(j8), r13, r13);
                            jheVar.g(fj6.M0(2131749393, r13), j4, r13, r13);
                            int i4 = midVar.expires_at;
                            if (i4 > 0) {
                                u28Var = u28Var2;
                                jheVar.g(fj6.M0(2131749437, r13), fj6.x(i4, true), r13, r13);
                            } else {
                                u28Var = u28Var2;
                            }
                            TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                            walletonchaingiftactionoffercreate.offer_address = midVar.offer_address;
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
                            u28 u28Var3 = u28Var;
                            u28Var3.b1(nm.X2(fj6.M0(2131749440, null)));
                            u28Var3.o2 = 2131749475;
                            u28Var3.a1(p);
                            u28Var3.s2 = new nb5(y38Var2, p, i4, (byte) 21);
                            u28Var3.Y0(new kv7(y38Var, (byte) 9), new mc7(tL_starGiftUnique2, (byte) 7), new v28(context2, i3, uleVar2, u28Var3, (byte) 1));
                            u28Var3.show();
                        }
                    });
                    break;
                }
                break;
            default:
                ((nsa) obj2).K0(i, j, (ArrayList) obj);
                break;
        }
    }
}
