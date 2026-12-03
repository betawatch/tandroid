// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class eod {
    public static final wk7 a = new wk7((byte) 25);
    public static final khe b = new khe();
    public static final jj5 c = new jj5(25);

    public static final xy9 a(b43 b43Var) {
        b43Var.getClass();
        ez9 ez9Var = (ez9) b43Var.b(a);
        if (ez9Var == null) {
            nf6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        tnc tncVar = (tnc) b43Var.b(b);
        if (tncVar == null) {
            nf6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) b43Var.b(c);
        String str = (String) b43Var.b(qaf.e);
        if (str == null) {
            nf6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        dz9 d = ez9Var.g().d();
        zy9 zy9Var = d instanceof zy9 ? (zy9) d : null;
        if (zy9Var == null) {
            jnb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(tncVar).b;
        xy9 xy9Var = (xy9) linkedHashMap.get(str);
        if (xy9Var != null) {
            return xy9Var;
        }
        Class[] clsArr = xy9.f;
        zy9Var.a();
        Bundle bundle2 = zy9Var.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = zy9Var.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = zy9Var.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            zy9Var.c = null;
        }
        xy9 a2 = c5f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(ez9 ez9Var) {
        v66 v66Var = ez9Var.m().b;
        if (v66Var != v66.b && v66Var != v66.c) {
            nf6.i("Failed requirement.");
        } else if (ez9Var.g().d() == null) {
            zy9 zy9Var = new zy9(ez9Var.g(), (tnc) ez9Var);
            ez9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", zy9Var);
            ez9Var.m().a(new hb9(zy9Var, (byte) 2));
        }
    }

    public static final az9 c(tnc tncVar) {
        qaf qafVar = new qaf((byte) 25);
        snc f = tncVar.f();
        b43 d = tncVar instanceof ii5 ? ((ii5) tncVar).d() : z33.b;
        f.getClass();
        d.getClass();
        return (az9) new xs9(f, qafVar, d).t(be9.a(az9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
