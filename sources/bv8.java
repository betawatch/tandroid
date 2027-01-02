// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cfa b;

    public /* synthetic */ bv8(cfa cfaVar, byte b) {
        this.a = b;
        this.b = cfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cfa cfaVar = this.b;
        switch (b) {
            case 0:
                dva dvaVar = cfaVar.e;
                dvaVar.getClass();
                zie zieVar = new zie();
                zieVar.order = new ArrayList<>();
                int i = dvaVar.a;
                zieVar.peer = rd7.w1(i).n1(dvaVar.b);
                ArrayList arrayList = dvaVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    zieVar.order.add(Integer.valueOf(((hxc) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(zieVar, null);
                dvaVar.j();
                break;
            case 1:
                cfaVar.setReorderingCollections(true);
                break;
            case 2:
                cfaVar.a();
                break;
            default:
                cfaVar.s();
                break;
        }
    }
}
