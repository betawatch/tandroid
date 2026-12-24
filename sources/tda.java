// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wda b;

    public /* synthetic */ tda(wda wdaVar, byte b) {
        this.a = b;
        this.b = wdaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wda wdaVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = et7.a0(wdaVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        uda udaVar = new uda();
                        udaVar.a = queryFinalized.stringValue(0);
                        udaVar.b = queryFinalized.intValue(1);
                        arrayList.add(udaVar);
                        hashMap.put(udaVar.a, udaVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new wv7((byte) 28));
                    cn.g3(new dd9(wdaVar, arrayList, hashMap, (byte) 20));
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                try {
                    et7.a0(wdaVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
        }
    }
}
