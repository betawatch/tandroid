// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ckd {
    public static final zh7 a = new zh7((byte) 25);
    public static final pde b = new pde();
    public static final og5 c = new og5(25);

    public static final xv9 a(n23 n23Var) {
        n23Var.getClass();
        ew9 ew9Var = (ew9) n23Var.b(a);
        if (ew9Var == null) {
            kr5.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        jkc jkcVar = (jkc) n23Var.b(b);
        if (jkcVar == null) {
            kr5.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) n23Var.b(c);
        String str = (String) n23Var.b(w6f.e);
        if (str == null) {
            kr5.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        dw9 d = ew9Var.g().d();
        zv9 zv9Var = d instanceof zv9 ? (zv9) d : null;
        if (zv9Var == null) {
            wtb.i("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(jkcVar).b;
        xv9 xv9Var = (xv9) linkedHashMap.get(str);
        if (xv9Var != null) {
            return xv9Var;
        }
        Class[] clsArr = xv9.f;
        zv9Var.a();
        Bundle bundle2 = zv9Var.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = zv9Var.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = zv9Var.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            zv9Var.c = null;
        }
        xv9 a2 = f1f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(ew9 ew9Var) {
        b46 b46Var = ew9Var.m().b;
        if (b46Var != b46.b && b46Var != b46.c) {
            kr5.i("Failed requirement.");
        } else if (ew9Var.g().d() == null) {
            zv9 zv9Var = new zv9(ew9Var.g(), (jkc) ew9Var);
            ew9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", zv9Var);
            ew9Var.m().a(new h89(zv9Var, (byte) 2));
        }
    }

    public static final aw9 c(jkc jkcVar) {
        w6f w6fVar = new w6f((byte) 25);
        ikc f = jkcVar.f();
        n23 d = jkcVar instanceof nf5 ? ((nf5) jkcVar).d() : l23.b;
        f.getClass();
        d.getClass();
        return (aw9) new uq9(f, w6fVar, d).t(ab9.a(aw9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
