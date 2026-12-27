// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ps9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt9 b;
    public final /* synthetic */ c65 c;

    public /* synthetic */ ps9(vt9 vt9Var, c65 c65Var, byte b) {
        this.a = b;
        this.b = vt9Var;
        this.c = c65Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c65 c65Var = this.c;
        vt9 vt9Var = this.b;
        switch (b) {
            case 0:
                vt9Var.getClass();
                ArrayList arrayList = new ArrayList();
                kt9 kt9Var = vt9Var.d;
                ArrayList arrayList2 = kt9Var.h;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    TLRPC.Document document = stargiftattributemodel.document;
                    if (document != null) {
                        y55 y55Var = new y55();
                        long j = document.id;
                        y55Var.a = j;
                        y55Var.b = stargiftattributemodel.name;
                        y55Var.e = document;
                        Integer num = (Integer) kt9Var.o.get(Long.valueOf(j));
                        y55Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        y55Var.g = hdb.y1(stargiftattributemodel.rarity, numArr);
                        y55Var.h = numArr[0];
                        arrayList.add(y55Var);
                    }
                }
                c65Var.D0(arrayList);
                break;
            default:
                c65Var.D0(vt9Var.k0());
                break;
        }
    }
}
