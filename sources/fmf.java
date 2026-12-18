// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fmf {
    public static final fmf c = new fmf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final uu6 a = new uu6((byte) 1);

    public final xmf a(Class cls) {
        xmf l;
        Class cls2;
        Charset charset = hef.a;
        if (cls == null) {
            ild.c("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        xmf xmfVar = (xmf) concurrentHashMap.get(cls);
        if (xmfVar != null) {
            return xmfVar;
        }
        Class cls3 = fnf.a;
        if (!odf.class.isAssignableFrom(cls) && (cls2 = fnf.a) != null && !cls2.isAssignableFrom(cls)) {
            nn6.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        smf zzb = ((wif) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (odf.class.isAssignableFrom(cls)) {
                l = new zkf(fnf.d, gbf.a, zzb.a);
            } else {
                mpf mpfVar = fnf.b;
                xaf xafVar = gbf.b;
                if (xafVar == null) {
                    wzb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new zkf(mpfVar, xafVar, zzb.a);
            }
        } else if (odf.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? rkf.l(zzb, qlf.b, ahf.b, fnf.d, gbf.a, vjf.b) : rkf.l(zzb, qlf.b, ahf.b, fnf.d, null, vjf.b);
        } else if ((zzb.d & 1) == 1) {
            ulf ulfVar = qlf.a;
            khf khfVar = ahf.a;
            mpf mpfVar2 = fnf.b;
            xaf xafVar2 = gbf.b;
            if (xafVar2 == null) {
                wzb.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = rkf.l(zzb, ulfVar, khfVar, mpfVar2, xafVar2, vjf.a);
        } else {
            l = rkf.l(zzb, qlf.a, ahf.a, fnf.c, null, vjf.a);
        }
        xmf xmfVar2 = (xmf) concurrentHashMap.putIfAbsent(cls, l);
        return xmfVar2 != null ? xmfVar2 : l;
    }
}
