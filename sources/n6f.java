// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n6f {
    public static final n6f c = new n6f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final yl6 a = new yl6((byte) 1);

    public final f7f a(Class cls) {
        f7f l;
        Class cls2;
        Charset charset = pye.a;
        if (cls == null) {
            s5d.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        f7f f7fVar = (f7f) concurrentHashMap.get(cls);
        if (f7fVar != null) {
            return f7fVar;
        }
        Class cls3 = n7f.a;
        if (!wxe.class.isAssignableFrom(cls) && (cls2 = n7f.a) != null && !cls2.isAssignableFrom(cls)) {
            ue6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        a7f zzb = ((e3f) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (wxe.class.isAssignableFrom(cls)) {
                l = new g5f(n7f.d, ove.a, zzb.a);
            } else {
                u9f u9fVar = n7f.b;
                fve fveVar = ove.b;
                if (fveVar == null) {
                    qmb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new g5f(u9fVar, fveVar, zzb.a);
            }
        } else if (wxe.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? z4f.l(zzb, x5f.b, i1f.b, n7f.d, ove.a, d4f.b) : z4f.l(zzb, x5f.b, i1f.b, n7f.d, null, d4f.b);
        } else if ((zzb.d & 1) == 1) {
            b6f b6fVar = x5f.a;
            s1f s1fVar = i1f.a;
            u9f u9fVar2 = n7f.b;
            fve fveVar2 = ove.b;
            if (fveVar2 == null) {
                qmb.g("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = z4f.l(zzb, b6fVar, s1fVar, u9fVar2, fveVar2, d4f.a);
        } else {
            l = z4f.l(zzb, x5f.a, i1f.a, n7f.c, null, d4f.a);
        }
        f7f f7fVar2 = (f7f) concurrentHashMap.putIfAbsent(cls, l);
        return f7fVar2 != null ? f7fVar2 : l;
    }
}
