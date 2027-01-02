// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class p0i extends sqh {
    private static Map<Object, p0i> zzd = new ConcurrentHashMap();
    protected sci zzb;
    private int zzc;

    public p0i() {
        this.zza = 0;
        this.zzb = sci.f;
        this.zzc = -1;
    }

    public static Object e(Method method, p0i p0iVar, Object... objArr) {
        try {
            return method.invoke(p0iVar, objArr);
        } catch (IllegalAccessException e) {
            o7f.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            o7f.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static p0i f(Class cls) {
        p0i p0iVar = zzd.get(cls);
        if (p0iVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                p0iVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                cp3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (p0iVar != null) {
            return p0iVar;
        }
        try {
            p0i p0iVar2 = (p0i) ((p0i) ldi.a.allocateInstance(cls)).d(6);
            if (p0iVar2 != null) {
                zzd.put(cls, p0iVar2);
                return p0iVar2;
            }
            fce.a();
            return null;
        } catch (InstantiationException e2) {
            d7a.q(e2);
            return null;
        }
    }

    public static void g(Class cls, p0i p0iVar) {
        zzd.put(cls, p0iVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [c2i, y0i] */
    public static c2i i() {
        return y0i.d;
    }

    @Override // sqh
    public final void b(int i) {
        this.zzc = i;
    }

    @Override // sqh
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
        i9i i9iVar = i9i.c;
        i9iVar.getClass();
        return i9iVar.a(getClass()).d(this, (p0i) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i != -1) {
            return i;
        }
        i9i i9iVar = i9i.c;
        i9iVar.getClass();
        int zzb = i9iVar.a(getClass()).zzb(this);
        this.zzc = zzb;
        return zzb;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        i9i i9iVar = i9i.c;
        i9iVar.getClass();
        int f = i9iVar.a(getClass()).f(this);
        this.zza = f;
        return f;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        myg.c(this, sb, 0);
        return sb.toString();
    }
}
