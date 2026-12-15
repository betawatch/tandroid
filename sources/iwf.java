// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class iwf {
    public static final iwf c = new iwf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ckd a = new ckd((byte) 2);

    public final lwf a(Class cls) {
        lwf j;
        Class cls2;
        Charset charset = wuf.a;
        if (cls == null) {
            zad.f("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        lwf lwfVar = (lwf) concurrentHashMap.get(cls);
        if (lwfVar != null) {
            return lwfVar;
        }
        Class cls3 = mwf.a;
        if (!nuf.class.isAssignableFrom(cls) && (cls2 = mwf.a) != null && !cls2.isAssignableFrom(cls)) {
            hi6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        kwf zzb = ((svf) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (nuf.class.isAssignableFrom(cls)) {
                j = new ewf(mwf.c, huf.a, zzb.a);
            } else {
                vwf vwfVar = mwf.b;
                guf gufVar = huf.b;
                if (gufVar == null) {
                    trb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                j = new ewf(vwfVar, gufVar, zzb.a);
            }
        } else if (nuf.class.isAssignableFrom(cls)) {
            if (zzb.a() - 1 != 1) {
                int i = gwf.a;
                ovf ovfVar = qvf.b;
                vwf vwfVar2 = mwf.c;
                guf gufVar2 = huf.a;
                int i2 = uvf.a;
                j = dwf.j(zzb, ovfVar, vwfVar2, gufVar2);
            } else {
                int i3 = gwf.a;
                ovf ovfVar2 = qvf.b;
                vwf vwfVar3 = mwf.c;
                int i4 = uvf.a;
                j = dwf.j(zzb, ovfVar2, vwfVar3, null);
            }
        } else if (zzb.a() - 1 != 1) {
            int i5 = gwf.a;
            mvf mvfVar = qvf.a;
            vwf vwfVar4 = mwf.b;
            guf gufVar3 = huf.b;
            if (gufVar3 == null) {
                trb.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            int i6 = uvf.a;
            j = dwf.j(zzb, mvfVar, vwfVar4, gufVar3);
        } else {
            int i7 = gwf.a;
            mvf mvfVar2 = qvf.a;
            vwf vwfVar5 = mwf.b;
            int i8 = uvf.a;
            j = dwf.j(zzb, mvfVar2, vwfVar5, null);
        }
        lwf lwfVar2 = (lwf) concurrentHashMap.putIfAbsent(cls, j);
        return lwfVar2 == null ? j : lwfVar2;
    }
}
