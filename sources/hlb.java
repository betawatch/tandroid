// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hlb {
    public static final hlb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        hlb hlbVar = new hlb();
        hlbVar.a = true;
        hlbVar.b = true;
        hlbVar.c = false;
        hlbVar.d = false;
        e = hlbVar;
        hlbVar.a = true;
        hlbVar.b = true;
        hlbVar.c = false;
        hlbVar.d = false;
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
