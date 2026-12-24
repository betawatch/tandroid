// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class gle extends vae {
    private static final Map zzb = new ConcurrentHashMap();
    protected kxe zzc;
    private int zzd;

    public gle() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = kxe.f;
    }

    public static final boolean c(gle gleVar, boolean z) {
        byte byteValue = ((Byte) gleVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = lte.c.a(gleVar.getClass()).e(gleVar);
        if (z) {
            gleVar.d(2);
        }
        return e;
    }

    public static gle h(Class cls) {
        Map map = zzb;
        gle gleVar = (gle) map.get(cls);
        if (gleVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                gleVar = (gle) map.get(cls);
            } catch (ClassNotFoundException e) {
                xu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (gleVar != null) {
            return gleVar;
        }
        try {
            gle gleVar2 = (gle) ((gle) pye.a.allocateInstance(cls)).d(6);
            if (gleVar2 != null) {
                map.put(cls, gleVar2);
                return gleVar2;
            }
            cub.a();
            return null;
        } catch (InstantiationException e2) {
            ila.m(e2);
            return null;
        }
    }

    public static Object i(Method method, gle gleVar, Object... objArr) {
        try {
            return method.invoke(gleVar, objArr);
        } catch (IllegalAccessException e) {
            xhc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            xhc.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void k(Class cls, gle gleVar) {
        gleVar.j();
        zzb.put(cls, gleVar);
    }

    @Override // vae
    public final int b(due dueVar) {
        if (m()) {
            int f = dueVar.f(this);
            if (f >= 0) {
                return f;
            }
            cub.b(nu9.k(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = dueVar.f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        cub.b(nu9.k(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = lte.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            cub.b(nu9.k(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = lte.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        cub.b(nu9.k(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return lte.c.a(getClass()).c(this, (gle) obj);
    }

    public final ije f() {
        return (ije) d(5);
    }

    public final ije g() {
        ije ijeVar = (ije) d(5);
        if (!ijeVar.a.equals(this)) {
            if (!ijeVar.b.m()) {
                gle gleVar = (gle) ijeVar.a.d(4);
                lte.c.a(gleVar.getClass()).zzg(gleVar, ijeVar.b);
                ijeVar.b = gleVar;
            }
            gle gleVar2 = ijeVar.b;
            lte.c.a(gleVar2.getClass()).zzg(gleVar2, this);
        }
        return ijeVar;
    }

    public final int hashCode() {
        if (m()) {
            return lte.c.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int d = lte.c.a(getClass()).d(this);
        this.zza = d;
        return d;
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
        char[] cArr = ise.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ise.c(this, sb, 0);
        return sb.toString();
    }
}
