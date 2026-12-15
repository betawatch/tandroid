// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cx8 {
    public final Context a;
    public final nqb b;
    public final int c;
    public final nqb d;
    public final nqb e;
    public boolean f;

    public cx8(Context context, wmc wmcVar) {
        context.getClass();
        wmcVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new nqb(new ov4(this) { // from class: bx8
            public final /* synthetic */ cx8 b;

            {
                this.b = this;
            }

            @Override // ov4
            public final Object invoke() {
                byte b2 = b;
                cx8 cx8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((dx8) cx8Var.e.getValue()).a;
                    default:
                        return t4.g(cx8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new nqb(new rs2(wmcVar, (byte) 2));
        final byte b2 = 1;
        this.e = new nqb(new ov4(this) { // from class: bx8
            public final /* synthetic */ cx8 b;

            {
                this.b = this;
            }

            @Override // ov4
            public final Object invoke() {
                byte b22 = b2;
                cx8 cx8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((dx8) cx8Var.e.getValue()).a;
                    default:
                        return t4.g(cx8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        nqb nqbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new ax8(Process.myPid(), (String) nqbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new ax8(Process.myPid(), (String) nqbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return w54.a;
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
