// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ny8 {
    public final Context a;
    public final grb b;
    public final int c;
    public final grb d;
    public final grb e;
    public boolean f;

    public ny8(Context context, acf acfVar) {
        context.getClass();
        acfVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new grb(new vw4(this) { // from class: my8
            public final /* synthetic */ ny8 b;

            {
                this.b = this;
            }

            @Override // vw4
            public final Object invoke() {
                byte b2 = b;
                ny8 ny8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((py8) ny8Var.e.getValue()).a;
                    default:
                        return t4.g(ny8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new grb(new ds2(acfVar, (byte) 2));
        final byte b2 = 1;
        this.e = new grb(new vw4(this) { // from class: my8
            public final /* synthetic */ ny8 b;

            {
                this.b = this;
            }

            @Override // vw4
            public final Object invoke() {
                byte b22 = b2;
                ny8 ny8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((py8) ny8Var.e.getValue()).a;
                    default:
                        return t4.g(ny8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        grb grbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new ly8(Process.myPid(), (String) grbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new ly8(Process.myPid(), (String) grbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return e64.a;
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
