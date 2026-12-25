// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class q49 {
    public final Context a;
    public final wzb b;
    public final int c;
    public final wzb d;
    public final wzb e;
    public boolean f;

    public q49(Context context, ixc ixcVar) {
        context.getClass();
        ixcVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new wzb(new y05(this) { // from class: p49
            public final /* synthetic */ q49 b;

            {
                this.b = this;
            }

            @Override // y05
            public final Object invoke() {
                byte b2 = b;
                q49 q49Var = this.b;
                switch (b2) {
                    case 0:
                        return ((s49) q49Var.e.getValue()).a;
                    default:
                        return t4.f(q49Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new wzb(new xu2(ixcVar, (byte) 2));
        final byte b2 = 1;
        this.e = new wzb(new y05(this) { // from class: p49
            public final /* synthetic */ q49 b;

            {
                this.b = this;
            }

            @Override // y05
            public final Object invoke() {
                byte b22 = b2;
                q49 q49Var = this.b;
                switch (b22) {
                    case 0:
                        return ((s49) q49Var.e.getValue()).a;
                    default:
                        return t4.f(q49Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        wzb wzbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new o49(Process.myPid(), (String) wzbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new o49(Process.myPid(), (String) wzbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return x94.a;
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
