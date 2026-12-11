// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class k1a implements ypc {
    public final Application a;
    public final xpc b;
    public final Bundle c;
    public final r86 d;
    public final np e;

    public k1a(Application application, j1a j1aVar, Bundle bundle) {
        xpc xpcVar;
        this.e = j1aVar.g();
        this.d = j1aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            xpcVar = xpc.H;
            if (xpcVar == null) {
                xpcVar = new xpc(application);
                xpc.H = xpcVar;
            }
        } else {
            xpcVar = new xpc(null);
        }
        this.b = xpcVar;
    }

    @Override // ypc
    public final vpc e(Class cls, k43 k43Var) {
        AutoCloseable autoCloseable;
        Application application;
        k43Var.getClass();
        String str = (String) k43Var.b(wcf.e);
        if (str == null) {
            xpb.d("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (k43Var.b(kqd.a) != null && k43Var.b(kqd.b) != null) {
            Application application2 = (Application) k43Var.b(xpc.I);
            boolean isAssignableFrom = bm.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? l1a.a(cls, l1a.b) : l1a.a(cls, l1a.a);
            return a == null ? this.b.e(cls, k43Var) : (!isAssignableFrom || application2 == null) ? l1a.b(cls, a, kqd.a(k43Var)) : l1a.b(cls, a, application2, kqd.a(k43Var));
        }
        if (this.d == null) {
            xpb.d("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        r86 r86Var = this.d;
        if (r86Var == null) {
            odc.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = bm.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? l1a.a(cls, l1a.b) : l1a.a(cls, l1a.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.h(cls);
            }
            cl5 cl5Var = cl5.F;
            if (cl5Var == null) {
                cl5Var = new cl5((byte) 29);
                cl5.F = cl5Var;
            }
            return cl5Var.h(cls);
        }
        np npVar = this.e;
        npVar.getClass();
        Bundle bundle = this.c;
        Bundle c = npVar.c(str);
        Class[] clsArr = c1a.f;
        c1a a3 = m7f.a(c, bundle);
        d1a d1aVar = new d1a(str, a3);
        d1aVar.a(npVar, r86Var);
        q86 q86Var = ((b96) r86Var).b;
        if (q86Var == q86.b || q86Var.compareTo(q86.d) >= 0) {
            npVar.g();
        } else {
            r86Var.a(new je3(r86Var, npVar, b));
        }
        vpc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? l1a.b(cls, a2, a3) : l1a.b(cls, a2, application, a3);
        b2.getClass();
        wpc wpcVar = b2.a;
        if (wpcVar.d) {
            wpc.a(d1aVar);
            return b2;
        }
        synchronized (wpcVar.a) {
            autoCloseable = (AutoCloseable) wpcVar.b.put("androidx.lifecycle.savedstate.vm.tag", d1aVar);
        }
        wpc.a(autoCloseable);
        return b2;
    }

    @Override // ypc
    public final /* synthetic */ vpc i(ik2 ik2Var, k43 k43Var) {
        return gwb.a(this, ik2Var, k43Var);
    }
}
