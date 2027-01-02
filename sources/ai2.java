// default package

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ai2 {
    public static final ai2 c = new ai2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, zh2 zh2Var, h46 h46Var, Class cls) {
        h46 h46Var2 = (h46) hashMap.get(zh2Var);
        if (h46Var2 == null) {
            hashMap.put(zh2Var, h46Var);
            return;
        }
        if (h46Var == h46Var2) {
            return;
        }
        throw new IllegalArgumentException("Method " + zh2Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + h46Var2 + ", new value " + h46Var);
    }

    public final yh2 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            yh2 yh2Var = (yh2) hashMap2.get(superclass);
            if (yh2Var == null) {
                yh2Var = a(superclass, null);
            }
            hashMap.putAll(yh2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            yh2 yh2Var2 = (yh2) hashMap2.get(cls2);
            if (yh2Var2 == null) {
                yh2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : yh2Var2.b.entrySet()) {
                b(hashMap, (zh2) entry.getKey(), (h46) entry.getValue(), cls);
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
            mv7 mv7Var = (mv7) method.getAnnotation(mv7.class);
            if (mv7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!r46.class.isAssignableFrom(parameterTypes[0])) {
                        ld6.l("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                h46 value = mv7Var.value();
                if (parameterTypes.length > 1) {
                    if (!h46.class.isAssignableFrom(parameterTypes[1])) {
                        ld6.l("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != h46.ON_ANY) {
                        ld6.l("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    ld6.l("cannot have more than 2 params");
                    return null;
                }
                b(hashMap, new zh2(i, method), value, cls);
                z = true;
            }
        }
        yh2 yh2Var3 = new yh2(hashMap);
        hashMap2.put(cls, yh2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return yh2Var3;
    }
}
