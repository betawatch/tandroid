// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lpa b;

    public /* synthetic */ l29(lpa lpaVar, byte b) {
        this.a = b;
        this.b = lpaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lpa lpaVar = this.b;
        switch (b) {
            case 0:
                t6b t6bVar = lpaVar.e;
                t6bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = t6bVar.a;
                reorderstargiftcollections.peer = lj7.s1(i).j1(t6bVar.b);
                ArrayList arrayList = t6bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                t6bVar.j();
                break;
            case 1:
                lpaVar.setReorderingCollections(true);
                break;
            case 2:
                lpaVar.a();
                break;
            default:
                lpaVar.s();
                break;
        }
    }
}
