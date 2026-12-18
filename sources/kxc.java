// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class kxc {
    public final rt a;
    public final rt b;
    public final rt c;

    public kxc(rt rtVar, rt rtVar2, rt rtVar3) {
        this.a = rtVar;
        this.b = rtVar2;
        this.c = rtVar3;
    }

    public abstract lxc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        rt rtVar = this.c;
        Class cls2 = (Class) rtVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        rtVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        rt rtVar = this.a;
        Method method = (Method) rtVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, kxc.class.getClassLoader()).getDeclaredMethod("read", kxc.class);
        rtVar.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) {
        String name = cls.getName();
        rt rtVar = this.b;
        Method method = (Method) rtVar.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, kxc.class);
        rtVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((lxc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((lxc) this).e.readParcelable(lxc.class.getClassLoader());
    }

    public final mxc h() {
        String readString = ((lxc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (mxc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            nhc.k("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            nhc.k("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            nhc.k("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            nhc.k("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((lxc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((lxc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(mxc mxcVar) {
        if (mxcVar == null) {
            ((lxc) this).e.writeString(null);
            return;
        }
        try {
            ((lxc) this).e.writeString(b(mxcVar.getClass()).getName());
            lxc a = a();
            try {
                d(mxcVar.getClass()).invoke(null, mxcVar, a);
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
                nhc.k("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                nhc.k("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                nhc.k("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                nhc.k("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            nhc.k(mxcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
