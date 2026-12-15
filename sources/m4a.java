// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4a b;

    public /* synthetic */ m4a(p4a p4aVar, byte b) {
        this.a = b;
        this.b = p4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p4a p4aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = zl7.a0(p4aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        n4a n4aVar = new n4a();
                        n4aVar.a = queryFinalized.stringValue(0);
                        n4aVar.b = queryFinalized.intValue(1);
                        arrayList.add(n4aVar);
                        hashMap.put(n4aVar.a, n4aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new ns7((byte) 23));
                    bm.f3(new eq9((Object) p4aVar, (Object) arrayList, (Object) hashMap, (byte) 12));
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            default:
                try {
                    zl7.a0(p4aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                }
        }
    }
}
