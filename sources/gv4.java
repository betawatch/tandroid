// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class gv4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, gv4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected jcc unknownFields;

    public gv4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = jcc.f;
    }

    public static gv4 d(Class cls) {
        gv4 gv4Var = defaultInstanceMap.get(cls);
        if (gv4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                gv4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                bv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (gv4Var != null) {
            return gv4Var;
        }
        try {
            gv4 gv4Var2 = (gv4) ((gv4) ucc.a.allocateInstance(cls)).c(6);
            if (gv4Var2 != null) {
                defaultInstanceMap.put(cls, gv4Var2);
                return gv4Var2;
            }
            wtb.g();
            return null;
        } catch (InstantiationException e2) {
            eu9.l(e2);
            return null;
        }
    }

    public static Object e(Method method, gv4 gv4Var, Object... objArr) {
        try {
            return method.invoke(gv4Var, objArr);
        } catch (IllegalAccessException e) {
            wtb.j("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            wtb.j("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(gv4 gv4Var, boolean z) {
        byte byteValue = ((Byte) gv4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        uy8 uy8Var = uy8.c;
        uy8Var.getClass();
        boolean d = uy8Var.a(gv4Var.getClass()).d(gv4Var);
        if (z) {
            gv4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, gv4 gv4Var) {
        gv4Var.h();
        defaultInstanceMap.put(cls, gv4Var);
    }

    @Override // p3
    public final int a(ow9 ow9Var) {
        int h;
        int h2;
        if (g()) {
            if (ow9Var == null) {
                uy8 uy8Var = uy8.c;
                uy8Var.getClass();
                h2 = uy8Var.a(getClass()).h(this);
            } else {
                h2 = ow9Var.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            wtb.i(ck9.k(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE) {
            return i & ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (ow9Var == null) {
            uy8 uy8Var2 = uy8.c;
            uy8Var2.getClass();
            h = uy8Var2.a(getClass()).h(this);
        } else {
            h = ow9Var.h(this);
        }
        k(h);
        return h;
    }

    @Override // p3
    public final void b(gl2 gl2Var) {
        uy8 uy8Var = uy8.c;
        uy8Var.getClass();
        ow9 a = uy8Var.a(getClass());
        wbd wbdVar = gl2Var.a;
        if (wbdVar == null) {
            wbdVar = new wbd(gl2Var);
        }
        a.g(this, wbdVar);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        uy8 uy8Var = uy8.c;
        uy8Var.getClass();
        return uy8Var.a(getClass()).e(this, (gv4) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final int hashCode() {
        if (g()) {
            uy8 uy8Var = uy8.c;
            uy8Var.getClass();
            return uy8Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        uy8 uy8Var2 = uy8.c;
        uy8Var2.getClass();
        int f = uy8Var2.a(getClass()).f(this);
        this.memoizedHashCode = f;
        return f;
    }

    public final gv4 i() {
        return (gv4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            wtb.i(ck9.k(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = l57.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        l57.c(this, sb, 0);
        return sb.toString();
    }
}
