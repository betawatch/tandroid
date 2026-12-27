// default package

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class hi0 implements o13, l23, Serializable {
    private final o13 completion;

    public hi0(o13 o13Var) {
        this.completion = o13Var;
    }

    public o13 create(o13 o13Var) {
        o13Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // l23
    public l23 getCallerFrame() {
        o13 o13Var = this.completion;
        if (o13Var instanceof l23) {
            return (l23) o13Var;
        }
        return null;
    }

    public final o13 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        ce3 ce3Var = (ce3) getClass().getAnnotation(ce3.class);
        String str2 = null;
        if (ce3Var == null) {
            return null;
        }
        int v = ce3Var.v();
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
        int i2 = i >= 0 ? ce3Var.l()[i] : -1;
        bu7 bu7Var = llf.b;
        bu7 bu7Var2 = llf.a;
        if (bu7Var == null) {
            try {
                bu7 bu7Var3 = new bu7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                llf.b = bu7Var3;
                bu7Var = bu7Var3;
            } catch (Exception unused2) {
                llf.b = bu7Var2;
                bu7Var = bu7Var2;
            }
        }
        if (bu7Var != bu7Var2 && (method = bu7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = bu7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = bu7Var.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = ce3Var.c();
        } else {
            str = str2 + '/' + ce3Var.c();
        }
        return new StackTraceElement(str, ce3Var.m(), ce3Var.f(), i2);
    }

    public Object invokeSuspend(Object obj) {
        c4h.b(obj);
        return fce.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o13
    public final void resumeWith(Object obj) {
        while (true) {
            hi0 hi0Var = this;
            o13 o13Var = hi0Var.completion;
            o13Var.getClass();
            try {
                obj = hi0Var.invokeSuspend(obj);
                if (obj == k23.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new pu9(th);
            }
            hi0Var.releaseIntercepted();
            if (!(o13Var instanceof hi0)) {
                o13Var.resumeWith(obj);
                return;
            }
            this = o13Var;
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

    public o13 create(Object obj, o13 o13Var) {
        o13Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
