// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class b4g {
    public static final b4g c = new b4g();
    public final qyf a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public b4g() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        qyf qyfVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                qyfVar = (qyf) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                qyfVar = null;
            }
            if (qyfVar != null) {
                break;
            }
        }
        this.a = qyfVar == null ? new qyf() : qyfVar;
    }

    public final d5g a(Class cls) {
        w2g w2gVar;
        cxf cxfVar;
        r8g r8gVar;
        spf spfVar;
        f0g f0gVar;
        d5g n;
        Class cls2;
        Charset charset = otf.a;
        if (cls == null) {
            j9f.i("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        d5g d5gVar = (d5g) concurrentHashMap.get(cls);
        if (d5gVar != null) {
            return d5gVar;
        }
        qyf qyfVar = this.a;
        qyfVar.getClass();
        Class cls3 = o5g.a;
        if (!ftf.class.isAssignableFrom(cls) && (cls2 = o5g.a) != null && !cls2.isAssignableFrom(cls)) {
            no6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        n4g zzb = qyfVar.a.zzb(cls);
        if (!((zzb.b.d & 2) == 2)) {
            if (ftf.class.isAssignableFrom(cls)) {
                int i = zzb.b.d & 1;
                w2gVar = d3g.b;
                if (i == 1) {
                    cxfVar = cxf.b;
                    r8gVar = o5g.d;
                    spfVar = cqf.a;
                } else {
                    cxfVar = cxf.b;
                    r8gVar = o5g.d;
                    spfVar = null;
                }
                f0gVar = l0g.b;
            } else {
                if ((zzb.b.d & 1) == 1) {
                    w2gVar = d3g.a;
                    cxfVar = cxf.a;
                    r8gVar = o5g.b;
                    spfVar = cqf.b;
                    if (spfVar == null) {
                        ujd.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    w2gVar = d3g.a;
                    cxfVar = cxf.a;
                    r8gVar = o5g.c;
                    spfVar = null;
                }
                f0gVar = l0g.a;
            }
            n = t1g.n(zzb, w2gVar, cxfVar, r8gVar, spfVar, f0gVar);
        } else if (ftf.class.isAssignableFrom(cls)) {
            n = new f2g(o5g.d, cqf.a, zzb.a);
        } else {
            r8g r8gVar2 = o5g.b;
            spf spfVar2 = cqf.b;
            if (spfVar2 == null) {
                ujd.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            n = new f2g(r8gVar2, spfVar2, zzb.a);
        }
        d5g d5gVar2 = (d5g) concurrentHashMap.putIfAbsent(cls, n);
        return d5gVar2 != null ? d5gVar2 : n;
    }
}
