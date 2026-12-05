// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ikb {
    public static final ikb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        ikb ikbVar = new ikb();
        ikbVar.a = true;
        ikbVar.b = true;
        ikbVar.c = false;
        ikbVar.d = false;
        e = ikbVar;
        ikbVar.a = true;
        ikbVar.b = true;
        ikbVar.c = false;
        ikbVar.d = false;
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
