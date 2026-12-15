// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q4a b;

    public /* synthetic */ n4a(q4a q4aVar, byte b) {
        this.a = b;
        this.b = q4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q4a q4aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = am7.a0(q4aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        o4a o4aVar = new o4a();
                        o4aVar.a = queryFinalized.stringValue(0);
                        o4aVar.b = queryFinalized.intValue(1);
                        arrayList.add(o4aVar);
                        hashMap.put(o4aVar.a, o4aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new os7((byte) 23));
                    bm.f3(new fq9((Object) q4aVar, (Object) arrayList, (Object) hashMap, (byte) 12));
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            default:
                try {
                    am7.a0(q4aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
        }
    }
}
