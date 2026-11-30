// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class imf extends wkf {
    private static final Map zzb = new ConcurrentHashMap();
    protected pof zzc;
    private int zzd;

    public imf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = pof.e;
    }

    public static qmf b(qmf qmfVar) {
        int size = qmfVar.size();
        return qmfVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, imf imfVar, Object... objArr) {
        try {
            return method.invoke(imfVar, objArr);
        } catch (IllegalAccessException e) {
            wtb.j("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            wtb.j("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, imf imfVar) {
        imfVar.d();
        zzb.put(cls, imfVar);
    }

    public static imf k(Class cls) {
        Map map = zzb;
        imf imfVar = (imf) map.get(cls);
        if (imfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                imfVar = (imf) map.get(cls);
            } catch (ClassNotFoundException e) {
                bv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (imfVar != null) {
            return imfVar;
        }
        try {
            imf imfVar2 = (imf) ((imf) tof.a.allocateInstance(cls)).h(6, null);
            if (imfVar2 != null) {
                map.put(cls, imfVar2);
                return imfVar2;
            }
            wtb.g();
            return null;
        } catch (InstantiationException e2) {
            eu9.l(e2);
            return null;
        }
    }

    @Override // wkf
    public final int a(gof gofVar) {
        if (g()) {
            int d = gofVar.d(this);
            if (d >= 0) {
                return d;
            }
            wtb.i(ck9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = gofVar.d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        wtb.i(ck9.k(d2, "serialized size must be non-negative, was "));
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
        return dof.c.a(getClass()).b(this, (imf) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, imf imfVar);

    public final int hashCode() {
        if (g()) {
            return dof.c.a(getClass()).e(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int e = dof.c.a(getClass()).e(this);
        this.zza = e;
        return e;
    }

    public final int i() {
        if (g()) {
            int d = dof.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            wtb.i(ck9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = dof.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        wtb.i(ck9.k(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final hmf j() {
        return (hmf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = rnf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        rnf.c(this, sb, 0);
        return sb.toString();
    }
}
