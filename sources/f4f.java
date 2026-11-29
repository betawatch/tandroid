// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f4f {
    public static final f4f c = new f4f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final rk6 a = new rk6((byte) 1);

    public final x4f a(Class cls) {
        x4f l;
        Class cls2;
        Charset charset = gwe.a;
        if (cls == null) {
            w3d.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        x4f x4fVar = (x4f) concurrentHashMap.get(cls);
        if (x4fVar != null) {
            return x4fVar;
        }
        Class cls3 = f5f.a;
        if (!nve.class.isAssignableFrom(cls) && (cls2 = f5f.a) != null && !cls2.isAssignableFrom(cls)) {
            no5.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        s4f zzb = ((v0f) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (nve.class.isAssignableFrom(cls)) {
                l = new y2f(f5f.d, fte.a, zzb.a);
            } else {
                m7f m7fVar = f5f.b;
                wse wseVar = fte.b;
                if (wseVar == null) {
                    okb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new y2f(m7fVar, wseVar, zzb.a);
            }
        } else if (nve.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? r2f.l(zzb, p3f.b, zye.b, f5f.d, fte.a, u1f.b) : r2f.l(zzb, p3f.b, zye.b, f5f.d, null, u1f.b);
        } else if ((zzb.d & 1) == 1) {
            t3f t3fVar = p3f.a;
            jze jzeVar = zye.a;
            m7f m7fVar2 = f5f.b;
            wse wseVar2 = fte.b;
            if (wseVar2 == null) {
                okb.g("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = r2f.l(zzb, t3fVar, jzeVar, m7fVar2, wseVar2, u1f.a);
        } else {
            l = r2f.l(zzb, p3f.a, zye.a, f5f.c, null, u1f.a);
        }
        x4f x4fVar2 = (x4f) concurrentHashMap.putIfAbsent(cls, l);
        return x4fVar2 != null ? x4fVar2 : l;
    }
}
