// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class orc {
    public final pt a;
    public final pt b;
    public final pt c;

    public orc(pt ptVar, pt ptVar2, pt ptVar3) {
        this.a = ptVar;
        this.b = ptVar2;
        this.c = ptVar3;
    }

    public abstract prc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        pt ptVar = this.c;
        Class cls2 = (Class) ptVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        ptVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        pt ptVar = this.a;
        Method method = (Method) ptVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, orc.class.getClassLoader()).getDeclaredMethod("read", orc.class);
        ptVar.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) {
        String name = cls.getName();
        pt ptVar = this.b;
        Method method = (Method) ptVar.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, orc.class);
        ptVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((prc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((prc) this).e.readParcelable(prc.class.getClassLoader());
    }

    public final qrc h() {
        String readString = ((prc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (qrc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            gic.h("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            gic.h("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            gic.h("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            gic.h("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((prc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((prc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(qrc qrcVar) {
        if (qrcVar == null) {
            ((prc) this).e.writeString(null);
            return;
        }
        try {
            ((prc) this).e.writeString(b(qrcVar.getClass()).getName());
            prc a = a();
            try {
                d(qrcVar.getClass()).invoke(null, qrcVar, a);
                Parcel parcel = a.e;
                int i = a.i;
                if (i >= 0) {
                    int i2 = a.d.get(i);
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(dataPosition - i2);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e) {
                gic.h("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                gic.h("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                gic.h("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                gic.h("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            gic.h(qrcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
