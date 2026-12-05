// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cl8 {
    public byte a;
    public Object b;
    public Object c;

    public cl8() {
        this.b = DesugarCollections.synchronizedMap(new ct(0));
        this.a = (byte) 0;
    }

    public final void a(String str, j76 j76Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            zf6.i(wx6.p("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, j76Var);
        if (this.a > 0) {
            new qf9(Looper.getMainLooper(), (byte) 4).post(new wz1(this, j76Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((j76) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((j76) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cl8(int i) {
        this.a = i;
    }
}
