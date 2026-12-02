// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class lde extends b3e {
    private static final Map zzb = new ConcurrentHashMap();
    protected qpe zzc;
    private int zzd;

    public lde() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = qpe.f;
    }

    public static final boolean c(lde ldeVar, boolean z) {
        byte byteValue = ((Byte) ldeVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = rle.c.a(ldeVar.getClass()).d(ldeVar);
        if (z) {
            ldeVar.d(2);
        }
        return d;
    }

    public static lde h(Class cls) {
        Map map = zzb;
        lde ldeVar = (lde) map.get(cls);
        if (ldeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ldeVar = (lde) map.get(cls);
            } catch (ClassNotFoundException e) {
                xt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (ldeVar != null) {
            return ldeVar;
        }
        try {
            lde ldeVar2 = (lde) ((lde) vqe.a.allocateInstance(cls)).d(6);
            if (ldeVar2 != null) {
                map.put(cls, ldeVar2);
                return ldeVar2;
            }
            knb.c();
            return null;
        } catch (InstantiationException e2) {
            cqa.k(e2);
            return null;
        }
    }

    public static Object i(Method method, lde ldeVar, Object... objArr) {
        try {
            return method.invoke(ldeVar, objArr);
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

    public static void k(Class cls, lde ldeVar) {
        ldeVar.j();
        zzb.put(cls, ldeVar);
    }

    @Override // b3e
    public final int b(jme jmeVar) {
        if (m()) {
            int e = jmeVar.e(this);
            if (e >= 0) {
                return e;
            }
            knb.g(dn9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = jmeVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        knb.g(dn9.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = rle.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            knb.g(dn9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = rle.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        knb.g(dn9.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return rle.c.a(getClass()).b(this, (lde) obj);
    }

    public final nbe f() {
        return (nbe) d(5);
    }

    public final nbe g() {
        nbe nbeVar = (nbe) d(5);
        if (!nbeVar.a.equals(this)) {
            if (!nbeVar.b.m()) {
                lde ldeVar = (lde) nbeVar.a.d(4);
                rle.c.a(ldeVar.getClass()).zzg(ldeVar, nbeVar.b);
                nbeVar.b = ldeVar;
            }
            lde ldeVar2 = nbeVar.b;
            rle.c.a(ldeVar2.getClass()).zzg(ldeVar2, this);
        }
        return nbeVar;
    }

    public final int hashCode() {
        if (m()) {
            return rle.c.a(getClass()).c(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int c = rle.c.a(getClass()).c(this);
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
        char[] cArr = oke.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        oke.c(this, sb, 0);
        return sb.toString();
    }
}
