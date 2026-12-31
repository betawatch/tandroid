// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ofh extends e5h {
    private static final Map zzb = new ConcurrentHashMap();
    protected rrh zzc;
    private int zzd;

    public ofh() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = rrh.f;
    }

    public static final boolean c(ofh ofhVar, boolean z) {
        byte byteValue = ((Byte) ofhVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = tnh.c.a(ofhVar.getClass()).e(ofhVar);
        if (z) {
            ofhVar.d(2);
        }
        return e;
    }

    public static ofh h(Class cls) {
        Map map = zzb;
        ofh ofhVar = (ofh) map.get(cls);
        if (ofhVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ofhVar = (ofh) map.get(cls);
            } catch (ClassNotFoundException e) {
                lq3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (ofhVar != null) {
            return ofhVar;
        }
        try {
            ofh ofhVar2 = (ofh) ((ofh) wsh.a.allocateInstance(cls)).d(6);
            if (ofhVar2 != null) {
                map.put(cls, ofhVar2);
                return ofhVar2;
            }
            une.a();
            return null;
        } catch (InstantiationException e2) {
            qba.p(e2);
            return null;
        }
    }

    public static Object i(Method method, ofh ofhVar, Object... objArr) {
        try {
            return method.invoke(ofhVar, objArr);
        } catch (IllegalAccessException e) {
            v8f.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            v8f.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void k(Class cls, ofh ofhVar) {
        ofhVar.j();
        zzb.put(cls, ofhVar);
    }

    @Override // e5h
    public final int b(koh kohVar) {
        if (m()) {
            int f = kohVar.f(this);
            if (f >= 0) {
                return f;
            }
            une.b(loa.k(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = kohVar.f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        une.b(loa.k(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = tnh.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            une.b(loa.k(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = tnh.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        une.b(loa.k(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return tnh.c.a(getClass()).c(this, (ofh) obj);
    }

    public final qdh f() {
        return (qdh) d(5);
    }

    public final qdh g() {
        qdh qdhVar = (qdh) d(5);
        if (!qdhVar.a.equals(this)) {
            if (!qdhVar.b.m()) {
                ofh ofhVar = (ofh) qdhVar.a.d(4);
                tnh.c.a(ofhVar.getClass()).zzg(ofhVar, qdhVar.b);
                qdhVar.b = ofhVar;
            }
            ofh ofhVar2 = qdhVar.b;
            tnh.c.a(ofhVar2.getClass()).zzg(ofhVar2, this);
        }
        return qdhVar;
    }

    public final int hashCode() {
        if (m()) {
            return tnh.c.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int d = tnh.c.a(getClass()).d(this);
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
        char[] cArr = qmh.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        qmh.c(this, sb, 0);
        return sb.toString();
    }
}
