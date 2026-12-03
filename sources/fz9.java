// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fz9 implements rnc {
    public final Application a;
    public final qnc b;
    public final Bundle c;
    public final w66 d;
    public final ap e;

    public fz9(Application application, ez9 ez9Var, Bundle bundle) {
        qnc qncVar;
        this.e = ez9Var.g();
        this.d = ez9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            qncVar = qnc.H;
            if (qncVar == null) {
                qncVar = new qnc(application);
                qnc.H = qncVar;
            }
        } else {
            qncVar = new qnc(null);
        }
        this.b = qncVar;
    }

    @Override // rnc
    public final onc c(Class cls, b43 b43Var) {
        AutoCloseable autoCloseable;
        Application application;
        b43Var.getClass();
        String str = (String) b43Var.b(qaf.e);
        if (str == null) {
            jnb.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (b43Var.b(eod.a) != null && b43Var.b(eod.b) != null) {
            Application application2 = (Application) b43Var.b(qnc.I);
            boolean isAssignableFrom = pl.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? gz9.a(cls, gz9.b) : gz9.a(cls, gz9.a);
            return a == null ? this.b.c(cls, b43Var) : (!isAssignableFrom || application2 == null) ? gz9.b(cls, a, eod.a(b43Var)) : gz9.b(cls, a, application2, eod.a(b43Var));
        }
        if (this.d == null) {
            jnb.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        w66 w66Var = this.d;
        if (w66Var == null) {
            qkc.e("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = pl.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? gz9.a(cls, gz9.b) : gz9.a(cls, gz9.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.j(cls);
            }
            jj5 jj5Var = jj5.F;
            if (jj5Var == null) {
                jj5Var = new jj5((byte) 29);
                jj5.F = jj5Var;
            }
            return jj5Var.j(cls);
        }
        ap apVar = this.e;
        apVar.getClass();
        Bundle bundle = this.c;
        Bundle c = apVar.c(str);
        Class[] clsArr = xy9.f;
        xy9 a3 = c5f.a(c, bundle);
        yy9 yy9Var = new yy9(str, a3);
        yy9Var.a(apVar, w66Var);
        v66 v66Var = ((g76) w66Var).b;
        if (v66Var == v66.b || v66Var.compareTo(v66.d) >= 0) {
            apVar.g();
        } else {
            w66Var.a(new ae3(w66Var, apVar, b));
        }
        onc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? gz9.b(cls, a2, a3) : gz9.b(cls, a2, application, a3);
        b2.getClass();
        pnc pncVar = b2.a;
        if (pncVar.d) {
            pnc.a(yy9Var);
            return b2;
        }
        synchronized (pncVar.a) {
            autoCloseable = (AutoCloseable) pncVar.b.put("androidx.lifecycle.savedstate.vm.tag", yy9Var);
        }
        pnc.a(autoCloseable);
        return b2;
    }

    @Override // rnc
    public final /* synthetic */ onc f(zj2 zj2Var, b43 b43Var) {
        return ttb.a(this, zj2Var, b43Var);
    }
}
