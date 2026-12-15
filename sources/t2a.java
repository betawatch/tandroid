// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class t2a implements zrc {
    public final Application a;
    public final yrc b;
    public final Bundle c;
    public final p96 d;
    public final op e;

    public t2a(Application application, s2a s2aVar, Bundle bundle) {
        yrc yrcVar;
        this.e = s2aVar.g();
        this.d = s2aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            yrcVar = yrc.H;
            if (yrcVar == null) {
                yrcVar = new yrc(application);
                yrc.H = yrcVar;
            }
        } else {
            yrcVar = new yrc(null);
        }
        this.b = yrcVar;
    }

    @Override // zrc
    public final wrc e(Class cls, x43 x43Var) {
        AutoCloseable autoCloseable;
        Application application;
        x43Var.getClass();
        String str = (String) x43Var.b(yef.e);
        if (str == null) {
            prb.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (x43Var.b(msd.a) != null && x43Var.b(msd.b) != null) {
            Application application2 = (Application) x43Var.b(yrc.I);
            boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? u2a.a(cls, u2a.b) : u2a.a(cls, u2a.a);
            return a == null ? this.b.e(cls, x43Var) : (!isAssignableFrom || application2 == null) ? u2a.b(cls, a, msd.a(x43Var)) : u2a.b(cls, a, application2, msd.a(x43Var));
        }
        if (this.d == null) {
            prb.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        p96 p96Var = this.d;
        if (p96Var == null) {
            nfc.g("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = cm.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? u2a.a(cls, u2a.b) : u2a.a(cls, u2a.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.g(cls);
            }
            zl5 zl5Var = zl5.F;
            if (zl5Var == null) {
                zl5Var = new zl5((byte) 29);
                zl5.F = zl5Var;
            }
            return zl5Var.g(cls);
        }
        op opVar = this.e;
        opVar.getClass();
        Bundle bundle = this.c;
        Bundle c = opVar.c(str);
        Class[] clsArr = l2a.f;
        l2a a3 = q9f.a(c, bundle);
        m2a m2aVar = new m2a(str, a3);
        m2aVar.a(opVar, p96Var);
        o96 o96Var = ((z96) p96Var).b;
        if (o96Var == o96.b || o96Var.compareTo(o96.d) >= 0) {
            opVar.g();
        } else {
            p96Var.a(new xe3(p96Var, opVar, b));
        }
        wrc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? u2a.b(cls, a2, a3) : u2a.b(cls, a2, application, a3);
        b2.getClass();
        xrc xrcVar = b2.a;
        if (xrcVar.d) {
            xrc.a(m2aVar);
            return b2;
        }
        synchronized (xrcVar.a) {
            autoCloseable = (AutoCloseable) xrcVar.b.put("androidx.lifecycle.savedstate.vm.tag", m2aVar);
        }
        xrc.a(autoCloseable);
        return b2;
    }

    @Override // zrc
    public final /* synthetic */ wrc f(uk2 uk2Var, x43 x43Var) {
        return j4c.a(this, uk2Var, x43Var);
    }
}
