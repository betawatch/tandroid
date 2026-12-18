// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi8 implements yvc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qi8(qj8 qj8Var, kk kkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, oi8 oi8Var) {
        this.e = qj8Var;
        this.b = kkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = oi8Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((qj8) obj5).O0((kk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (oi8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                break;
            case 1:
                ht9 ht9Var = (ht9) obj5;
                kk kkVar = (kk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((ee) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    sbb sbbVar = new sbb(kkVar, tL_payments_paymentFormStarGift);
                    Context context = ht9Var.getContext();
                    f6c f6cVar = ht9Var.K0;
                    int i = ht9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String k = ny6.k(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new ubb(context, f6cVar, tL_starGiftUnique, sbbVar, i, j, k, true, new c45(ht9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    break;
                }
                break;
            default:
                long longValue = ((Long) obj3).longValue();
                ((pcb) obj5).g1(this.d, (TL_stars.starGiftDepositPayload) obj4, longValue, (k21) obj, (y65) obj2);
                break;
        }
    }

    public /* synthetic */ qi8(ht9 ht9Var, ee eeVar, kk kkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = ht9Var;
        this.f = eeVar;
        this.b = kkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public /* synthetic */ qi8(pcb pcbVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, y65 y65Var) {
        this.e = pcbVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = y65Var;
    }
}
