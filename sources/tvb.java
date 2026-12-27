// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tvb {
    public static final tvb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        tvb tvbVar = new tvb();
        tvbVar.a = true;
        tvbVar.b = true;
        tvbVar.c = false;
        tvbVar.d = false;
        e = tvbVar;
        tvbVar.a = true;
        tvbVar.b = true;
        tvbVar.c = false;
        tvbVar.d = false;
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
