// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nwa {
    public final oj a;
    public final TLRPC.TL_payments_paymentFormStarGift b;
    public final nj c;

    public nwa(oj ojVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        long j;
        this.a = ojVar;
        this.b = tL_payments_paymentFormStarGift;
        wza[][] wzaVarArr = wza.S;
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
        oj ojVar2 = oj.a;
        if (ojVar == ojVar2) {
            this.c = nj.h(j, ojVar2);
            return;
        }
        oj ojVar3 = oj.b;
        if (ojVar == ojVar3) {
            this.c = nj.j(j, ojVar3);
        } else {
            this.c = nj.j(0L, ojVar2);
        }
    }
}
