// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class sv4 extends q3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, sv4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected qgf unknownFields;

    public sv4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = qgf.f;
    }

    public static sv4 d(Class cls) {
        sv4 sv4Var = defaultInstanceMap.get(cls);
        if (sv4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                sv4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                cp3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (sv4Var != null) {
            return sv4Var;
        }
        try {
            sv4 sv4Var2 = (sv4) ((sv4) dhf.a.allocateInstance(cls)).c(6);
            if (sv4Var2 != null) {
                defaultInstanceMap.put(cls, sv4Var2);
                return sv4Var2;
            }
            fce.a();
            return null;
        } catch (InstantiationException e2) {
            d7a.q(e2);
            return null;
        }
    }

    public static Object e(Method method, sv4 sv4Var, Object... objArr) {
        try {
            return method.invoke(sv4Var, objArr);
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

    public static final boolean f(sv4 sv4Var, boolean z) {
        byte byteValue = ((Byte) sv4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        hy8 hy8Var = hy8.c;
        hy8Var.getClass();
        boolean d = hy8Var.a(sv4Var.getClass()).d(sv4Var);
        if (z) {
            sv4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, sv4 sv4Var) {
        sv4Var.h();
        defaultInstanceMap.put(cls, sv4Var);
    }

    @Override // q3
    public final int a(yt9 yt9Var) {
        int h;
        int h2;
        if (g()) {
            if (yt9Var == null) {
                hy8 hy8Var = hy8.c;
                hy8Var.getClass();
                h2 = hy8Var.a(getClass()).h(this);
            } else {
                h2 = yt9Var.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            fce.b(dja.j(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE) {
            return i & ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (yt9Var == null) {
            hy8 hy8Var2 = hy8.c;
            hy8Var2.getClass();
            h = hy8Var2.a(getClass()).h(this);
        } else {
            h = yt9Var.h(this);
        }
        k(h);
        return h;
    }

    @Override // q3
    public final void b(jk2 jk2Var) {
        hy8 hy8Var = hy8.c;
        hy8Var.getClass();
        yt9 a = hy8Var.a(getClass());
        yhg yhgVar = jk2Var.a;
        if (yhgVar == null) {
            yhgVar = new yhg(jk2Var);
        }
        a.g(this, yhgVar);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        hy8 hy8Var = hy8.c;
        hy8Var.getClass();
        return hy8Var.a(getClass()).e(this, (sv4) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final int hashCode() {
        if (g()) {
            hy8 hy8Var = hy8.c;
            hy8Var.getClass();
            return hy8Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        hy8 hy8Var2 = hy8.c;
        hy8Var2.getClass();
        int f = hy8Var2.a(getClass()).f(this);
        this.memoizedHashCode = f;
        return f;
    }

    public final sv4 i() {
        return (sv4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            fce.b(dja.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = c57.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        c57.c(this, sb, 0);
        return sb.toString();
    }
}
