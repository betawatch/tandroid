// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class q4a implements kvc {
    public final Application a;
    public final jvc b;
    public final Bundle c;
    public final ea6 d;
    public final op e;

    public q4a(Application application, p4a p4aVar, Bundle bundle) {
        jvc jvcVar;
        this.e = p4aVar.g();
        this.d = p4aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            jvcVar = jvc.H;
            if (jvcVar == null) {
                jvcVar = new jvc(application);
                jvc.H = jvcVar;
            }
        } else {
            jvcVar = new jvc(null);
        }
        this.b = jvcVar;
    }

    @Override // kvc
    public final hvc f(Class cls, t43 t43Var) {
        AutoCloseable autoCloseable;
        Application application;
        t43Var.getClass();
        String str = (String) t43Var.b(kif.e);
        if (str == null) {
            cub.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (t43Var.b(yvd.a) != null && t43Var.b(yvd.b) != null) {
            Application application2 = (Application) t43Var.b(jvc.I);
            boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? r4a.a(cls, r4a.b) : r4a.a(cls, r4a.a);
            return a == null ? this.b.f(cls, t43Var) : (!isAssignableFrom || application2 == null) ? r4a.b(cls, a, yvd.a(t43Var)) : r4a.b(cls, a, application2, yvd.a(t43Var));
        }
        if (this.d == null) {
            cub.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        ea6 ea6Var = this.d;
        if (ea6Var == null) {
            gic.g("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = cm.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? r4a.a(cls, r4a.b) : r4a.a(cls, r4a.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.e(cls);
            }
            nm5 nm5Var = nm5.F;
            if (nm5Var == null) {
                nm5Var = new nm5((byte) 29);
                nm5.F = nm5Var;
            }
            return nm5Var.e(cls);
        }
        op opVar = this.e;
        opVar.getClass();
        Bundle bundle = this.c;
        Bundle c = opVar.c(str);
        Class[] clsArr = i4a.f;
        i4a a3 = zcf.a(c, bundle);
        j4a j4aVar = new j4a(str, a3);
        j4aVar.a(opVar, ea6Var);
        da6 da6Var = ((oa6) ea6Var).b;
        if (da6Var == da6.b || da6Var.compareTo(da6.d) >= 0) {
            opVar.g();
        } else {
            ea6Var.a(new se3(ea6Var, opVar, b));
        }
        hvc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? r4a.b(cls, a2, a3) : r4a.b(cls, a2, application, a3);
        b2.getClass();
        ivc ivcVar = b2.a;
        if (ivcVar.d) {
            ivc.a(j4aVar);
            return b2;
        }
        synchronized (ivcVar.a) {
            autoCloseable = (AutoCloseable) ivcVar.b.put("androidx.lifecycle.savedstate.vm.tag", j4aVar);
        }
        ivc.a(autoCloseable);
        return b2;
    }

    @Override // kvc
    public final /* synthetic */ hvc g(uk2 uk2Var, t43 t43Var) {
        return m0c.a(this, uk2Var, t43Var);
    }
}
