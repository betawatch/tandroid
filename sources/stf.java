// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class stf {
    public static final stf c = new stf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final mhd a = new mhd((byte) 2);

    public final vtf a(Class cls) {
        vtf j;
        Class cls2;
        Charset charset = gsf.a;
        if (cls == null) {
            i8d.i("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        vtf vtfVar = (vtf) concurrentHashMap.get(cls);
        if (vtfVar != null) {
            return vtfVar;
        }
        Class cls3 = wtf.a;
        if (!xrf.class.isAssignableFrom(cls) && (cls2 = wtf.a) != null && !cls2.isAssignableFrom(cls)) {
            eg6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        utf zzb = ((ctf) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (xrf.class.isAssignableFrom(cls)) {
                j = new otf(wtf.c, rrf.a, zzb.a);
            } else {
                fuf fufVar = wtf.b;
                qrf qrfVar = rrf.b;
                if (qrfVar == null) {
                    fpb.c("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                j = new otf(fufVar, qrfVar, zzb.a);
            }
        } else if (xrf.class.isAssignableFrom(cls)) {
            if (zzb.a() - 1 != 1) {
                int i = qtf.a;
                ysf ysfVar = atf.b;
                fuf fufVar2 = wtf.c;
                qrf qrfVar2 = rrf.a;
                int i2 = etf.a;
                j = ntf.j(zzb, ysfVar, fufVar2, qrfVar2);
            } else {
                int i3 = qtf.a;
                ysf ysfVar2 = atf.b;
                fuf fufVar3 = wtf.c;
                int i4 = etf.a;
                j = ntf.j(zzb, ysfVar2, fufVar3, null);
            }
        } else if (zzb.a() - 1 != 1) {
            int i5 = qtf.a;
            wsf wsfVar = atf.a;
            fuf fufVar4 = wtf.b;
            qrf qrfVar3 = rrf.b;
            if (qrfVar3 == null) {
                fpb.c("Protobuf runtime is not correctly loaded.");
                return null;
            }
            int i6 = etf.a;
            j = ntf.j(zzb, wsfVar, fufVar4, qrfVar3);
        } else {
            int i7 = qtf.a;
            wsf wsfVar2 = atf.a;
            fuf fufVar5 = wtf.b;
            int i8 = etf.a;
            j = ntf.j(zzb, wsfVar2, fufVar5, null);
        }
        vtf vtfVar2 = (vtf) concurrentHashMap.putIfAbsent(cls, j);
        return vtfVar2 == null ? j : vtfVar2;
    }
}
