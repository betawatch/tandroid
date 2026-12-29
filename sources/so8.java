// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class so8 {
    public byte a;
    public Object b;
    public Object c;

    public so8() {
        this.b = DesugarCollections.synchronizedMap(new bu(0));
        this.a = (byte) 0;
    }

    public final void a(String str, ba6 ba6Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            ej6.j(zt6.q("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, ba6Var);
        if (this.a > 0) {
            new yi9(Looper.getMainLooper(), (byte) 4).post(new wz1(this, ba6Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((ba6) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((ba6) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public so8(int i) {
        this.a = i;
    }
}
