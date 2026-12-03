// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class eod {
    public static final xk7 a = new xk7((byte) 25);
    public static final khe b = new khe();
    public static final lj5 c = new lj5(25);

    public static final yy9 a(c43 c43Var) {
        c43Var.getClass();
        fz9 fz9Var = (fz9) c43Var.b(a);
        if (fz9Var == null) {
            pf6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        unc uncVar = (unc) c43Var.b(b);
        if (uncVar == null) {
            pf6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) c43Var.b(c);
        String str = (String) c43Var.b(qaf.e);
        if (str == null) {
            pf6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        ez9 d = fz9Var.g().d();
        az9 az9Var = d instanceof az9 ? (az9) d : null;
        if (az9Var == null) {
            knb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(uncVar).b;
        yy9 yy9Var = (yy9) linkedHashMap.get(str);
        if (yy9Var != null) {
            return yy9Var;
        }
        Class[] clsArr = yy9.f;
        az9Var.a();
        Bundle bundle2 = az9Var.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = az9Var.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = az9Var.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            az9Var.c = null;
        }
        yy9 a2 = c5f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(fz9 fz9Var) {
        x66 x66Var = fz9Var.m().b;
        if (x66Var != x66.b && x66Var != x66.c) {
            pf6.i("Failed requirement.");
        } else if (fz9Var.g().d() == null) {
            az9 az9Var = new az9(fz9Var.g(), (unc) fz9Var);
            fz9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", az9Var);
            fz9Var.m().a(new ib9(az9Var, (byte) 2));
        }
    }

    public static final bz9 c(unc uncVar) {
        qaf qafVar = new qaf((byte) 25);
        tnc f = uncVar.f();
        c43 d = uncVar instanceof ki5 ? ((ki5) uncVar).d() : a43.b;
        f.getClass();
        d.getClass();
        return (bz9) new ys9(f, qafVar, d).t(ce9.a(bz9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
