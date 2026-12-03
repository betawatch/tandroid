// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class st8 {
    public final Context a;
    public final pmb b;
    public final int c;
    public final pmb d;
    public final pmb e;
    public boolean f;

    public st8(Context context, wic wicVar) {
        context.getClass();
        wicVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new pmb(new lu4(this) { // from class: rt8
            public final /* synthetic */ st8 b;

            {
                this.b = this;
            }

            @Override // lu4
            public final Object invoke() {
                byte b2 = b;
                st8 st8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((ut8) st8Var.e.getValue()).a;
                    default:
                        return t4.f(st8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new pmb(new xr2(wicVar, (byte) 2));
        final byte b2 = 1;
        this.e = new pmb(new lu4(this) { // from class: rt8
            public final /* synthetic */ st8 b;

            {
                this.b = this;
            }

            @Override // lu4
            public final Object invoke() {
                byte b22 = b2;
                st8 st8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((ut8) st8Var.e.getValue()).a;
                    default:
                        return t4.f(st8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        pmb pmbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new qt8(Process.myPid(), (String) pmbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new qt8(Process.myPid(), (String) pmbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return c54.a;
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
