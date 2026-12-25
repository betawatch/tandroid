// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class h4e {
    public static final xr5 a = new xr5();
    public static final zt7 b = new zt7();
    public static final fo2 c = new fo2(26);

    public static final raa a(d73 d73Var) {
        d73Var.getClass();
        yaa yaaVar = (yaa) d73Var.b(a);
        if (yaaVar == null) {
            to6.k("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        m3d m3dVar = (m3d) d73Var.b(b);
        if (m3dVar == null) {
            to6.k("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) d73Var.b(c);
        String str = (String) d73Var.b(twf.e);
        if (str == null) {
            to6.k("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        xaa d = yaaVar.g().d();
        taa taaVar = d instanceof taa ? (taa) d : null;
        if (taaVar == null) {
            qac.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(m3dVar).b;
        raa raaVar = (raa) linkedHashMap.get(str);
        if (raaVar != null) {
            return raaVar;
        }
        Class[] clsArr = raa.f;
        taaVar.a();
        Bundle bundle2 = taaVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = taaVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = taaVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            taaVar.c = null;
        }
        raa a2 = rlf.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(yaa yaaVar) {
        bg6 bg6Var = yaaVar.m().b;
        if (bg6Var != bg6.b && bg6Var != bg6.c) {
            to6.k("Failed requirement.");
        } else if (yaaVar.g().d() == null) {
            taa taaVar = new taa(yaaVar.g(), (m3d) yaaVar);
            yaaVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", taaVar);
            yaaVar.m().a(new rm9(taaVar, (byte) 2));
        }
    }

    public static final uaa c(m3d m3dVar) {
        jxe jxeVar = new jxe();
        l3d f = m3dVar.f();
        d73 d = m3dVar instanceof wq5 ? ((wq5) m3dVar).d() : b73.b;
        f.getClass();
        d.getClass();
        return (uaa) new xg8(f, jxeVar, d).O(ip9.a(uaa.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
