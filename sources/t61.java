// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import j$.util.Objects;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class t61 {
    public static final ArrayMap a;
    public static final ArrayMap b;

    static {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(Boolean.class, "bool");
        arrayMap.put(Byte.class, "byte");
        arrayMap.put(Short.class, "short");
        arrayMap.put(Integer.class, "int");
        arrayMap.put(Long.class, "long");
        arrayMap.put(Double.class, "double");
        arrayMap.put(Float.class, "float");
        arrayMap.put(String.class, "string");
        arrayMap.put(Parcelable.class, "parcelable");
        arrayMap.put(Map.class, "map");
        arrayMap.put(List.class, "list");
        arrayMap.put(IconCompat.class, "image");
        a = arrayMap;
        ArrayMap arrayMap2 = new ArrayMap();
        arrayMap2.put(0, "primitive");
        arrayMap2.put(1, "iInterface");
        arrayMap2.put(9, "iBinder");
        arrayMap2.put(2, "map");
        arrayMap2.put(3, "set");
        arrayMap2.put(4, "list");
        arrayMap2.put(5, "object");
        arrayMap2.put(6, "image");
        b = arrayMap2;
    }

    public static void a(Bundle bundle, AbstractCollection abstractCollection, r61 r61Var) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("tag_value");
        if (parcelableArrayList == null) {
            throw new s61("Bundle is missing the collection", r61Var);
        }
        int size = parcelableArrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = parcelableArrayList.get(i);
            i++;
            abstractCollection.add(f((Bundle) ((Parcelable) obj), r61Var));
        }
    }

    public static Object b(Bundle bundle, r61 r61Var) {
        String string = bundle.getString("tag_value");
        if (string == null) {
            throw new s61(jz6.n("Missing enum name [", string, "]"), r61Var);
        }
        String string2 = bundle.getString("tag_class_name");
        if (string2 == null) {
            throw new s61(jz6.n("Missing enum className [", string2, "]"), r61Var);
        }
        try {
            return g(Class.forName(string2), "valueOf", r61Var).invoke(null, string);
        } catch (ClassNotFoundException e) {
            throw new s61(jz6.n("Enum class [", string2, "] not found"), r61Var, e);
        } catch (IllegalArgumentException e2) {
            throw new s61(y50.j("Enum value [", string, "] does not exist in enum class [", string2, "]"), r61Var, e2);
        } catch (ReflectiveOperationException e3) {
            throw new s61(jz6.n("Enum of class [", string2, "] missing valueOf method"), r61Var, e3);
        }
    }

    public static Object c(Bundle bundle, r61 r61Var) {
        IBinder binder = bundle.getBinder("tag_value");
        if (binder == null) {
            throw new s61("Bundle is missing the binder", r61Var);
        }
        String string = bundle.getString("tag_class_name");
        if (string == null) {
            throw new s61("Bundle is missing IInterface class name", r61Var);
        }
        try {
            Object invoke = g(Class.forName(string), "asInterface", r61Var).invoke(null, binder);
            if (invoke != null) {
                return invoke;
            }
            throw new s61("Failed to get interface from binder", r61Var);
        } catch (ClassNotFoundException e) {
            throw new s61("Binder for unknown IInterface: ".concat(string), r61Var, e);
        } catch (ReflectiveOperationException e2) {
            throw new s61("Method to create IInterface from a Binder is not accessible for interface: ".concat(string), r61Var, e2);
        }
    }

    public static HashMap d(Bundle bundle, r61 r61Var) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("tag_value");
        if (parcelableArrayList == null) {
            throw new s61("Bundle is missing the map", r61Var);
        }
        HashMap hashMap = new HashMap();
        int size = parcelableArrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = parcelableArrayList.get(i);
            i++;
            Bundle bundle2 = (Bundle) ((Parcelable) obj);
            Bundle bundle3 = bundle2.getBundle("tag_1");
            Bundle bundle4 = bundle2.getBundle("tag_2");
            if (bundle3 == null) {
                throw new s61("Bundle is missing key", r61Var);
            }
            hashMap.put(f(bundle3, r61Var), bundle4 == null ? null : f(bundle4, r61Var));
        }
        return hashMap;
    }

    public static Object e(Bundle bundle, r61 r61Var) {
        String string = bundle.getString("tag_class_name");
        if (string == null) {
            throw new s61("Bundle is missing the class name", r61Var);
        }
        try {
            Class<?> cls = Class.forName(string);
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            Object newInstance = declaredConstructor.newInstance(null);
            ArrayList h = h(cls);
            int size = h.size();
            int i = 0;
            while (i < size) {
                Object obj = h.get(i);
                i++;
                Field field = (Field) obj;
                field.setAccessible(true);
                String str = field.getDeclaringClass().getName() + field.getName();
                Object obj2 = bundle.get(str);
                if (obj2 == null) {
                    obj2 = bundle.get(str.replaceAll("androidx.core.graphics.drawable.IconCompat", "androidx.core.graphics.drawable.IconCompat"));
                }
                if (obj2 instanceof Bundle) {
                    field.set(newInstance, f((Bundle) obj2, r61Var));
                } else if (obj2 == null && Log.isLoggable("CarApp.Bun", 3)) {
                    Log.d("CarApp.Bun", "Value is null for field: " + field);
                }
            }
            return newInstance;
        } catch (ClassNotFoundException e) {
            throw new s61("Object for unknown class: ".concat(string), r61Var, e);
        } catch (IllegalArgumentException e2) {
            throw new s61("Failed to deserialize class: ".concat(string), r61Var, e2);
        } catch (NoSuchMethodException e3) {
            throw new s61("Object missing no args constructor: ".concat(string), r61Var, e3);
        } catch (ReflectiveOperationException e4) {
            throw new s61("Constructor or field is not accessible: ".concat(string), r61Var, e4);
        }
    }

    public static Object f(Bundle bundle, r61 r61Var) {
        Object obj;
        AbstractCollection hashSet;
        ClassLoader classLoader = t61.class.getClassLoader();
        Objects.requireNonNull(classLoader);
        bundle.setClassLoader(classLoader);
        int i = bundle.getInt("tag_class_type");
        String str = (String) b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
        if (str == null) {
            str = "unknown";
        }
        r61 r61Var2 = new r61(bundle, str, r61Var.b);
        try {
            switch (i) {
                case 0:
                    obj = bundle.get("tag_value");
                    if (obj == null) {
                        throw new s61("Bundle is missing the primitive value", r61Var2);
                    }
                    r61Var2.close();
                    return obj;
                case 1:
                    obj = c(bundle, r61Var2);
                    r61Var2.close();
                    return obj;
                case 2:
                    obj = d(bundle, r61Var2);
                    r61Var2.close();
                    return obj;
                case 3:
                    hashSet = new HashSet();
                    a(bundle, hashSet, r61Var2);
                    r61Var2.close();
                    return hashSet;
                case 4:
                    hashSet = new ArrayList();
                    a(bundle, hashSet, r61Var2);
                    r61Var2.close();
                    return hashSet;
                case 5:
                    obj = e(bundle, r61Var2);
                    r61Var2.close();
                    return obj;
                case 6:
                    Bundle bundle2 = bundle.getBundle("tag_value");
                    if (bundle2 == null) {
                        throw new s61("IconCompat bundle is null", r61Var2);
                    }
                    obj = IconCompat.a(bundle2);
                    if (obj == null) {
                        throw new s61("Failed to create IconCompat from bundle", r61Var2);
                    }
                    r61Var2.close();
                    return obj;
                case 7:
                    obj = b(bundle, r61Var2);
                    r61Var2.close();
                    return obj;
                case 8:
                    String string = bundle.getString("tag_value");
                    if (string == null) {
                        throw new s61("Class is missing the class name", r61Var2);
                    }
                    try {
                        obj = Class.forName(string);
                        r61Var2.close();
                        return obj;
                    } catch (ClassNotFoundException e) {
                        throw new s61("Class name is unknown: ".concat(string), r61Var2, e);
                    }
                case 9:
                    obj = bundle.getBinder("tag_value");
                    if (obj == null) {
                        throw new s61("Bundle is missing the binder", r61Var2);
                    }
                    r61Var2.close();
                    return obj;
                case 10:
                    obj = wm8.a(bundle);
                    r61Var2.close();
                    return obj;
                default:
                    throw new s61("Unsupported class type in bundle: " + i, r61Var2);
            }
        } catch (Throwable th) {
            try {
                r61Var2.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static Method g(Class cls, String str, r61 r61Var) {
        if (cls == null || cls == Object.class) {
            throw new s61("No method " + str + " in class " + cls, r61Var);
        }
        for (Method method : cls.getDeclaredMethods()) {
            if (method.getName().equals(str)) {
                method.setAccessible(true);
                return method;
            }
        }
        return g(cls.getSuperclass(), str, r61Var);
    }

    public static ArrayList h(Class cls) {
        ArrayList arrayList = new ArrayList();
        if (cls != null && cls != Object.class) {
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    arrayList.add(field);
                }
            }
            arrayList.addAll(h(cls.getSuperclass()));
        }
        return arrayList;
    }

    public static String i(Class cls) {
        String str = (String) a.get(cls);
        return str == null ? List.class.isAssignableFrom(cls) ? "<List>" : Map.class.isAssignableFrom(cls) ? "<Map>" : Set.class.isAssignableFrom(cls) ? "<Set>" : cls.getSimpleName() : str;
    }

    public static Bundle j(Collection collection, r61 r61Var) {
        Bundle bundle = new Bundle(2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            arrayList.add(o(it.next(), "<item " + i + ">", r61Var));
            i++;
        }
        bundle.putParcelableArrayList("tag_value", arrayList);
        return bundle;
    }

    public static Bundle k(Object obj, r61 r61Var) {
        Bundle bundle = new Bundle(3);
        bundle.putInt("tag_class_type", 7);
        try {
            bundle.putString("tag_value", (String) g(obj.getClass(), "name", r61Var).invoke(obj, null));
            bundle.putString("tag_class_name", obj.getClass().getName());
            return bundle;
        } catch (ReflectiveOperationException e) {
            throw new s61("Enum missing name method", r61Var, e);
        }
    }

    public static Bundle l(Map map, r61 r61Var) {
        Bundle bundle = new Bundle(2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        int i = 0;
        for (Map.Entry entry : map.entrySet()) {
            Bundle bundle2 = new Bundle(2);
            bundle2.putBundle("tag_1", o(entry.getKey(), "<key " + i + ">", r61Var));
            if (entry.getValue() != null) {
                bundle2.putBundle("tag_2", o(entry.getValue(), "<value " + i + ">", r61Var));
            }
            i++;
            arrayList.add(bundle2);
        }
        bundle.putInt("tag_class_type", 2);
        bundle.putParcelableArrayList("tag_value", arrayList);
        return bundle;
    }

    public static Bundle m(Object obj, r61 r61Var) {
        String name = obj.getClass().getName();
        try {
            obj.getClass().getDeclaredConstructor(null);
            ArrayList h = h(obj.getClass());
            Bundle bundle = new Bundle(h.size() + 2);
            bundle.putInt("tag_class_type", 5);
            bundle.putString("tag_class_name", name);
            int size = h.size();
            int i = 0;
            while (i < size) {
                Object obj2 = h.get(i);
                i++;
                Field field = (Field) obj2;
                field.setAccessible(true);
                String i2 = y50.i(field.getDeclaringClass().getName(), field.getName());
                try {
                    Object obj3 = field.get(obj);
                    if (obj3 != null) {
                        bundle.putParcelable(i2, o(obj3, field.getName(), r61Var));
                    }
                } catch (IllegalAccessException e) {
                    throw new s61("Field is not accessible: ".concat(i2), r61Var, e);
                }
            }
            return bundle;
        } catch (NoSuchMethodException e2) {
            throw new s61("Class to deserialize is missing a no args constructor: ".concat(name), r61Var, e2);
        }
    }

    public static Bundle n(Object obj, r61 r61Var) {
        Bundle bundle = new Bundle(2);
        bundle.putInt("tag_class_type", 0);
        if (obj instanceof Boolean) {
            bundle.putBoolean("tag_value", ((Boolean) obj).booleanValue());
            return bundle;
        }
        if (obj instanceof Byte) {
            bundle.putByte("tag_value", ((Byte) obj).byteValue());
            return bundle;
        }
        if (obj instanceof Character) {
            bundle.putChar("tag_value", ((Character) obj).charValue());
            return bundle;
        }
        if (obj instanceof Short) {
            bundle.putShort("tag_value", ((Short) obj).shortValue());
            return bundle;
        }
        if (obj instanceof Integer) {
            bundle.putInt("tag_value", ((Integer) obj).intValue());
            return bundle;
        }
        if (obj instanceof Long) {
            bundle.putLong("tag_value", ((Long) obj).longValue());
            return bundle;
        }
        if (obj instanceof Double) {
            bundle.putDouble("tag_value", ((Double) obj).doubleValue());
            return bundle;
        }
        if (obj instanceof Float) {
            bundle.putFloat("tag_value", ((Float) obj).floatValue());
            return bundle;
        }
        if (obj instanceof String) {
            bundle.putString("tag_value", (String) obj);
            return bundle;
        }
        if (!(obj instanceof Parcelable)) {
            throw new s61("Unsupported primitive type: ".concat(obj.getClass().getName()), r61Var);
        }
        bundle.putParcelable("tag_value", (Parcelable) obj);
        return bundle;
    }

    public static Bundle o(Object obj, String str, r61 r61Var) {
        Bundle n;
        Bundle bundle;
        ArrayDeque arrayDeque = r61Var.b;
        if (obj != null) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                if (((q61) it.next()).a == obj) {
                    throw new p61("Found cycle while bundling type ".concat(obj.getClass().getSimpleName()), r61Var);
                }
            }
        }
        r61 r61Var2 = new r61(obj, str, arrayDeque);
        try {
            if (obj == null) {
                throw new s61("Bundling of null object is not supported", r61Var2);
            }
            if (!(obj instanceof IconCompat)) {
                if ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof String) || (obj instanceof Parcelable)) {
                    n = n(obj, r61Var2);
                } else if (obj instanceof IInterface) {
                    IInterface iInterface = (IInterface) obj;
                    bundle = new Bundle(3);
                    String name = iInterface.getClass().getName();
                    bundle.putInt("tag_class_type", 1);
                    bundle.putBinder("tag_value", iInterface.asBinder());
                    bundle.putString("tag_class_name", name);
                } else if (obj instanceof IBinder) {
                    bundle = new Bundle(2);
                    bundle.putInt("tag_class_type", 9);
                    bundle.putBinder("tag_value", (IBinder) obj);
                } else if (obj instanceof Map) {
                    n = l((Map) obj, r61Var2);
                } else if (obj instanceof List) {
                    n = j((List) obj, r61Var2);
                    n.putInt("tag_class_type", 4);
                } else if (obj instanceof Set) {
                    n = j((Set) obj, r61Var2);
                    n.putInt("tag_class_type", 3);
                } else if (obj.getClass().isEnum()) {
                    n = k(obj, r61Var2);
                } else if (obj instanceof Class) {
                    bundle = new Bundle(2);
                    bundle.putInt("tag_class_type", 8);
                    bundle.putString("tag_value", ((Class) obj).getName());
                } else {
                    if (obj.getClass().isArray()) {
                        throw new s61("Object serializing contains an array, use a list or a set instead", r61Var2);
                    }
                    if (obj instanceof wm8) {
                        n = ((wm8) obj).b();
                        n.putInt("tag_class_type", 10);
                    } else {
                        n = m(obj, r61Var2);
                    }
                }
                r61Var2.close();
                return n;
            }
            bundle = new Bundle(2);
            bundle.putInt("tag_class_type", 6);
            bundle.putBundle("tag_value", ((IconCompat) obj).l());
            r61Var2.close();
            return bundle;
        } catch (Throwable th) {
            try {
                r61Var2.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
