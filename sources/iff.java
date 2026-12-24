// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class iff {
    public static final iff c = new iff();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final cq6 a = new cq6((byte) 1);

    public final agf a(Class cls) {
        agf l;
        Class cls2;
        Charset charset = j7f.a;
        if (cls == null) {
            hed.e("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        agf agfVar = (agf) concurrentHashMap.get(cls);
        if (agfVar != null) {
            return agfVar;
        }
        Class cls3 = igf.a;
        if (!q6f.class.isAssignableFrom(cls) && (cls2 = igf.a) != null && !cls2.isAssignableFrom(cls)) {
            vi6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        vff zzb = ((ybf) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (q6f.class.isAssignableFrom(cls)) {
                l = new bef(igf.d, i4f.a, zzb.a);
            } else {
                pif pifVar = igf.b;
                z3f z3fVar = i4f.b;
                if (z3fVar == null) {
                    cub.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new bef(pifVar, z3fVar, zzb.a);
            }
        } else if (q6f.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? udf.l(zzb, sef.b, caf.b, igf.d, i4f.a, xcf.b) : udf.l(zzb, sef.b, caf.b, igf.d, null, xcf.b);
        } else if ((zzb.d & 1) == 1) {
            wef wefVar = sef.a;
            maf mafVar = caf.a;
            pif pifVar2 = igf.b;
            z3f z3fVar2 = i4f.b;
            if (z3fVar2 == null) {
                cub.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = udf.l(zzb, wefVar, mafVar, pifVar2, z3fVar2, xcf.a);
        } else {
            l = udf.l(zzb, sef.a, caf.a, igf.c, null, xcf.a);
        }
        agf agfVar2 = (agf) concurrentHashMap.putIfAbsent(cls, l);
        return agfVar2 != null ? agfVar2 : l;
    }
}
