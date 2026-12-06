// default package

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hk2 {
    public static final hk2 c = new hk2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, gk2 gk2Var, k76 k76Var, Class cls) {
        k76 k76Var2 = (k76) hashMap.get(gk2Var);
        if (k76Var2 == null) {
            hashMap.put(gk2Var, k76Var);
            return;
        }
        if (k76Var == k76Var2) {
            return;
        }
        throw new IllegalArgumentException("Method " + gk2Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + k76Var2 + ", new value " + k76Var);
    }

    public final fk2 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            fk2 fk2Var = (fk2) hashMap2.get(superclass);
            if (fk2Var == null) {
                fk2Var = a(superclass, null);
            }
            hashMap.putAll(fk2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            fk2 fk2Var2 = (fk2) hashMap2.get(cls2);
            if (fk2Var2 == null) {
                fk2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : fk2Var2.b.entrySet()) {
                b(hashMap, (gk2) entry.getKey(), (k76) entry.getValue(), cls);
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
            sy7 sy7Var = (sy7) method.getAnnotation(sy7.class);
            if (sy7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!u76.class.isAssignableFrom(parameterTypes[0])) {
                        eg6.i("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                k76 value = sy7Var.value();
                if (parameterTypes.length > 1) {
                    if (!k76.class.isAssignableFrom(parameterTypes[1])) {
                        eg6.i("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != k76.ON_ANY) {
                        eg6.i("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    eg6.i("cannot have more than 2 params");
                    return null;
                }
                b(hashMap, new gk2(i, method), value, cls);
                z = true;
            }
        }
        fk2 fk2Var3 = new fk2(hashMap);
        hashMap2.put(cls, fk2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return fk2Var3;
    }
}
