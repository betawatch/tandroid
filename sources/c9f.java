// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c9f {
    public static final c9f c = new c9f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ng9 a = new ng9((byte) 2);

    public final u9f a(Class cls) {
        u9f l;
        Class cls2;
        Charset charset = e1f.a;
        if (cls == null) {
            b8d.i("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        u9f u9fVar = (u9f) concurrentHashMap.get(cls);
        if (u9fVar != null) {
            return u9fVar;
        }
        Class cls3 = caf.a;
        if (!l0f.class.isAssignableFrom(cls) && (cls2 = caf.a) != null && !cls2.isAssignableFrom(cls)) {
            zf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        p9f zzb = ((t5f) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (l0f.class.isAssignableFrom(cls)) {
                l = new v7f(caf.d, dye.a, zzb.a);
            } else {
                jcf jcfVar = caf.b;
                uxe uxeVar = dye.b;
                if (uxeVar == null) {
                    xob.c("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new v7f(jcfVar, uxeVar, zzb.a);
            }
        } else if (l0f.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? o7f.l(zzb, m8f.b, x3f.b, caf.d, dye.a, s6f.b) : o7f.l(zzb, m8f.b, x3f.b, caf.d, null, s6f.b);
        } else if ((zzb.d & 1) == 1) {
            q8f q8fVar = m8f.a;
            h4f h4fVar = x3f.a;
            jcf jcfVar2 = caf.b;
            uxe uxeVar2 = dye.b;
            if (uxeVar2 == null) {
                xob.c("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = o7f.l(zzb, q8fVar, h4fVar, jcfVar2, uxeVar2, s6f.a);
        } else {
            l = o7f.l(zzb, m8f.a, x3f.a, caf.c, null, s6f.a);
        }
        u9f u9fVar2 = (u9f) concurrentHashMap.putIfAbsent(cls, l);
        return u9fVar2 != null ? u9fVar2 : l;
    }
}
