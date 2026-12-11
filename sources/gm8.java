// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gm8 {
    public byte a;
    public Object b;
    public Object c;

    public gm8() {
        this.b = DesugarCollections.synchronizedMap(new ot(0));
        this.a = (byte) 0;
    }

    public final void a(String str, t86 t86Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            ih6.i(xz6.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, t86Var);
        if (this.a > 0) {
            new vg9(Looper.getMainLooper(), (byte) 4).post(new b02(this, t86Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((t86) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((t86) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gm8(int i) {
        this.a = i;
    }
}
