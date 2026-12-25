// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ou8 {
    public byte a;
    public Object b;
    public Object c;

    public ou8() {
        this.b = DesugarCollections.synchronizedMap(new ru(0));
        this.a = (byte) 0;
    }

    public final void a(String str, eg6 eg6Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            to6.k(jz6.p("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, eg6Var);
        if (this.a > 0) {
            new rp9(Looper.getMainLooper(), (byte) 4).post(new v12(this, eg6Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((eg6) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((eg6) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ou8(int i) {
        this.a = i;
    }
}
