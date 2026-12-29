// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hn9 b;
    public final /* synthetic */ c25 c;

    public /* synthetic */ cm9(hn9 hn9Var, c25 c25Var, byte b) {
        this.a = b;
        this.b = hn9Var;
        this.c = c25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c25 c25Var = this.c;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                hn9Var.getClass();
                ArrayList arrayList = new ArrayList();
                xm9 xm9Var = hn9Var.d;
                ArrayList arrayList2 = xm9Var.h;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    lsc lscVar = (lsc) obj;
                    TLRPC.Document document = lscVar.document;
                    if (document != null) {
                        z15 z15Var = new z15();
                        long j = document.id;
                        z15Var.a = j;
                        z15Var.b = lscVar.name;
                        z15Var.e = document;
                        Integer num = (Integer) xm9Var.p.get(Long.valueOf(j));
                        z15Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        z15Var.g = v4b.y1(lscVar.rarity, numArr);
                        z15Var.h = numArr[0];
                        arrayList.add(z15Var);
                    }
                }
                c25Var.D0(arrayList);
                break;
            default:
                c25Var.D0(hn9Var.j0());
                break;
        }
    }
}
