// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hv8 {
    public final Context a;
    public final kob b;
    public final int c;
    public final kob d;
    public final kob e;
    public boolean f;

    public hv8(Context context, skc skcVar) {
        context.getClass();
        skcVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new kob(new yu4(this) { // from class: gv8
            public final /* synthetic */ hv8 b;

            {
                this.b = this;
            }

            @Override // yu4
            public final Object invoke() {
                byte b2 = b;
                hv8 hv8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((iv8) hv8Var.e.getValue()).a;
                    default:
                        return t4.g(hv8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new kob(new bs2(skcVar, (byte) 2));
        final byte b2 = 1;
        this.e = new kob(new yu4(this) { // from class: gv8
            public final /* synthetic */ hv8 b;

            {
                this.b = this;
            }

            @Override // yu4
            public final Object invoke() {
                byte b22 = b2;
                hv8 hv8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((iv8) hv8Var.e.getValue()).a;
                    default:
                        return t4.g(hv8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        kob kobVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new fv8(Process.myPid(), (String) kobVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new fv8(Process.myPid(), (String) kobVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return g54.a;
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
