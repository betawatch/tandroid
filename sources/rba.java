// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rba implements aoe {
    public final Application a;
    public final zne b;
    public final Bundle c;
    public final xf6 d;
    public final nq e;

    public rba(Application application, qba qbaVar, Bundle bundle) {
        zne zneVar;
        this.e = qbaVar.g();
        this.d = qbaVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            zneVar = zne.d;
            if (zneVar == null) {
                zneVar = new zne(application);
                zne.d = zneVar;
            }
        } else {
            zneVar = new zne(null);
        }
        this.b = zneVar;
    }

    @Override // aoe
    public final xne o(Class cls, x63 x63Var) {
        AutoCloseable autoCloseable;
        Application application;
        x63Var.getClass();
        String str = (String) x63Var.b(ihh.e);
        if (str == null) {
            dld.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        byte b2 = 0;
        if (x63Var.b(xof.a) != null && x63Var.b(xof.b) != null) {
            Application application2 = (Application) x63Var.b(zne.e);
            boolean isAssignableFrom = bn.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? sba.a(cls, sba.b) : sba.a(cls, sba.a);
            return a == null ? this.b.o(cls, x63Var) : (!isAssignableFrom || application2 == null) ? sba.b(cls, a, xof.a(x63Var)) : sba.b(cls, a, application2, xof.a(x63Var));
        }
        if (this.d == null) {
            dld.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        xf6 xf6Var = this.d;
        if (xf6Var == null) {
            y5f.c("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = bn.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? sba.a(cls, sba.b) : sba.a(cls, sba.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.a(cls);
            }
            boe boeVar = boe.b;
            if (boeVar == null) {
                boeVar = new boe(b2);
                boe.b = boeVar;
            }
            return boeVar.a(cls);
        }
        nq nqVar = this.e;
        nqVar.getClass();
        Bundle bundle = this.c;
        Bundle c = nqVar.c(str);
        Class[] clsArr = jba.f;
        jba a3 = j6h.a(c, bundle);
        kba kbaVar = new kba(str, a3);
        kbaVar.a(nqVar, xf6Var);
        wf6 wf6Var = ((hg6) xf6Var).b;
        if (wf6Var == wf6.b || wf6Var.compareTo(wf6.d) >= 0) {
            nqVar.g();
        } else {
            xf6Var.a(new nh3(xf6Var, nqVar, b));
        }
        xne b3 = (!isAssignableFrom2 || (application = this.a) == null) ? sba.b(cls, a2, a3) : sba.b(cls, a2, application, a3);
        b3.getClass();
        yne yneVar = b3.a;
        if (yneVar.d) {
            yne.a(kbaVar);
            return b3;
        }
        synchronized (yneVar.a) {
            autoCloseable = (AutoCloseable) yneVar.b.put("androidx.lifecycle.savedstate.vm.tag", kbaVar);
        }
        yne.a(autoCloseable);
        return b3;
    }

    @Override // aoe
    public final /* synthetic */ xne s(sm2 sm2Var, x63 x63Var) {
        return ayb.a(this, sm2Var, x63Var);
    }
}
