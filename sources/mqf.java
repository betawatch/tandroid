// default package

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mqf extends oqf {
    public static mqf d;
    public static final lqf e = new lqf();
    public final Application c;

    public mqf(Application application) {
        super((byte) 0);
        this.c = application;
    }

    @Override // oqf
    public final jqf a(Class cls) {
        Application application = this.c;
        if (application != null) {
            return b(cls, application);
        }
        o4g.c("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final jqf b(Class cls, Application application) {
        if (!qm.class.isAssignableFrom(cls)) {
            return y1i.a(cls);
        }
        try {
            jqf jqfVar = (jqf) cls.getConstructor(Application.class).newInstance(application);
            jqfVar.getClass();
            return jqfVar;
        } catch (IllegalAccessException e2) {
            bl9.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (InstantiationException e3) {
            bl9.d("Cannot create an instance of ", cls, e3);
            return null;
        } catch (NoSuchMethodException e4) {
            bl9.d("Cannot create an instance of ", cls, e4);
            return null;
        } catch (InvocationTargetException e5) {
            bl9.d("Cannot create an instance of ", cls, e5);
            return null;
        }
    }

    @Override // oqf, nqf
    public final jqf t(Class cls, i13 i13Var) {
        i13Var.getClass();
        if (this.c != null) {
            return a(cls);
        }
        Application application = (Application) i13Var.c(e);
        if (application != null) {
            return b(cls, application);
        }
        if (!qm.class.isAssignableFrom(cls)) {
            return y1i.a(cls);
        }
        ld6.l("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }
}
