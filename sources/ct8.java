// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ct8 {
    public final Context a;
    public final vlb b;
    public final int c;
    public final vlb d;
    public final vlb e;
    public boolean f;

    public ct8(Context context, yhc yhcVar) {
        context.getClass();
        yhcVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new vlb(new rt4(this) { // from class: bt8
            public final /* synthetic */ ct8 b;

            {
                this.b = this;
            }

            @Override // rt4
            public final Object invoke() {
                byte b2 = b;
                ct8 ct8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((et8) ct8Var.e.getValue()).a;
                    default:
                        return t4.f(ct8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new vlb(new jr2(yhcVar, (byte) 2));
        final byte b2 = 1;
        this.e = new vlb(new rt4(this) { // from class: bt8
            public final /* synthetic */ ct8 b;

            {
                this.b = this;
            }

            @Override // rt4
            public final Object invoke() {
                byte b22 = b2;
                ct8 ct8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((et8) ct8Var.e.getValue()).a;
                    default:
                        return t4.f(ct8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        vlb vlbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new at8(Process.myPid(), (String) vlbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new at8(Process.myPid(), (String) vlbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return h44.a;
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
