// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kcb {
    public final il a;
    public final TLRPC.TL_payments_paymentFormStarGift b;
    public final hl c;

    public kcb(il ilVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        long j;
        this.a = ilVar;
        this.b = tL_payments_paymentFormStarGift;
        tfb[][] tfbVarArr = tfb.S;
        if (tL_payments_paymentFormStarGift != null) {
            ArrayList<n4c> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                n4c n4cVar = arrayList.get(i);
                i++;
                j += n4cVar.amount;
            }
        } else {
            j = 0;
        }
        il ilVar2 = il.a;
        if (ilVar == ilVar2) {
            this.c = hl.h(j, ilVar2);
            return;
        }
        il ilVar3 = il.b;
        if (ilVar == ilVar3) {
            this.c = hl.j(j, ilVar3);
        } else {
            this.c = hl.j(0L, ilVar2);
        }
    }
}
