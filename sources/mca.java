// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pca b;

    public /* synthetic */ mca(pca pcaVar, byte b) {
        this.a = b;
        this.b = pcaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pca pcaVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = ms7.b0(pcaVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        nca ncaVar = new nca();
                        ncaVar.a = queryFinalized.stringValue(0);
                        ncaVar.b = queryFinalized.intValue(1);
                        arrayList.add(ncaVar);
                        hashMap.put(ncaVar.a, ncaVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new ev7((byte) 28));
                    an.h3(new dg9((Object) pcaVar, arrayList, (Object) hashMap, (byte) 19));
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            default:
                try {
                    ms7.b0(pcaVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                }
        }
    }
}
