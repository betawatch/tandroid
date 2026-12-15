// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fx8 {
    public final Context a;
    public final uqb b;
    public final int c;
    public final uqb d;
    public final uqb e;
    public boolean f;

    public fx8(Context context, dnc dncVar) {
        context.getClass();
        dncVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new uqb(new qv4(this) { // from class: ex8
            public final /* synthetic */ fx8 b;

            {
                this.b = this;
            }

            @Override // qv4
            public final Object invoke() {
                byte b2 = b;
                fx8 fx8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((gx8) fx8Var.e.getValue()).a;
                    default:
                        return t4.g(fx8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new uqb(new rs2(dncVar, (byte) 2));
        final byte b2 = 1;
        this.e = new uqb(new qv4(this) { // from class: ex8
            public final /* synthetic */ fx8 b;

            {
                this.b = this;
            }

            @Override // qv4
            public final Object invoke() {
                byte b22 = b2;
                fx8 fx8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((gx8) fx8Var.e.getValue()).a;
                    default:
                        return t4.g(fx8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        uqb uqbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new dx8(Process.myPid(), (String) uqbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new dx8(Process.myPid(), (String) uqbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return y54.a;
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
