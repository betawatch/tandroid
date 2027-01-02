// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class hfh extends x4h {
    private static final Map zzb = new ConcurrentHashMap();
    protected krh zzc;
    private int zzd;

    public hfh() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = krh.f;
    }

    public static final boolean c(hfh hfhVar, boolean z) {
        byte byteValue = ((Byte) hfhVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = mnh.c.a(hfhVar.getClass()).d(hfhVar);
        if (z) {
            hfhVar.d(2);
        }
        return d;
    }

    public static hfh h(Class cls) {
        Map map = zzb;
        hfh hfhVar = (hfh) map.get(cls);
        if (hfhVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                hfhVar = (hfh) map.get(cls);
            } catch (ClassNotFoundException e) {
                cp3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (hfhVar != null) {
            return hfhVar;
        }
        try {
            hfh hfhVar2 = (hfh) ((hfh) psh.a.allocateInstance(cls)).d(6);
            if (hfhVar2 != null) {
                map.put(cls, hfhVar2);
                return hfhVar2;
            }
            fce.a();
            return null;
        } catch (InstantiationException e2) {
            d7a.q(e2);
            return null;
        }
    }

    public static Object i(Method method, hfh hfhVar, Object... objArr) {
        try {
            return method.invoke(hfhVar, objArr);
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

    public static void k(Class cls, hfh hfhVar) {
        hfhVar.j();
        zzb.put(cls, hfhVar);
    }

    @Override // x4h
    public final int b(doh dohVar) {
        if (m()) {
            int e = dohVar.e(this);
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
        int e2 = dohVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        fce.b(dja.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = mnh.c.a(getClass()).e(this);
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
        int e2 = mnh.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        fce.b(dja.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return mnh.c.a(getClass()).b(this, (hfh) obj);
    }

    public final jdh f() {
        return (jdh) d(5);
    }

    public final jdh g() {
        jdh jdhVar = (jdh) d(5);
        if (!jdhVar.a.equals(this)) {
            if (!jdhVar.b.m()) {
                hfh hfhVar = (hfh) jdhVar.a.d(4);
                mnh.c.a(hfhVar.getClass()).zzg(hfhVar, jdhVar.b);
                jdhVar.b = hfhVar;
            }
            hfh hfhVar2 = jdhVar.b;
            mnh.c.a(hfhVar2.getClass()).zzg(hfhVar2, this);
        }
        return jdhVar;
    }

    public final int hashCode() {
        if (m()) {
            return mnh.c.a(getClass()).c(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int c = mnh.c.a(getClass()).c(this);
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
        char[] cArr = jmh.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        jmh.c(this, sb, 0);
        return sb.toString();
    }
}
