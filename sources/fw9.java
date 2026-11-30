// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fw9 implements hkc {
    public final Application a;
    public final gkc b;
    public final Bundle c;
    public final c46 d;
    public final oo e;

    public fw9(Application application, ew9 ew9Var, Bundle bundle) {
        gkc gkcVar;
        this.e = ew9Var.g();
        this.d = ew9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            gkcVar = gkc.H;
            if (gkcVar == null) {
                gkcVar = new gkc(application);
                gkc.H = gkcVar;
            }
        } else {
            gkcVar = new gkc(null);
        }
        this.b = gkcVar;
    }

    @Override // hkc
    public final ekc g(Class cls, n23 n23Var) {
        AutoCloseable autoCloseable;
        Application application;
        n23Var.getClass();
        String str = (String) n23Var.b(w6f.e);
        if (str == null) {
            wtb.i("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (n23Var.b(ckd.a) != null && n23Var.b(ckd.b) != null) {
            Application application2 = (Application) n23Var.b(gkc.I);
            boolean isAssignableFrom = hl.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? gw9.a(cls, gw9.b) : gw9.a(cls, gw9.a);
            return a == null ? this.b.g(cls, n23Var) : (!isAssignableFrom || application2 == null) ? gw9.b(cls, a, ckd.a(n23Var)) : gw9.b(cls, a, application2, ckd.a(n23Var));
        }
        if (this.d == null) {
            wtb.i("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        c46 c46Var = this.d;
        if (c46Var == null) {
            n1d.c("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = hl.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? gw9.a(cls, gw9.b) : gw9.a(cls, gw9.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.f(cls);
            }
            og5 og5Var = og5.F;
            if (og5Var == null) {
                og5Var = new og5((byte) 29);
                og5.F = og5Var;
            }
            return og5Var.f(cls);
        }
        oo ooVar = this.e;
        ooVar.getClass();
        Bundle bundle = this.c;
        Bundle c = ooVar.c(str);
        Class[] clsArr = xv9.f;
        xv9 a3 = f1f.a(c, bundle);
        yv9 yv9Var = new yv9(str, a3);
        yv9Var.a(ooVar, c46Var);
        b46 b46Var = ((m46) c46Var).b;
        if (b46Var == b46.b || b46Var.compareTo(b46.d) >= 0) {
            ooVar.g();
        } else {
            c46Var.a(new kc3(c46Var, ooVar, b));
        }
        ekc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? gw9.b(cls, a2, a3) : gw9.b(cls, a2, application, a3);
        b2.getClass();
        fkc fkcVar = b2.a;
        if (fkcVar.d) {
            fkc.a(yv9Var);
            return b2;
        }
        synchronized (fkcVar.a) {
            autoCloseable = (AutoCloseable) fkcVar.b.put("androidx.lifecycle.savedstate.vm.tag", yv9Var);
        }
        fkc.a(autoCloseable);
        return b2;
    }

    @Override // hkc
    public final /* synthetic */ ekc j(si2 si2Var, n23 n23Var) {
        return mqb.a(this, si2Var, n23Var);
    }
}
