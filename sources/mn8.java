// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mn8 {
    public byte a;
    public Object b;
    public Object c;

    public mn8() {
        this.b = DesugarCollections.synchronizedMap(new pt(0));
        this.a = (byte) 0;
    }

    public final void a(String str, u96 u96Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            ji6.j(g37.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, u96Var);
        if (this.a > 0) {
            new di9(Looper.getMainLooper(), (byte) 4).post(new b02(this, u96Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((u96) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((u96) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mn8(int i) {
        this.a = i;
    }
}
