// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jn8 {
    public byte a;
    public Object b;
    public Object c;

    public jn8() {
        this.b = DesugarCollections.synchronizedMap(new pt(0));
        this.a = (byte) 0;
    }

    public final void a(String str, r96 r96Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            gi6.j(d37.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, r96Var);
        if (this.a > 0) {
            new ai9(Looper.getMainLooper(), (byte) 4).post(new b02(this, r96Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((r96) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((r96) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jn8(int i) {
        this.a = i;
    }
}
