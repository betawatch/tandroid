// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l49 {
    public final Context a;
    public final pzb b;
    public final int c;
    public final pzb d;
    public final pzb e;
    public boolean f;

    public l49(Context context, kge kgeVar) {
        context.getClass();
        kgeVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new pzb(new t05(this) { // from class: k49
            public final /* synthetic */ l49 b;

            {
                this.b = this;
            }

            @Override // t05
            public final Object invoke() {
                byte b2 = b;
                l49 l49Var = this.b;
                switch (b2) {
                    case 0:
                        return ((n49) l49Var.e.getValue()).a;
                    default:
                        return t4.f(l49Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new pzb(new qu2(kgeVar, (byte) 2));
        final byte b2 = 1;
        this.e = new pzb(new t05(this) { // from class: k49
            public final /* synthetic */ l49 b;

            {
                this.b = this;
            }

            @Override // t05
            public final Object invoke() {
                byte b22 = b2;
                l49 l49Var = this.b;
                switch (b22) {
                    case 0:
                        return ((n49) l49Var.e.getValue()).a;
                    default:
                        return t4.f(l49Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        pzb pzbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new j49(Process.myPid(), (String) pzbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new j49(Process.myPid(), (String) pzbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return s94.a;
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
