// default package

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class um2 {
    public static final um2 c = new um2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, tm2 tm2Var, tf6 tf6Var, Class cls) {
        tf6 tf6Var2 = (tf6) hashMap.get(tm2Var);
        if (tf6Var2 == null) {
            hashMap.put(tm2Var, tf6Var);
            return;
        }
        if (tf6Var == tf6Var2) {
            return;
        }
        throw new IllegalArgumentException("Method " + tm2Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + tf6Var2 + ", new value " + tf6Var);
    }

    public final sm2 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            sm2 sm2Var = (sm2) hashMap2.get(superclass);
            if (sm2Var == null) {
                sm2Var = a(superclass, null);
            }
            hashMap.putAll(sm2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            sm2 sm2Var2 = (sm2) hashMap2.get(cls2);
            if (sm2Var2 == null) {
                sm2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : sm2Var2.b.entrySet()) {
                b(hashMap, (tm2) entry.getKey(), (tf6) entry.getValue(), cls);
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
            m78 m78Var = (m78) method.getAnnotation(m78.class);
            if (m78Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!dg6.class.isAssignableFrom(parameterTypes[0])) {
                        no6.j("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                tf6 value = m78Var.value();
                if (parameterTypes.length > 1) {
                    if (!tf6.class.isAssignableFrom(parameterTypes[1])) {
                        no6.j("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != tf6.ON_ANY) {
                        no6.j("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    no6.j("cannot have more than 2 params");
                    return null;
                }
                b(hashMap, new tm2(i, method), value, cls);
                z = true;
            }
        }
        sm2 sm2Var3 = new sm2(hashMap);
        hashMap2.put(cls, sm2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return sm2Var3;
    }
}
