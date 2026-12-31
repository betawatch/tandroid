// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sja b;

    public /* synthetic */ jy8(sja sjaVar, byte b) {
        this.a = b;
        this.b = sjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sja sjaVar = this.b;
        switch (b) {
            case 0:
                b0b b0bVar = sjaVar.e;
                b0bVar.getClass();
                rie rieVar = new rie();
                rieVar.order = new ArrayList<>();
                int i = b0bVar.a;
                rieVar.peer = gg7.w1(i).n1(b0bVar.b);
                ArrayList arrayList = b0bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    rieVar.order.add(Integer.valueOf(((kxc) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(rieVar, null);
                b0bVar.j();
                break;
            case 1:
                sjaVar.setReorderingCollections(true);
                break;
            case 2:
                sjaVar.a();
                break;
            default:
                sjaVar.s();
                break;
        }
    }
}
