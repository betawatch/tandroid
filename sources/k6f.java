// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k6f implements Runnable {
    public final /* synthetic */ gxe a;

    public k6f(gxe gxeVar) {
        this.a = gxeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gxe gxeVar = this.a;
        int i = gxeVar.b;
        ArrayList arrayList = (ArrayList) gxeVar.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        jae jaeVar = new jae();
        jaeVar.id = new ArrayList<>();
        byte b = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            jaeVar.id.add(gj7.w1(i).n1(((Long) arrayList2.get(i2)).longValue()));
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(jaeVar, new lc(b), new yf7(this, arrayList2, (byte) 20));
    }
}
