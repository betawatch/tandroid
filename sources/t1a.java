// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class t1a implements iqc {
    public final Application a;
    public final hqc b;
    public final Bundle c;
    public final t86 d;
    public final np e;

    public t1a(Application application, s1a s1aVar, Bundle bundle) {
        hqc hqcVar;
        this.e = s1aVar.g();
        this.d = s1aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            hqcVar = hqc.H;
            if (hqcVar == null) {
                hqcVar = new hqc(application);
                hqc.H = hqcVar;
            }
        } else {
            hqcVar = new hqc(null);
        }
        this.b = hqcVar;
    }

    @Override // iqc
    public final fqc e(Class cls, m43 m43Var) {
        AutoCloseable autoCloseable;
        Application application;
        m43Var.getClass();
        String str = (String) m43Var.b(edf.e);
        if (str == null) {
            bqb.d("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (m43Var.b(rqd.a) != null && m43Var.b(rqd.b) != null) {
            Application application2 = (Application) m43Var.b(hqc.I);
            boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? u1a.a(cls, u1a.b) : u1a.a(cls, u1a.a);
            return a == null ? this.b.e(cls, m43Var) : (!isAssignableFrom || application2 == null) ? u1a.b(cls, a, rqd.a(m43Var)) : u1a.b(cls, a, application2, rqd.a(m43Var));
        }
        if (this.d == null) {
            bqb.d("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        t86 t86Var = this.d;
        if (t86Var == null) {
            ffc.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = cm.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? u1a.a(cls, u1a.b) : u1a.a(cls, u1a.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.h(cls);
            }
            dl5 dl5Var = dl5.F;
            if (dl5Var == null) {
                dl5Var = new dl5((byte) 29);
                dl5.F = dl5Var;
            }
            return dl5Var.h(cls);
        }
        np npVar = this.e;
        npVar.getClass();
        Bundle bundle = this.c;
        Bundle c = npVar.c(str);
        Class[] clsArr = l1a.f;
        l1a a3 = v7f.a(c, bundle);
        m1a m1aVar = new m1a(str, a3);
        m1aVar.a(npVar, t86Var);
        s86 s86Var = ((d96) t86Var).b;
        if (s86Var == s86.b || s86Var.compareTo(s86.d) >= 0) {
            npVar.g();
        } else {
            t86Var.a(new le3(t86Var, npVar, b));
        }
        fqc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? u1a.b(cls, a2, a3) : u1a.b(cls, a2, application, a3);
        b2.getClass();
        gqc gqcVar = b2.a;
        if (gqcVar.d) {
            gqc.a(m1aVar);
            return b2;
        }
        synchronized (gqcVar.a) {
            autoCloseable = (AutoCloseable) gqcVar.b.put("androidx.lifecycle.savedstate.vm.tag", m1aVar);
        }
        gqc.a(autoCloseable);
        return b2;
    }

    @Override // iqc
    public final /* synthetic */ fqc i(ik2 ik2Var, m43 m43Var) {
        return kwb.a(this, ik2Var, m43Var);
    }
}
