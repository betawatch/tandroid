// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pof {
    public static final pof c = new pof();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final jcd a = new jcd((byte) 2);

    public final sof a(Class cls) {
        sof j;
        Class cls2;
        Charset charset = dnf.a;
        if (cls == null) {
            w3d.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        sof sofVar = (sof) concurrentHashMap.get(cls);
        if (sofVar != null) {
            return sofVar;
        }
        Class cls3 = tof.a;
        if (!umf.class.isAssignableFrom(cls) && (cls2 = tof.a) != null && !cls2.isAssignableFrom(cls)) {
            no5.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        rof zzb = ((znf) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (umf.class.isAssignableFrom(cls)) {
                j = new lof(tof.c, omf.a, zzb.a);
            } else {
                cpf cpfVar = tof.b;
                nmf nmfVar = omf.b;
                if (nmfVar == null) {
                    okb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                j = new lof(cpfVar, nmfVar, zzb.a);
            }
        } else if (umf.class.isAssignableFrom(cls)) {
            if (zzb.a() - 1 != 1) {
                int i = nof.a;
                vnf vnfVar = xnf.b;
                cpf cpfVar2 = tof.c;
                nmf nmfVar2 = omf.a;
                int i2 = bof.a;
                j = kof.j(zzb, vnfVar, cpfVar2, nmfVar2);
            } else {
                int i3 = nof.a;
                vnf vnfVar2 = xnf.b;
                cpf cpfVar3 = tof.c;
                int i4 = bof.a;
                j = kof.j(zzb, vnfVar2, cpfVar3, null);
            }
        } else if (zzb.a() - 1 != 1) {
            int i5 = nof.a;
            tnf tnfVar = xnf.a;
            cpf cpfVar4 = tof.b;
            nmf nmfVar3 = omf.b;
            if (nmfVar3 == null) {
                okb.g("Protobuf runtime is not correctly loaded.");
                return null;
            }
            int i6 = bof.a;
            j = kof.j(zzb, tnfVar, cpfVar4, nmfVar3);
        } else {
            int i7 = nof.a;
            tnf tnfVar2 = xnf.a;
            cpf cpfVar5 = tof.b;
            int i8 = bof.a;
            j = kof.j(zzb, tnfVar2, cpfVar5, null);
        }
        sof sofVar2 = (sof) concurrentHashMap.putIfAbsent(cls, j);
        return sofVar2 == null ? j : sofVar2;
    }
}
