// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sla b;

    public /* synthetic */ qy8(sla slaVar, byte b) {
        this.a = b;
        this.b = slaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sla slaVar = this.b;
        switch (b) {
            case 0:
                s2b s2bVar = slaVar.e;
                s2bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = s2bVar.a;
                reorderstargiftcollections.peer = ah7.s1(i).j1(s2bVar.b);
                ArrayList arrayList = s2bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                s2bVar.j();
                break;
            case 1:
                slaVar.setReorderingCollections(true);
                break;
            case 2:
                slaVar.a();
                break;
            default:
                slaVar.r();
                break;
        }
    }
}
