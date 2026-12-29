// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class o39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqa b;

    public /* synthetic */ o39(eqa eqaVar, byte b) {
        this.a = b;
        this.b = eqaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                x6b x6bVar = eqaVar.e;
                x6bVar.getClass();
                q9e q9eVar = new q9e();
                q9eVar.order = new ArrayList<>();
                int i = x6bVar.a;
                q9eVar.peer = mk7.w1(i).n1(x6bVar.b);
                ArrayList arrayList = x6bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    q9eVar.order.add(Integer.valueOf(((atc) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(q9eVar, null);
                x6bVar.j();
                break;
            case 1:
                eqaVar.setReorderingCollections(true);
                break;
            case 2:
                eqaVar.a();
                break;
            default:
                eqaVar.s();
                break;
        }
    }
}
