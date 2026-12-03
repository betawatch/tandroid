// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sza {
    public final wj a;
    public final TLRPC.TL_payments_paymentFormStarGift b;
    public final vj c;

    public sza(wj wjVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        long j;
        this.a = wjVar;
        this.b = tL_payments_paymentFormStarGift;
        b3b[][] b3bVarArr = b3b.S;
        if (tL_payments_paymentFormStarGift != null) {
            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j += tL_labeledPrice.amount;
            }
        } else {
            j = 0;
        }
        wj wjVar2 = wj.a;
        if (wjVar == wjVar2) {
            this.c = vj.h(j, wjVar2);
            return;
        }
        wj wjVar3 = wj.b;
        if (wjVar == wjVar3) {
            this.c = vj.j(j, wjVar3);
        } else {
            this.c = vj.j(0L, wjVar2);
        }
    }
}
