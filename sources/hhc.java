// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class hhc implements Runnable {
    public final /* synthetic */ ihc a;

    public hhc(ihc ihcVar) {
        this.a = ihcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ihc ihcVar = this.a;
        int i = ihcVar.a;
        ArrayList arrayList = ihcVar.d;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        TL_stories.TL_stories_getPeerMaxIDs tL_stories_getPeerMaxIDs = new TL_stories.TL_stories_getPeerMaxIDs();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            tL_stories_getPeerMaxIDs.id.add(ah7.s1(i).j1(((Long) arrayList2.get(i2)).longValue()));
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_stories_getPeerMaxIDs, new qc((byte) 0), new ne7(this, arrayList2, (byte) 18));
    }
}
