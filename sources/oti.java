// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oti {
    public static final oti c = new oti();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final yhg a = new yhg((byte) 2);

    public final rti a(Class cls) {
        rti j;
        Class cls2;
        Charset charset = csi.a;
        if (cls == null) {
            tag.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        rti rtiVar = (rti) concurrentHashMap.get(cls);
        if (rtiVar != null) {
            return rtiVar;
        }
        Class cls3 = sti.a;
        if (!tri.class.isAssignableFrom(cls) && (cls2 = sti.a) != null && !cls2.isAssignableFrom(cls)) {
            ld6.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        qti zzb = ((ysi) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (tri.class.isAssignableFrom(cls)) {
                j = new kti(sti.c, nri.a, zzb.a);
            } else {
                bui buiVar = sti.b;
                mri mriVar = nri.b;
                if (mriVar == null) {
                    fce.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                j = new kti(buiVar, mriVar, zzb.a);
            }
        } else if (tri.class.isAssignableFrom(cls)) {
            if (zzb.a() - 1 != 1) {
                int i = mti.a;
                usi usiVar = wsi.b;
                bui buiVar2 = sti.c;
                mri mriVar2 = nri.a;
                int i2 = ati.a;
                j = jti.j(zzb, usiVar, buiVar2, mriVar2);
            } else {
                int i3 = mti.a;
                usi usiVar2 = wsi.b;
                bui buiVar3 = sti.c;
                int i4 = ati.a;
                j = jti.j(zzb, usiVar2, buiVar3, null);
            }
        } else if (zzb.a() - 1 != 1) {
            int i5 = mti.a;
            ssi ssiVar = wsi.a;
            bui buiVar4 = sti.b;
            mri mriVar3 = nri.b;
            if (mriVar3 == null) {
                fce.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            int i6 = ati.a;
            j = jti.j(zzb, ssiVar, buiVar4, mriVar3);
        } else {
            int i7 = mti.a;
            ssi ssiVar2 = wsi.a;
            bui buiVar5 = sti.b;
            int i8 = ati.a;
            j = jti.j(zzb, ssiVar2, buiVar5, null);
        }
        rti rtiVar2 = (rti) concurrentHashMap.putIfAbsent(cls, j);
        return rtiVar2 == null ? j : rtiVar2;
    }
}
