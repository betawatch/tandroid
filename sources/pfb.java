// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pfb {
    public static final pfb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        pfb pfbVar = new pfb();
        pfbVar.a = true;
        pfbVar.b = true;
        pfbVar.c = false;
        pfbVar.d = false;
        e = pfbVar;
        pfbVar.a = true;
        pfbVar.b = true;
        pfbVar.c = false;
        pfbVar.d = false;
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
