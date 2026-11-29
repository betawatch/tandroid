// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky9 b;

    public /* synthetic */ hy9(ky9 ky9Var, byte b) {
        this.a = b;
        this.b = ky9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = nh7.a0(ky9Var.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        iy9 iy9Var = new iy9();
                        iy9Var.a = queryFinalized.stringValue(0);
                        iy9Var.b = queryFinalized.intValue(1);
                        arrayList.add(iy9Var);
                        hashMap.put(iy9Var.a, iy9Var);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new jo7((byte) 20));
                    hm.c3(new cu9((Object) ky9Var, (Object) arrayList, (Object) hashMap, (byte) 2));
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            default:
                try {
                    nh7.a0(ky9Var.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
        }
    }
}
