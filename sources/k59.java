// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class k59 {
    public final Context a;
    public final w0c b;
    public final int c;
    public final w0c d;
    public final w0c e;
    public boolean f;

    public k59(Context context, whe wheVar) {
        context.getClass();
        wheVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new w0c(new u05(this) { // from class: j59
            public final /* synthetic */ k59 b;

            {
                this.b = this;
            }

            @Override // u05
            public final Object invoke() {
                byte b2 = b;
                k59 k59Var = this.b;
                switch (b2) {
                    case 0:
                        return ((m59) k59Var.e.getValue()).a;
                    default:
                        return t4.f(k59Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new w0c(new ru2(wheVar, (byte) 2));
        final byte b2 = 1;
        this.e = new w0c(new u05(this) { // from class: j59
            public final /* synthetic */ k59 b;

            {
                this.b = this;
            }

            @Override // u05
            public final Object invoke() {
                byte b22 = b2;
                k59 k59Var = this.b;
                switch (b22) {
                    case 0:
                        return ((m59) k59Var.e.getValue()).a;
                    default:
                        return t4.f(k59Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        w0c w0cVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new i59(Process.myPid(), (String) w0cVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new i59(Process.myPid(), (String) w0cVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return t94.a;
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
