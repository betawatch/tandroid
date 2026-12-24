// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class cp8 {
    public byte a;
    public Object b;
    public Object c;

    public cp8() {
        this.b = DesugarCollections.synchronizedMap(new pt(0));
        this.a = (byte) 0;
    }

    public final void a(String str, ga6 ga6Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            vi6.i(j47.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, ga6Var);
        if (this.a > 0) {
            new yj9(Looper.getMainLooper(), (byte) 4).post(new uz1(this, ga6Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((ga6) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((ga6) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cp8(int i) {
        this.a = i;
    }
}
