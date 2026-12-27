// default package

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class hi0 implements p13, m23, Serializable {
    private final p13 completion;

    public hi0(p13 p13Var) {
        this.completion = p13Var;
    }

    public p13 create(p13 p13Var) {
        p13Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // m23
    public m23 getCallerFrame() {
        p13 p13Var = this.completion;
        if (p13Var instanceof m23) {
            return (m23) p13Var;
        }
        return null;
    }

    public final p13 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        de3 de3Var = (de3) getClass().getAnnotation(de3.class);
        String str2 = null;
        if (de3Var == null) {
            return null;
        }
        int v = de3Var.v();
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
        int i2 = i >= 0 ? de3Var.l()[i] : -1;
        pu7 pu7Var = zmf.b;
        pu7 pu7Var2 = zmf.a;
        if (pu7Var == null) {
            try {
                pu7 pu7Var3 = new pu7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                zmf.b = pu7Var3;
                pu7Var = pu7Var3;
            } catch (Exception unused2) {
                zmf.b = pu7Var2;
                pu7Var = pu7Var2;
            }
        }
        if (pu7Var != pu7Var2 && (method = pu7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = pu7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = pu7Var.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = de3Var.c();
        } else {
            str = str2 + '/' + de3Var.c();
        }
        return new StackTraceElement(str, de3Var.m(), de3Var.f(), i2);
    }

    public Object invokeSuspend(Object obj) {
        q5h.b(obj);
        return rde.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p13
    public final void resumeWith(Object obj) {
        while (true) {
            hi0 hi0Var = this;
            p13 p13Var = hi0Var.completion;
            p13Var.getClass();
            try {
                obj = hi0Var.invokeSuspend(obj);
                if (obj == l23.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new ov9(th);
            }
            hi0Var.releaseIntercepted();
            if (!(p13Var instanceof hi0)) {
                p13Var.resumeWith(obj);
                return;
            }
            this = p13Var;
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

    public p13 create(Object obj, p13 p13Var) {
        p13Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
