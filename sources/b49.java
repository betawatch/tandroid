// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class b49 {
    public final Context a;
    public final bzb b;
    public final int c;
    public final bzb d;
    public final bzb e;
    public boolean f;

    public b49(Context context, ewc ewcVar) {
        context.getClass();
        ewcVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new bzb(new vz4(this) { // from class: a49
            public final /* synthetic */ b49 b;

            {
                this.b = this;
            }

            @Override // vz4
            public final Object invoke() {
                byte b2 = b;
                b49 b49Var = this.b;
                switch (b2) {
                    case 0:
                        return ((c49) b49Var.e.getValue()).a;
                    default:
                        return t4.g(b49Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new bzb(new wt2(ewcVar, (byte) 2));
        final byte b2 = 1;
        this.e = new bzb(new vz4(this) { // from class: a49
            public final /* synthetic */ b49 b;

            {
                this.b = this;
            }

            @Override // vz4
            public final Object invoke() {
                byte b22 = b2;
                b49 b49Var = this.b;
                switch (b22) {
                    case 0:
                        return ((c49) b49Var.e.getValue()).a;
                    default:
                        return t4.g(b49Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        bzb bzbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new z39(Process.myPid(), (String) bzbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new z39(Process.myPid(), (String) bzbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return s84.a;
        }
        if (size != 1) {
            return new LinkedHashMap(linkedHashMap);
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map singletonMap2 = Collections.singletonMap(entry.getKey(), entry.getValue());
        singletonMap2.getClass();
        return singletonMap2;
    }
}
