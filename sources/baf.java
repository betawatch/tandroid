// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class baf {
    public static final baf c = new baf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final oo6 a = new oo6((byte) 1);

    public final taf a(Class cls) {
        taf l;
        Class cls2;
        Charset charset = c2f.a;
        if (cls == null) {
            c9d.i("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        taf tafVar = (taf) concurrentHashMap.get(cls);
        if (tafVar != null) {
            return tafVar;
        }
        Class cls3 = bbf.a;
        if (!j1f.class.isAssignableFrom(cls) && (cls2 = bbf.a) != null && !cls2.isAssignableFrom(cls)) {
            jh6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        oaf zzb = ((r6f) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (j1f.class.isAssignableFrom(cls)) {
                l = new v8f(bbf.d, bze.a, zzb.a);
            } else {
                idf idfVar = bbf.b;
                sye syeVar = bze.b;
                if (syeVar == null) {
                    bqb.d("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new v8f(idfVar, syeVar, zzb.a);
            }
        } else if (j1f.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? n8f.l(zzb, l9f.b, v4f.b, bbf.d, bze.a, q7f.b) : n8f.l(zzb, l9f.b, v4f.b, bbf.d, null, q7f.b);
        } else if ((zzb.d & 1) == 1) {
            p9f p9fVar = l9f.a;
            f5f f5fVar = v4f.a;
            idf idfVar2 = bbf.b;
            sye syeVar2 = bze.b;
            if (syeVar2 == null) {
                bqb.d("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = n8f.l(zzb, p9fVar, f5fVar, idfVar2, syeVar2, q7f.a);
        } else {
            l = n8f.l(zzb, l9f.a, v4f.a, bbf.c, null, q7f.a);
        }
        taf tafVar2 = (taf) concurrentHashMap.putIfAbsent(cls, l);
        return tafVar2 != null ? tafVar2 : l;
    }
}
