// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qii {
    public static final qii c = new qii();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final u6g a = new u6g((byte) 2);

    public final tii a(Class cls) {
        tii j;
        Class cls2;
        Charset charset = ehi.a;
        if (cls == null) {
            i1g.h("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        tii tiiVar = (tii) concurrentHashMap.get(cls);
        if (tiiVar != null) {
            return tiiVar;
        }
        Class cls3 = uii.a;
        if (!vgi.class.isAssignableFrom(cls) && (cls2 = uii.a) != null && !cls2.isAssignableFrom(cls)) {
            ji6.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        sii zzb = ((aii) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (vgi.class.isAssignableFrom(cls)) {
                j = new mii(uii.c, pgi.a, zzb.a);
            } else {
                dji djiVar = uii.b;
                ogi ogiVar = pgi.b;
                if (ogiVar == null) {
                    vce.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                j = new mii(djiVar, ogiVar, zzb.a);
            }
        } else if (vgi.class.isAssignableFrom(cls)) {
            if (zzb.a() - 1 != 1) {
                int i = oii.a;
                whi whiVar = yhi.b;
                dji djiVar2 = uii.c;
                ogi ogiVar2 = pgi.a;
                int i2 = cii.a;
                j = lii.j(zzb, whiVar, djiVar2, ogiVar2);
            } else {
                int i3 = oii.a;
                whi whiVar2 = yhi.b;
                dji djiVar3 = uii.c;
                int i4 = cii.a;
                j = lii.j(zzb, whiVar2, djiVar3, null);
            }
        } else if (zzb.a() - 1 != 1) {
            int i5 = oii.a;
            uhi uhiVar = yhi.a;
            dji djiVar4 = uii.b;
            ogi ogiVar3 = pgi.b;
            if (ogiVar3 == null) {
                vce.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            int i6 = cii.a;
            j = lii.j(zzb, uhiVar, djiVar4, ogiVar3);
        } else {
            int i7 = oii.a;
            uhi uhiVar2 = yhi.a;
            dji djiVar5 = uii.b;
            int i8 = cii.a;
            j = lii.j(zzb, uhiVar2, djiVar5, null);
        }
        tii tiiVar2 = (tii) concurrentHashMap.putIfAbsent(cls, j);
        return tiiVar2 == null ? j : tiiVar2;
    }
}
