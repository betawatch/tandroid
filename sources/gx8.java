// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gx8 {
    public final Context a;
    public final yqb b;
    public final int c;
    public final yqb d;
    public final yqb e;
    public boolean f;

    public gx8(Context context, fnc fncVar) {
        context.getClass();
        fncVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new yqb(new rv4(this) { // from class: fx8
            public final /* synthetic */ gx8 b;

            {
                this.b = this;
            }

            @Override // rv4
            public final Object invoke() {
                byte b2 = b;
                gx8 gx8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((hx8) gx8Var.e.getValue()).a;
                    default:
                        return t4.g(gx8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new yqb(new rs2(fncVar, (byte) 2));
        final byte b2 = 1;
        this.e = new yqb(new rv4(this) { // from class: fx8
            public final /* synthetic */ gx8 b;

            {
                this.b = this;
            }

            @Override // rv4
            public final Object invoke() {
                byte b22 = b2;
                gx8 gx8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((hx8) gx8Var.e.getValue()).a;
                    default:
                        return t4.g(gx8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        yqb yqbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new ex8(Process.myPid(), (String) yqbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new ex8(Process.myPid(), (String) yqbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return z54.a;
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
