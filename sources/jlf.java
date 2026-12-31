// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class jlf {
    public final cu a;
    public final cu b;
    public final cu c;

    public jlf(cu cuVar, cu cuVar2, cu cuVar3) {
        this.a = cuVar;
        this.b = cuVar2;
        this.c = cuVar3;
    }

    public abstract klf a();

    public final Class b(Class cls) {
        String name = cls.getName();
        cu cuVar = this.c;
        Class cls2 = (Class) cuVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        cuVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        cu cuVar = this.a;
        Method method = (Method) cuVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, jlf.class.getClassLoader()).getDeclaredMethod("read", jlf.class);
        cuVar.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) {
        String name = cls.getName();
        cu cuVar = this.b;
        Method method = (Method) cuVar.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, jlf.class);
        cuVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((klf) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((klf) this).e.readParcelable(klf.class.getClassLoader());
    }

    public final llf h() {
        String readString = ((klf) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (llf) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            v8f.h("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            v8f.h("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            v8f.h("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            v8f.h("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((klf) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((klf) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(llf llfVar) {
        if (llfVar == null) {
            ((klf) this).e.writeString(null);
            return;
        }
        try {
            ((klf) this).e.writeString(b(llfVar.getClass()).getName());
            klf a = a();
            try {
                d(llfVar.getClass()).invoke(null, llfVar, a);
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
                v8f.h("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                v8f.h("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                v8f.h("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                v8f.h("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            v8f.h(llfVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
