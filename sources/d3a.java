// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g3a b;

    public /* synthetic */ d3a(g3a g3aVar, byte b) {
        this.a = b;
        this.b = g3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = zk7.a0(g3aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        e3a e3aVar = new e3a();
                        e3aVar.a = queryFinalized.stringValue(0);
                        e3aVar.b = queryFinalized.intValue(1);
                        arrayList.add(e3aVar);
                        hashMap.put(e3aVar.a, e3aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new or7((byte) 23));
                    am.f3(new ep9((Object) g3aVar, (Object) arrayList, (Object) hashMap, (byte) 10));
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                try {
                    zk7.a0(g3aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
        }
    }
}
