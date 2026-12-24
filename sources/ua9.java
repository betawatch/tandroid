// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_reorderStarGiftCollections;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dza b;

    public /* synthetic */ ua9(dza dzaVar, byte b) {
        this.a = b;
        this.b = dzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dza dzaVar = this.b;
        switch (b) {
            case 0:
                ogb ogbVar = dzaVar.e;
                ogbVar.getClass();
                TLMethod_payments_reorderStarGiftCollections tLMethod_payments_reorderStarGiftCollections = new TLMethod_payments_reorderStarGiftCollections();
                int i = ogbVar.a;
                tLMethod_payments_reorderStarGiftCollections.peer = pq7.v1(i).m1(ogbVar.b);
                ArrayList arrayList = ogbVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    tLMethod_payments_reorderStarGiftCollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_reorderStarGiftCollections, null);
                ogbVar.j();
                break;
            case 1:
                dzaVar.setReorderingCollections(true);
                break;
            case 2:
                dzaVar.a();
                break;
            default:
                dzaVar.s();
                break;
        }
    }
}
