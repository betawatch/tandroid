// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aoa b;

    public /* synthetic */ f19(aoa aoaVar, byte b) {
        this.a = b;
        this.b = aoaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aoa aoaVar = this.b;
        switch (b) {
            case 0:
                e5b e5bVar = aoaVar.e;
                e5bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = e5bVar.a;
                reorderstargiftcollections.peer = li7.s1(i).j1(e5bVar.b);
                ArrayList arrayList = e5bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                e5bVar.j();
                break;
            case 1:
                aoaVar.setReorderingCollections(true);
                break;
            case 2:
                aoaVar.a();
                break;
            default:
                aoaVar.s();
                break;
        }
    }
}
