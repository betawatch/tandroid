// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class r2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u2a b;

    public /* synthetic */ r2a(u2a u2aVar, byte b) {
        this.a = b;
        this.b = u2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u2a u2aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = gk7.a0(u2aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        s2a s2aVar = new s2a();
                        s2aVar.a = queryFinalized.stringValue(0);
                        s2aVar.b = queryFinalized.intValue(1);
                        arrayList.add(s2aVar);
                        hashMap.put(s2aVar.a, s2aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new ir7((byte) 21));
                    ul.e3(new et9(u2aVar, arrayList, hashMap, (byte) 9));
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                try {
                    gk7.a0(u2aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
        }
    }
}
