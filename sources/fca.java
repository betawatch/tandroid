// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ica b;

    public /* synthetic */ fca(ica icaVar, byte b) {
        this.a = b;
        this.b = icaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ica icaVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = sr7.a0(icaVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        gca gcaVar = new gca();
                        gcaVar.a = queryFinalized.stringValue(0);
                        gcaVar.b = queryFinalized.intValue(1);
                        arrayList.add(gcaVar);
                        hashMap.put(gcaVar.a, gcaVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new ku7((byte) 26));
                    cm.f3(new es9(icaVar, arrayList, hashMap));
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                try {
                    sr7.a0(icaVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
        }
    }
}
