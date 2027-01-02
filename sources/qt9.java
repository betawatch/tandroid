// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qt9 implements nqf {
    public final Application a;
    public final mqf b;
    public final Bundle c;
    public final j46 d;
    public final cq e;

    public qt9(Application application, pt9 pt9Var, Bundle bundle) {
        mqf mqfVar;
        this.e = pt9Var.g();
        this.d = pt9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            mqfVar = mqf.d;
            if (mqfVar == null) {
                mqfVar = new mqf(application);
                mqf.d = mqfVar;
            }
        } else {
            mqfVar = new mqf(null);
        }
        this.b = mqfVar;
    }

    @Override // nqf
    public final /* synthetic */ jqf B(xh2 xh2Var, i13 i13Var) {
        return dja.a(this, xh2Var, i13Var);
    }

    @Override // nqf
    public final jqf t(Class cls, i13 i13Var) {
        AutoCloseable autoCloseable;
        Application application;
        i13Var.getClass();
        String str = (String) i13Var.c(qii.e);
        if (str == null) {
            fce.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        byte b2 = 0;
        if (i13Var.c(iqg.a) != null && i13Var.c(iqg.b) != null) {
            Application application2 = (Application) i13Var.c(mqf.e);
            boolean isAssignableFrom = qm.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? rt9.a(cls, rt9.b) : rt9.a(cls, rt9.a);
            return a == null ? this.b.t(cls, i13Var) : (!isAssignableFrom || application2 == null) ? rt9.b(cls, a, iqg.a(i13Var)) : rt9.b(cls, a, application2, iqg.a(i13Var));
        }
        if (this.d == null) {
            fce.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        j46 j46Var = this.d;
        if (j46Var == null) {
            o4g.c("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = qm.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? rt9.a(cls, rt9.b) : rt9.a(cls, rt9.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.a(cls);
            }
            oqf oqfVar = oqf.b;
            if (oqfVar == null) {
                oqfVar = new oqf(b2);
                oqf.b = oqfVar;
            }
            return oqfVar.a(cls);
        }
        cq cqVar = this.e;
        cqVar.getClass();
        Bundle bundle = this.c;
        Bundle c = cqVar.c(str);
        Class[] clsArr = it9.f;
        it9 a3 = y9i.a(c, bundle);
        jt9 jt9Var = new jt9(str, a3);
        jt9Var.a(cqVar, j46Var);
        i46 i46Var = ((t46) j46Var).b;
        if (i46Var == i46.b || i46Var.compareTo(i46.d) >= 0) {
            cqVar.g();
        } else {
            j46Var.a(new yb3(j46Var, cqVar, b));
        }
        jqf b3 = (!isAssignableFrom2 || (application = this.a) == null) ? rt9.b(cls, a2, a3) : rt9.b(cls, a2, application, a3);
        b3.getClass();
        kqf kqfVar = b3.a;
        if (kqfVar.d) {
            kqf.a(jt9Var);
            return b3;
        }
        synchronized (kqfVar.a) {
            autoCloseable = (AutoCloseable) kqfVar.b.put("androidx.lifecycle.savedstate.vm.tag", jt9Var);
        }
        kqf.a(autoCloseable);
        return b3;
    }
}
