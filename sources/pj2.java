// default package

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class pj2 {
    public static final pj2 c = new pj2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, oj2 oj2Var, a66 a66Var, Class cls) {
        a66 a66Var2 = (a66) hashMap.get(oj2Var);
        if (a66Var2 == null) {
            hashMap.put(oj2Var, a66Var);
            return;
        }
        if (a66Var == a66Var2) {
            return;
        }
        throw new IllegalArgumentException("Method " + oj2Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + a66Var2 + ", new value " + a66Var);
    }

    public final nj2 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            nj2 nj2Var = (nj2) hashMap2.get(superclass);
            if (nj2Var == null) {
                nj2Var = a(superclass, null);
            }
            hashMap.putAll(nj2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            nj2 nj2Var2 = (nj2) hashMap2.get(cls2);
            if (nj2Var2 == null) {
                nj2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : nj2Var2.b.entrySet()) {
                b(hashMap, (oj2) entry.getKey(), (a66) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            mw7 mw7Var = (mw7) method.getAnnotation(mw7.class);
            if (mw7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!k66.class.isAssignableFrom(parameterTypes[0])) {
                        te6.i("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                a66 value = mw7Var.value();
                if (parameterTypes.length > 1) {
                    if (!a66.class.isAssignableFrom(parameterTypes[1])) {
                        te6.i("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != a66.ON_ANY) {
                        te6.i("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    te6.i("cannot have more than 2 params");
                    return null;
                }
                b(hashMap, new oj2(i, method), value, cls);
                z = true;
            }
        }
        nj2 nj2Var3 = new nj2(hashMap);
        hashMap2.put(cls, nj2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return nj2Var3;
    }
}
