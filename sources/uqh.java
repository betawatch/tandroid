// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uqh {
    public static final uqh c = new uqh();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final xef a = new xef((byte) 2);

    public final xqh a(Class cls) {
        xqh j;
        Class cls2;
        Charset charset = iph.a;
        if (cls == null) {
            j9f.i("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        xqh xqhVar = (xqh) concurrentHashMap.get(cls);
        if (xqhVar != null) {
            return xqhVar;
        }
        Class cls3 = yqh.a;
        if (!zoh.class.isAssignableFrom(cls) && (cls2 = yqh.a) != null && !cls2.isAssignableFrom(cls)) {
            no6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        wqh zzb = ((eqh) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (zoh.class.isAssignableFrom(cls)) {
                j = new qqh(yqh.c, toh.a, zzb.a);
            } else {
                hrh hrhVar = yqh.b;
                soh sohVar = toh.b;
                if (sohVar == null) {
                    ujd.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                j = new qqh(hrhVar, sohVar, zzb.a);
            }
        } else if (zoh.class.isAssignableFrom(cls)) {
            if (zzb.a() - 1 != 1) {
                int i = sqh.a;
                aqh aqhVar = cqh.b;
                hrh hrhVar2 = yqh.c;
                soh sohVar2 = toh.a;
                int i2 = gqh.a;
                j = pqh.j(zzb, aqhVar, hrhVar2, sohVar2);
            } else {
                int i3 = sqh.a;
                aqh aqhVar2 = cqh.b;
                hrh hrhVar3 = yqh.c;
                int i4 = gqh.a;
                j = pqh.j(zzb, aqhVar2, hrhVar3, null);
            }
        } else if (zzb.a() - 1 != 1) {
            int i5 = sqh.a;
            yph yphVar = cqh.a;
            hrh hrhVar4 = yqh.b;
            soh sohVar3 = toh.b;
            if (sohVar3 == null) {
                ujd.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            int i6 = gqh.a;
            j = pqh.j(zzb, yphVar, hrhVar4, sohVar3);
        } else {
            int i7 = sqh.a;
            yph yphVar2 = cqh.a;
            hrh hrhVar5 = yqh.b;
            int i8 = gqh.a;
            j = pqh.j(zzb, yphVar2, hrhVar5, null);
        }
        xqh xqhVar2 = (xqh) concurrentHashMap.putIfAbsent(cls, j);
        return xqhVar2 == null ? j : xqhVar2;
    }
}
