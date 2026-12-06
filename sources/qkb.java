// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qkb {
    public static final qkb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        qkb qkbVar = new qkb();
        qkbVar.a = true;
        qkbVar.b = true;
        qkbVar.c = false;
        qkbVar.d = false;
        e = qkbVar;
        qkbVar.a = true;
        qkbVar.b = true;
        qkbVar.c = false;
        qkbVar.d = false;
    }

    public static String a(String str, Class cls, boolean z) {
        if (cls == null) {
            return "ANONYMOUS";
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(a(componentType.getName(), componentType, z));
            stringBuffer.append("[]");
            return stringBuffer.toString();
        }
        if (!z) {
            return str.replace('$', '.');
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf != -1) {
            str = str.substring(lastIndexOf + 1);
        }
        return str.replace('$', '.');
    }
}
