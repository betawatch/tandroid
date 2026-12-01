// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class fj8 {
    public byte a;
    public Object b;
    public Object c;

    public fj8() {
        this.b = DesugarCollections.synchronizedMap(new os(0));
        this.a = (byte) 0;
    }

    public final void a(String str, e66 e66Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            te6.i(rw6.p("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, e66Var);
        if (this.a > 0) {
            new vd9(Looper.getMainLooper(), (byte) 4).post(new jz1(this, e66Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((e66) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((e66) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fj8(int i) {
        this.a = i;
    }
}
