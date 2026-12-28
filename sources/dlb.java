// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dlb {
    public static final dlb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        dlb dlbVar = new dlb();
        dlbVar.a = true;
        dlbVar.b = true;
        dlbVar.c = false;
        dlbVar.d = false;
        e = dlbVar;
        dlbVar.a = true;
        dlbVar.b = true;
        dlbVar.c = false;
        dlbVar.d = false;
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
