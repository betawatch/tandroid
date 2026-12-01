// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class end {
    public static final dk7 a = new dk7((byte) 25);
    public static final mge b = new mge();
    public static final qi5 c = new qi5(25);

    public static final hy9 a(i33 i33Var) {
        i33Var.getClass();
        oy9 oy9Var = (oy9) i33Var.b(a);
        if (oy9Var == null) {
            ue6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        vmc vmcVar = (vmc) i33Var.b(b);
        if (vmcVar == null) {
            ue6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) i33Var.b(c);
        String str = (String) i33Var.b(q9f.e);
        if (str == null) {
            ue6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        ny9 d = oy9Var.g().d();
        jy9 jy9Var = d instanceof jy9 ? (jy9) d : null;
        if (jy9Var == null) {
            qmb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(vmcVar).b;
        hy9 hy9Var = (hy9) linkedHashMap.get(str);
        if (hy9Var != null) {
            return hy9Var;
        }
        Class[] clsArr = hy9.f;
        jy9Var.a();
        Bundle bundle2 = jy9Var.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = jy9Var.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = jy9Var.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            jy9Var.c = null;
        }
        hy9 a2 = e4f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(oy9 oy9Var) {
        c66 c66Var = oy9Var.m().b;
        if (c66Var != c66.b && c66Var != c66.c) {
            ue6.j("Failed requirement.");
        } else if (oy9Var.g().d() == null) {
            jy9 jy9Var = new jy9(oy9Var.g(), (vmc) oy9Var);
            oy9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", jy9Var);
            oy9Var.m().a(new pa9(jy9Var, (byte) 2));
        }
    }

    public static final ky9 c(vmc vmcVar) {
        q9f q9fVar = new q9f((byte) 25);
        umc f = vmcVar.f();
        i33 d = vmcVar instanceof ph5 ? ((ph5) vmcVar).d() : g33.b;
        f.getClass();
        d.getClass();
        return (ky9) new gs9(f, q9fVar, d).p(ld9.a(ky9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
