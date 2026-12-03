// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qla b;

    public /* synthetic */ oy8(qla qlaVar, byte b) {
        this.a = b;
        this.b = qlaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qla qlaVar = this.b;
        switch (b) {
            case 0:
                r2b r2bVar = qlaVar.e;
                r2bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = r2bVar.a;
                reorderstargiftcollections.peer = yg7.s1(i).j1(r2bVar.b);
                ArrayList arrayList = r2bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                r2bVar.j();
                break;
            case 1:
                qlaVar.setReorderingCollections(true);
                break;
            case 2:
                qlaVar.a();
                break;
            default:
                qlaVar.p();
                break;
        }
    }
}
