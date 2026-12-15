// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gn8 {
    public byte a;
    public Object b;
    public Object c;

    public gn8() {
        this.b = DesugarCollections.synchronizedMap(new pt(0));
        this.a = (byte) 0;
    }

    public final void a(String str, p96 p96Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            ei6.j(a37.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, p96Var);
        if (this.a > 0) {
            new xh9(Looper.getMainLooper(), (byte) 4).post(new b02(this, p96Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((p96) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((p96) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gn8(int i) {
        this.a = i;
    }
}
