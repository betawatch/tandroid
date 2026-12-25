// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class ble {
    public static final ble c = new ble();
    public final qfe a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public ble() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        qfe qfeVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                qfeVar = (qfe) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                qfeVar = null;
            }
            if (qfeVar != null) {
                break;
            }
        }
        this.a = qfeVar == null ? new qfe() : qfeVar;
    }

    public final cme a(Class cls) {
        wje wjeVar;
        cee ceeVar;
        qpe qpeVar;
        r6e r6eVar;
        fhe fheVar;
        cme n;
        Class cls2;
        Charset charset = nae.a;
        if (cls == null) {
            pod.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        cme cmeVar = (cme) concurrentHashMap.get(cls);
        if (cmeVar != null) {
            return cmeVar;
        }
        qfe qfeVar = this.a;
        qfeVar.getClass();
        Class cls3 = nme.a;
        if (!eae.class.isAssignableFrom(cls) && (cls2 = nme.a) != null && !cls2.isAssignableFrom(cls)) {
            to6.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        nle zzb = qfeVar.a.zzb(cls);
        if (!((zzb.b.d & 2) == 2)) {
            if (eae.class.isAssignableFrom(cls)) {
                int i = zzb.b.d & 1;
                wjeVar = dke.b;
                if (i == 1) {
                    ceeVar = cee.b;
                    qpeVar = nme.d;
                    r6eVar = b7e.a;
                } else {
                    ceeVar = cee.b;
                    qpeVar = nme.d;
                    r6eVar = null;
                }
                fheVar = lhe.b;
            } else {
                if ((zzb.b.d & 1) == 1) {
                    wjeVar = dke.a;
                    ceeVar = cee.a;
                    qpeVar = nme.b;
                    r6eVar = b7e.b;
                    if (r6eVar == null) {
                        qac.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    wjeVar = dke.a;
                    ceeVar = cee.a;
                    qpeVar = nme.c;
                    r6eVar = null;
                }
                fheVar = lhe.a;
            }
            n = tie.n(zzb, wjeVar, ceeVar, qpeVar, r6eVar, fheVar);
        } else if (eae.class.isAssignableFrom(cls)) {
            n = new fje(nme.d, b7e.a, zzb.a);
        } else {
            qpe qpeVar2 = nme.b;
            r6e r6eVar2 = b7e.b;
            if (r6eVar2 == null) {
                qac.g("Protobuf runtime is not correctly loaded.");
                return null;
            }
            n = new fje(qpeVar2, r6eVar2, zzb.a);
        }
        cme cmeVar2 = (cme) concurrentHashMap.putIfAbsent(cls, n);
        return cmeVar2 != null ? cmeVar2 : n;
    }
}
