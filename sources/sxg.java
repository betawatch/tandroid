// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class sxg extends vng {
    private static Map<Object, sxg> zzd = new ConcurrentHashMap();
    protected u9h zzb;
    private int zzc;

    public sxg() {
        this.zza = 0;
        this.zzb = u9h.f;
        this.zzc = -1;
    }

    public static Object e(Method method, sxg sxgVar, Object... objArr) {
        try {
            return method.invoke(sxgVar, objArr);
        } catch (IllegalAccessException e) {
            mvd.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            mvd.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static sxg f(Class cls) {
        sxg sxgVar = zzd.get(cls);
        if (sxgVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                sxgVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                av3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (sxgVar != null) {
            return sxgVar;
        }
        try {
            sxg sxgVar2 = (sxg) ((sxg) nah.a.allocateInstance(cls)).d(6);
            if (sxgVar2 != null) {
                zzd.put(cls, sxgVar2);
                return sxgVar2;
            }
            ujd.a();
            return null;
        } catch (InstantiationException e2) {
            pfa.r(e2);
            return null;
        }
    }

    public static void g(Class cls, sxg sxgVar) {
        zzd.put(cls, sxgVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [byg, fzg] */
    public static fzg i() {
        return byg.d;
    }

    @Override // vng
    public final void b(int i) {
        this.zzc = i;
    }

    @Override // vng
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
        k6h k6hVar = k6h.c;
        k6hVar.getClass();
        return k6hVar.a(getClass()).f(this, (sxg) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i != -1) {
            return i;
        }
        k6h k6hVar = k6h.c;
        k6hVar.getClass();
        int zzb = k6hVar.a(getClass()).zzb(this);
        this.zzc = zzb;
        return zzb;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        k6h k6hVar = k6h.c;
        k6hVar.getClass();
        int g = k6hVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        pvf.c(this, sb, 0);
        return sb.toString();
    }
}
