// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class amd {
    public static final cj7 a = new cj7((byte) 25);
    public static final jfe b = new jfe();
    public static final sh5 c = new sh5(25);

    public static final fx9 a(o23 o23Var) {
        o23Var.getClass();
        mx9 mx9Var = (mx9) o23Var.b(a);
        if (mx9Var == null) {
            wd6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        rlc rlcVar = (rlc) o23Var.b(b);
        if (rlcVar == null) {
            wd6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) o23Var.b(c);
        String str = (String) o23Var.b(o8f.e);
        if (str == null) {
            wd6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        lx9 d = mx9Var.g().d();
        hx9 hx9Var = d instanceof hx9 ? (hx9) d : null;
        if (hx9Var == null) {
            llb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(rlcVar).b;
        fx9 fx9Var = (fx9) linkedHashMap.get(str);
        if (fx9Var != null) {
            return fx9Var;
        }
        Class[] clsArr = fx9.f;
        hx9Var.a();
        Bundle bundle2 = hx9Var.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = hx9Var.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = hx9Var.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            hx9Var.c = null;
        }
        fx9 a2 = z2f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(mx9 mx9Var) {
        e56 e56Var = mx9Var.m().b;
        if (e56Var != e56.b && e56Var != e56.c) {
            wd6.i("Failed requirement.");
        } else if (mx9Var.g().d() == null) {
            hx9 hx9Var = new hx9(mx9Var.g(), (rlc) mx9Var);
            mx9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", hx9Var);
            mx9Var.m().a(new n99(hx9Var, (byte) 2));
        }
    }

    public static final ix9 c(rlc rlcVar) {
        o8f o8fVar = new o8f((byte) 25);
        qlc f = rlcVar.f();
        o23 d = rlcVar instanceof rg5 ? ((rg5) rlcVar).d() : m23.b;
        f.getClass();
        d.getClass();
        return (ix9) new er9(f, o8fVar, d).t(hc9.a(ix9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
