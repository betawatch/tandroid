// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class tkd {
    public static final vi7 a = new vi7((byte) 25);
    public static final dee b = new dee();
    public static final jh5 c = new jh5(25);

    public static final hw9 a(k33 k33Var) {
        k33Var.getClass();
        ow9 ow9Var = (ow9) k33Var.b(a);
        if (ow9Var == null) {
            no5.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        vkc vkcVar = (vkc) k33Var.b(b);
        if (vkcVar == null) {
            no5.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) k33Var.b(c);
        String str = (String) k33Var.b(i7f.e);
        if (str == null) {
            no5.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        nw9 d = ow9Var.g().d();
        jw9 jw9Var = d instanceof jw9 ? (jw9) d : null;
        if (jw9Var == null) {
            okb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(vkcVar).b;
        hw9 hw9Var = (hw9) linkedHashMap.get(str);
        if (hw9Var != null) {
            return hw9Var;
        }
        Class[] clsArr = hw9.f;
        jw9Var.a();
        Bundle bundle2 = jw9Var.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = jw9Var.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = jw9Var.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            jw9Var.c = null;
        }
        hw9 a2 = r1f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(ow9 ow9Var) {
        w46 w46Var = ow9Var.m().b;
        if (w46Var != w46.b && w46Var != w46.c) {
            no5.i("Failed requirement.");
        } else if (ow9Var.g().d() == null) {
            jw9 jw9Var = new jw9(ow9Var.g(), (vkc) ow9Var);
            ow9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", jw9Var);
            ow9Var.m().a(new o89(jw9Var, (byte) 2));
        }
    }

    public static final kw9 c(vkc vkcVar) {
        i7f i7fVar = new i7f((byte) 25);
        ukc f = vkcVar.f();
        k33 d = vkcVar instanceof ig5 ? ((ig5) vkcVar).d() : i33.b;
        f.getClass();
        d.getClass();
        return (kw9) new gq9(f, i7fVar, d).t(kb9.a(kw9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
