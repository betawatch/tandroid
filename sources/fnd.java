// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class fnd {
    public static final dk7 a = new dk7((byte) 25);
    public static final nge b = new nge();
    public static final pi5 c = new pi5(25);

    public static final iy9 a(i33 i33Var) {
        i33Var.getClass();
        py9 py9Var = (py9) i33Var.b(a);
        if (py9Var == null) {
            te6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        zmc zmcVar = (zmc) i33Var.b(b);
        if (zmcVar == null) {
            te6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) i33Var.b(c);
        String str = (String) i33Var.b(r9f.e);
        if (str == null) {
            te6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        oy9 d = py9Var.g().d();
        ky9 ky9Var = d instanceof ky9 ? (ky9) d : null;
        if (ky9Var == null) {
            rmb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(zmcVar).b;
        iy9 iy9Var = (iy9) linkedHashMap.get(str);
        if (iy9Var != null) {
            return iy9Var;
        }
        Class[] clsArr = iy9.f;
        ky9Var.a();
        Bundle bundle2 = ky9Var.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = ky9Var.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = ky9Var.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            ky9Var.c = null;
        }
        iy9 a2 = f4f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(py9 py9Var) {
        b66 b66Var = py9Var.m().b;
        if (b66Var != b66.b && b66Var != b66.c) {
            te6.i("Failed requirement.");
        } else if (py9Var.g().d() == null) {
            ky9 ky9Var = new ky9(py9Var.g(), (zmc) py9Var);
            py9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", ky9Var);
            py9Var.m().a(new qa9(ky9Var, (byte) 2));
        }
    }

    public static final ly9 c(zmc zmcVar) {
        r9f r9fVar = new r9f((byte) 25);
        ymc f = zmcVar.f();
        i33 d = zmcVar instanceof oh5 ? ((oh5) zmcVar).d() : g33.b;
        f.getClass();
        d.getClass();
        return (ly9) new is9(f, r9fVar, d).q(md9.a(ly9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
