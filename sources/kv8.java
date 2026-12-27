// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kv8 {
    public byte a;
    public Object b;
    public Object c;

    public kv8() {
        this.b = DesugarCollections.synchronizedMap(new pu(0));
        this.a = (byte) 0;
    }

    public final void a(String str, zf6 zf6Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            po6.j(qz6.p("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, zf6Var);
        if (this.a > 0) {
            new lq9(Looper.getMainLooper(), (byte) 4).post(new q12(this, zf6Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((zf6) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((zf6) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public kv8(int i) {
        this.a = i;
    }
}
