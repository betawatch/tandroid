// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dw8 {
    public final Context a;
    public final cpb b;
    public final int c;
    public final cpb d;
    public final cpb e;
    public boolean f;

    public dw8(Context context, dlc dlcVar) {
        context.getClass();
        dlcVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new cpb(new bv4(this) { // from class: cw8
            public final /* synthetic */ dw8 b;

            {
                this.b = this;
            }

            @Override // bv4
            public final Object invoke() {
                byte b2 = b;
                dw8 dw8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((ew8) dw8Var.e.getValue()).a;
                    default:
                        return t4.g(dw8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new cpb(new fs2(dlcVar, (byte) 2));
        final byte b2 = 1;
        this.e = new cpb(new bv4(this) { // from class: cw8
            public final /* synthetic */ dw8 b;

            {
                this.b = this;
            }

            @Override // bv4
            public final Object invoke() {
                byte b22 = b2;
                dw8 dw8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((ew8) dw8Var.e.getValue()).a;
                    default:
                        return t4.g(dw8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        cpb cpbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new bw8(Process.myPid(), (String) cpbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new bw8(Process.myPid(), (String) cpbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return i54.a;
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
