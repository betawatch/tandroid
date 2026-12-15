// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class nyd extends apd {
    private static Map<Object, nyd> zzjr = new ConcurrentHashMap();
    protected ude zzjp;
    private int zzjq;

    public nyd() {
        this.zzex = 0;
        this.zzjp = ude.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, nyd nydVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(nydVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            nfc.h(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            if (e instanceof Error) {
                throw ((Error) e);
            }
            str = "Unexpected exception thrown by generated accessor method.";
            nfc.h(str, e);
            return null;
        }
    }

    public static void c(Class cls, nyd nydVar) {
        zzjr.put(cls, nydVar);
    }

    public static nyd d(Class cls) {
        nyd nydVar = zzjr.get(cls);
        if (nydVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                nydVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                vu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (nydVar != null) {
            return nydVar;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((nyd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        k9e k9eVar = k9e.c;
        k9eVar.getClass();
        return k9eVar.a(getClass()).f(this, (nyd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        k9e k9eVar = k9e.c;
        k9eVar.getClass();
        int e = k9eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        hud.b(this, sb, 0);
        return sb.toString();
    }
}
