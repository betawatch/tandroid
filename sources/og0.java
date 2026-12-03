// default package

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class og0 implements xy2, uz2, Serializable {
    private final xy2 completion;

    public og0(xy2 xy2Var) {
        this.completion = xy2Var;
    }

    public xy2 create(xy2 xy2Var) {
        xy2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // uz2
    public uz2 getCallerFrame() {
        xy2 xy2Var = this.completion;
        if (xy2Var instanceof uz2) {
            return (uz2) xy2Var;
        }
        return null;
    }

    public final xy2 getCompletion() {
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
        dl7 dl7Var = fmd.b;
        dl7 dl7Var2 = fmd.a;
        if (dl7Var == null) {
            try {
                dl7 dl7Var3 = new dl7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                fmd.b = dl7Var3;
                dl7Var = dl7Var3;
            } catch (Exception unused2) {
                fmd.b = dl7Var2;
                dl7Var = dl7Var2;
            }
        }
        if (dl7Var != dl7Var2 && (method = dl7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = dl7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = dl7Var.c;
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
        j4f.b(obj);
        return gfc.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xy2
    public final void resumeWith(Object obj) {
        while (true) {
            og0 og0Var = this;
            xy2 xy2Var = og0Var.completion;
            xy2Var.getClass();
            try {
                obj = og0Var.invokeSuspend(obj);
                if (obj == tz2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new rj9(th);
            }
            og0Var.releaseIntercepted();
            if (!(xy2Var instanceof og0)) {
                xy2Var.resumeWith(obj);
                return;
            }
            this = xy2Var;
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

    public xy2 create(Object obj, xy2 xy2Var) {
        xy2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
