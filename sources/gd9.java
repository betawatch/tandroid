// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gd9 {
    public static final gd9 c = new gd9();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final wvd a = new wvd((byte) 1);

    public final jba a(Class cls) {
        hf4 hf4Var;
        jba w;
        Class cls2;
        i46.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        jba jbaVar = (jba) concurrentHashMap.get(cls);
        if (jbaVar != null) {
            return jbaVar;
        }
        Class cls3 = mba.a;
        if (!f45.class.isAssignableFrom(cls) && (cls2 = mba.a) != null && !cls2.isAssignableFrom(cls)) {
            to6.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        qj9 a = ((ox6) this.a.b).a(cls);
        if ((a.d & 2) == 2) {
            if (f45.class.isAssignableFrom(cls)) {
                w = new rj7(mba.c, if4.a, a.a);
            } else {
                stc stcVar = mba.b;
                hf4 hf4Var2 = if4.b;
                if (hf4Var2 == null) {
                    qac.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new rj7(stcVar, hf4Var2, a.a);
            }
        } else if (f45.class.isAssignableFrom(cls)) {
            w = vi7.w(a, jz7.b, mk6.b, mba.c, k09.F(a.a()) != 1 ? if4.a : null, tx6.b);
        } else {
            iz7 iz7Var = jz7.a;
            lk6 lk6Var = mk6.a;
            stc stcVar2 = mba.b;
            if (k09.F(a.a()) != 1) {
                hf4 hf4Var3 = if4.b;
                if (hf4Var3 == null) {
                    qac.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                hf4Var = hf4Var3;
            } else {
                hf4Var = null;
            }
            w = vi7.w(a, iz7Var, lk6Var, stcVar2, hf4Var, tx6.a);
        }
        jba jbaVar2 = (jba) concurrentHashMap.putIfAbsent(cls, w);
        return jbaVar2 != null ? jbaVar2 : w;
    }
}
