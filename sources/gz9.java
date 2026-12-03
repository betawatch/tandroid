// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class gz9 implements snc {
    public final Application a;
    public final rnc b;
    public final Bundle c;
    public final y66 d;
    public final bp e;

    public gz9(Application application, fz9 fz9Var, Bundle bundle) {
        rnc rncVar;
        this.e = fz9Var.g();
        this.d = fz9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            rncVar = rnc.H;
            if (rncVar == null) {
                rncVar = new rnc(application);
                rnc.H = rncVar;
            }
        } else {
            rncVar = new rnc(null);
        }
        this.b = rncVar;
    }

    @Override // snc
    public final pnc c(Class cls, c43 c43Var) {
        AutoCloseable autoCloseable;
        Application application;
        c43Var.getClass();
        String str = (String) c43Var.b(qaf.e);
        if (str == null) {
            knb.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (c43Var.b(eod.a) != null && c43Var.b(eod.b) != null) {
            Application application2 = (Application) c43Var.b(rnc.I);
            boolean isAssignableFrom = ql.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? hz9.a(cls, hz9.b) : hz9.a(cls, hz9.a);
            return a == null ? this.b.c(cls, c43Var) : (!isAssignableFrom || application2 == null) ? hz9.b(cls, a, eod.a(c43Var)) : hz9.b(cls, a, application2, eod.a(c43Var));
        }
        if (this.d == null) {
            knb.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        y66 y66Var = this.d;
        if (y66Var == null) {
            rkc.e("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = ql.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? hz9.a(cls, hz9.b) : hz9.a(cls, hz9.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.j(cls);
            }
            lj5 lj5Var = lj5.F;
            if (lj5Var == null) {
                lj5Var = new lj5((byte) 29);
                lj5.F = lj5Var;
            }
            return lj5Var.j(cls);
        }
        bp bpVar = this.e;
        bpVar.getClass();
        Bundle bundle = this.c;
        Bundle c = bpVar.c(str);
        Class[] clsArr = yy9.f;
        yy9 a3 = c5f.a(c, bundle);
        zy9 zy9Var = new zy9(str, a3);
        zy9Var.a(bpVar, y66Var);
        x66 x66Var = ((i76) y66Var).b;
        if (x66Var == x66.b || x66Var.compareTo(x66.d) >= 0) {
            bpVar.g();
        } else {
            y66Var.a(new be3(y66Var, bpVar, b));
        }
        pnc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? hz9.b(cls, a2, a3) : hz9.b(cls, a2, application, a3);
        b2.getClass();
        qnc qncVar = b2.a;
        if (qncVar.d) {
            qnc.a(zy9Var);
            return b2;
        }
        synchronized (qncVar.a) {
            autoCloseable = (AutoCloseable) qncVar.b.put("androidx.lifecycle.savedstate.vm.tag", zy9Var);
        }
        qnc.a(autoCloseable);
        return b2;
    }

    @Override // snc
    public final /* synthetic */ pnc f(ak2 ak2Var, c43 c43Var) {
        return zzb.a(this, ak2Var, c43Var);
    }
}
