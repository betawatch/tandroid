// default package

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class ag0 implements dy2, az2, Serializable {
    private final dy2 completion;

    public ag0(dy2 dy2Var) {
        this.completion = dy2Var;
    }

    public dy2 create(dy2 dy2Var) {
        dy2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // az2
    public az2 getCallerFrame() {
        dy2 dy2Var = this.completion;
        if (dy2Var instanceof az2) {
            return (az2) dy2Var;
        }
        return null;
    }

    public final dy2 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        ma3 ma3Var = (ma3) getClass().getAnnotation(ma3.class);
        String str2 = null;
        if (ma3Var == null) {
            return null;
        }
        int v = ma3Var.v();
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
        int i2 = i >= 0 ? ma3Var.l()[i] : -1;
        kk7 kk7Var = gld.b;
        kk7 kk7Var2 = gld.a;
        if (kk7Var == null) {
            try {
                kk7 kk7Var3 = new kk7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                gld.b = kk7Var3;
                kk7Var = kk7Var3;
            } catch (Exception unused2) {
                gld.b = kk7Var2;
                kk7Var = kk7Var2;
            }
        }
        if (kk7Var != kk7Var2 && (method = kk7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = kk7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = kk7Var.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = ma3Var.c();
        } else {
            str = str2 + '/' + ma3Var.c();
        }
        return new StackTraceElement(str, ma3Var.m(), ma3Var.f(), i2);
    }

    public Object invokeSuspend(Object obj) {
        m3f.b(obj);
        return lec.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dy2
    public final void resumeWith(Object obj) {
        while (true) {
            ag0 ag0Var = this;
            dy2 dy2Var = ag0Var.completion;
            dy2Var.getClass();
            try {
                obj = ag0Var.invokeSuspend(obj);
                if (obj == zy2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new bj9(th);
            }
            ag0Var.releaseIntercepted();
            if (!(dy2Var instanceof ag0)) {
                dy2Var.resumeWith(obj);
                return;
            }
            this = dy2Var;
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

    public dy2 create(Object obj, dy2 dy2Var) {
        dy2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
