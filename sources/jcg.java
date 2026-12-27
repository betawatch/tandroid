// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class jcg extends z1g {
    private static final Map zzb = new ConcurrentHashMap();
    protected nog zzc;
    private int zzd;

    public jcg() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = nog.f;
    }

    public static final boolean c(jcg jcgVar, boolean z) {
        byte byteValue = ((Byte) jcgVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = okg.c.a(jcgVar.getClass()).e(jcgVar);
        if (z) {
            jcgVar.d(2);
        }
        return e;
    }

    public static jcg h(Class cls) {
        Map map = zzb;
        jcg jcgVar = (jcg) map.get(cls);
        if (jcgVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                jcgVar = (jcg) map.get(cls);
            } catch (ClassNotFoundException e) {
                av3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (jcgVar != null) {
            return jcgVar;
        }
        try {
            jcg jcgVar2 = (jcg) ((jcg) spg.a.allocateInstance(cls)).d(6);
            if (jcgVar2 != null) {
                map.put(cls, jcgVar2);
                return jcgVar2;
            }
            ujd.a();
            return null;
        } catch (InstantiationException e2) {
            pfa.r(e2);
            return null;
        }
    }

    public static Object i(Method method, jcg jcgVar, Object... objArr) {
        try {
            return method.invoke(jcgVar, objArr);
        } catch (IllegalAccessException e) {
            mvd.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            mvd.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void k(Class cls, jcg jcgVar) {
        jcgVar.j();
        zzb.put(cls, jcgVar);
    }

    @Override // z1g
    public final int b(glg glgVar) {
        if (m()) {
            int f = glgVar.f(this);
            if (f >= 0) {
                return f;
            }
            ujd.b(uwb.i(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = glgVar.f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        ujd.b(uwb.i(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = okg.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            ujd.b(uwb.i(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = okg.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        ujd.b(uwb.i(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return okg.c.a(getClass()).c(this, (jcg) obj);
    }

    public final lag f() {
        return (lag) d(5);
    }

    public final lag g() {
        lag lagVar = (lag) d(5);
        if (!lagVar.a.equals(this)) {
            if (!lagVar.b.m()) {
                jcg jcgVar = (jcg) lagVar.a.d(4);
                okg.c.a(jcgVar.getClass()).zzg(jcgVar, lagVar.b);
                lagVar.b = jcgVar;
            }
            jcg jcgVar2 = lagVar.b;
            okg.c.a(jcgVar2.getClass()).zzg(jcgVar2, this);
        }
        return lagVar;
    }

    public final int hashCode() {
        if (m()) {
            return okg.c.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int d = okg.c.a(getClass()).d(this);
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
        char[] cArr = ljg.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ljg.c(this, sb, 0);
        return sb.toString();
    }
}
