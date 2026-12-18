// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class laa implements k2d {
    public final Application a;
    public final j2d b;
    public final Bundle c;
    public final we6 d;
    public final pp e;

    public laa(Application application, kaa kaaVar, Bundle bundle) {
        j2d j2dVar;
        this.e = kaaVar.g();
        this.d = kaaVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            j2dVar = j2d.d;
            if (j2dVar == null) {
                j2dVar = new j2d(application);
                j2d.d = j2dVar;
            }
        } else {
            j2dVar = new j2d(null);
        }
        this.b = j2dVar;
    }

    @Override // k2d
    public final h2d n(Class cls, b63 b63Var) {
        AutoCloseable autoCloseable;
        Application application;
        b63Var.getClass();
        String str = (String) b63Var.b(pvf.e);
        if (str == null) {
            wzb.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        byte b2 = 0;
        if (b63Var.b(a3e.a) != null && b63Var.b(a3e.b) != null) {
            Application application2 = (Application) b63Var.b(j2d.e);
            boolean isAssignableFrom = dm.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? maa.a(cls, maa.b) : maa.a(cls, maa.a);
            return a == null ? this.b.n(cls, b63Var) : (!isAssignableFrom || application2 == null) ? maa.b(cls, a, a3e.a(b63Var)) : maa.b(cls, a, application2, a3e.a(b63Var));
        }
        if (this.d == null) {
            wzb.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        we6 we6Var = this.d;
        if (we6Var == null) {
            nhc.i("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = dm.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? maa.a(cls, maa.b) : maa.a(cls, maa.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.a(cls);
            }
            l2d l2dVar = l2d.b;
            if (l2dVar == null) {
                l2dVar = new l2d(b2);
                l2d.b = l2dVar;
            }
            return l2dVar.a(cls);
        }
        pp ppVar = this.e;
        ppVar.getClass();
        Bundle bundle = this.c;
        Bundle c = ppVar.c(str);
        Class[] clsArr = daa.f;
        daa a3 = lkf.a(c, bundle);
        eaa eaaVar = new eaa(str, a3);
        eaaVar.a(ppVar, we6Var);
        ve6 ve6Var = ((gf6) we6Var).b;
        if (ve6Var == ve6.b || ve6Var.compareTo(ve6.d) >= 0) {
            ppVar.g();
        } else {
            we6Var.a(new rg3(we6Var, ppVar, b));
        }
        h2d b3 = (!isAssignableFrom2 || (application = this.a) == null) ? maa.b(cls, a2, a3) : maa.b(cls, a2, application, a3);
        b3.getClass();
        i2d i2dVar = b3.a;
        if (i2dVar.d) {
            i2d.a(eaaVar);
            return b3;
        }
        synchronized (i2dVar.a) {
            autoCloseable = (AutoCloseable) i2dVar.b.put("androidx.lifecycle.savedstate.vm.tag", eaaVar);
        }
        i2d.a(autoCloseable);
        return b3;
    }

    @Override // k2d
    public final /* synthetic */ h2d q(xl2 xl2Var, b63 b63Var) {
        return cyb.a(this, xl2Var, b63Var);
    }
}
