// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class fod {
    public static final xk7 a = new xk7((byte) 25);
    public static final lhe b = new lhe();
    public static final kj5 c = new kj5(25);

    public static final yy9 a(b43 b43Var) {
        b43Var.getClass();
        fz9 fz9Var = (fz9) b43Var.b(a);
        if (fz9Var == null) {
            of6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        unc uncVar = (unc) b43Var.b(b);
        if (uncVar == null) {
            of6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) b43Var.b(c);
        String str = (String) b43Var.b(raf.e);
        if (str == null) {
            of6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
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
        yy9 a2 = d5f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(fz9 fz9Var) {
        w66 w66Var = fz9Var.m().b;
        if (w66Var != w66.b && w66Var != w66.c) {
            of6.i("Failed requirement.");
        } else if (fz9Var.g().d() == null) {
            az9 az9Var = new az9(fz9Var.g(), (unc) fz9Var);
            fz9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", az9Var);
            fz9Var.m().a(new ib9(az9Var, (byte) 2));
        }
    }

    public static final bz9 c(unc uncVar) {
        raf rafVar = new raf((byte) 25);
        tnc f = uncVar.f();
        b43 d = uncVar instanceof ji5 ? ((ji5) uncVar).d() : z33.b;
        f.getClass();
        d.getClass();
        return (bz9) new ys9(f, rafVar, d).t(ce9.a(bz9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
