// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class hy4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, hy4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected ohc unknownFields;

    public hy4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ohc.f;
    }

    public static hy4 d(Class cls) {
        hy4 hy4Var = defaultInstanceMap.get(cls);
        if (hy4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                hy4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                du3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (hy4Var != null) {
            return hy4Var;
        }
        try {
            hy4 hy4Var2 = (hy4) ((hy4) zhc.a.allocateInstance(cls)).c(6);
            if (hy4Var2 != null) {
                defaultInstanceMap.put(cls, hy4Var2);
                return hy4Var2;
            }
            fpb.b();
            return null;
        } catch (InstantiationException e2) {
            dma.k(e2);
            return null;
        }
    }

    public static Object e(Method method, hy4 hy4Var, Object... objArr) {
        try {
            return method.invoke(hy4Var, objArr);
        } catch (IllegalAccessException e) {
            lec.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            lec.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(hy4 hy4Var, boolean z) {
        byte byteValue = ((Byte) hy4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        o39 o39Var = o39.c;
        o39Var.getClass();
        boolean d = o39Var.a(hy4Var.getClass()).d(hy4Var);
        if (z) {
            hy4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, hy4 hy4Var) {
        hy4Var.h();
        defaultInstanceMap.put(cls, hy4Var);
    }

    @Override // p3
    public final int a(h1a h1aVar) {
        int h;
        int h2;
        if (g()) {
            if (h1aVar == null) {
                o39 o39Var = o39.c;
                o39Var.getClass();
                h2 = o39Var.a(getClass()).h(this);
            } else {
                h2 = h1aVar.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            fpb.c(to9.k(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE) {
            return i & ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (h1aVar == null) {
            o39 o39Var2 = o39.c;
            o39Var2.getClass();
            h = o39Var2.a(getClass()).h(this);
        } else {
            h = h1aVar.h(this);
        }
        k(h);
        return h;
    }

    @Override // p3
    public final void b(sm2 sm2Var) {
        o39 o39Var = o39.c;
        o39Var.getClass();
        h1a a = o39Var.a(getClass());
        bu9 bu9Var = sm2Var.a;
        if (bu9Var == null) {
            bu9Var = new bu9(sm2Var);
        }
        a.g(this, bu9Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        o39 o39Var = o39.c;
        o39Var.getClass();
        return o39Var.a(getClass()).e(this, (hy4) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final int hashCode() {
        if (g()) {
            o39 o39Var = o39.c;
            o39Var.getClass();
            return o39Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        o39 o39Var2 = o39.c;
        o39Var2.getClass();
        int f = o39Var2.a(getClass()).f(this);
        this.memoizedHashCode = f;
        return f;
    }

    public final hy4 i() {
        return (hy4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            fpb.c(to9.k(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = x87.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        x87.c(this, sb, 0);
        return sb.toString();
    }
}
