// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rt8 {
    public final Context a;
    public final omb b;
    public final int c;
    public final omb d;
    public final omb e;
    public boolean f;

    public rt8(Context context, vic vicVar) {
        context.getClass();
        vicVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new omb(new ju4(this) { // from class: qt8
            public final /* synthetic */ rt8 b;

            {
                this.b = this;
            }

            @Override // ju4
            public final Object invoke() {
                byte b2 = b;
                rt8 rt8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((tt8) rt8Var.e.getValue()).a;
                    default:
                        return t4.f(rt8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new omb(new wr2(vicVar, (byte) 2));
        final byte b2 = 1;
        this.e = new omb(new ju4(this) { // from class: qt8
            public final /* synthetic */ rt8 b;

            {
                this.b = this;
            }

            @Override // ju4
            public final Object invoke() {
                byte b22 = b2;
                rt8 rt8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((tt8) rt8Var.e.getValue()).a;
                    default:
                        return t4.f(rt8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        omb ombVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new pt8(Process.myPid(), (String) ombVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new pt8(Process.myPid(), (String) ombVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return b54.a;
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
