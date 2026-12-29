// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ith extends ljh {
    private static Map<Object, ith> zzd = new ConcurrentHashMap();
    protected k5i zzb;
    private int zzc;

    public ith() {
        this.zza = 0;
        this.zzb = k5i.f;
        this.zzc = -1;
    }

    public static Object e(Method method, ith ithVar, Object... objArr) {
        try {
            return method.invoke(ithVar, objArr);
        } catch (IllegalAccessException e) {
            cze.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            cze.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static ith f(Class cls) {
        ith ithVar = zzd.get(cls);
        if (ithVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ithVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                bs3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (ithVar != null) {
            return ithVar;
        }
        try {
            ith ithVar2 = (ith) ((ith) d6i.a.allocateInstance(cls)).d(6);
            if (ithVar2 != null) {
                zzd.put(cls, ithVar2);
                return ithVar2;
            }
            rfe.a();
            return null;
        } catch (InstantiationException e2) {
            xha.p(e2);
            return null;
        }
    }

    public static void g(Class cls, ith ithVar) {
        zzd.put(cls, ithVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [rth, vuh] */
    public static vuh i() {
        return rth.d;
    }

    @Override // ljh
    public final void b(int i) {
        this.zzc = i;
    }

    @Override // ljh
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
        z1i z1iVar = z1i.c;
        z1iVar.getClass();
        return z1iVar.a(getClass()).e(this, (ith) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i != -1) {
            return i;
        }
        z1i z1iVar = z1i.c;
        z1iVar.getClass();
        int zzb = z1iVar.a(getClass()).zzb(this);
        this.zzc = zzb;
        return zzb;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        z1i z1iVar = z1i.c;
        z1iVar.getClass();
        int g = z1iVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        zqg.c(this, sb, 0);
        return sb.toString();
    }
}
