// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class caf implements Runnable {
    public final /* synthetic */ fs6 a;

    public caf(fs6 fs6Var) {
        this.a = fs6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fs6 fs6Var = this.a;
        int i = fs6Var.b;
        ArrayList arrayList = (ArrayList) fs6Var.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        gde gdeVar = new gde();
        gdeVar.id = new ArrayList<>();
        byte b = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            gdeVar.id.add(mk7.w1(i).n1(((Long) arrayList2.get(i2)).longValue()));
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(gdeVar, new lc(b), new fh7(this, arrayList2, (byte) 21));
    }
}
