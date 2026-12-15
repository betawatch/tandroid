// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dnb {
    public static final dnb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        dnb dnbVar = new dnb();
        dnbVar.a = true;
        dnbVar.b = true;
        dnbVar.c = false;
        dnbVar.d = false;
        e = dnbVar;
        dnbVar.a = true;
        dnbVar.b = true;
        dnbVar.c = false;
        dnbVar.d = false;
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
