// default package

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class csc extends cm5 {
    public static csc H;
    public static final bm2 I = new bm2(29);
    public final Application G;

    public csc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override // cm5, dsc
    public final asc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        if (this.G != null) {
            return g(cls);
        }
        Application application = (Application) x43Var.b(I);
        if (application != null) {
            return i(cls, application);
        }
        if (!cm.class.isAssignableFrom(cls)) {
            return h2f.a(cls);
        }
        ji6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override // cm5
    public final asc g(Class cls) {
        Application application = this.G;
        if (application != null) {
            return i(cls, application);
        }
        rfc.g("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final asc i(Class cls, Application application) {
        if (!cm.class.isAssignableFrom(cls)) {
            return h2f.a(cls);
        }
        try {
            asc ascVar = (asc) cls.getConstructor(Application.class).newInstance(application);
            ascVar.getClass();
            return ascVar;
        } catch (IllegalAccessException e) {
            jy9.d("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            jy9.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            jy9.d("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            jy9.d("Cannot create an instance of ", cls, e4);
            return null;
        }
    }
}
