// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f2b {
    public final ik a;
    public final TLRPC.TL_payments_paymentFormStarGift b;
    public final hk c;

    public f2b(ik ikVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        long j;
        this.a = ikVar;
        this.b = tL_payments_paymentFormStarGift;
        o5b[][] o5bVarArr = o5b.S;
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
        ik ikVar2 = ik.a;
        if (ikVar == ikVar2) {
            this.c = hk.h(j, ikVar2);
            return;
        }
        ik ikVar3 = ik.b;
        if (ikVar == ikVar3) {
            this.c = hk.j(j, ikVar3);
        } else {
            this.c = hk.j(0L, ikVar2);
        }
    }
}
