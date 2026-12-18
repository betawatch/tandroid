// default package

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class jh0 implements v03, s13, Serializable {
    private final v03 completion;

    public jh0(v03 v03Var) {
        this.completion = v03Var;
    }

    public v03 create(v03 v03Var) {
        v03Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // s13
    public s13 getCallerFrame() {
        v03 v03Var = this.completion;
        if (v03Var instanceof s13) {
            return (s13) v03Var;
        }
        return null;
    }

    public final v03 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        hd3 hd3Var = (hd3) getClass().getAnnotation(hd3.class);
        String str2 = null;
        if (hd3Var == null) {
            return null;
        }
        int v = hd3Var.v();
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
        int i2 = i >= 0 ? hd3Var.l()[i] : -1;
        ht7 ht7Var = c1e.b;
        ht7 ht7Var2 = c1e.a;
        if (ht7Var == null) {
            try {
                ht7 ht7Var3 = new ht7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                c1e.b = ht7Var3;
                ht7Var = ht7Var3;
            } catch (Exception unused2) {
                c1e.b = ht7Var2;
                ht7Var = ht7Var2;
            }
        }
        if (ht7Var != ht7Var2 && (method = ht7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = ht7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = ht7Var.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = hd3Var.c();
        } else {
            str = str2 + '/' + hd3Var.c();
        }
        return new StackTraceElement(str, hd3Var.m(), hd3Var.f(), i2);
    }

    public Object invokeSuspend(Object obj) {
        wjf.b(obj);
        return fsc.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v03
    public final void resumeWith(Object obj) {
        while (true) {
            jh0 jh0Var = this;
            v03 v03Var = jh0Var.completion;
            v03Var.getClass();
            try {
                obj = jh0Var.invokeSuspend(obj);
                if (obj == r13.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new cu9(th);
            }
            jh0Var.releaseIntercepted();
            if (!(v03Var instanceof jh0)) {
                v03Var.resumeWith(obj);
                return;
            }
            this = v03Var;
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

    public v03 create(Object obj, v03 v03Var) {
        v03Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
