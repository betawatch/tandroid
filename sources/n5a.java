// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class n5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5a b;

    public /* synthetic */ n5a(q5a q5aVar, byte b) {
        this.a = b;
        this.b = q5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q5a q5aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = cn7.c0(q5aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        o5a o5aVar = new o5a();
                        o5aVar.a = queryFinalized.stringValue(0);
                        o5aVar.b = queryFinalized.intValue(1);
                        arrayList.add(o5aVar);
                        hashMap.put(o5aVar.a, o5aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new k3a((byte) 2));
                    nm.h3(new e49(q5aVar, arrayList, hashMap, (byte) 21));
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                try {
                    cn7.c0(q5aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
        }
    }
}
