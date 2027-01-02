// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eh8 {
    public byte a;
    public Object b;
    public Object c;

    public eh8() {
        this.b = DesugarCollections.synchronizedMap(new cu(0));
        this.a = (byte) 0;
    }

    public final void a(String str, l46 l46Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            ld6.l(tm6.r("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, l46Var);
        if (this.a > 0) {
            new v99(Looper.getMainLooper(), (byte) 4).post(new gy1(this, l46Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((l46) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((l46) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public eh8(int i) {
        this.a = i;
    }
}
