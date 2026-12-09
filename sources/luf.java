// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class luf {
    public static final luf c = new luf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final fid a = new fid((byte) 2);

    public final ouf a(Class cls) {
        ouf j;
        Class cls2;
        Charset charset = zsf.a;
        if (cls == null) {
            c9d.i("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        ouf oufVar = (ouf) concurrentHashMap.get(cls);
        if (oufVar != null) {
            return oufVar;
        }
        Class cls3 = puf.a;
        if (!qsf.class.isAssignableFrom(cls) && (cls2 = puf.a) != null && !cls2.isAssignableFrom(cls)) {
            jh6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        nuf zzb = ((vtf) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (qsf.class.isAssignableFrom(cls)) {
                j = new huf(puf.c, ksf.a, zzb.a);
            } else {
                yuf yufVar = puf.b;
                jsf jsfVar = ksf.b;
                if (jsfVar == null) {
                    bqb.d("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                j = new huf(yufVar, jsfVar, zzb.a);
            }
        } else if (qsf.class.isAssignableFrom(cls)) {
            if (zzb.a() - 1 != 1) {
                int i = juf.a;
                rtf rtfVar = ttf.b;
                yuf yufVar2 = puf.c;
                jsf jsfVar2 = ksf.a;
                int i2 = xtf.a;
                j = guf.j(zzb, rtfVar, yufVar2, jsfVar2);
            } else {
                int i3 = juf.a;
                rtf rtfVar2 = ttf.b;
                yuf yufVar3 = puf.c;
                int i4 = xtf.a;
                j = guf.j(zzb, rtfVar2, yufVar3, null);
            }
        } else if (zzb.a() - 1 != 1) {
            int i5 = juf.a;
            ptf ptfVar = ttf.a;
            yuf yufVar4 = puf.b;
            jsf jsfVar3 = ksf.b;
            if (jsfVar3 == null) {
                bqb.d("Protobuf runtime is not correctly loaded.");
                return null;
            }
            int i6 = xtf.a;
            j = guf.j(zzb, ptfVar, yufVar4, jsfVar3);
        } else {
            int i7 = juf.a;
            ptf ptfVar2 = ttf.a;
            yuf yufVar5 = puf.b;
            int i8 = xtf.a;
            j = guf.j(zzb, ptfVar2, yufVar5, null);
        }
        ouf oufVar2 = (ouf) concurrentHashMap.putIfAbsent(cls, j);
        return oufVar2 == null ? j : oufVar2;
    }
}
