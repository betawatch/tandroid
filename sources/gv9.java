// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jv9 b;

    public /* synthetic */ gv9(jv9 jv9Var, byte b) {
        this.a = b;
        this.b = jv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jv9 jv9Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = hg7.c0(jv9Var.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        hv9 hv9Var = new hv9();
                        hv9Var.a = queryFinalized.stringValue(0);
                        hv9Var.b = queryFinalized.intValue(1);
                        arrayList.add(hv9Var);
                        hashMap.put(hv9Var.a, hv9Var);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new et9((byte) 2));
                    pm.h3(new qv8(jv9Var, arrayList, hashMap, (byte) 21));
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            default:
                try {
                    hg7.c0(jv9Var.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
        }
    }
}
