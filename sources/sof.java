// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sof {
    public static final sof c = new sof();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ew6 a = new ew6((byte) 1);

    public final kpf a(Class cls) {
        kpf l;
        Class cls2;
        Charset charset = ugf.a;
        if (cls == null) {
            uod.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        kpf kpfVar = (kpf) concurrentHashMap.get(cls);
        if (kpfVar != null) {
            return kpfVar;
        }
        Class cls3 = spf.a;
        if (!bgf.class.isAssignableFrom(cls) && (cls2 = spf.a) != null && !cls2.isAssignableFrom(cls)) {
            wo6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        fpf zzb = ((jlf) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (bgf.class.isAssignableFrom(cls)) {
                l = new mnf(spf.d, tdf.a, zzb.a);
            } else {
                zrf zrfVar = spf.b;
                kdf kdfVar = tdf.b;
                if (kdfVar == null) {
                    w5c.h("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new mnf(zrfVar, kdfVar, zzb.a);
            }
        } else if (bgf.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? enf.l(zzb, dof.b, njf.b, spf.d, tdf.a, imf.b) : enf.l(zzb, dof.b, njf.b, spf.d, null, imf.b);
        } else if ((zzb.d & 1) == 1) {
            hof hofVar = dof.a;
            xjf xjfVar = njf.a;
            zrf zrfVar2 = spf.b;
            kdf kdfVar2 = tdf.b;
            if (kdfVar2 == null) {
                w5c.h("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = enf.l(zzb, hofVar, xjfVar, zrfVar2, kdfVar2, imf.a);
        } else {
            l = enf.l(zzb, dof.a, njf.a, spf.c, null, imf.a);
        }
        kpf kpfVar2 = (kpf) concurrentHashMap.putIfAbsent(cls, l);
        return kpfVar2 != null ? kpfVar2 : l;
    }
}
