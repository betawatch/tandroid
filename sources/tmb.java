// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tmb {
    public static final tmb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        tmb tmbVar = new tmb();
        tmbVar.a = true;
        tmbVar.b = true;
        tmbVar.c = false;
        tmbVar.d = false;
        e = tmbVar;
        tmbVar.a = true;
        tmbVar.b = true;
        tmbVar.c = false;
        tmbVar.d = false;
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
