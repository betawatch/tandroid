// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cu8 {
    public byte a;
    public Object b;
    public Object c;

    public cu8() {
        this.b = DesugarCollections.synchronizedMap(new rt(0));
        this.a = (byte) 0;
    }

    public final void a(String str, ye6 ye6Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            nn6.k(ny6.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, ye6Var);
        if (this.a > 0) {
            new yo9(Looper.getMainLooper(), (byte) 4).post(new z02(this, ye6Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((ye6) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((ye6) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cu8(int i) {
        this.a = i;
    }
}
