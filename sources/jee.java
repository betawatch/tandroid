// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jee implements Runnable {
    public final /* synthetic */ kee a;

    public jee(kee keeVar) {
        this.a = keeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kee keeVar = this.a;
        int i = keeVar.a;
        ArrayList arrayList = keeVar.d;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        chd chdVar = new chd();
        chdVar.id = new ArrayList<>();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            chdVar.id.add(wp7.w1(i).n1(((Long) arrayList2.get(i2)).longValue()));
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(chdVar, new oc((byte) 0), new pm7(this, arrayList2, (byte) 20));
    }
}
