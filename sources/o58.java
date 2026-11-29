// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o58 implements rfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o58(p68 p68Var, pk pkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, m58 m58Var) {
        this.e = p68Var;
        this.b = pkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = m58Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((p68) obj5).G0((pk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (m58) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                break;
            case 1:
                gg9 gg9Var = (gg9) obj5;
                pk pkVar = (pk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((ie) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    vwa vwaVar = new vwa(pkVar, tL_payments_paymentFormStarGift);
                    Context context = gg9Var.getContext();
                    wqb wqbVar = gg9Var.J0;
                    int i = gg9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = ow6.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new xwa(context, wqbVar, tL_starGiftUnique, vwaVar, i, j, m, true, new ax4(gg9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    break;
                }
                break;
            default:
                long longValue = ((Long) obj3).longValue();
                ((sxa) obj5).k1(this.d, (TL_stars.starGiftDepositPayload) obj4, longValue, (l11) obj, (uy4) obj2);
                break;
        }
    }

    public /* synthetic */ o58(gg9 gg9Var, ie ieVar, pk pkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = gg9Var;
        this.f = ieVar;
        this.b = pkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public /* synthetic */ o58(sxa sxaVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, uy4 uy4Var) {
        this.e = sxaVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = uy4Var;
    }
}
