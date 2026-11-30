// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e58 implements gfc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ e58(g68 g68Var, oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, c58 c58Var) {
        this.e = g68Var;
        this.b = ojVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = c58Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((g68) obj5).F0((oj) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (c58) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                break;
            case 1:
                wf9 wf9Var = (wf9) obj5;
                oj ojVar = (oj) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((hd) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    nwa nwaVar = new nwa(ojVar, tL_payments_paymentFormStarGift);
                    Context context = wf9Var.getContext();
                    kqb kqbVar = wf9Var.J0;
                    int i = wf9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = uv6.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new pwa(context, kqbVar, tL_starGiftUnique, nwaVar, i, j, m, true, new fw4(wf9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    break;
                }
                break;
            default:
                long longValue = ((Long) obj3).longValue();
                ((kxa) obj5).k1(this.d, (TL_stars.starGiftDepositPayload) obj4, longValue, (m01) obj, (yx4) obj2);
                break;
        }
    }

    public /* synthetic */ e58(wf9 wf9Var, hd hdVar, oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = wf9Var;
        this.f = hdVar;
        this.b = ojVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public /* synthetic */ e58(kxa kxaVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, yx4 yx4Var) {
        this.e = kxaVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = yx4Var;
    }
}
