// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class dt8 {
    public final Context a;
    public final wlb b;
    public final int c;
    public final wlb d;
    public final wlb e;
    public boolean f;

    public dt8(Context context, bic bicVar) {
        context.getClass();
        bicVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new wlb(new qt4(this) { // from class: ct8
            public final /* synthetic */ dt8 b;

            {
                this.b = this;
            }

            @Override // qt4
            public final Object invoke() {
                byte b2 = b;
                dt8 dt8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((ft8) dt8Var.e.getValue()).a;
                    default:
                        return t4.f(dt8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new wlb(new jr2(bicVar, (byte) 2));
        final byte b2 = 1;
        this.e = new wlb(new qt4(this) { // from class: ct8
            public final /* synthetic */ dt8 b;

            {
                this.b = this;
            }

            @Override // qt4
            public final Object invoke() {
                byte b22 = b2;
                dt8 dt8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((ft8) dt8Var.e.getValue()).a;
                    default:
                        return t4.f(dt8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        wlb wlbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new bt8(Process.myPid(), (String) wlbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new bt8(Process.myPid(), (String) wlbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return g44.a;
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
