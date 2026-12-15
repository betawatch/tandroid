// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u3b {
    public final jk a;
    public final TLRPC.TL_payments_paymentFormStarGift b;
    public final ik c;

    public u3b(jk jkVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        long j;
        this.a = jkVar;
        this.b = tL_payments_paymentFormStarGift;
        d7b[][] d7bVarArr = d7b.S;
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
        jk jkVar2 = jk.a;
        if (jkVar == jkVar2) {
            this.c = ik.h(j, jkVar2);
            return;
        }
        jk jkVar3 = jk.b;
        if (jkVar == jkVar3) {
            this.c = ik.j(j, jkVar3);
        } else {
            this.c = ik.j(0L, jkVar2);
        }
    }
}
