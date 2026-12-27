// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class jnf {
    public static final qr5 a = new qr5();
    public static final vt7 b = new vt7();
    public static final yn2 c = new yn2(26);

    public static final kaa a(w63 w63Var) {
        w63Var.getClass();
        raa raaVar = (raa) w63Var.b(a);
        if (raaVar == null) {
            no6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        ome omeVar = (ome) w63Var.b(b);
        if (omeVar == null) {
            no6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) w63Var.b(c);
        String str = (String) w63Var.b(tfh.e);
        if (str == null) {
            no6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        qaa d = raaVar.g().d();
        maa maaVar = d instanceof maa ? (maa) d : null;
        if (maaVar == null) {
            ujd.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(omeVar).b;
        kaa kaaVar = (kaa) linkedHashMap.get(str);
        if (kaaVar != null) {
            return kaaVar;
        }
        Class[] clsArr = kaa.f;
        maaVar.a();
        Bundle bundle2 = maaVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = maaVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = maaVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            maaVar.c = null;
        }
        kaa a2 = x4h.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(raa raaVar) {
        uf6 uf6Var = raaVar.m().b;
        if (uf6Var != uf6.b && uf6Var != uf6.c) {
            no6.j("Failed requirement.");
        } else if (raaVar.g().d() == null) {
            maa maaVar = new maa(raaVar.g(), (ome) raaVar);
            raaVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", maaVar);
            raaVar.m().a(new mm9(maaVar, (byte) 2));
        }
    }

    public static final naa c(ome omeVar) {
        jgg jggVar = new jgg();
        nme f = omeVar.f();
        w63 d = omeVar instanceof pq5 ? ((pq5) omeVar).d() : u63.b;
        f.getClass();
        d.getClass();
        return (naa) new sg8(f, jggVar, d).P(dp9.a(naa.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
