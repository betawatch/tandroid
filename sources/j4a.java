// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m4a b;

    public /* synthetic */ j4a(m4a m4aVar, byte b) {
        this.a = b;
        this.b = m4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m4a m4aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = wl7.a0(m4aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        k4a k4aVar = new k4a();
                        k4aVar.a = queryFinalized.stringValue(0);
                        k4aVar.b = queryFinalized.intValue(1);
                        arrayList.add(k4aVar);
                        hashMap.put(k4aVar.a, k4aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new ks7((byte) 23));
                    bm.f3(new aq9((Object) m4aVar, (Object) arrayList, (Object) hashMap, (byte) 12));
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                try {
                    wl7.a0(m4aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
        }
    }
}
