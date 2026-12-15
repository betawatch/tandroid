// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kn8 {
    public byte a;
    public Object b;
    public Object c;

    public kn8() {
        this.b = DesugarCollections.synchronizedMap(new pt(0));
        this.a = (byte) 0;
    }

    public final void a(String str, s96 s96Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            hi6.j(e37.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, s96Var);
        if (this.a > 0) {
            new bi9(Looper.getMainLooper(), (byte) 4).post(new b02(this, s96Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((s96) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((s96) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public kn8(int i) {
        this.a = i;
    }
}
