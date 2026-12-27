// default package

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kme extends mme {
    public static kme d;
    public static final gph e = new gph(29);
    public final Application c;

    public kme(Application application) {
        super((byte) 0);
        this.c = application;
    }

    @Override // mme
    public final ime a(Class cls) {
        Application application = this.c;
        if (application != null) {
            return b(cls, application);
        }
        j4f.c("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final ime b(Class cls, Application application) {
        if (!bn.class.isAssignableFrom(cls)) {
            return wxg.a(cls);
        }
        try {
            ime imeVar = (ime) cls.getConstructor(Application.class).newInstance(application);
            imeVar.getClass();
            return imeVar;
        } catch (IllegalAccessException e2) {
            ku9.c("Cannot create an instance of ", cls, e2);
            return null;
        } catch (InstantiationException e3) {
            ku9.c("Cannot create an instance of ", cls, e3);
            return null;
        } catch (NoSuchMethodException e4) {
            ku9.c("Cannot create an instance of ", cls, e4);
            return null;
        } catch (InvocationTargetException e5) {
            ku9.c("Cannot create an instance of ", cls, e5);
            return null;
        }
    }

    @Override // mme, lme
    public final ime o(Class cls, w63 w63Var) {
        w63Var.getClass();
        if (this.c != null) {
            return a(cls);
        }
        Application application = (Application) w63Var.b(e);
        if (application != null) {
            return b(cls, application);
        }
        if (!bn.class.isAssignableFrom(cls)) {
            return wxg.a(cls);
        }
        no6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }
}
