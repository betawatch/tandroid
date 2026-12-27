// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k6h {
    public static final k6h c = new k6h();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final vv6 a = new vv6((byte) 1);

    public final c7h a(Class cls) {
        c7h l;
        Class cls2;
        Charset charset = lyg.a;
        if (cls == null) {
            j9f.i("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        c7h c7hVar = (c7h) concurrentHashMap.get(cls);
        if (c7hVar != null) {
            return c7hVar;
        }
        Class cls3 = j7h.a;
        if (!sxg.class.isAssignableFrom(cls) && (cls2 = j7h.a) != null && !cls2.isAssignableFrom(cls)) {
            no6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        x6h zzb = ((a3h) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (sxg.class.isAssignableFrom(cls)) {
                l = new d5h(j7h.d, kvg.a, zzb.a);
            } else {
                q9h q9hVar = j7h.b;
                bvg bvgVar = kvg.b;
                if (bvgVar == null) {
                    ujd.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new d5h(q9hVar, bvgVar, zzb.a);
            }
        } else if (sxg.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? w4h.l(zzb, v5h.b, e1h.b, j7h.d, kvg.a, z3h.b) : w4h.l(zzb, v5h.b, e1h.b, j7h.d, null, z3h.b);
        } else if ((zzb.d & 1) == 1) {
            y5h y5hVar = v5h.a;
            o1h o1hVar = e1h.a;
            q9h q9hVar2 = j7h.b;
            bvg bvgVar2 = kvg.b;
            if (bvgVar2 == null) {
                ujd.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = w4h.l(zzb, y5hVar, o1hVar, q9hVar2, bvgVar2, z3h.a);
        } else {
            l = w4h.l(zzb, v5h.a, e1h.a, j7h.c, null, z3h.a);
        }
        c7h c7hVar2 = (c7h) concurrentHashMap.putIfAbsent(cls, l);
        return c7hVar2 != null ? c7hVar2 : l;
    }
}
