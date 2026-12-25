// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class irf {
    public static final pr6 d = new pr6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public irf(String str, Bundle bundle) {
        this.a = str;
        this.b = urf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = urf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dvf a(rnf rnfVar, int i) {
        int i2;
        Map map;
        int i3;
        bvf b = b(rnfVar);
        puf m = quf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                rjf.h(num);
                i2 = num.intValue();
                m.c();
                quf.r((quf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        rjf.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        quf.s((quf) m.b, i3);
                        b.e((quf) m.a());
                        return (dvf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                quf.s((quf) m.b, i3);
                b.e((quf) m.a());
                return (dvf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        quf.r((quf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        quf.s((quf) m.b, i3);
        b.e((quf) m.a());
        return (dvf) b.a();
    }

    public final bvf b(rnf rnfVar) {
        long j;
        bvf m = dvf.m();
        long j2 = rnfVar.d;
        m.c();
        dvf.t((dvf) m.b, j2);
        int i = rnfVar.e;
        rnfVar.e = i + 1;
        m.c();
        dvf.o((dvf) m.b, i);
        String str = rnfVar.c;
        if (str != null) {
            m.c();
            dvf.y((dvf) m.b, str);
        }
        String str2 = rnfVar.h;
        if (str2 != null) {
            m.c();
            dvf.u((dvf) m.b, str2);
        }
        kuf l = nuf.l();
        l.c();
        nuf.n((nuf) l.b, e);
        l.c();
        nuf.m((nuf) l.b, this.a);
        nuf nufVar = (nuf) l.a();
        m.c();
        dvf.r((dvf) m.b, nufVar);
        puf l2 = quf.l();
        if (rnfVar.b != null) {
            jxf l3 = lxf.l();
            String str3 = rnfVar.b;
            l3.c();
            lxf.m((lxf) l3.b, str3);
            lxf lxfVar = (lxf) l3.a();
            l2.c();
            quf.o((quf) l2.b, lxfVar);
        }
        l2.c();
        quf.p((quf) l2.b, false);
        String str4 = rnfVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                pr6 pr6Var = d;
                Log.w(pr6Var.a, pr6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            quf.q((quf) l2.b, j);
        }
        int i2 = rnfVar.g;
        l2.c();
        quf.t((quf) l2.b, i2);
        boolean z = rnfVar.a.c == 2;
        l2.c();
        quf.u((quf) l2.b, z);
        boolean z2 = rnfVar.i;
        l2.c();
        quf.x((quf) l2.b, z2);
        m.c();
        dvf.p((dvf) m.b, (quf) l2.a());
        return m;
    }
}
