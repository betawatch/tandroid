// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p59 {
    public final Context a;
    public final d1c b;
    public final int c;
    public final d1c d;
    public final d1c e;
    public boolean f;

    public p59(Context context, qyc qycVar) {
        context.getClass();
        qycVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new d1c(new a15(this) { // from class: o59
            public final /* synthetic */ p59 b;

            {
                this.b = this;
            }

            @Override // a15
            public final Object invoke() {
                byte b2 = b;
                p59 p59Var = this.b;
                switch (b2) {
                    case 0:
                        return ((r59) p59Var.e.getValue()).a;
                    default:
                        return t4.f(p59Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new d1c(new zu2(qycVar, (byte) 2));
        final byte b2 = 1;
        this.e = new d1c(new a15(this) { // from class: o59
            public final /* synthetic */ p59 b;

            {
                this.b = this;
            }

            @Override // a15
            public final Object invoke() {
                byte b22 = b2;
                p59 p59Var = this.b;
                switch (b22) {
                    case 0:
                        return ((r59) p59Var.e.getValue()).a;
                    default:
                        return t4.f(p59Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        d1c d1cVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new n59(Process.myPid(), (String) d1cVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new n59(Process.myPid(), (String) d1cVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return z94.a;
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
