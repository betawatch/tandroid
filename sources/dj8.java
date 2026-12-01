// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dj8 {
    public byte a;
    public Object b;
    public Object c;

    public dj8() {
        this.b = DesugarCollections.synchronizedMap(new os(0));
        this.a = (byte) 0;
    }

    public final void a(String str, f66 f66Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            ue6.j(sw6.p("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, f66Var);
        if (this.a > 0) {
            new ud9(Looper.getMainLooper(), (byte) 4).post(new jz1(this, f66Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((f66) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((f66) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public dj8(int i) {
        this.a = i;
    }
}
