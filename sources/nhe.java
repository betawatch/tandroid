// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class nhe {
    public final pu a;
    public final pu b;
    public final pu c;

    public nhe(pu puVar, pu puVar2, pu puVar3) {
        this.a = puVar;
        this.b = puVar2;
        this.c = puVar3;
    }

    public abstract ohe a();

    public final Class b(Class cls) {
        String name = cls.getName();
        pu puVar = this.c;
        Class cls2 = (Class) puVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        puVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        pu puVar = this.a;
        Method method = (Method) puVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, nhe.class.getClassLoader()).getDeclaredMethod("read", nhe.class);
        puVar.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) {
        String name = cls.getName();
        pu puVar = this.b;
        Method method = (Method) puVar.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, nhe.class);
        puVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((ohe) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((ohe) this).e.readParcelable(ohe.class.getClassLoader());
    }

    public final phe h() {
        String readString = ((ohe) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (phe) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            mvd.h("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            mvd.h("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            mvd.h("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            mvd.h("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((ohe) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((ohe) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(phe pheVar) {
        if (pheVar == null) {
            ((ohe) this).e.writeString(null);
            return;
        }
        try {
            ((ohe) this).e.writeString(b(pheVar.getClass()).getName());
            ohe a = a();
            try {
                d(pheVar.getClass()).invoke(null, pheVar, a);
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
                mvd.h("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                mvd.h("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                mvd.h("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                mvd.h("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            mvd.h(pheVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
