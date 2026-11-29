// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ahc {
    public final qt a;
    public final qt b;
    public final qt c;

    public ahc(qt qtVar, qt qtVar2, qt qtVar3) {
        this.a = qtVar;
        this.b = qtVar2;
        this.c = qtVar3;
    }

    public abstract bhc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        qt qtVar = this.c;
        Class cls2 = (Class) qtVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        qtVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        qt qtVar = this.a;
        Method method = (Method) qtVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, ahc.class.getClassLoader()).getDeclaredMethod("read", ahc.class);
        qtVar.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) {
        String name = cls.getName();
        qt qtVar = this.b;
        Method method = (Method) qtVar.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, ahc.class);
        qtVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((bhc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((bhc) this).e.readParcelable(bhc.class.getClassLoader());
    }

    public final chc h() {
        String readString = ((bhc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (chc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            okb.h("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            okb.h("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            okb.h("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            okb.h("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((bhc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((bhc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(chc chcVar) {
        if (chcVar == null) {
            ((bhc) this).e.writeString(null);
            return;
        }
        try {
            ((bhc) this).e.writeString(b(chcVar.getClass()).getName());
            bhc a = a();
            try {
                d(chcVar.getClass()).invoke(null, chcVar, a);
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
                okb.h("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                okb.h("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                okb.h("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                okb.h("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            okb.h(chcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
