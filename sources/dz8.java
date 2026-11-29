// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dz8 {
    public static final dz8 c = new dz8();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final jcd a = new jcd((byte) 1);

    public final yw9 a(Class cls) {
        z84 z84Var;
        yw9 w;
        Class cls2;
        kt5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        yw9 yw9Var = (yw9) concurrentHashMap.get(cls);
        if (yw9Var != null) {
            return yw9Var;
        }
        Class cls3 = bx9.a;
        if (!bw4.class.isAssignableFrom(cls) && (cls2 = bx9.a) != null && !cls2.isAssignableFrom(cls)) {
            no5.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        k59 a = ((dm6) this.a.b).a(cls);
        if ((a.d & 2) == 2) {
            if (bw4.class.isAssignableFrom(cls)) {
                w = new s87(bx9.c, a94.a, a.a);
            } else {
                vcc vccVar = bx9.b;
                z84 z84Var2 = a94.b;
                if (z84Var2 == null) {
                    okb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new s87(vccVar, z84Var2, a.a);
            }
        } else if (bw4.class.isAssignableFrom(cls)) {
            w = w77.w(a, zn7.b, g96.b, bx9.c, um8.F(a.a()) != 1 ? a94.a : null, im6.b);
        } else {
            yn7 yn7Var = zn7.a;
            f96 f96Var = g96.a;
            vcc vccVar2 = bx9.b;
            if (um8.F(a.a()) != 1) {
                z84 z84Var3 = a94.b;
                if (z84Var3 == null) {
                    okb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                z84Var = z84Var3;
            } else {
                z84Var = null;
            }
            w = w77.w(a, yn7Var, f96Var, vccVar2, z84Var, im6.a);
        }
        yw9 yw9Var2 = (yw9) concurrentHashMap.putIfAbsent(cls, w);
        return yw9Var2 != null ? yw9Var2 : w;
    }
}
