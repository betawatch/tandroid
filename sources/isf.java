// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class isf extends wqf {
    private static final Map zzb = new ConcurrentHashMap();
    protected puf zzc;
    private int zzd;

    public isf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = puf.e;
    }

    public static qsf b(qsf qsfVar) {
        int size = qsfVar.size();
        return qsfVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, isf isfVar, Object... objArr) {
        try {
            return method.invoke(isfVar, objArr);
        } catch (IllegalAccessException e) {
            odc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            odc.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, isf isfVar) {
        isfVar.d();
        zzb.put(cls, isfVar);
    }

    public static isf k(Class cls) {
        Map map = zzb;
        isf isfVar = (isf) map.get(cls);
        if (isfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                isfVar = (isf) map.get(cls);
            } catch (ClassNotFoundException e) {
                fu3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (isfVar != null) {
            return isfVar;
        }
        try {
            isf isfVar2 = (isf) ((isf) tuf.a.allocateInstance(cls)).h(6, null);
            if (isfVar2 != null) {
                map.put(cls, isfVar2);
                return isfVar2;
            }
            xpb.b();
            return null;
        } catch (InstantiationException e2) {
            sma.l(e2);
            return null;
        }
    }

    @Override // wqf
    public final int a(guf gufVar) {
        if (g()) {
            int d = gufVar.d(this);
            if (d >= 0) {
                return d;
            }
            xpb.d(gp9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = gufVar.d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        xpb.d(gp9.k(d2, "serialized size must be non-negative, was "));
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
        return duf.c.a(getClass()).b(this, (isf) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, isf isfVar);

    public final int hashCode() {
        if (g()) {
            return duf.c.a(getClass()).e(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int e = duf.c.a(getClass()).e(this);
        this.zza = e;
        return e;
    }

    public final int i() {
        if (g()) {
            int d = duf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            xpb.d(gp9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = duf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        xpb.d(gp9.k(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final hsf j() {
        return (hsf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = rtf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        rtf.c(this, sb, 0);
        return sb.toString();
    }
}
