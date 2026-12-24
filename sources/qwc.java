// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stories_getPeerMaxIDs;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qwc implements Runnable {
    public final /* synthetic */ rwc a;

    public qwc(rwc rwcVar) {
        this.a = rwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rwc rwcVar = this.a;
        int i = rwcVar.a;
        ArrayList arrayList = rwcVar.d;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        TLMethod_stories_getPeerMaxIDs tLMethod_stories_getPeerMaxIDs = new TLMethod_stories_getPeerMaxIDs();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            tLMethod_stories_getPeerMaxIDs.id.add(pq7.v1(i).m1(((Long) arrayList2.get(i2)).longValue()));
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_stories_getPeerMaxIDs, new oc((byte) 0), new nn7(this, arrayList2, (byte) 20));
    }
}
