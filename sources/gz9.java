// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz9 b;

    public /* synthetic */ gz9(jz9 jz9Var, byte b) {
        this.a = b;
        this.b = jz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jz9 jz9Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = uh7.a0(jz9Var.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        hz9 hz9Var = new hz9();
                        hz9Var.a = queryFinalized.stringValue(0);
                        hz9Var.b = queryFinalized.intValue(1);
                        arrayList.add(hz9Var);
                        hashMap.put(hz9Var.a, hz9Var);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new xo7((byte) 20));
                    hl.d3(new oq9((Object) jz9Var, (Object) arrayList, (Object) hashMap, (byte) 8));
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            default:
                try {
                    uh7.a0(jz9Var.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
        }
    }
}
