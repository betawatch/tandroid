// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fnb {
    public static final fnb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        fnb fnbVar = new fnb();
        fnbVar.a = true;
        fnbVar.b = true;
        fnbVar.c = false;
        fnbVar.d = false;
        e = fnbVar;
        fnbVar.a = true;
        fnbVar.b = true;
        fnbVar.c = false;
        fnbVar.d = false;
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
