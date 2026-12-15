// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ opa b;

    public /* synthetic */ o29(opa opaVar, byte b) {
        this.a = b;
        this.b = opaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        opa opaVar = this.b;
        switch (b) {
            case 0:
                w6b w6bVar = opaVar.e;
                w6bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = w6bVar.a;
                reorderstargiftcollections.peer = oj7.s1(i).j1(w6bVar.b);
                ArrayList arrayList = w6bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                w6bVar.j();
                break;
            case 1:
                opaVar.setReorderingCollections(true);
                break;
            case 2:
                opaVar.a();
                break;
            default:
                opaVar.s();
                break;
        }
    }
}
