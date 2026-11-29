// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pw9 implements tkc {
    public final Application a;
    public final skc b;
    public final Bundle c;
    public final x46 d;
    public final op e;

    public pw9(Application application, ow9 ow9Var, Bundle bundle) {
        skc skcVar;
        this.e = ow9Var.g();
        this.d = ow9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            skcVar = skc.H;
            if (skcVar == null) {
                skcVar = new skc(application);
                skc.H = skcVar;
            }
        } else {
            skcVar = new skc(null);
        }
        this.b = skcVar;
    }

    @Override // tkc
    public final qkc f(Class cls, k33 k33Var) {
        AutoCloseable autoCloseable;
        Application application;
        k33Var.getClass();
        String str = (String) k33Var.b(i7f.e);
        if (str == null) {
            okb.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (k33Var.b(tkd.a) != null && k33Var.b(tkd.b) != null) {
            Application application2 = (Application) k33Var.b(skc.I);
            boolean isAssignableFrom = im.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? qw9.a(cls, qw9.b) : qw9.a(cls, qw9.a);
            return a == null ? this.b.f(cls, k33Var) : (!isAssignableFrom || application2 == null) ? qw9.b(cls, a, tkd.a(k33Var)) : qw9.b(cls, a, application2, tkd.a(k33Var));
        }
        if (this.d == null) {
            okb.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        x46 x46Var = this.d;
        if (x46Var == null) {
            xjc.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = im.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? qw9.a(cls, qw9.b) : qw9.a(cls, qw9.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.j(cls);
            }
            jh5 jh5Var = jh5.F;
            if (jh5Var == null) {
                jh5Var = new jh5((byte) 29);
                jh5.F = jh5Var;
            }
            return jh5Var.j(cls);
        }
        op opVar = this.e;
        opVar.getClass();
        Bundle bundle = this.c;
        Bundle c = opVar.c(str);
        Class[] clsArr = hw9.f;
        hw9 a3 = r1f.a(c, bundle);
        iw9 iw9Var = new iw9(str, a3);
        iw9Var.a(opVar, x46Var);
        w46 w46Var = ((h56) x46Var).b;
        if (w46Var == w46.b || w46Var.compareTo(w46.d) >= 0) {
            opVar.g();
        } else {
            x46Var.a(new jd3(x46Var, opVar, b));
        }
        qkc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? qw9.b(cls, a2, a3) : qw9.b(cls, a2, application, a3);
        b2.getClass();
        rkc rkcVar = b2.a;
        if (rkcVar.d) {
            rkc.a(iw9Var);
            return b2;
        }
        synchronized (rkcVar.a) {
            autoCloseable = (AutoCloseable) rkcVar.b.put("androidx.lifecycle.savedstate.vm.tag", iw9Var);
        }
        rkc.a(autoCloseable);
        return b2;
    }

    @Override // tkc
    public final /* synthetic */ qkc g(rj2 rj2Var, k33 k33Var) {
        return yqb.a(this, rj2Var, k33Var);
    }
}
