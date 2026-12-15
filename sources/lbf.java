// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lbf {
    public static final lbf c = new lbf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ui9 a = new ui9((byte) 2);

    public final dcf a(Class cls) {
        dcf l;
        Class cls2;
        Charset charset = m3f.a;
        if (cls == null) {
            oad.f("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        dcf dcfVar = (dcf) concurrentHashMap.get(cls);
        if (dcfVar != null) {
            return dcfVar;
        }
        Class cls3 = lcf.a;
        if (!t2f.class.isAssignableFrom(cls) && (cls2 = lcf.a) != null && !cls2.isAssignableFrom(cls)) {
            ei6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        ybf zzb = ((b8f) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (t2f.class.isAssignableFrom(cls)) {
                l = new faf(lcf.d, l0f.a, zzb.a);
            } else {
                sef sefVar = lcf.b;
                c0f c0fVar = l0f.b;
                if (c0fVar == null) {
                    irb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new faf(sefVar, c0fVar, zzb.a);
            }
        } else if (t2f.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? x9f.l(zzb, vaf.b, f6f.b, lcf.d, l0f.a, a9f.b) : x9f.l(zzb, vaf.b, f6f.b, lcf.d, null, a9f.b);
        } else if ((zzb.d & 1) == 1) {
            zaf zafVar = vaf.a;
            p6f p6fVar = f6f.a;
            sef sefVar2 = lcf.b;
            c0f c0fVar2 = l0f.b;
            if (c0fVar2 == null) {
                irb.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = x9f.l(zzb, zafVar, p6fVar, sefVar2, c0fVar2, a9f.a);
        } else {
            l = x9f.l(zzb, vaf.a, f6f.a, lcf.c, null, a9f.a);
        }
        dcf dcfVar2 = (dcf) concurrentHashMap.putIfAbsent(cls, l);
        return dcfVar2 != null ? dcfVar2 : l;
    }
}
