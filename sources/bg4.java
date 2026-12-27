// default package

import java.util.Hashtable;
import java.util.StringTokenizer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bg4 {
    public static final Hashtable b;
    public static final Object[] c;
    public static /* synthetic */ Class d;
    public final ClassLoader a;

    static {
        Hashtable hashtable = new Hashtable();
        b = hashtable;
        hashtable.put("void", Void.TYPE);
        hashtable.put("boolean", Boolean.TYPE);
        hashtable.put("byte", Byte.TYPE);
        hashtable.put("char", Character.TYPE);
        hashtable.put("short", Short.TYPE);
        hashtable.put("int", Integer.TYPE);
        hashtable.put("long", Long.TYPE);
        hashtable.put("float", Float.TYPE);
        hashtable.put("double", Double.TYPE);
        c = new Object[0];
    }

    public bg4(Class cls, String str) {
        this.a = cls.getClassLoader();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 5 */
    public static Class a(ClassLoader classLoader, String str) {
        if (str.equals("*")) {
            return null;
        }
        Class cls = (Class) b.get(str);
        if (cls != null) {
            return cls;
        }
        try {
            return classLoader == null ? Class.forName(str) : Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            Class<ClassNotFoundException> cls2 = d;
            if (cls2 == null) {
                cls2 = ClassNotFoundException.class;
                d = cls2;
            }
            return cls2;
        }
    }

    public static e4f b(yo4 yo4Var, Object obj, Object obj2) {
        return new e4f(yo4Var, obj, obj2, c);
    }

    public static e4f c(yo4 yo4Var, Object obj, Object obj2, Object obj3) {
        return new e4f(yo4Var, obj, obj2, new Object[]{obj3});
    }

    public final la d(String str, String str2, String str3, String str4, String str5) {
        ClassLoader classLoader = this.a;
        Class a = a(classLoader, str2);
        StringTokenizer stringTokenizer = new StringTokenizer(str3, ":");
        int countTokens = stringTokenizer.countTokens();
        Class[] clsArr = new Class[countTokens];
        for (int i = 0; i < countTokens; i++) {
            clsArr[i] = a(classLoader, stringTokenizer.nextToken());
        }
        StringTokenizer stringTokenizer2 = new StringTokenizer(str4, ":");
        int countTokens2 = stringTokenizer2.countTokens();
        String[] strArr = new String[countTokens2];
        for (int i2 = 0; i2 < countTokens2; i2++) {
            strArr[i2] = stringTokenizer2.nextToken();
        }
        StringTokenizer stringTokenizer3 = new StringTokenizer("", ":");
        int countTokens3 = stringTokenizer3.countTokens();
        Class[] clsArr2 = new Class[countTokens3];
        for (int i3 = 0; i3 < countTokens3; i3++) {
            clsArr2[i3] = a(classLoader, stringTokenizer3.nextToken());
        }
        Class a2 = a(classLoader, str5);
        la laVar = new la((byte) 2);
        laVar.b = 1;
        laVar.c = str;
        laVar.e = a;
        laVar.g = clsArr;
        laVar.h = a2;
        return laVar;
    }

    public final yo4 e(la laVar) {
        yo4 yo4Var = new yo4((byte) 11, false);
        yo4Var.b = laVar;
        return yo4Var;
    }
}
