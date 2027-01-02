// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gsa {
    public final xk a;
    public final oqd b;
    public final wk c;

    public gsa(xk xkVar, oqd oqdVar) {
        long j;
        this.a = xkVar;
        this.b = oqdVar;
        nva[][] nvaVarArr = nva.S;
        if (oqdVar != null) {
            ArrayList<d8c> arrayList = oqdVar.invoice.prices;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                d8c d8cVar = arrayList.get(i);
                i++;
                j += d8cVar.amount;
            }
        } else {
            j = 0;
        }
        xk xkVar2 = xk.a;
        if (xkVar == xkVar2) {
            this.c = wk.h(j, xkVar2);
            return;
        }
        xk xkVar3 = xk.b;
        if (xkVar == xkVar3) {
            this.c = wk.j(j, xkVar3);
        } else {
            this.c = wk.j(0L, xkVar2);
        }
    }
}
