// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class m7f {
    public static final m7f c = new m7f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final hf9 a = new hf9((byte) 2);

    public final e8f a(Class cls) {
        e8f l;
        Class cls2;
        Charset charset = nze.a;
        if (cls == null) {
            g7d.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        e8f e8fVar = (e8f) concurrentHashMap.get(cls);
        if (e8fVar != null) {
            return e8fVar;
        }
        Class cls3 = n8f.a;
        if (!uye.class.isAssignableFrom(cls) && (cls2 = n8f.a) != null && !cls2.isAssignableFrom(cls)) {
            nf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        z7f zzb = ((c4f) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (uye.class.isAssignableFrom(cls)) {
                l = new f6f(n8f.d, mwe.a, zzb.a);
            } else {
                uaf uafVar = n8f.b;
                dwe dweVar = mwe.b;
                if (dweVar == null) {
                    jnb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new f6f(uafVar, dweVar, zzb.a);
            }
        } else if (uye.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? y5f.l(zzb, w6f.b, g2f.b, n8f.d, mwe.a, b5f.b) : y5f.l(zzb, w6f.b, g2f.b, n8f.d, null, b5f.b);
        } else if ((zzb.d & 1) == 1) {
            a7f a7fVar = w6f.a;
            q2f q2fVar = g2f.a;
            uaf uafVar2 = n8f.b;
            dwe dweVar2 = mwe.b;
            if (dweVar2 == null) {
                jnb.g("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = y5f.l(zzb, a7fVar, q2fVar, uafVar2, dweVar2, b5f.a);
        } else {
            l = y5f.l(zzb, w6f.a, g2f.a, n8f.c, null, b5f.a);
        }
        e8f e8fVar2 = (e8f) concurrentHashMap.putIfAbsent(cls, l);
        return e8fVar2 != null ? e8fVar2 : l;
    }
}
