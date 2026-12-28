// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ol9 b;
    public final /* synthetic */ b25 c;

    public /* synthetic */ kk9(ol9 ol9Var, b25 b25Var, byte b) {
        this.a = b;
        this.b = ol9Var;
        this.c = b25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b25 b25Var = this.c;
        ol9 ol9Var = this.b;
        switch (b) {
            case 0:
                ol9Var.getClass();
                ArrayList arrayList = new ArrayList();
                dl9 dl9Var = ol9Var.d;
                ArrayList arrayList2 = dl9Var.h;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    tpc tpcVar = (tpc) obj;
                    TLRPC.Document document = tpcVar.document;
                    if (document != null) {
                        y15 y15Var = new y15();
                        long j = document.id;
                        y15Var.a = j;
                        y15Var.b = tpcVar.name;
                        y15Var.e = document;
                        Integer num = (Integer) dl9Var.o.get(Long.valueOf(j));
                        y15Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        y15Var.g = c3b.y1(tpcVar.rarity, numArr);
                        y15Var.h = numArr[0];
                        arrayList.add(y15Var);
                    }
                }
                b25Var.D0(arrayList);
                break;
            default:
                b25Var.D0(ol9Var.k0());
                break;
        }
    }
}
