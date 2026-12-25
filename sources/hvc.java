// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stories_getPeerMaxIDs;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hvc implements Runnable {
    public final /* synthetic */ ivc a;

    public hvc(ivc ivcVar) {
        this.a = ivcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ivc ivcVar = this.a;
        int i = ivcVar.a;
        ArrayList arrayList = ivcVar.d;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        TLMethod_stories_getPeerMaxIDs tLMethod_stories_getPeerMaxIDs = new TLMethod_stories_getPeerMaxIDs();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            tLMethod_stories_getPeerMaxIDs.id.add(cq7.w1(i).n1(((Long) arrayList2.get(i2)).longValue()));
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_stories_getPeerMaxIDs, new oc((byte) 0), new ym7(this, arrayList2, (byte) 20));
    }
}
