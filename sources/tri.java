// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class tri extends hqi {
    private static final Map zzb = new ConcurrentHashMap();
    protected aui zzc;
    private int zzd;

    public tri() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = aui.e;
    }

    public static bsi b(bsi bsiVar) {
        int size = bsiVar.size();
        return bsiVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, tri triVar, Object... objArr) {
        try {
            return method.invoke(triVar, objArr);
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

    public static void e(Class cls, tri triVar) {
        triVar.d();
        zzb.put(cls, triVar);
    }

    public static tri k(Class cls) {
        Map map = zzb;
        tri triVar = (tri) map.get(cls);
        if (triVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                triVar = (tri) map.get(cls);
            } catch (ClassNotFoundException e) {
                cp3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (triVar != null) {
            return triVar;
        }
        try {
            tri triVar2 = (tri) ((tri) eui.a.allocateInstance(cls)).h(6, null);
            if (triVar2 != null) {
                map.put(cls, triVar2);
                return triVar2;
            }
            fce.a();
            return null;
        } catch (InstantiationException e2) {
            d7a.q(e2);
            return null;
        }
    }

    @Override // hqi
    public final int a(rti rtiVar) {
        if (g()) {
            int e = rtiVar.e(this);
            if (e >= 0) {
                return e;
            }
            fce.b(dja.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = rtiVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        fce.b(dja.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final void d() {
        this.zzd &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return oti.c.a(getClass()).c(this, (tri) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, tri triVar);

    public final int hashCode() {
        if (g()) {
            return oti.c.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int f = oti.c.a(getClass()).f(this);
        this.zza = f;
        return f;
    }

    public final int i() {
        if (g()) {
            int e = oti.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            fce.b(dja.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = oti.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        fce.b(dja.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final sri j() {
        return (sri) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = cti.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        cti.c(this, sb, 0);
        return sb.toString();
    }
}
