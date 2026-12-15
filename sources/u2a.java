// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class u2a implements bsc {
    public final Application a;
    public final asc b;
    public final Bundle c;
    public final q96 d;
    public final op e;

    public u2a(Application application, t2a t2aVar, Bundle bundle) {
        asc ascVar;
        this.e = t2aVar.g();
        this.d = t2aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            ascVar = asc.H;
            if (ascVar == null) {
                ascVar = new asc(application);
                asc.H = ascVar;
            }
        } else {
            ascVar = new asc(null);
        }
        this.b = ascVar;
    }

    @Override // bsc
    public final yrc e(Class cls, x43 x43Var) {
        AutoCloseable autoCloseable;
        Application application;
        x43Var.getClass();
        String str = (String) x43Var.b(aff.e);
        if (str == null) {
            trb.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (x43Var.b(osd.a) != null && x43Var.b(osd.b) != null) {
            Application application2 = (Application) x43Var.b(asc.I);
            boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? v2a.a(cls, v2a.b) : v2a.a(cls, v2a.a);
            return a == null ? this.b.e(cls, x43Var) : (!isAssignableFrom || application2 == null) ? v2a.b(cls, a, osd.a(x43Var)) : v2a.b(cls, a, application2, osd.a(x43Var));
        }
        if (this.d == null) {
            trb.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        q96 q96Var = this.d;
        if (q96Var == null) {
            pfc.g("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = cm.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? v2a.a(cls, v2a.b) : v2a.a(cls, v2a.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.g(cls);
            }
            am5 am5Var = am5.F;
            if (am5Var == null) {
                am5Var = new am5((byte) 29);
                am5.F = am5Var;
            }
            return am5Var.g(cls);
        }
        op opVar = this.e;
        opVar.getClass();
        Bundle bundle = this.c;
        Bundle c = opVar.c(str);
        Class[] clsArr = m2a.f;
        m2a a3 = s9f.a(c, bundle);
        n2a n2aVar = new n2a(str, a3);
        n2aVar.a(opVar, q96Var);
        p96 p96Var = ((aa6) q96Var).b;
        if (p96Var == p96.b || p96Var.compareTo(p96.d) >= 0) {
            opVar.g();
        } else {
            q96Var.a(new xe3(q96Var, opVar, b));
        }
        yrc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? v2a.b(cls, a2, a3) : v2a.b(cls, a2, application, a3);
        b2.getClass();
        zrc zrcVar = b2.a;
        if (zrcVar.d) {
            zrc.a(n2aVar);
            return b2;
        }
        synchronized (zrcVar.a) {
            autoCloseable = (AutoCloseable) zrcVar.b.put("androidx.lifecycle.savedstate.vm.tag", n2aVar);
        }
        zrc.a(autoCloseable);
        return b2;
    }

    @Override // bsc
    public final /* synthetic */ yrc f(uk2 uk2Var, x43 x43Var) {
        return l4c.a(this, uk2Var, x43Var);
    }
}
