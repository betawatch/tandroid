// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j2a b;

    public /* synthetic */ g2a(j2a j2aVar, byte b) {
        this.a = b;
        this.b = j2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j2a j2aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = ak7.a0(j2aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        h2a h2aVar = new h2a();
                        h2aVar.a = queryFinalized.stringValue(0);
                        h2aVar.b = queryFinalized.intValue(1);
                        arrayList.add(h2aVar);
                        hashMap.put(h2aVar.a, h2aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new cr7((byte) 20));
                    pl.e3(new ts9(j2aVar, arrayList, hashMap, (byte) 9));
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            default:
                try {
                    ak7.a0(j2aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
        }
    }
}
