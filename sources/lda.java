// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oda b;

    public /* synthetic */ lda(oda odaVar, byte b) {
        this.a = b;
        this.b = odaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oda odaVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = at7.b0(odaVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        mda mdaVar = new mda();
                        mdaVar.a = queryFinalized.stringValue(0);
                        mdaVar.b = queryFinalized.intValue(1);
                        arrayList.add(mdaVar);
                        hashMap.put(mdaVar.a, mdaVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new sv7((byte) 28));
                    an.h3(new zc9(odaVar, arrayList, hashMap, (byte) 20));
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                try {
                    at7.b0(odaVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
        }
    }
}
