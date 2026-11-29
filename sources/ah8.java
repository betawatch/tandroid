// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ah8 {
    public byte a;
    public Object b;
    public Object c;

    public ah8() {
        this.b = DesugarCollections.synchronizedMap(new qt(0));
        this.a = (byte) 0;
    }

    public final void a(String str, z46 z46Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            no5.i(ow6.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, z46Var);
        if (this.a > 0) {
            new tb9(Looper.getMainLooper(), (byte) 4).post(new uz1((Object) this, (Object) z46Var, (Object) str, (byte) 5));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((z46) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((z46) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ah8(int i) {
        this.a = i;
    }
}
