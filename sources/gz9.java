// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class gz9 implements snc {
    public final Application a;
    public final rnc b;
    public final Bundle c;
    public final x66 d;
    public final ap e;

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
    public final pnc c(Class cls, b43 b43Var) {
        AutoCloseable autoCloseable;
        Application application;
        b43Var.getClass();
        String str = (String) b43Var.b(raf.e);
        if (str == null) {
            knb.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (b43Var.b(fod.a) != null && b43Var.b(fod.b) != null) {
            Application application2 = (Application) b43Var.b(rnc.I);
            boolean isAssignableFrom = pl.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? hz9.a(cls, hz9.b) : hz9.a(cls, hz9.a);
            return a == null ? this.b.c(cls, b43Var) : (!isAssignableFrom || application2 == null) ? hz9.b(cls, a, fod.a(b43Var)) : hz9.b(cls, a, application2, fod.a(b43Var));
        }
        if (this.d == null) {
            knb.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        x66 x66Var = this.d;
        if (x66Var == null) {
            rkc.e("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = pl.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? hz9.a(cls, hz9.b) : hz9.a(cls, hz9.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.j(cls);
            }
            kj5 kj5Var = kj5.F;
            if (kj5Var == null) {
                kj5Var = new kj5((byte) 29);
                kj5.F = kj5Var;
            }
            return kj5Var.j(cls);
        }
        ap apVar = this.e;
        apVar.getClass();
        Bundle bundle = this.c;
        Bundle c = apVar.c(str);
        Class[] clsArr = yy9.f;
        yy9 a3 = d5f.a(c, bundle);
        zy9 zy9Var = new zy9(str, a3);
        zy9Var.a(apVar, x66Var);
        w66 w66Var = ((h76) x66Var).b;
        if (w66Var == w66.b || w66Var.compareTo(w66.d) >= 0) {
            apVar.g();
        } else {
            x66Var.a(new ae3(x66Var, apVar, b));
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
    public final /* synthetic */ pnc f(zj2 zj2Var, b43 b43Var) {
        return utb.a(this, zj2Var, b43Var);
    }
}
