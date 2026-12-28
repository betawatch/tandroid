// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gyh {
    public static final gyh c = new gyh();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final pp6 a = new pp6((byte) 1);

    public final zyh a(Class cls) {
        zyh l;
        Class cls2;
        Charset charset = hqh.a;
        if (cls == null) {
            i1g.h("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        zyh zyhVar = (zyh) concurrentHashMap.get(cls);
        if (zyhVar != null) {
            return zyhVar;
        }
        Class cls3 = hzh.a;
        if (!oph.class.isAssignableFrom(cls) && (cls2 = hzh.a) != null && !cls2.isAssignableFrom(cls)) {
            ji6.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        tyh zzb = ((wuh) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (oph.class.isAssignableFrom(cls)) {
                l = new axh(hzh.d, gnh.a, zzb.a);
            } else {
                o1i o1iVar = hzh.b;
                xmh xmhVar = gnh.b;
                if (xmhVar == null) {
                    vce.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new axh(o1iVar, xmhVar, zzb.a);
            }
        } else if (oph.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? swh.l(zzb, rxh.b, ath.b, hzh.d, gnh.a, vvh.b) : swh.l(zzb, rxh.b, ath.b, hzh.d, null, vvh.b);
        } else if ((zzb.d & 1) == 1) {
            vxh vxhVar = rxh.a;
            kth kthVar = ath.a;
            o1i o1iVar2 = hzh.b;
            xmh xmhVar2 = gnh.b;
            if (xmhVar2 == null) {
                vce.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = swh.l(zzb, vxhVar, kthVar, o1iVar2, xmhVar2, vvh.a);
        } else {
            l = swh.l(zzb, rxh.a, ath.a, hzh.c, null, vvh.a);
        }
        zyh zyhVar2 = (zyh) concurrentHashMap.putIfAbsent(cls, l);
        return zyhVar2 != null ? zyhVar2 : l;
    }
}
