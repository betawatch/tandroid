// default package

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class hh0 implements iw2, ex2, Serializable {
    private final iw2 completion;

    public hh0(iw2 iw2Var) {
        this.completion = iw2Var;
    }

    public iw2 create(iw2 iw2Var) {
        iw2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // ex2
    public ex2 getCallerFrame() {
        iw2 iw2Var = this.completion;
        if (iw2Var instanceof ex2) {
            return (ex2) iw2Var;
        }
        return null;
    }

    public final iw2 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        o83 o83Var = (o83) getClass().getAnnotation(o83.class);
        String str2 = null;
        if (o83Var == null) {
            return null;
        }
        int v = o83Var.v();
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
        int i2 = i >= 0 ? o83Var.l()[i] : -1;
        wh7 wh7Var = log.b;
        wh7 wh7Var2 = log.a;
        if (wh7Var == null) {
            try {
                wh7 wh7Var3 = new wh7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                log.b = wh7Var3;
                wh7Var = wh7Var3;
            } catch (Exception unused2) {
                log.b = wh7Var2;
                wh7Var = wh7Var2;
            }
        }
        if (wh7Var != wh7Var2 && (method = wh7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = wh7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = wh7Var.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = o83Var.c();
        } else {
            str = str2 + '/' + o83Var.c();
        }
        return new StackTraceElement(str, o83Var.m(), o83Var.f(), i2);
    }

    public Object invokeSuspend(Object obj) {
        d8i.b(obj);
        return egf.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // iw2
    public final void resumeWith(Object obj) {
        while (true) {
            hh0 hh0Var = this;
            iw2 iw2Var = hh0Var.completion;
            iw2Var.getClass();
            try {
                obj = hh0Var.invokeSuspend(obj);
                if (obj == dx2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new te9(th);
            }
            hh0Var.releaseIntercepted();
            if (!(iw2Var instanceof hh0)) {
                iw2Var.resumeWith(obj);
                return;
            }
            this = iw2Var;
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

    public iw2 create(Object obj, iw2 iw2Var) {
        iw2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
