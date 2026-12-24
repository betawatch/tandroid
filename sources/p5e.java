// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class p5e {
    public static final bs5 a = new bs5();
    public static final nu7 b = new nu7();
    public static final ho2 c = new ho2(26);

    public static final rba a(f73 f73Var) {
        f73Var.getClass();
        yba ybaVar = (yba) f73Var.b(a);
        if (ybaVar == null) {
            wo6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        x4d x4dVar = (x4d) f73Var.b(b);
        if (x4dVar == null) {
            wo6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) f73Var.b(c);
        String str = (String) f73Var.b(cyf.e);
        if (str == null) {
            wo6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        xba d = ybaVar.g().d();
        tba tbaVar = d instanceof tba ? (tba) d : null;
        if (tbaVar == null) {
            w5c.h("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(x4dVar).b;
        rba rbaVar = (rba) linkedHashMap.get(str);
        if (rbaVar != null) {
            return rbaVar;
        }
        Class[] clsArr = rba.f;
        tbaVar.a();
        Bundle bundle2 = tbaVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = tbaVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = tbaVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            tbaVar.c = null;
        }
        rba a2 = ymf.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(yba ybaVar) {
        eg6 eg6Var = ybaVar.m().b;
        if (eg6Var != eg6.b && eg6Var != eg6.c) {
            wo6.j("Failed requirement.");
        } else if (ybaVar.g().d() == null) {
            tba tbaVar = new tba(ybaVar.g(), (x4d) ybaVar);
            ybaVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", tbaVar);
            ybaVar.m().a(new rn9(tbaVar, (byte) 2));
        }
    }

    public static final uba c(x4d x4dVar) {
        sye syeVar = new sye();
        w4d f = x4dVar.f();
        f73 d = x4dVar instanceof ar5 ? ((ar5) x4dVar).d() : d73.b;
        f.getClass();
        d.getClass();
        return (uba) new xh8(f, syeVar, d).O(iq9.a(uba.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
