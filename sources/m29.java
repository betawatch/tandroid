// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mpa b;

    public /* synthetic */ m29(mpa mpaVar, byte b) {
        this.a = b;
        this.b = mpaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mpa mpaVar = this.b;
        switch (b) {
            case 0:
                u6b u6bVar = mpaVar.e;
                u6bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = u6bVar.a;
                reorderstargiftcollections.peer = mj7.s1(i).j1(u6bVar.b);
                ArrayList arrayList = u6bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                u6bVar.j();
                break;
            case 1:
                mpaVar.setReorderingCollections(true);
                break;
            case 2:
                mpaVar.a();
                break;
            default:
                mpaVar.s();
                break;
        }
    }
}
