// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class dqf extends rof {
    private static final Map zzb = new ConcurrentHashMap();
    protected ksf zzc;
    private int zzd;

    public dqf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = ksf.e;
    }

    public static lqf b(lqf lqfVar) {
        int size = lqfVar.size();
        return lqfVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, dqf dqfVar, Object... objArr) {
        try {
            return method.invoke(dqfVar, objArr);
        } catch (IllegalAccessException e) {
            rkc.f("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            rkc.f("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, dqf dqfVar) {
        dqfVar.d();
        zzb.put(cls, dqfVar);
    }

    public static dqf k(Class cls) {
        Map map = zzb;
        dqf dqfVar = (dqf) map.get(cls);
        if (dqfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                dqfVar = (dqf) map.get(cls);
            } catch (ClassNotFoundException e) {
                xt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (dqfVar != null) {
            return dqfVar;
        }
        try {
            dqf dqfVar2 = (dqf) ((dqf) osf.a.allocateInstance(cls)).h(6, null);
            if (dqfVar2 != null) {
                map.put(cls, dqfVar2);
                return dqfVar2;
            }
            knb.c();
            return null;
        } catch (InstantiationException e2) {
            cqa.k(e2);
            return null;
        }
    }

    @Override // rof
    public final int a(bsf bsfVar) {
        if (g()) {
            int d = bsfVar.d(this);
            if (d >= 0) {
                return d;
            }
            knb.g(dn9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = bsfVar.d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        knb.g(dn9.k(d2, "serialized size must be non-negative, was "));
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
        return yrf.c.a(getClass()).b(this, (dqf) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, dqf dqfVar);

    public final int hashCode() {
        if (g()) {
            return yrf.c.a(getClass()).e(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int e = yrf.c.a(getClass()).e(this);
        this.zza = e;
        return e;
    }

    public final int i() {
        if (g()) {
            int d = yrf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            knb.g(dn9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = yrf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        knb.g(dn9.k(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final cqf j() {
        return (cqf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = mrf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        mrf.c(this, sb, 0);
        return sb.toString();
    }
}
