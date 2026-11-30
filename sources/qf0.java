// default package

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class qf0 implements ix2, fy2, Serializable {
    private final ix2 completion;

    public qf0(ix2 ix2Var) {
        this.completion = ix2Var;
    }

    public ix2 create(ix2 ix2Var) {
        ix2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public fy2 getCallerFrame() {
        ix2 ix2Var = this.completion;
        if (ix2Var instanceof fy2) {
            return (fy2) ix2Var;
        }
        return null;
    }

    public final ix2 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        p93 p93Var = (p93) getClass().getAnnotation(p93.class);
        String str2 = null;
        if (p93Var == null) {
            return null;
        }
        int v = p93Var.v();
        if (v > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i = -1;
        }
        int i2 = i >= 0 ? p93Var.l()[i] : -1;
        gi7 gi7Var = jid.b;
        gi7 gi7Var2 = jid.a;
        if (gi7Var == null) {
            try {
                gi7 gi7Var3 = new gi7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                jid.b = gi7Var3;
                gi7Var = gi7Var3;
            } catch (Exception unused2) {
                jid.b = gi7Var2;
                gi7Var = gi7Var2;
            }
        }
        if (gi7Var != gi7Var2 && (method = gi7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = gi7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = gi7Var.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = p93Var.c();
        } else {
            str = str2 + '/' + p93Var.c();
        }
        return new StackTraceElement(str, p93Var.m(), p93Var.f(), i2);
    }

    public Object invokeSuspend(Object obj) {
        k0f.b(obj);
        return xbc.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ix2
    public final void resumeWith(Object obj) {
        while (true) {
            qf0 qf0Var = this;
            ix2 ix2Var = qf0Var.completion;
            ix2Var.getClass();
            try {
                obj = qf0Var.invokeSuspend(obj);
                if (obj == ey2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new qg9(th);
            }
            qf0Var.releaseIntercepted();
            if (!(ix2Var instanceof qf0)) {
                ix2Var.resumeWith(obj);
                return;
            }
            this = ix2Var;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public ix2 create(Object obj, ix2 ix2Var) {
        ix2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
