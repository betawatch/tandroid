// default package

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nqf extends pqf {
    public static nqf d;
    public static final mqf e = new mqf();
    public final Application c;

    public nqf(Application application) {
        super((byte) 0);
        this.c = application;
    }

    @Override // pqf
    public final kqf a(Class cls) {
        Application application = this.c;
        if (application != null) {
            return b(cls, application);
        }
        w7g.c("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final kqf b(Class cls, Application application) {
        if (!qm.class.isAssignableFrom(cls)) {
            return x1i.a(cls);
        }
        try {
            kqf kqfVar = (kqf) cls.getConstructor(Application.class).newInstance(application);
            kqfVar.getClass();
            return kqfVar;
        } catch (IllegalAccessException e2) {
            gp9.c("Cannot create an instance of ", cls, e2);
            return null;
        } catch (InstantiationException e3) {
            gp9.c("Cannot create an instance of ", cls, e3);
            return null;
        } catch (NoSuchMethodException e4) {
            gp9.c("Cannot create an instance of ", cls, e4);
            return null;
        } catch (InvocationTargetException e5) {
            gp9.c("Cannot create an instance of ", cls, e5);
            return null;
        }
    }

    @Override // pqf, oqf
    public final kqf y(Class cls, m23 m23Var) {
        m23Var.getClass();
        if (this.c != null) {
            return a(cls);
        }
        Application application = (Application) m23Var.b(e);
        if (application != null) {
            return b(cls, application);
        }
        if (!qm.class.isAssignableFrom(cls)) {
            return x1i.a(cls);
        }
        qf6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }
}
