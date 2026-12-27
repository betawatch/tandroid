// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uya b;

    public /* synthetic */ qa9(uya uyaVar, byte b) {
        this.a = b;
        this.b = uyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uya uyaVar = this.b;
        switch (b) {
            case 0:
                igb igbVar = uyaVar.e;
                igbVar.getClass();
                ved vedVar = new ved();
                vedVar.order = new ArrayList<>();
                int i = igbVar.a;
                vedVar.peer = kq7.w1(i).n1(igbVar.b);
                ArrayList arrayList = igbVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    vedVar.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(vedVar, null);
                igbVar.j();
                break;
            case 1:
                uyaVar.setReorderingCollections(true);
                break;
            case 2:
                uyaVar.a();
                break;
            default:
                uyaVar.s();
                break;
        }
    }
}
