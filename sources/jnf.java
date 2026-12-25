// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jnf {
    public static final jnf c = new jnf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final bw6 a = new bw6((byte) 1);

    public final bof a(Class cls) {
        bof l;
        Class cls2;
        Charset charset = lff.a;
        if (cls == null) {
            pod.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        bof bofVar = (bof) concurrentHashMap.get(cls);
        if (bofVar != null) {
            return bofVar;
        }
        Class cls3 = jof.a;
        if (!sef.class.isAssignableFrom(cls) && (cls2 = jof.a) != null && !cls2.isAssignableFrom(cls)) {
            to6.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        wnf zzb = ((akf) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (sef.class.isAssignableFrom(cls)) {
                l = new dmf(jof.d, kcf.a, zzb.a);
            } else {
                qqf qqfVar = jof.b;
                bcf bcfVar = kcf.b;
                if (bcfVar == null) {
                    qac.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new dmf(qqfVar, bcfVar, zzb.a);
            }
        } else if (sef.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? wlf.l(zzb, umf.b, eif.b, jof.d, kcf.a, zkf.b) : wlf.l(zzb, umf.b, eif.b, jof.d, null, zkf.b);
        } else if ((zzb.d & 1) == 1) {
            ymf ymfVar = umf.a;
            oif oifVar = eif.a;
            qqf qqfVar2 = jof.b;
            bcf bcfVar2 = kcf.b;
            if (bcfVar2 == null) {
                qac.g("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = wlf.l(zzb, ymfVar, oifVar, qqfVar2, bcfVar2, zkf.a);
        } else {
            l = wlf.l(zzb, umf.a, eif.a, jof.c, null, zkf.a);
        }
        bof bofVar2 = (bof) concurrentHashMap.putIfAbsent(cls, l);
        return bofVar2 != null ? bofVar2 : l;
    }
}
