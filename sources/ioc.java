// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stories_getPeerMaxIDs;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ioc implements Runnable {
    public final /* synthetic */ joc a;

    public ioc(joc jocVar) {
        this.a = jocVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        joc jocVar = this.a;
        int i = jocVar.a;
        ArrayList arrayList = jocVar.d;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        TLMethod_stories_getPeerMaxIDs tLMethod_stories_getPeerMaxIDs = new TLMethod_stories_getPeerMaxIDs();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            tLMethod_stories_getPeerMaxIDs.id.add(pk7.u1(i).l1(((Long) arrayList2.get(i2)).longValue()));
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_stories_getPeerMaxIDs, new tc((byte) 0), new ji7(this, arrayList2, (byte) 18));
    }
}
