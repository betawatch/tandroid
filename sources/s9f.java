// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class s9f {
    public static final s9f c = new s9f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final no6 a = new no6((byte) 1);

    public final kaf a(Class cls) {
        kaf l;
        Class cls2;
        Charset charset = t1f.a;
        if (cls == null) {
            t8d.i("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        kaf kafVar = (kaf) concurrentHashMap.get(cls);
        if (kafVar != null) {
            return kafVar;
        }
        Class cls3 = taf.a;
        if (!a1f.class.isAssignableFrom(cls) && (cls2 = taf.a) != null && !cls2.isAssignableFrom(cls)) {
            ih6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        faf zzb = ((i6f) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (a1f.class.isAssignableFrom(cls)) {
                l = new m8f(taf.d, sye.a, zzb.a);
            } else {
                adf adfVar = taf.b;
                jye jyeVar = sye.b;
                if (jyeVar == null) {
                    xpb.d("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new m8f(adfVar, jyeVar, zzb.a);
            }
        } else if (a1f.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? e8f.l(zzb, c9f.b, m4f.b, taf.d, sye.a, h7f.b) : e8f.l(zzb, c9f.b, m4f.b, taf.d, null, h7f.b);
        } else if ((zzb.d & 1) == 1) {
            g9f g9fVar = c9f.a;
            w4f w4fVar = m4f.a;
            adf adfVar2 = taf.b;
            jye jyeVar2 = sye.b;
            if (jyeVar2 == null) {
                xpb.d("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = e8f.l(zzb, g9fVar, w4fVar, adfVar2, jyeVar2, h7f.a);
        } else {
            l = e8f.l(zzb, c9f.a, m4f.a, taf.c, null, h7f.a);
        }
        kaf kafVar2 = (kaf) concurrentHashMap.putIfAbsent(cls, l);
        return kafVar2 != null ? kafVar2 : l;
    }
}
