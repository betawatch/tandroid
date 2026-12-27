// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vxa b;

    public /* synthetic */ r99(vxa vxaVar, byte b) {
        this.a = b;
        this.b = vxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vxa vxaVar = this.b;
        switch (b) {
            case 0:
                jfb jfbVar = vxaVar.e;
                jfbVar.getClass();
                ldd lddVar = new ldd();
                lddVar.order = new ArrayList<>();
                int i = jfbVar.a;
                lddVar.peer = wp7.w1(i).n1(jfbVar.b);
                ArrayList arrayList = jfbVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    lddVar.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(lddVar, null);
                jfbVar.j();
                break;
            case 1:
                vxaVar.setReorderingCollections(true);
                break;
            case 2:
                vxaVar.a();
                break;
            default:
                vxaVar.s();
                break;
        }
    }
}
