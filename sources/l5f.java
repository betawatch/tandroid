// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class l5f {
    public static final l5f c = new l5f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final al6 a = new al6((byte) 1);

    public final d6f a(Class cls) {
        d6f l;
        Class cls2;
        Charset charset = nxe.a;
        if (cls == null) {
            p4d.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        d6f d6fVar = (d6f) concurrentHashMap.get(cls);
        if (d6fVar != null) {
            return d6fVar;
        }
        Class cls3 = l6f.a;
        if (!uwe.class.isAssignableFrom(cls) && (cls2 = l6f.a) != null && !cls2.isAssignableFrom(cls)) {
            wd6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        y5f zzb = ((c2f) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (uwe.class.isAssignableFrom(cls)) {
                l = new e4f(l6f.d, mue.a, zzb.a);
            } else {
                s8f s8fVar = l6f.b;
                due dueVar = mue.b;
                if (dueVar == null) {
                    llb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new e4f(s8fVar, dueVar, zzb.a);
            }
        } else if (uwe.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? x3f.l(zzb, v4f.b, g0f.b, l6f.d, mue.a, b3f.b) : x3f.l(zzb, v4f.b, g0f.b, l6f.d, null, b3f.b);
        } else if ((zzb.d & 1) == 1) {
            z4f z4fVar = v4f.a;
            q0f q0fVar = g0f.a;
            s8f s8fVar2 = l6f.b;
            due dueVar2 = mue.b;
            if (dueVar2 == null) {
                llb.g("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = x3f.l(zzb, z4fVar, q0fVar, s8fVar2, dueVar2, b3f.a);
        } else {
            l = x3f.l(zzb, v4f.a, g0f.a, l6f.c, null, b3f.a);
        }
        d6f d6fVar2 = (d6f) concurrentHashMap.putIfAbsent(cls, l);
        return d6fVar2 != null ? d6fVar2 : l;
    }
}
