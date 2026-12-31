// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ufb {
    public static final ufb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        ufb ufbVar = new ufb();
        ufbVar.a = true;
        ufbVar.b = true;
        ufbVar.c = false;
        ufbVar.d = false;
        e = ufbVar;
        ufbVar.a = true;
        ufbVar.b = true;
        ufbVar.c = false;
        ufbVar.d = false;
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
