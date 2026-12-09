// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mlb {
    public static final mlb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        mlb mlbVar = new mlb();
        mlbVar.a = true;
        mlbVar.b = true;
        mlbVar.c = false;
        mlbVar.d = false;
        e = mlbVar;
        mlbVar.a = true;
        mlbVar.b = true;
        mlbVar.c = false;
        mlbVar.d = false;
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
