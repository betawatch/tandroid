// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class uy8 {
    public static final uy8 c = new uy8();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final wbd a = new wbd((byte) 1);

    public final ow9 a(Class cls) {
        f84 f84Var;
        ow9 w;
        Class cls2;
        ps5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        ow9 ow9Var = (ow9) concurrentHashMap.get(cls);
        if (ow9Var != null) {
            return ow9Var;
        }
        Class cls3 = rw9.a;
        if (!gv4.class.isAssignableFrom(cls) && (cls2 = rw9.a) != null && !cls2.isAssignableFrom(cls)) {
            kr5.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        d59 a = ((il6) this.a.b).a(cls);
        if ((a.d & 2) == 2) {
            if (gv4.class.isAssignableFrom(cls)) {
                w = new y77(rw9.c, g84.a, a.a);
            } else {
                kcc kccVar = rw9.b;
                f84 f84Var2 = g84.b;
                if (f84Var2 == null) {
                    wtb.i("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new y77(kccVar, f84Var2, a.a);
            }
        } else if (gv4.class.isAssignableFrom(cls)) {
            w = c77.w(a, en7.b, l86.b, rw9.c, km8.F(a.a()) != 1 ? g84.a : null, nl6.b);
        } else {
            dn7 dn7Var = en7.a;
            k86 k86Var = l86.a;
            kcc kccVar2 = rw9.b;
            if (km8.F(a.a()) != 1) {
                f84 f84Var3 = g84.b;
                if (f84Var3 == null) {
                    wtb.i("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                f84Var = f84Var3;
            } else {
                f84Var = null;
            }
            w = c77.w(a, dn7Var, k86Var, kccVar2, f84Var, nl6.a);
        }
        ow9 ow9Var2 = (ow9) concurrentHashMap.putIfAbsent(cls, w);
        return ow9Var2 != null ? ow9Var2 : w;
    }
}
