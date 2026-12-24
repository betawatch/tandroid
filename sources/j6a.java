// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m6a b;

    public /* synthetic */ j6a(m6a m6aVar, byte b) {
        this.a = b;
        this.b = m6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m6a m6aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = en7.a0(m6aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        k6a k6aVar = new k6a();
                        k6aVar.a = queryFinalized.stringValue(0);
                        k6aVar.b = queryFinalized.intValue(1);
                        arrayList.add(k6aVar);
                        hashMap.put(k6aVar.a, k6aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new wt7((byte) 25));
                    bm.g3(new za9(m6aVar, arrayList, hashMap, (byte) 18));
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                try {
                    en7.a0(m6aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
        }
    }
}
