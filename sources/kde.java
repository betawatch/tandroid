// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class kde extends a3e {
    private static final Map zzb = new ConcurrentHashMap();
    protected ppe zzc;
    private int zzd;

    public kde() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = ppe.f;
    }

    public static final boolean c(kde kdeVar, boolean z) {
        byte byteValue = ((Byte) kdeVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = qle.c.a(kdeVar.getClass()).d(kdeVar);
        if (z) {
            kdeVar.d(2);
        }
        return d;
    }

    public static kde h(Class cls) {
        Map map = zzb;
        kde kdeVar = (kde) map.get(cls);
        if (kdeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                kdeVar = (kde) map.get(cls);
            } catch (ClassNotFoundException e) {
                xt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (kdeVar != null) {
            return kdeVar;
        }
        try {
            kde kdeVar2 = (kde) ((kde) uqe.a.allocateInstance(cls)).d(6);
            if (kdeVar2 != null) {
                map.put(cls, kdeVar2);
                return kdeVar2;
            }
            jnb.c();
            return null;
        } catch (InstantiationException e2) {
            bqa.k(e2);
            return null;
        }
    }

    public static Object i(Method method, kde kdeVar, Object... objArr) {
        try {
            return method.invoke(kdeVar, objArr);
        } catch (IllegalAccessException e) {
            qkc.f("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            qkc.f("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void k(Class cls, kde kdeVar) {
        kdeVar.j();
        zzb.put(cls, kdeVar);
    }

    @Override // a3e
    public final int b(ime imeVar) {
        if (m()) {
            int e = imeVar.e(this);
            if (e >= 0) {
                return e;
            }
            jnb.g(cn9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = imeVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        jnb.g(cn9.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = qle.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            jnb.g(cn9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = qle.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        jnb.g(cn9.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return qle.c.a(getClass()).b(this, (kde) obj);
    }

    public final mbe f() {
        return (mbe) d(5);
    }

    public final mbe g() {
        mbe mbeVar = (mbe) d(5);
        if (!mbeVar.a.equals(this)) {
            if (!mbeVar.b.m()) {
                kde kdeVar = (kde) mbeVar.a.d(4);
                qle.c.a(kdeVar.getClass()).zzg(kdeVar, mbeVar.b);
                mbeVar.b = kdeVar;
            }
            kde kdeVar2 = mbeVar.b;
            qle.c.a(kdeVar2.getClass()).zzg(kdeVar2, this);
        }
        return mbeVar;
    }

    public final int hashCode() {
        if (m()) {
            return qle.c.a(getClass()).c(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int c = qle.c.a(getClass()).c(this);
        this.zza = c;
        return c;
    }

    public final void j() {
        this.zzd &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final void l() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean m() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = nke.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        nke.c(this, sb, 0);
        return sb.toString();
    }
}
