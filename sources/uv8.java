// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xia b;

    public /* synthetic */ uv8(xia xiaVar, byte b) {
        this.a = b;
        this.b = xiaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xia xiaVar = this.b;
        switch (b) {
            case 0:
                uza uzaVar = xiaVar.e;
                uzaVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = uzaVar.a;
                reorderstargiftcollections.peer = ye7.t1(i).k1(uzaVar.b);
                ArrayList arrayList = uzaVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                uzaVar.j();
                break;
            case 1:
                xiaVar.setReorderingCollections(true);
                break;
            case 2:
                xiaVar.a();
                break;
            default:
                xiaVar.p();
                break;
        }
    }
}
