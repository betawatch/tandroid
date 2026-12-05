// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class n0a implements hpc {
    public final Application a;
    public final gpc b;
    public final Bundle c;
    public final h76 d;
    public final bp e;

    public n0a(Application application, m0a m0aVar, Bundle bundle) {
        gpc gpcVar;
        this.e = m0aVar.g();
        this.d = m0aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            gpcVar = gpc.H;
            if (gpcVar == null) {
                gpcVar = new gpc(application);
                gpc.H = gpcVar;
            }
        } else {
            gpcVar = new gpc(null);
        }
        this.b = gpcVar;
    }

    @Override // hpc
    public final epc c(Class cls, b43 b43Var) {
        AutoCloseable autoCloseable;
        Application application;
        b43Var.getClass();
        String str = (String) b43Var.b(fcf.e);
        if (str == null) {
            xob.c("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (b43Var.b(upd.a) != null && b43Var.b(upd.b) != null) {
            Application application2 = (Application) b43Var.b(gpc.I);
            boolean isAssignableFrom = ql.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? o0a.a(cls, o0a.b) : o0a.a(cls, o0a.a);
            return a == null ? this.b.c(cls, b43Var) : (!isAssignableFrom || application2 == null) ? o0a.b(cls, a, upd.a(b43Var)) : o0a.b(cls, a, application2, upd.a(b43Var));
        }
        if (this.d == null) {
            xob.c("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        h76 h76Var = this.d;
        if (h76Var == null) {
            ucc.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = ql.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? o0a.a(cls, o0a.b) : o0a.a(cls, o0a.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.j(cls);
            }
            tj5 tj5Var = tj5.F;
            if (tj5Var == null) {
                tj5Var = new tj5((byte) 29);
                tj5.F = tj5Var;
            }
            return tj5Var.j(cls);
        }
        bp bpVar = this.e;
        bpVar.getClass();
        Bundle bundle = this.c;
        Bundle c = bpVar.c(str);
        Class[] clsArr = f0a.f;
        f0a a3 = v6f.a(c, bundle);
        g0a g0aVar = new g0a(str, a3);
        g0aVar.a(bpVar, h76Var);
        g76 g76Var = ((r76) h76Var).b;
        if (g76Var == g76.b || g76Var.compareTo(g76.d) >= 0) {
            bpVar.g();
        } else {
            h76Var.a(new ae3(h76Var, bpVar, b));
        }
        epc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? o0a.b(cls, a2, a3) : o0a.b(cls, a2, application, a3);
        b2.getClass();
        fpc fpcVar = b2.a;
        if (fpcVar.d) {
            fpc.a(g0aVar);
            return b2;
        }
        synchronized (fpcVar.a) {
            autoCloseable = (AutoCloseable) fpcVar.b.put("androidx.lifecycle.savedstate.vm.tag", g0aVar);
        }
        fpc.a(autoCloseable);
        return b2;
    }

    @Override // hpc
    public final /* synthetic */ epc f(zj2 zj2Var, b43 b43Var) {
        return wub.a(this, zj2Var, b43Var);
    }
}
