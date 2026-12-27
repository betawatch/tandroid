// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rwb {
    public static final rwb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        rwb rwbVar = new rwb();
        rwbVar.a = true;
        rwbVar.b = true;
        rwbVar.c = false;
        rwbVar.d = false;
        e = rwbVar;
        rwbVar.a = true;
        rwbVar.b = true;
        rwbVar.c = false;
        rwbVar.d = false;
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
