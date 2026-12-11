// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class kqd {
    public static final hm7 a = new hm7((byte) 25);
    public static final rje b = new rje();
    public static final cl5 c = new cl5(25);

    public static final c1a a(k43 k43Var) {
        k43Var.getClass();
        j1a j1aVar = (j1a) k43Var.b(a);
        if (j1aVar == null) {
            ih6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        aqc aqcVar = (aqc) k43Var.b(b);
        if (aqcVar == null) {
            ih6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) k43Var.b(c);
        String str = (String) k43Var.b(wcf.e);
        if (str == null) {
            ih6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        i1a d = j1aVar.g().d();
        e1a e1aVar = d instanceof e1a ? (e1a) d : null;
        if (e1aVar == null) {
            xpb.d("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(aqcVar).b;
        c1a c1aVar = (c1a) linkedHashMap.get(str);
        if (c1aVar != null) {
            return c1aVar;
        }
        Class[] clsArr = c1a.f;
        e1aVar.a();
        Bundle bundle2 = e1aVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = e1aVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = e1aVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            e1aVar.c = null;
        }
        c1a a2 = m7f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(j1a j1aVar) {
        q86 q86Var = j1aVar.m().b;
        if (q86Var != q86.b && q86Var != q86.c) {
            ih6.i("Failed requirement.");
        } else if (j1aVar.g().d() == null) {
            e1a e1aVar = new e1a(j1aVar.g(), (aqc) j1aVar);
            j1aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", e1aVar);
            j1aVar.m().a(new ud9(e1aVar, (byte) 2));
        }
    }

    public static final f1a c(aqc aqcVar) {
        wcf wcfVar = new wcf((byte) 25);
        zpc f = aqcVar.f();
        k43 d = aqcVar instanceof bk5 ? ((bk5) aqcVar).d() : i43.b;
        f.getClass();
        d.getClass();
        return (f1a) new op9(f, wcfVar, d).r(mg9.a(f1a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
