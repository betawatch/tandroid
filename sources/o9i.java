// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o9i {
    public static final o9i c = new o9i();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final tm6 a = new tm6((byte) 1);

    public final gai a(Class cls) {
        gai l;
        Class cls2;
        Charset charset = p1i.a;
        if (cls == null) {
            scg.i("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        gai gaiVar = (gai) concurrentHashMap.get(cls);
        if (gaiVar != null) {
            return gaiVar;
        }
        Class cls3 = oai.a;
        if (!w0i.class.isAssignableFrom(cls) && (cls2 = oai.a) != null && !cls2.isAssignableFrom(cls)) {
            qf6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        bai zzb = ((d6i) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (w0i.class.isAssignableFrom(cls)) {
                l = new h8i(oai.d, oyh.a, zzb.a);
            } else {
                uci uciVar = oai.b;
                fyh fyhVar = oyh.b;
                if (fyhVar == null) {
                    une.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new h8i(uciVar, fyhVar, zzb.a);
            }
        } else if (w0i.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? z7i.l(zzb, y8i.b, i4i.b, oai.d, oyh.a, c7i.b) : z7i.l(zzb, y8i.b, i4i.b, oai.d, null, c7i.b);
        } else if ((zzb.d & 1) == 1) {
            c9i c9iVar = y8i.a;
            s4i s4iVar = i4i.a;
            uci uciVar2 = oai.b;
            fyh fyhVar2 = oyh.b;
            if (fyhVar2 == null) {
                une.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = z7i.l(zzb, c9iVar, s4iVar, uciVar2, fyhVar2, c7i.a);
        } else {
            l = z7i.l(zzb, y8i.a, i4i.a, oai.c, null, c7i.a);
        }
        gai gaiVar2 = (gai) concurrentHashMap.putIfAbsent(cls, l);
        return gaiVar2 != null ? gaiVar2 : l;
    }
}
