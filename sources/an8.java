// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class an8 {
    public byte a;
    public Object b;
    public Object c;

    public an8() {
        this.b = DesugarCollections.synchronizedMap(new bu(0));
        this.a = (byte) 0;
    }

    public final void a(String str, x96 x96Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            ji6.l(ss6.q("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, x96Var);
        if (this.a > 0) {
            new gh9(Looper.getMainLooper(), (byte) 4).post(new vz1(this, x96Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((x96) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((x96) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public an8(int i) {
        this.a = i;
    }
}
