// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kwf {
    public static final kwf c = new kwf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ekd a = new ekd((byte) 2);

    public final nwf a(Class cls) {
        nwf j;
        Class cls2;
        Charset charset = yuf.a;
        if (cls == null) {
            bbd.f("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        nwf nwfVar = (nwf) concurrentHashMap.get(cls);
        if (nwfVar != null) {
            return nwfVar;
        }
        Class cls3 = owf.a;
        if (!puf.class.isAssignableFrom(cls) && (cls2 = owf.a) != null && !cls2.isAssignableFrom(cls)) {
            ji6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        mwf zzb = ((uvf) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (puf.class.isAssignableFrom(cls)) {
                j = new gwf(owf.c, juf.a, zzb.a);
            } else {
                xwf xwfVar = owf.b;
                iuf iufVar = juf.b;
                if (iufVar == null) {
                    vrb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                j = new gwf(xwfVar, iufVar, zzb.a);
            }
        } else if (puf.class.isAssignableFrom(cls)) {
            if (zzb.a() - 1 != 1) {
                int i = iwf.a;
                qvf qvfVar = svf.b;
                xwf xwfVar2 = owf.c;
                iuf iufVar2 = juf.a;
                int i2 = wvf.a;
                j = fwf.j(zzb, qvfVar, xwfVar2, iufVar2);
            } else {
                int i3 = iwf.a;
                qvf qvfVar2 = svf.b;
                xwf xwfVar3 = owf.c;
                int i4 = wvf.a;
                j = fwf.j(zzb, qvfVar2, xwfVar3, null);
            }
        } else if (zzb.a() - 1 != 1) {
            int i5 = iwf.a;
            ovf ovfVar = svf.a;
            xwf xwfVar4 = owf.b;
            iuf iufVar3 = juf.b;
            if (iufVar3 == null) {
                vrb.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            int i6 = wvf.a;
            j = fwf.j(zzb, ovfVar, xwfVar4, iufVar3);
        } else {
            int i7 = iwf.a;
            ovf ovfVar2 = svf.a;
            xwf xwfVar5 = owf.b;
            int i8 = wvf.a;
            j = fwf.j(zzb, ovfVar2, xwfVar5, null);
        }
        nwf nwfVar2 = (nwf) concurrentHashMap.putIfAbsent(cls, j);
        return nwfVar2 == null ? j : nwfVar2;
    }
}
