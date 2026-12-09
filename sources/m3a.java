// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p3a b;

    public /* synthetic */ m3a(p3a p3aVar, byte b) {
        this.a = b;
        this.b = p3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p3a p3aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = ml7.a0(p3aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        n3a n3aVar = new n3a();
                        n3aVar.a = queryFinalized.stringValue(0);
                        n3aVar.b = queryFinalized.intValue(1);
                        arrayList.add(n3aVar);
                        hashMap.put(n3aVar.a, n3aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new bs7((byte) 23));
                    bm.f3(new zt9(p3aVar, arrayList, hashMap, (byte) 9));
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                try {
                    ml7.a0(p3aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
        }
    }
}
