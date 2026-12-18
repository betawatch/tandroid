// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oc9 {
    public static final oc9 c = new oc9();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final sud a = new sud((byte) 1);

    public final vaa a(Class cls) {
        fe4 fe4Var;
        vaa w;
        Class cls2;
        e36.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        vaa vaaVar = (vaa) concurrentHashMap.get(cls);
        if (vaaVar != null) {
            return vaaVar;
        }
        Class cls3 = yaa.a;
        if (!d35.class.isAssignableFrom(cls) && (cls2 = yaa.a) != null && !cls2.isAssignableFrom(cls)) {
            nn6.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        wi9 a = ((gw6) this.a.b).a(cls);
        if ((a.d & 2) == 2) {
            if (d35.class.isAssignableFrom(cls)) {
                w = new vi7(yaa.c, ge4.a, a.a);
            } else {
                tsc tscVar = yaa.b;
                fe4 fe4Var2 = ge4.b;
                if (fe4Var2 == null) {
                    wzb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new vi7(tscVar, fe4Var2, a.a);
            }
        } else if (d35.class.isAssignableFrom(cls)) {
            w = yh7.w(a, ly7.b, fj6.b, yaa.c, wz8.F(a.a()) != 1 ? ge4.a : null, mw6.b);
        } else {
            ky7 ky7Var = ly7.a;
            ej6 ej6Var = fj6.a;
            tsc tscVar2 = yaa.b;
            if (wz8.F(a.a()) != 1) {
                fe4 fe4Var3 = ge4.b;
                if (fe4Var3 == null) {
                    wzb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                fe4Var = fe4Var3;
            } else {
                fe4Var = null;
            }
            w = yh7.w(a, ky7Var, ej6Var, tscVar2, fe4Var, mw6.a);
        }
        vaa vaaVar2 = (vaa) concurrentHashMap.putIfAbsent(cls, w);
        return vaaVar2 != null ? vaaVar2 : w;
    }
}
