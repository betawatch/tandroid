// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nx9 implements plc {
    public final Application a;
    public final olc b;
    public final Bundle c;
    public final f56 d;
    public final oo e;

    public nx9(Application application, mx9 mx9Var, Bundle bundle) {
        olc olcVar;
        this.e = mx9Var.g();
        this.d = mx9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            olcVar = olc.H;
            if (olcVar == null) {
                olcVar = new olc(application);
                olc.H = olcVar;
            }
        } else {
            olcVar = new olc(null);
        }
        this.b = olcVar;
    }

    @Override // plc
    public final mlc f(Class cls, o23 o23Var) {
        AutoCloseable autoCloseable;
        Application application;
        o23Var.getClass();
        String str = (String) o23Var.b(o8f.e);
        if (str == null) {
            llb.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (o23Var.b(amd.a) != null && o23Var.b(amd.b) != null) {
            Application application2 = (Application) o23Var.b(olc.I);
            boolean isAssignableFrom = il.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? ox9.a(cls, ox9.b) : ox9.a(cls, ox9.a);
            return a == null ? this.b.f(cls, o23Var) : (!isAssignableFrom || application2 == null) ? ox9.b(cls, a, amd.a(o23Var)) : ox9.b(cls, a, application2, amd.a(o23Var));
        }
        if (this.d == null) {
            llb.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        f56 f56Var = this.d;
        if (f56Var == null) {
            fhc.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = il.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? ox9.a(cls, ox9.b) : ox9.a(cls, ox9.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.g(cls);
            }
            sh5 sh5Var = sh5.F;
            if (sh5Var == null) {
                sh5Var = new sh5((byte) 29);
                sh5.F = sh5Var;
            }
            return sh5Var.g(cls);
        }
        oo ooVar = this.e;
        ooVar.getClass();
        Bundle bundle = this.c;
        Bundle c = ooVar.c(str);
        Class[] clsArr = fx9.f;
        fx9 a3 = z2f.a(c, bundle);
        gx9 gx9Var = new gx9(str, a3);
        gx9Var.a(ooVar, f56Var);
        e56 e56Var = ((p56) f56Var).b;
        if (e56Var == e56.b || e56Var.compareTo(e56.d) >= 0) {
            ooVar.g();
        } else {
            f56Var.a(new nc3(f56Var, ooVar, b));
        }
        mlc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? ox9.b(cls, a2, a3) : ox9.b(cls, a2, application, a3);
        b2.getClass();
        nlc nlcVar = b2.a;
        if (nlcVar.d) {
            nlc.a(gx9Var);
            return b2;
        }
        synchronized (nlcVar.a) {
            autoCloseable = (AutoCloseable) nlcVar.b.put("androidx.lifecycle.savedstate.vm.tag", gx9Var);
        }
        nlc.a(autoCloseable);
        return b2;
    }

    @Override // plc
    public final /* synthetic */ mlc j(ti2 ti2Var, o23 o23Var) {
        return irb.a(this, ti2Var, o23Var);
    }
}
