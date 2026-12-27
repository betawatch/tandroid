// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ku8 {
    public byte a;
    public Object b;
    public Object c;

    public ku8() {
        this.b = DesugarCollections.synchronizedMap(new pu(0));
        this.a = (byte) 0;
    }

    public final void a(String str, xf6 xf6Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            no6.j(cz6.p("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, xf6Var);
        if (this.a > 0) {
            new mp9(Looper.getMainLooper(), (byte) 4).post(new p12(this, xf6Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((xf6) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((xf6) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ku8(int i) {
        this.a = i;
    }
}
