// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l0a b;

    public /* synthetic */ i0a(l0a l0aVar, byte b) {
        this.a = b;
        this.b = l0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l0a l0aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = vi7.a0(l0aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        j0a j0aVar = new j0a();
                        j0aVar.a = queryFinalized.stringValue(0);
                        j0aVar.b = queryFinalized.intValue(1);
                        arrayList.add(j0aVar);
                        hashMap.put(j0aVar.a, j0aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new yp7((byte) 20));
                    gl.d3(new os9((Object) l0aVar, (Object) arrayList, (Object) hashMap, (byte) 7));
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            default:
                try {
                    vi7.a0(l0aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                }
        }
    }
}
