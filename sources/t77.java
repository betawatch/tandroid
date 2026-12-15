// default package

import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class t77 implements Comparator {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;

    public t77(ArrayList arrayList, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = arrayList2;
    }

    public final int a(y77 y77Var) {
        TLRPC.Document document = y77Var.a;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i2 >= arrayList.size()) {
                while (true) {
                    ArrayList arrayList2 = this.b;
                    if (i >= Math.min(20, arrayList2.size())) {
                        return -1;
                    }
                    if (((TLRPC.Document) arrayList2.get(i)).id == document.id) {
                        return (arrayList2.size() - i) + 1000000;
                    }
                    i++;
                }
            } else {
                if (((TLRPC.Document) arrayList.get(i2)).id == document.id) {
                    return i2 + 2000000;
                }
                i2++;
            }
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        y77 y77Var = (y77) obj;
        y77 y77Var2 = (y77) obj2;
        boolean M2 = db7.M2(y77Var.a, true);
        if (M2 == db7.M2(y77Var2.a, true)) {
            int a = a(y77Var);
            int a2 = a(y77Var2);
            if (a > a2) {
                return -1;
            }
            if (a >= a2) {
                return 0;
            }
        } else if (M2) {
            return -1;
        }
        return 1;
    }
}
