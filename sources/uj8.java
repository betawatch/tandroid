// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class uj8 {
    public byte a;
    public Object b;
    public Object c;

    public uj8() {
        this.b = DesugarCollections.synchronizedMap(new bt(0));
        this.a = (byte) 0;
    }

    public final void a(String str, y66 y66Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            nf6.i(my6.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, y66Var);
        if (this.a > 0) {
            new ke9(Looper.getMainLooper(), (byte) 4).post(new wz1(this, y66Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((y66) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((y66) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public uj8(int i) {
        this.a = i;
    }
}
