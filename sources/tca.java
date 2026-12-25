// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wca b;

    public /* synthetic */ tca(wca wcaVar, byte b) {
        this.a = b;
        this.b = wcaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wca wcaVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = qs7.a0(wcaVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        uca ucaVar = new uca();
                        ucaVar.a = queryFinalized.stringValue(0);
                        ucaVar.b = queryFinalized.intValue(1);
                        arrayList.add(ucaVar);
                        hashMap.put(ucaVar.a, ucaVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new iv7((byte) 28));
                    cn.g3(new ig9((Object) wcaVar, arrayList, (Object) hashMap, (byte) 19));
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                try {
                    qs7.a0(wcaVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
        }
    }
}
