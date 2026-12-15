// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4a b;

    public /* synthetic */ p4a(s4a s4aVar, byte b) {
        this.a = b;
        this.b = s4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s4a s4aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = cm7.a0(s4aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        q4a q4aVar = new q4a();
                        q4aVar.a = queryFinalized.stringValue(0);
                        q4aVar.b = queryFinalized.intValue(1);
                        arrayList.add(q4aVar);
                        hashMap.put(q4aVar.a, q4aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new qs7((byte) 23));
                    bm.f3(new hq9((Object) s4aVar, (Object) arrayList, (Object) hashMap, (byte) 12));
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            default:
                try {
                    cm7.a0(s4aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
        }
    }
}
