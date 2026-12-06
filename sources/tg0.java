// default package

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class tg0 implements bz2, yz2, Serializable {
    private final bz2 completion;

    public tg0(bz2 bz2Var) {
        this.completion = bz2Var;
    }

    public bz2 create(bz2 bz2Var) {
        bz2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public yz2 getCallerFrame() {
        bz2 bz2Var = this.completion;
        if (bz2Var instanceof yz2) {
            return (yz2) bz2Var;
        }
        return null;
    }

    public final bz2 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        kb3 kb3Var = (kb3) getClass().getAnnotation(kb3.class);
        String str2 = null;
        if (kb3Var == null) {
            return null;
        }
        int v = kb3Var.v();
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
        int i2 = i >= 0 ? kb3Var.l()[i] : -1;
        ul7 ul7Var = aod.b;
        ul7 ul7Var2 = aod.a;
        if (ul7Var == null) {
            try {
                ul7 ul7Var3 = new ul7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                aod.b = ul7Var3;
                ul7Var = ul7Var3;
            } catch (Exception unused2) {
                aod.b = ul7Var2;
                ul7Var = ul7Var2;
            }
        }
        if (ul7Var != ul7Var2 && (method = ul7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = ul7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = ul7Var.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = kb3Var.c();
        } else {
            str = str2 + '/' + kb3Var.c();
        }
        return new StackTraceElement(str, kb3Var.m(), kb3Var.f(), i2);
    }

    public Object invokeSuspend(Object obj) {
        i6f.b(obj);
        return chc.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bz2
    public final void resumeWith(Object obj) {
        while (true) {
            tg0 tg0Var = this;
            bz2 bz2Var = tg0Var.completion;
            bz2Var.getClass();
            try {
                obj = tg0Var.invokeSuspend(obj);
                if (obj == xz2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new il9(th);
            }
            tg0Var.releaseIntercepted();
            if (!(bz2Var instanceof tg0)) {
                bz2Var.resumeWith(obj);
                return;
            }
            this = bz2Var;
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

    public bz2 create(Object obj, bz2 bz2Var) {
        bz2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
