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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o08 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o08(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        int i = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((q08) obj2).m0(i, j, (TLRPC.TL_error) obj);
                break;
            case 1:
                b98 b98Var = (b98) obj2;
                Long l = (Long) obj;
                if (!b98Var.L) {
                    final Context context = b98Var.getContext();
                    final int i2 = b98Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = b98Var.k1;
                    final long j2 = b98Var.l1;
                    long longValue = l.longValue();
                    final bqd bqdVar = b98Var.K0;
                    y71 y71Var = b98Var.u1;
                    Objects.requireNonNull(y71Var);
                    final sh7 sh7Var = new sh7(y71Var, (byte) 8);
                    final w51 w51Var = new w51(b98Var.c, b98Var.K0);
                    final z88 z88Var = new z88(b98Var, (byte) 1);
                    final z88 z88Var2 = new z88(b98Var, (byte) 2);
                    HashMap hashMap = e88.a;
                    qdd qddVar = new qdd();
                    qddVar.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    qddVar.amount = j3;
                    qddVar.duration = i;
                    qddVar.random_id = longValue;
                    w88.j(tL_starGiftUnique);
                    sh7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(qddVar, new oc((byte) 0), new xfe() { // from class: a88
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r13v0 */
                        /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.String, mld[], u71[]] */
                        /* JADX WARN: Type inference failed for: r13v5 */
                        @Override // xfe
                        public final void a(Object obj3, Object obj4) {
                            v78 v78Var;
                            jnc jncVar = (jnc) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            sh7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            bqd bqdVar2 = bqdVar;
                            w51 w51Var2 = w51Var;
                            if (jncVar == null || jncVar.message == null) {
                                if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                    String str = tL_starGiftUnique2.slug;
                                    ms7 b0 = ms7.b0(i3);
                                    b0.a.b(new qq7(b0, str, (byte) 11));
                                }
                                w88.w(context2, i3, bqdVar2, w51Var2, tL_error, null);
                                return;
                            }
                            oe5 p = e88.p(context2, bqdVar2, w51Var2, i3, jncVar);
                            if (p == null) {
                                return;
                            }
                            String j4 = w88.j(tL_starGiftUnique2);
                            v78 v78Var2 = new v78(context2, i3, tL_starGiftUnique2, bqdVar2);
                            long j5 = j2;
                            String r = j5 != 0 ? cm3.r(i3, j5) : null;
                            v78Var2.c1(an.X2(!TextUtils.isEmpty(r) ? oo6.a0(null, null, 2131749468, r, j4) : oo6.a0(null, null, 2131749469, j4)), oo6.M0(2131749467, null));
                            int h = w88.h(tL_starGiftUnique2);
                            long j6 = j3;
                            long r2 = w88.r(h, j6);
                            long j7 = p.b;
                            long j8 = ((j7 + 99999) / 100000) * 100000;
                            long max = Math.max(0L, j8 - j6);
                            ?? r13 = 0;
                            String M0 = oo6.M0(2131749434, null);
                            SpannableStringBuilder l2 = w88.l(j6 - r2);
                            nld nldVar = v78Var2.X1;
                            nldVar.g(M0, l2, null, null);
                            if (r2 > 0) {
                                r13 = 0;
                                nldVar.g(oo6.M0(2131749436, null), TextUtils.concat(w88.l(r2), " ", v71.b(w88.i(h), null, bqdVar2, null)), null, null);
                            }
                            if (j7 > j6) {
                                nldVar.g(oo6.M0(2131749401, r13), w88.l(max), r13, r13);
                            }
                            nldVar.g(oo6.M0(2131749435, r13), w88.l(j8), r13, r13);
                            nldVar.g(oo6.M0(2131749393, r13), j4, r13, r13);
                            int i4 = jncVar.expires_at;
                            if (i4 > 0) {
                                v78Var = v78Var2;
                                nldVar.g(oo6.M0(2131749437, r13), oo6.x(i4, true), r13, r13);
                            } else {
                                v78Var = v78Var2;
                            }
                            TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                            walletonchaingiftactionoffercreate.offer_address = jncVar.offer_address;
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
                            v78 v78Var3 = v78Var;
                            v78Var3.b1(an.X2(oo6.M0(2131749440, null)));
                            v78Var3.o2 = 2131749475;
                            v78Var3.a1(p);
                            v78Var3.s2 = new nf5(z88Var2, p, i4, (byte) 21);
                            v78Var3.Y0(new e28(z88Var, (byte) 5), new sh7(tL_starGiftUnique2, (byte) 7), new w78(context2, i3, bqdVar2, v78Var3, (byte) 1));
                            v78Var3.show();
                        }
                    });
                    break;
                }
                break;
            default:
                ((t0b) obj2).J0(i, j, (ArrayList) obj);
                break;
        }
    }
}
