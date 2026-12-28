// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ce7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ce7(gj7 gj7Var, ArrayList arrayList, long j, bid bidVar, tub tubVar, xo6 xo6Var, int i, long j2) {
        this.b = gj7Var;
        this.f = arrayList;
        this.c = j;
        this.h = bidVar;
        this.n = tubVar;
        this.r = xo6Var;
        this.d = i;
        this.e = j2;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Serializable, java.lang.Runnable[]] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                gj7 gj7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                xl7 xl7Var = (xl7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                wi7 wi7Var = (wi7) this.r;
                if (!zArr[0]) {
                    nm.h3(new ig(gj7Var, zArr, xl7Var.Q(j), r8, j2, i2, wi7Var, (byte) 3));
                    break;
                }
                break;
            default:
                gj7 gj7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                bid bidVar = (bid) this.h;
                tub tubVar = (tub) this.n;
                xo6 xo6Var = (xo6) this.r;
                int i3 = this.d;
                long j4 = this.e;
                if (!arrayList.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        int i4 = i + 1;
                        uvc uvcVar = (uvc) obj;
                        ArrayList arrayList2 = arrayList;
                        long[] g2 = gj7Var2.getMessagesStorage().g2(uvcVar.random_id, -j3, null, uvcVar.id, 0, -1, 0);
                        if (g2 != null) {
                            sparseArray.put(uvcVar.id, g2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        nm.h3(new bf7(gj7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.b(new og7(gj7Var2, bidVar, j3, tubVar, xo6Var, i3, j4));
                break;
        }
    }

    public /* synthetic */ ce7(gj7 gj7Var, boolean[] zArr, xl7 xl7Var, long j, Runnable[] runnableArr, long j2, int i, wi7 wi7Var) {
        this.b = gj7Var;
        this.f = zArr;
        this.h = xl7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = wi7Var;
    }
}
