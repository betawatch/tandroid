// default package

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nef extends pef {
    public static nef d;
    public static final mef e = new mef();
    public final Application c;

    public nef(Application application) {
        super((byte) 0);
        this.c = application;
    }

    @Override // pef, oef
    public final kef L0(Class cls, z33 z33Var) {
        z33Var.getClass();
        if (this.c != null) {
            return a(cls);
        }
        Application application = (Application) z33Var.b(e);
        if (application != null) {
            return b(cls, application);
        }
        if (!om.class.isAssignableFrom(cls)) {
            return zph.a(cls);
        }
        ji6.l("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override // pef
    public final kef a(Class cls) {
        Application application = this.c;
        if (application != null) {
            return b(cls, application);
        }
        qwf.c("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final kef b(Class cls, Application application) {
        if (!om.class.isAssignableFrom(cls)) {
            return zph.a(cls);
        }
        try {
            kef kefVar = (kef) cls.getConstructor(Application.class).newInstance(application);
            kefVar.getClass();
            return kefVar;
        } catch (IllegalAccessException e2) {
            dm9.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (InstantiationException e3) {
            dm9.d("Cannot create an instance of ", cls, e3);
            return null;
        } catch (NoSuchMethodException e4) {
            dm9.d("Cannot create an instance of ", cls, e4);
            return null;
        } catch (InvocationTargetException e5) {
            dm9.d("Cannot create an instance of ", cls, e5);
            return null;
        }
    }
}
