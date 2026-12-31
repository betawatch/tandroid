// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz9 b;

    public /* synthetic */ pz9(sz9 sz9Var, byte b) {
        this.a = b;
        this.b = sz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sz9 sz9Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = wi7.c0(sz9Var.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        qz9 qz9Var = new qz9();
                        qz9Var.a = queryFinalized.stringValue(0);
                        qz9Var.b = queryFinalized.intValue(1);
                        arrayList.add(qz9Var);
                        hashMap.put(qz9Var.a, qz9Var);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new mx9((byte) 2));
                    pm.h3(new yy8(sz9Var, arrayList, hashMap, (byte) 21));
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                try {
                    wi7.c0(sz9Var.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
        }
    }
}
