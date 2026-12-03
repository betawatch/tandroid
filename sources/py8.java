// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class py8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rla b;

    public /* synthetic */ py8(rla rlaVar, byte b) {
        this.a = b;
        this.b = rlaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rla rlaVar = this.b;
        switch (b) {
            case 0:
                s2b s2bVar = rlaVar.e;
                s2bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = s2bVar.a;
                reorderstargiftcollections.peer = zg7.s1(i).j1(s2bVar.b);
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
                rlaVar.setReorderingCollections(true);
                break;
            case 2:
                rlaVar.a();
                break;
            default:
                rlaVar.p();
                break;
        }
    }
}
