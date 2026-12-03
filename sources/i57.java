// default package

import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i57 implements Comparator {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;

    public i57(ArrayList arrayList, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = arrayList2;
    }

    public final int a(n57 n57Var) {
        TLRPC.Document document = n57Var.a;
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
        n57 n57Var = (n57) obj;
        n57 n57Var2 = (n57) obj2;
        boolean K2 = s87.K2(n57Var.a, true);
        if (K2 == s87.K2(n57Var2.a, true)) {
            int a = a(n57Var);
            int a2 = a(n57Var2);
            if (a > a2) {
                return -1;
            }
            if (a >= a2) {
                return 0;
            }
        } else if (K2) {
            return -1;
        }
        return 1;
    }
}
