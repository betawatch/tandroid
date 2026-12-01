// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0a b;

    public /* synthetic */ j0a(m0a m0aVar, byte b) {
        this.a = b;
        this.b = m0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m0a m0aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = vi7.a0(m0aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        k0a k0aVar = new k0a();
                        k0aVar.a = queryFinalized.stringValue(0);
                        k0aVar.b = queryFinalized.intValue(1);
                        arrayList.add(k0aVar);
                        hashMap.put(k0aVar.a, k0aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new zp7((byte) 20));
                    gl.d3(new sr9((Object) m0aVar, (Object) arrayList, (Object) hashMap, (byte) 8));
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                try {
                    vi7.a0(m0aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
        }
    }
}
