// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class jhe extends z6e {
    private static final Map zzb = new ConcurrentHashMap();
    protected ote zzc;
    private int zzd;

    public jhe() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = ote.f;
    }

    public static final boolean c(jhe jheVar, boolean z) {
        byte byteValue = ((Byte) jheVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = ppe.c.a(jheVar.getClass()).d(jheVar);
        if (z) {
            jheVar.d(2);
        }
        return d;
    }

    public static jhe h(Class cls) {
        Map map = zzb;
        jhe jheVar = (jhe) map.get(cls);
        if (jheVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                jheVar = (jhe) map.get(cls);
            } catch (ClassNotFoundException e) {
                tu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (jheVar != null) {
            return jheVar;
        }
        try {
            jhe jheVar2 = (jhe) ((jhe) tue.a.allocateInstance(cls)).d(6);
            if (jheVar2 != null) {
                map.put(cls, jheVar2);
                return jheVar2;
            }
            irb.a();
            return null;
        } catch (InstantiationException e2) {
            gja.l(e2);
            return null;
        }
    }

    public static Object i(Method method, jhe jheVar, Object... objArr) {
        try {
            return method.invoke(jheVar, objArr);
        } catch (IllegalAccessException e) {
            gfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            gfc.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void k(Class cls, jhe jheVar) {
        jheVar.j();
        zzb.put(cls, jheVar);
    }

    @Override // z6e
    public final int b(hqe hqeVar) {
        if (m()) {
            int e = hqeVar.e(this);
            if (e >= 0) {
                return e;
            }
            irb.b(ms9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = hqeVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        irb.b(ms9.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = ppe.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            irb.b(ms9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = ppe.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        irb.b(ms9.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return ppe.c.a(getClass()).b(this, (jhe) obj);
    }

    public final lfe f() {
        return (lfe) d(5);
    }

    public final lfe g() {
        lfe lfeVar = (lfe) d(5);
        if (!lfeVar.a.equals(this)) {
            if (!lfeVar.b.m()) {
                jhe jheVar = (jhe) lfeVar.a.d(4);
                ppe.c.a(jheVar.getClass()).zzg(jheVar, lfeVar.b);
                lfeVar.b = jheVar;
            }
            jhe jheVar2 = lfeVar.b;
            ppe.c.a(jheVar2.getClass()).zzg(jheVar2, this);
        }
        return lfeVar;
    }

    public final int hashCode() {
        if (m()) {
            return ppe.c.a(getClass()).c(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int c = ppe.c.a(getClass()).c(this);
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
        char[] cArr = moe.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        moe.c(this, sb, 0);
        return sb.toString();
    }
}
