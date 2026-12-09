// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class qsf extends erf {
    private static final Map zzb = new ConcurrentHashMap();
    protected xuf zzc;
    private int zzd;

    public qsf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = xuf.e;
    }

    public static ysf b(ysf ysfVar) {
        int size = ysfVar.size();
        return ysfVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, qsf qsfVar, Object... objArr) {
        try {
            return method.invoke(qsfVar, objArr);
        } catch (IllegalAccessException e) {
            ffc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            ffc.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, qsf qsfVar) {
        qsfVar.d();
        zzb.put(cls, qsfVar);
    }

    public static qsf k(Class cls) {
        Map map = zzb;
        qsf qsfVar = (qsf) map.get(cls);
        if (qsfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                qsfVar = (qsf) map.get(cls);
            } catch (ClassNotFoundException e) {
                hu3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (qsfVar != null) {
            return qsfVar;
        }
        try {
            qsf qsfVar2 = (qsf) ((qsf) bvf.a.allocateInstance(cls)).h(6, null);
            if (qsfVar2 != null) {
                map.put(cls, qsfVar2);
                return qsfVar2;
            }
            bqb.b();
            return null;
        } catch (InstantiationException e2) {
            zma.k(e2);
            return null;
        }
    }

    @Override // erf
    public final int a(ouf oufVar) {
        if (g()) {
            int e = oufVar.e(this);
            if (e >= 0) {
                return e;
            }
            bqb.d(op9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = oufVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        bqb.d(op9.k(e2, "serialized size must be non-negative, was "));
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
        return luf.c.a(getClass()).b(this, (qsf) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, qsf qsfVar);

    public final int hashCode() {
        if (g()) {
            return luf.c.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int f = luf.c.a(getClass()).f(this);
        this.zza = f;
        return f;
    }

    public final int i() {
        if (g()) {
            int e = luf.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            bqb.d(op9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = luf.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        bqb.d(op9.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final psf j() {
        return (psf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = ztf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ztf.c(this, sb, 0);
        return sb.toString();
    }
}
