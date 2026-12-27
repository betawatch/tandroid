// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class saa implements lme {
    public final Application a;
    public final kme b;
    public final Bundle c;
    public final vf6 d;
    public final nq e;

    public saa(Application application, raa raaVar, Bundle bundle) {
        kme kmeVar;
        this.e = raaVar.g();
        this.d = raaVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            kmeVar = kme.d;
            if (kmeVar == null) {
                kmeVar = new kme(application);
                kme.d = kmeVar;
            }
        } else {
            kmeVar = new kme(null);
        }
        this.b = kmeVar;
    }

    @Override // lme
    public final ime o(Class cls, w63 w63Var) {
        AutoCloseable autoCloseable;
        Application application;
        w63Var.getClass();
        String str = (String) w63Var.b(tfh.e);
        if (str == null) {
            ujd.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        byte b2 = 0;
        if (w63Var.b(jnf.a) != null && w63Var.b(jnf.b) != null) {
            Application application2 = (Application) w63Var.b(kme.e);
            boolean isAssignableFrom = bn.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? taa.a(cls, taa.b) : taa.a(cls, taa.a);
            return a == null ? this.b.o(cls, w63Var) : (!isAssignableFrom || application2 == null) ? taa.b(cls, a, jnf.a(w63Var)) : taa.b(cls, a, application2, jnf.a(w63Var));
        }
        if (this.d == null) {
            ujd.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        vf6 vf6Var = this.d;
        if (vf6Var == null) {
            j4f.c("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = bn.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? taa.a(cls, taa.b) : taa.a(cls, taa.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.a(cls);
            }
            mme mmeVar = mme.b;
            if (mmeVar == null) {
                mmeVar = new mme(b2);
                mme.b = mmeVar;
            }
            return mmeVar.a(cls);
        }
        nq nqVar = this.e;
        nqVar.getClass();
        Bundle bundle = this.c;
        Bundle c = nqVar.c(str);
        Class[] clsArr = kaa.f;
        kaa a3 = x4h.a(c, bundle);
        laa laaVar = new laa(str, a3);
        laaVar.a(nqVar, vf6Var);
        uf6 uf6Var = ((fg6) vf6Var).b;
        if (uf6Var == uf6.b || uf6Var.compareTo(uf6.d) >= 0) {
            nqVar.g();
        } else {
            vf6Var.a(new mh3(vf6Var, nqVar, b));
        }
        ime b3 = (!isAssignableFrom2 || (application = this.a) == null) ? taa.b(cls, a2, a3) : taa.b(cls, a2, application, a3);
        b3.getClass();
        jme jmeVar = b3.a;
        if (jmeVar.d) {
            jme.a(laaVar);
            return b3;
        }
        synchronized (jmeVar.a) {
            autoCloseable = (AutoCloseable) jmeVar.b.put("androidx.lifecycle.savedstate.vm.tag", laaVar);
        }
        jme.a(autoCloseable);
        return b3;
    }

    @Override // lme
    public final /* synthetic */ ime s(rm2 rm2Var, w63 w63Var) {
        return uwb.a(this, rm2Var, w63Var);
    }
}
