// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class q2a implements rrc {
    public final Application a;
    public final qrc b;
    public final Bundle c;
    public final n96 d;
    public final op e;

    public q2a(Application application, p2a p2aVar, Bundle bundle) {
        qrc qrcVar;
        this.e = p2aVar.g();
        this.d = p2aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            qrcVar = qrc.H;
            if (qrcVar == null) {
                qrcVar = new qrc(application);
                qrc.H = qrcVar;
            }
        } else {
            qrcVar = new qrc(null);
        }
        this.b = qrcVar;
    }

    @Override // rrc
    public final orc e(Class cls, x43 x43Var) {
        AutoCloseable autoCloseable;
        Application application;
        x43Var.getClass();
        String str = (String) x43Var.b(oef.e);
        if (str == null) {
            irb.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (x43Var.b(csd.a) != null && x43Var.b(csd.b) != null) {
            Application application2 = (Application) x43Var.b(qrc.I);
            boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? r2a.a(cls, r2a.b) : r2a.a(cls, r2a.a);
            return a == null ? this.b.e(cls, x43Var) : (!isAssignableFrom || application2 == null) ? r2a.b(cls, a, csd.a(x43Var)) : r2a.b(cls, a, application2, csd.a(x43Var));
        }
        if (this.d == null) {
            irb.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        n96 n96Var = this.d;
        if (n96Var == null) {
            gfc.g("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = cm.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? r2a.a(cls, r2a.b) : r2a.a(cls, r2a.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.g(cls);
            }
            xl5 xl5Var = xl5.F;
            if (xl5Var == null) {
                xl5Var = new xl5((byte) 29);
                xl5.F = xl5Var;
            }
            return xl5Var.g(cls);
        }
        op opVar = this.e;
        opVar.getClass();
        Bundle bundle = this.c;
        Bundle c = opVar.c(str);
        Class[] clsArr = i2a.f;
        i2a a3 = g9f.a(c, bundle);
        j2a j2aVar = new j2a(str, a3);
        j2aVar.a(opVar, n96Var);
        m96 m96Var = ((x96) n96Var).b;
        if (m96Var == m96.b || m96Var.compareTo(m96.d) >= 0) {
            opVar.g();
        } else {
            n96Var.a(new xe3(n96Var, opVar, b));
        }
        orc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? r2a.b(cls, a2, a3) : r2a.b(cls, a2, application, a3);
        b2.getClass();
        prc prcVar = b2.a;
        if (prcVar.d) {
            prc.a(j2aVar);
            return b2;
        }
        synchronized (prcVar.a) {
            autoCloseable = (AutoCloseable) prcVar.b.put("androidx.lifecycle.savedstate.vm.tag", j2aVar);
        }
        prc.a(autoCloseable);
        return b2;
    }

    @Override // rrc
    public final /* synthetic */ orc f(uk2 uk2Var, x43 x43Var) {
        return c4c.a(this, uk2Var, x43Var);
    }
}
