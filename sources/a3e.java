// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class a3e {
    public static final uq5 a = new uq5();
    public static final bt7 b = new bt7();
    public static final en2 c = new en2(26);

    public static final daa a(b63 b63Var) {
        b63Var.getClass();
        kaa kaaVar = (kaa) b63Var.b(a);
        if (kaaVar == null) {
            nn6.k("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        n2d n2dVar = (n2d) b63Var.b(b);
        if (n2dVar == null) {
            nn6.k("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) b63Var.b(c);
        String str = (String) b63Var.b(pvf.e);
        if (str == null) {
            nn6.k("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        jaa d = kaaVar.g().d();
        faa faaVar = d instanceof faa ? (faa) d : null;
        if (faaVar == null) {
            wzb.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(n2dVar).b;
        daa daaVar = (daa) linkedHashMap.get(str);
        if (daaVar != null) {
            return daaVar;
        }
        Class[] clsArr = daa.f;
        faaVar.a();
        Bundle bundle2 = faaVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = faaVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = faaVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            faaVar.c = null;
        }
        daa a2 = lkf.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(kaa kaaVar) {
        ve6 ve6Var = kaaVar.m().b;
        if (ve6Var != ve6.b && ve6Var != ve6.c) {
            nn6.k("Failed requirement.");
        } else if (kaaVar.g().d() == null) {
            faa faaVar = new faa(kaaVar.g(), (n2d) kaaVar);
            kaaVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", faaVar);
            kaaVar.m().a(new xl9(faaVar, (byte) 2));
        }
    }

    public static final gaa c(n2d n2dVar) {
        ewe eweVar = new ewe();
        m2d f = n2dVar.f();
        b63 d = n2dVar instanceof tp5 ? ((tp5) n2dVar).d() : z53.b;
        f.getClass();
        d.getClass();
        return (gaa) new e29(f, eweVar, d).L(po9.a(gaa.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
