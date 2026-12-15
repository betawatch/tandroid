// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class f3f extends ite {
    private static Map<Object, f3f> zzd = new ConcurrentHashMap();
    protected iff zzb;
    private int zzc;

    public f3f() {
        this.zza = 0;
        this.zzb = iff.f;
        this.zzc = -1;
    }

    public static Object e(Method method, f3f f3fVar, Object... objArr) {
        try {
            return method.invoke(f3fVar, objArr);
        } catch (IllegalAccessException e) {
            pfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            pfc.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static f3f f(Class cls) {
        f3f f3fVar = zzd.get(cls);
        if (f3fVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                f3fVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (f3fVar != null) {
            return f3fVar;
        }
        try {
            f3f f3fVar2 = (f3f) ((f3f) bgf.a.allocateInstance(cls)).d(6);
            if (f3fVar2 != null) {
                zzd.put(cls, f3fVar2);
                return f3fVar2;
            }
            trb.a();
            return null;
        } catch (InstantiationException e2) {
            kja.l(e2);
            return null;
        }
    }

    public static void g(Class cls, f3f f3fVar) {
        zzd.put(cls, f3fVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [o3f, r4f] */
    public static r4f i() {
        return o3f.d;
    }

    @Override // ite
    public final void b(int i) {
        this.zzc = i;
    }

    @Override // ite
    public final int c() {
        return this.zzc;
    }

    public abstract Object d(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        xbf xbfVar = xbf.c;
        xbfVar.getClass();
        return xbfVar.a(getClass()).f(this, (f3f) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i != -1) {
            return i;
        }
        xbf xbfVar = xbf.c;
        xbfVar.getClass();
        int zzb = xbfVar.a(getClass()).zzb(this);
        this.zzc = zzb;
        return zzb;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        xbf xbfVar = xbf.c;
        xbfVar.getClass();
        int g = xbfVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        k0e.c(this, sb, 0);
        return sb.toString();
    }
}
