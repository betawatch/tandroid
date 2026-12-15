// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ix8 {
    public final Context a;
    public final arb b;
    public final int c;
    public final arb d;
    public final arb e;
    public boolean f;

    public ix8(Context context, inc incVar) {
        context.getClass();
        incVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new arb(new tv4(this) { // from class: hx8
            public final /* synthetic */ ix8 b;

            {
                this.b = this;
            }

            @Override // tv4
            public final Object invoke() {
                byte b2 = b;
                ix8 ix8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((jx8) ix8Var.e.getValue()).a;
                    default:
                        return t4.g(ix8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new arb(new rs2(incVar, (byte) 2));
        final byte b2 = 1;
        this.e = new arb(new tv4(this) { // from class: hx8
            public final /* synthetic */ ix8 b;

            {
                this.b = this;
            }

            @Override // tv4
            public final Object invoke() {
                byte b22 = b2;
                ix8 ix8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((jx8) ix8Var.e.getValue()).a;
                    default:
                        return t4.g(ix8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        arb arbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new gx8(Process.myPid(), (String) arbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new gx8(Process.myPid(), (String) arbVar.getValue()));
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
