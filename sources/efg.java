// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class efg {
    public static final k1i a = new k1i((byte) 26);
    public static final k4i b = new k4i(26);
    public static final g8h c = new g8h();

    public static final t1a a(z33 z33Var) {
        z33Var.getClass();
        a2a a2aVar = (a2a) z33Var.b(a);
        if (a2aVar == null) {
            ji6.l("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        ref refVar = (ref) z33Var.b(b);
        if (refVar == null) {
            ji6.l("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) z33Var.b(c);
        String str = (String) z33Var.b(q7i.e);
        if (str == null) {
            ji6.l("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        z1a d = a2aVar.g().d();
        v1a v1aVar = d instanceof v1a ? (v1a) d : null;
        if (v1aVar == null) {
            vce.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(refVar).b;
        t1a t1aVar = (t1a) linkedHashMap.get(str);
        if (t1aVar != null) {
            return t1aVar;
        }
        Class[] clsArr = t1a.f;
        v1aVar.a();
        Bundle bundle2 = v1aVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = v1aVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = v1aVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            v1aVar.c = null;
        }
        t1a a2 = bxh.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(a2a a2aVar) {
        u96 u96Var = a2aVar.m().b;
        if (u96Var != u96.b && u96Var != u96.c) {
            ji6.l("Failed requirement.");
        } else if (a2aVar.g().d() == null) {
            v1a v1aVar = new v1a(a2aVar.g(), (ref) a2aVar);
            a2aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", v1aVar);
            a2aVar.m().a(new he9(v1aVar, (byte) 2));
        }
    }

    public static final w1a c(ref refVar) {
        q7i q7iVar = new q7i((byte) 26);
        qef f = refVar.f();
        z33 d = refVar instanceof dl5 ? ((dl5) refVar).d() : x33.b;
        f.getClass();
        d.getClass();
        return (w1a) new wa7(f, q7iVar, d).D(xg9.a(w1a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
