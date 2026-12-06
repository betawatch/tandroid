// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jl8 {
    public byte a;
    public Object b;
    public Object c;

    public jl8() {
        this.b = DesugarCollections.synchronizedMap(new ht(0));
        this.a = (byte) 0;
    }

    public final void a(String str, o76 o76Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            eg6.i(ez6.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, o76Var);
        if (this.a > 0) {
            new ag9(Looper.getMainLooper(), (byte) 4).post(new b02(this, o76Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((o76) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((o76) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jl8(int i) {
        this.a = i;
    }
}
