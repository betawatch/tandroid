// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class d3f extends gte {
    private static Map<Object, d3f> zzd = new ConcurrentHashMap();
    protected gff zzb;
    private int zzc;

    public d3f() {
        this.zza = 0;
        this.zzb = gff.f;
        this.zzc = -1;
    }

    public static Object e(Method method, d3f d3fVar, Object... objArr) {
        try {
            return method.invoke(d3fVar, objArr);
        } catch (IllegalAccessException e) {
            nfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            nfc.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static d3f f(Class cls) {
        d3f d3fVar = zzd.get(cls);
        if (d3fVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                d3fVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                vu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (d3fVar != null) {
            return d3fVar;
        }
        try {
            d3f d3fVar2 = (d3f) ((d3f) zff.a.allocateInstance(cls)).d(6);
            if (d3fVar2 != null) {
                zzd.put(cls, d3fVar2);
                return d3fVar2;
            }
            prb.a();
            return null;
        } catch (InstantiationException e2) {
            jja.l(e2);
            return null;
        }
    }

    public static void g(Class cls, d3f d3fVar) {
        zzd.put(cls, d3fVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [m3f, p4f] */
    public static p4f i() {
        return m3f.d;
    }

    @Override // gte
    public final void b(int i) {
        this.zzc = i;
    }

    @Override // gte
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
        vbf vbfVar = vbf.c;
        vbfVar.getClass();
        return vbfVar.a(getClass()).f(this, (d3f) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i != -1) {
            return i;
        }
        vbf vbfVar = vbf.c;
        vbfVar.getClass();
        int zzb = vbfVar.a(getClass()).zzb(this);
        this.zzc = zzb;
        return zzb;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        vbf vbfVar = vbf.c;
        vbfVar.getClass();
        int g = vbfVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        i0e.c(this, sb, 0);
        return sb.toString();
    }
}
