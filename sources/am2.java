// default package

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class am2 {
    public static final am2 c = new am2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, zl2 zl2Var, ue6 ue6Var, Class cls) {
        ue6 ue6Var2 = (ue6) hashMap.get(zl2Var);
        if (ue6Var2 == null) {
            hashMap.put(zl2Var, ue6Var);
            return;
        }
        if (ue6Var == ue6Var2) {
            return;
        }
        throw new IllegalArgumentException("Method " + zl2Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + ue6Var2 + ", new value " + ue6Var);
    }

    public final yl2 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            yl2 yl2Var = (yl2) hashMap2.get(superclass);
            if (yl2Var == null) {
                yl2Var = a(superclass, null);
            }
            hashMap.putAll(yl2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            yl2 yl2Var2 = (yl2) hashMap2.get(cls2);
            if (yl2Var2 == null) {
                yl2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : yl2Var2.b.entrySet()) {
                b(hashMap, (zl2) entry.getKey(), (ue6) entry.getValue(), cls);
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
            z68 z68Var = (z68) method.getAnnotation(z68.class);
            if (z68Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!ef6.class.isAssignableFrom(parameterTypes[0])) {
                        nn6.k("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                ue6 value = z68Var.value();
                if (parameterTypes.length > 1) {
                    if (!ue6.class.isAssignableFrom(parameterTypes[1])) {
                        nn6.k("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != ue6.ON_ANY) {
                        nn6.k("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    nn6.k("cannot have more than 2 params");
                    return null;
                }
                b(hashMap, new zl2(i, method), value, cls);
                z = true;
            }
        }
        yl2 yl2Var3 = new yl2(hashMap);
        hashMap2.put(cls, yl2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return yl2Var3;
    }
}
