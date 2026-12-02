// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class fjc {
    public final os a;
    public final os b;
    public final os c;

    public fjc(os osVar, os osVar2, os osVar3) {
        this.a = osVar;
        this.b = osVar2;
        this.c = osVar3;
    }

    public abstract gjc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        os osVar = this.c;
        Class cls2 = (Class) osVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        osVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        os osVar = this.a;
        Method method = (Method) osVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, fjc.class.getClassLoader()).getDeclaredMethod("read", fjc.class);
        osVar.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) {
        String name = cls.getName();
        os osVar = this.b;
        Method method = (Method) osVar.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, fjc.class);
        osVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((gjc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((gjc) this).e.readParcelable(gjc.class.getClassLoader());
    }

    public final hjc h() {
        String readString = ((gjc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (hjc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            nic.g("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            nic.g("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            nic.g("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            nic.g("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((gjc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((gjc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(hjc hjcVar) {
        if (hjcVar == null) {
            ((gjc) this).e.writeString(null);
            return;
        }
        try {
            ((gjc) this).e.writeString(b(hjcVar.getClass()).getName());
            gjc a = a();
            try {
                d(hjcVar.getClass()).invoke(null, hjcVar, a);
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
                nic.g("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                nic.g("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                nic.g("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                nic.g("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            nic.g(hjcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
