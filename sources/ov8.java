// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ov8 {
    public byte a;
    public Object b;
    public Object c;

    public ov8() {
        this.b = DesugarCollections.synchronizedMap(new ru(0));
        this.a = (byte) 0;
    }

    public final void a(String str, hg6 hg6Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            wo6.j(yz6.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, hg6Var);
        if (this.a > 0) {
            new rq9(Looper.getMainLooper(), (byte) 4).post(new x12(this, hg6Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((hg6) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((hg6) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ov8(int i) {
        this.a = i;
    }
}
