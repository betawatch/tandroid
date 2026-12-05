// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o98 implements fkc {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o98(pa8 pa8Var, xj xjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, m98 m98Var) {
        this.e = pa8Var;
        this.b = xjVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = m98Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((pa8) obj5).G0((xj) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (m98) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                break;
            case 1:
                dk9 dk9Var = (dk9) obj5;
                xj xjVar = (xj) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((qd) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    g1b g1bVar = new g1b(xjVar, tL_payments_paymentFormStarGift);
                    Context context = dk9Var.getContext();
                    hvb hvbVar = dk9Var.H0;
                    int i = dk9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = wx6.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new i1b(context, hvbVar, tL_starGiftUnique, g1bVar, i, j, m, true, new az4(dk9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    break;
                }
                break;
            default:
                long longValue = ((Long) obj3).longValue();
                ((d2b) obj5).e1(this.d, (TL_stars.starGiftDepositPayload) obj4, longValue, (k11) obj, (t05) obj2);
                break;
        }
    }

    public /* synthetic */ o98(dk9 dk9Var, qd qdVar, xj xjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = dk9Var;
        this.f = qdVar;
        this.b = xjVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public /* synthetic */ o98(d2b d2bVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, t05 t05Var) {
        this.e = d2bVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = t05Var;
    }
}
