// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class c45 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, c45> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected eee unknownFields;

    public c45() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = eee.f;
    }

    public static c45 d(Class cls) {
        c45 c45Var = defaultInstanceMap.get(cls);
        if (c45Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                c45Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                bv3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (c45Var != null) {
            return c45Var;
        }
        try {
            c45 c45Var2 = (c45) ((c45) ree.a.allocateInstance(cls)).c(6);
            if (c45Var2 != null) {
                defaultInstanceMap.put(cls, c45Var2);
                return c45Var2;
            }
            dld.a();
            return null;
        } catch (InstantiationException e2) {
            oga.r(e2);
            return null;
        }
    }

    public static Object e(Method method, c45 c45Var, Object... objArr) {
        try {
            return method.invoke(c45Var, objArr);
        } catch (IllegalAccessException e) {
            zwd.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            zwd.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(c45 c45Var, boolean z) {
        byte byteValue = ((Byte) c45Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        ce9 ce9Var = ce9.c;
        ce9Var.getClass();
        boolean d = ce9Var.a(c45Var.getClass()).d(c45Var);
        if (z) {
            c45Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, c45 c45Var) {
        c45Var.h();
        defaultInstanceMap.put(cls, c45Var);
    }

    @Override // p3
    public final int a(bca bcaVar) {
        int h;
        int h2;
        if (g()) {
            if (bcaVar == null) {
                ce9 ce9Var = ce9.c;
                ce9Var.getClass();
                h2 = ce9Var.a(getClass()).h(this);
            } else {
                h2 = bcaVar.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            dld.b(ayb.i(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE) {
            return i & ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (bcaVar == null) {
            ce9 ce9Var2 = ce9.c;
            ce9Var2.getClass();
            h = ce9Var2.a(getClass()).h(this);
        } else {
            h = bcaVar.h(this);
        }
        k(h);
        return h;
    }

    @Override // p3
    public final void b(gp2 gp2Var) {
        ce9 ce9Var = ce9.c;
        ce9Var.getClass();
        bca a = ce9Var.a(getClass());
        g4a g4aVar = gp2Var.a;
        if (g4aVar == null) {
            g4aVar = new g4a(gp2Var);
        }
        a.g(this, g4aVar);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ce9 ce9Var = ce9.c;
        ce9Var.getClass();
        return ce9Var.a(getClass()).e(this, (c45) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final int hashCode() {
        if (g()) {
            ce9 ce9Var = ce9.c;
            ce9Var.getClass();
            return ce9Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        ce9 ce9Var2 = ce9.c;
        ce9Var2.getClass();
        int f = ce9Var2.a(getClass()).f(this);
        this.memoizedHashCode = f;
        return f;
    }

    public final c45 i() {
        return (c45) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            dld.b(ayb.i(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = ih7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ih7.c(this, sb, 0);
        return sb.toString();
    }
}
