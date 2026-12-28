// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3a b;

    public /* synthetic */ s3a(v3a v3aVar, byte b) {
        this.a = b;
        this.b = v3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v3a v3aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = xl7.b0(v3aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        t3a t3aVar = new t3a();
                        t3aVar.a = queryFinalized.stringValue(0);
                        t3aVar.b = queryFinalized.intValue(1);
                        arrayList.add(t3aVar);
                        hashMap.put(t3aVar.a, t3aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new yk7((byte) 29));
                    nm.h3(new d89((Object) v3aVar, arrayList, (Object) hashMap, (byte) 19));
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                try {
                    xl7.b0(v3aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
        }
    }
}
