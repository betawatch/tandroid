// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rg8 {
    public byte a;
    public Object b;
    public Object c;

    public rg8() {
        this.b = DesugarCollections.synchronizedMap(new ps(0));
        this.a = (byte) 0;
    }

    public final void a(String str, e46 e46Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            kr5.i(uv6.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, e46Var);
        if (this.a > 0) {
            new jb9(Looper.getMainLooper(), (byte) 4).post(new xy1((Object) this, (Object) e46Var, (Object) str, (byte) 5));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((e46) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((e46) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rg8(int i) {
        this.a = i;
    }
}
