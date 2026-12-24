// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class hjf {
    public static final ql6 d = new ql6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public hjf(String str, Bundle bundle) {
        this.a = str;
        this.b = rif.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = rif.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cnf a(qff qffVar, int i) {
        int i2;
        Map map;
        int i3;
        anf b = b(qffVar);
        omf m = pmf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                saf.h(num);
                i2 = num.intValue();
                m.c();
                pmf.r((pmf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        saf.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        pmf.s((pmf) m.b, i3);
                        b.e((pmf) m.a());
                        return (cnf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                pmf.s((pmf) m.b, i3);
                b.e((pmf) m.a());
                return (cnf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        pmf.r((pmf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        pmf.s((pmf) m.b, i3);
        b.e((pmf) m.a());
        return (cnf) b.a();
    }

    public final anf b(qff qffVar) {
        long j;
        anf m = cnf.m();
        long j2 = qffVar.d;
        m.c();
        cnf.t((cnf) m.b, j2);
        int i = qffVar.e;
        qffVar.e = i + 1;
        m.c();
        cnf.o((cnf) m.b, i);
        String str = qffVar.c;
        if (str != null) {
            m.c();
            cnf.y((cnf) m.b, str);
        }
        String str2 = qffVar.h;
        if (str2 != null) {
            m.c();
            cnf.u((cnf) m.b, str2);
        }
        jmf l = mmf.l();
        l.c();
        mmf.n((mmf) l.b, e);
        l.c();
        mmf.m((mmf) l.b, this.a);
        mmf mmfVar = (mmf) l.a();
        m.c();
        cnf.r((cnf) m.b, mmfVar);
        omf l2 = pmf.l();
        if (qffVar.b != null) {
            ipf l3 = kpf.l();
            String str3 = qffVar.b;
            l3.c();
            kpf.m((kpf) l3.b, str3);
            kpf kpfVar = (kpf) l3.a();
            l2.c();
            pmf.o((pmf) l2.b, kpfVar);
        }
        l2.c();
        pmf.p((pmf) l2.b, false);
        String str4 = qffVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                ql6 ql6Var = d;
                Log.w(ql6Var.a, ql6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            pmf.q((pmf) l2.b, j);
        }
        int i2 = qffVar.g;
        l2.c();
        pmf.t((pmf) l2.b, i2);
        boolean z = qffVar.a.c == 2;
        l2.c();
        pmf.u((pmf) l2.b, z);
        boolean z2 = qffVar.i;
        l2.c();
        pmf.x((pmf) l2.b, z2);
        m.c();
        cnf.p((cnf) m.b, (pmf) l2.a());
        return m;
    }
}
