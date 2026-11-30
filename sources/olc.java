// default package

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class olc extends sh5 {
    public static olc H;
    public static final ak2 I = new ak2(29);
    public final Application G;

    public olc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override // sh5, plc
    public final mlc f(Class cls, o23 o23Var) {
        o23Var.getClass();
        if (this.G != null) {
            return g(cls);
        }
        Application application = (Application) o23Var.b(I);
        if (application != null) {
            return l(cls, application);
        }
        if (!il.class.isAssignableFrom(cls)) {
            return jve.a(cls);
        }
        wd6.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override // sh5
    public final mlc g(Class cls) {
        Application application = this.G;
        if (application != null) {
            return l(cls, application);
        }
        fhc.f("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final mlc l(Class cls, Application application) {
        if (!il.class.isAssignableFrom(cls)) {
            return jve.a(cls);
        }
        try {
            mlc mlcVar = (mlc) cls.getConstructor(Application.class).newInstance(application);
            mlcVar.getClass();
            return mlcVar;
        } catch (IllegalAccessException e) {
            bv9.g("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            bv9.g("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            bv9.g("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            bv9.g("Cannot create an instance of ", cls, e4);
            return null;
        }
    }
}
