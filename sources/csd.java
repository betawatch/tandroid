// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class csd {
    public static final en7 a = new en7((byte) 25);
    public static final kle b = new kle();
    public static final xl5 c = new xl5(25);

    public static final i2a a(x43 x43Var) {
        x43Var.getClass();
        p2a p2aVar = (p2a) x43Var.b(a);
        if (p2aVar == null) {
            ei6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        trc trcVar = (trc) x43Var.b(b);
        if (trcVar == null) {
            ei6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) x43Var.b(c);
        String str = (String) x43Var.b(oef.e);
        if (str == null) {
            ei6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        o2a d = p2aVar.g().d();
        k2a k2aVar = d instanceof k2a ? (k2a) d : null;
        if (k2aVar == null) {
            irb.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(trcVar).b;
        i2a i2aVar = (i2a) linkedHashMap.get(str);
        if (i2aVar != null) {
            return i2aVar;
        }
        Class[] clsArr = i2a.f;
        k2aVar.a();
        Bundle bundle2 = k2aVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = k2aVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = k2aVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            k2aVar.c = null;
        }
        i2a a2 = g9f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(p2a p2aVar) {
        m96 m96Var = p2aVar.m().b;
        if (m96Var != m96.b && m96Var != m96.c) {
            ei6.j("Failed requirement.");
        } else if (p2aVar.g().d() == null) {
            k2a k2aVar = new k2a(p2aVar.g(), (trc) p2aVar);
            p2aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", k2aVar);
            p2aVar.m().a(new we9(k2aVar, (byte) 2));
        }
    }

    public static final l2a c(trc trcVar) {
        oef oefVar = new oef((byte) 25);
        src f = trcVar.f();
        x43 d = trcVar instanceof wk5 ? ((wk5) trcVar).d() : v43.b;
        f.getClass();
        d.getClass();
        return (l2a) new ym9(f, oefVar, d).t(oh9.a(l2a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
