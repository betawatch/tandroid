// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ilf {
    public final cu a;
    public final cu b;
    public final cu c;

    public ilf(cu cuVar, cu cuVar2, cu cuVar3) {
        this.a = cuVar;
        this.b = cuVar2;
        this.c = cuVar3;
    }

    public abstract jlf a();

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
        Method declaredMethod = Class.forName(str, true, ilf.class.getClassLoader()).getDeclaredMethod("read", ilf.class);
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
        Method declaredMethod = b.getDeclaredMethod("write", cls, ilf.class);
        cuVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((jlf) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((jlf) this).e.readParcelable(jlf.class.getClassLoader());
    }

    public final klf h() {
        String readString = ((jlf) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (klf) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            o7f.g("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            o7f.g("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            o7f.g("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            o7f.g("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((jlf) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((jlf) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(klf klfVar) {
        if (klfVar == null) {
            ((jlf) this).e.writeString(null);
            return;
        }
        try {
            ((jlf) this).e.writeString(b(klfVar.getClass()).getName());
            jlf a = a();
            try {
                d(klfVar.getClass()).invoke(null, klfVar, a);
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
                o7f.g("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                o7f.g("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                o7f.g("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                o7f.g("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            o7f.g(klfVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
