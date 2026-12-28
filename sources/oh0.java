// default package

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class oh0 implements uy2, rz2, Serializable {
    private final uy2 completion;

    public oh0(uy2 uy2Var) {
        this.completion = uy2Var;
    }

    public uy2 create(uy2 uy2Var) {
        uy2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public rz2 getCallerFrame() {
        uy2 uy2Var = this.completion;
        if (uy2Var instanceof rz2) {
            return (rz2) uy2Var;
        }
        return null;
    }

    public final uy2 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        gb3 gb3Var = (gb3) getClass().getAnnotation(gb3.class);
        String str2 = null;
        if (gb3Var == null) {
            return null;
        }
        int v = gb3Var.v();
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
        int i2 = i >= 0 ? gb3Var.l()[i] : -1;
        mn7 mn7Var = idg.b;
        mn7 mn7Var2 = idg.a;
        if (mn7Var == null) {
            try {
                mn7 mn7Var3 = new mn7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                idg.b = mn7Var3;
                mn7Var = mn7Var3;
            } catch (Exception unused2) {
                idg.b = mn7Var2;
                mn7Var = mn7Var2;
            }
        }
        if (mn7Var != mn7Var2 && (method = mn7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = mn7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = mn7Var.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = gb3Var.c();
        } else {
            str = str2 + '/' + gb3Var.c();
        }
        return new StackTraceElement(str, gb3Var.m(), gb3Var.f(), i2);
    }

    public Object invokeSuspend(Object obj) {
        gwh.b(obj);
        return j4f.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uy2
    public final void resumeWith(Object obj) {
        while (true) {
            oh0 oh0Var = this;
            uy2 uy2Var = oh0Var.completion;
            uy2Var.getClass();
            try {
                obj = oh0Var.invokeSuspend(obj);
                if (obj == qz2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new im9(th);
            }
            oh0Var.releaseIntercepted();
            if (!(uy2Var instanceof oh0)) {
                uy2Var.resumeWith(obj);
                return;
            }
            this = uy2Var;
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

    public uy2 create(Object obj, uy2 uy2Var) {
        uy2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
