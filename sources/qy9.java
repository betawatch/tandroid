// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class qy9 implements xmc {
    public final Application a;
    public final wmc b;
    public final Bundle c;
    public final c66 d;
    public final no e;

    public qy9(Application application, py9 py9Var, Bundle bundle) {
        wmc wmcVar;
        this.e = py9Var.g();
        this.d = py9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            wmcVar = wmc.H;
            if (wmcVar == null) {
                wmcVar = new wmc(application);
                wmc.H = wmcVar;
            }
        } else {
            wmcVar = new wmc(null);
        }
        this.b = wmcVar;
    }

    @Override // xmc
    public final umc c(Class cls, i33 i33Var) {
        AutoCloseable autoCloseable;
        Application application;
        i33Var.getClass();
        String str = (String) i33Var.b(r9f.e);
        if (str == null) {
            rmb.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (i33Var.b(fnd.a) != null && i33Var.b(fnd.b) != null) {
            Application application2 = (Application) i33Var.b(wmc.I);
            boolean isAssignableFrom = hl.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? ry9.a(cls, ry9.b) : ry9.a(cls, ry9.a);
            return a == null ? this.b.c(cls, i33Var) : (!isAssignableFrom || application2 == null) ? ry9.b(cls, a, fnd.a(i33Var)) : ry9.b(cls, a, application2, fnd.a(i33Var));
        }
        if (this.d == null) {
            rmb.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        c66 c66Var = this.d;
        if (c66Var == null) {
            nic.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = hl.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? ry9.a(cls, ry9.b) : ry9.a(cls, ry9.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.i(cls);
            }
            pi5 pi5Var = pi5.F;
            if (pi5Var == null) {
                pi5Var = new pi5((byte) 29);
                pi5.F = pi5Var;
            }
            return pi5Var.i(cls);
        }
        no noVar = this.e;
        noVar.getClass();
        Bundle bundle = this.c;
        Bundle c = noVar.c(str);
        Class[] clsArr = iy9.f;
        iy9 a3 = f4f.a(c, bundle);
        jy9 jy9Var = new jy9(str, a3);
        jy9Var.a(noVar, c66Var);
        b66 b66Var = ((m66) c66Var).b;
        if (b66Var == b66.b || b66Var.compareTo(b66.d) >= 0) {
            noVar.g();
        } else {
            c66Var.a(new hd3(c66Var, noVar, b));
        }
        umc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? ry9.b(cls, a2, a3) : ry9.b(cls, a2, application, a3);
        b2.getClass();
        vmc vmcVar = b2.a;
        if (vmcVar.d) {
            vmc.a(jy9Var);
            return b2;
        }
        synchronized (vmcVar.a) {
            autoCloseable = (AutoCloseable) vmcVar.b.put("androidx.lifecycle.savedstate.vm.tag", jy9Var);
        }
        vmc.a(autoCloseable);
        return b2;
    }

    @Override // xmc
    public final /* synthetic */ umc j(mj2 mj2Var, i33 i33Var) {
        return psb.a(this, mj2Var, i33Var);
    }
}
