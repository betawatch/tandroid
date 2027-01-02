// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i9i {
    public static final i9i c = new i9i();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final pk6 a = new pk6((byte) 1);

    public final aai a(Class cls) {
        aai l;
        Class cls2;
        Charset charset = i1i.a;
        if (cls == null) {
            tag.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        aai aaiVar = (aai) concurrentHashMap.get(cls);
        if (aaiVar != null) {
            return aaiVar;
        }
        Class cls3 = iai.a;
        if (!p0i.class.isAssignableFrom(cls) && (cls2 = iai.a) != null && !cls2.isAssignableFrom(cls)) {
            ld6.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        v9i zzb = ((w5i) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (p0i.class.isAssignableFrom(cls)) {
                l = new a8i(iai.d, hyh.a, zzb.a);
            } else {
                oci ociVar = iai.b;
                yxh yxhVar = hyh.b;
                if (yxhVar == null) {
                    fce.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new a8i(ociVar, yxhVar, zzb.a);
            }
        } else if (p0i.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? s7i.l(zzb, s8i.b, b4i.b, iai.d, hyh.a, v6i.b) : s7i.l(zzb, s8i.b, b4i.b, iai.d, null, v6i.b);
        } else if ((zzb.d & 1) == 1) {
            w8i w8iVar = s8i.a;
            l4i l4iVar = b4i.a;
            oci ociVar2 = iai.b;
            yxh yxhVar2 = hyh.b;
            if (yxhVar2 == null) {
                fce.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = s7i.l(zzb, w8iVar, l4iVar, ociVar2, yxhVar2, v6i.a);
        } else {
            l = s7i.l(zzb, s8i.a, b4i.a, iai.c, null, v6i.a);
        }
        aai aaiVar2 = (aai) concurrentHashMap.putIfAbsent(cls, l);
        return aaiVar2 != null ? aaiVar2 : l;
    }
}
