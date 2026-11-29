// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e8f {
    public static final hg6 d = new hg6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public e8f(String str, Bundle bundle) {
        this.a = str;
        this.b = f7f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = f7f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ybf a(n4f n4fVar, int i) {
        int i2;
        Map map;
        int i3;
        wbf b = b(n4fVar);
        kbf m = lbf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                hze.h(num);
                i2 = num.intValue();
                m.c();
                lbf.r((lbf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        hze.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        lbf.s((lbf) m.b, i3);
                        b.e((lbf) m.a());
                        return (ybf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                lbf.s((lbf) m.b, i3);
                b.e((lbf) m.a());
                return (ybf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        lbf.r((lbf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        lbf.s((lbf) m.b, i3);
        b.e((lbf) m.a());
        return (ybf) b.a();
    }

    public final wbf b(n4f n4fVar) {
        long j;
        wbf m = ybf.m();
        long j2 = n4fVar.d;
        m.c();
        ybf.t((ybf) m.b, j2);
        int i = n4fVar.e;
        n4fVar.e = i + 1;
        m.c();
        ybf.o((ybf) m.b, i);
        String str = n4fVar.c;
        if (str != null) {
            m.c();
            ybf.y((ybf) m.b, str);
        }
        String str2 = n4fVar.h;
        if (str2 != null) {
            m.c();
            ybf.u((ybf) m.b, str2);
        }
        gbf l = jbf.l();
        l.c();
        jbf.n((jbf) l.b, e);
        l.c();
        jbf.m((jbf) l.b, this.a);
        jbf jbfVar = (jbf) l.a();
        m.c();
        ybf.r((ybf) m.b, jbfVar);
        kbf l2 = lbf.l();
        if (n4fVar.b != null) {
            fef l3 = hef.l();
            String str3 = n4fVar.b;
            l3.c();
            hef.m((hef) l3.b, str3);
            hef hefVar = (hef) l3.a();
            l2.c();
            lbf.o((lbf) l2.b, hefVar);
        }
        l2.c();
        lbf.p((lbf) l2.b, false);
        String str4 = n4fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                hg6 hg6Var = d;
                Log.w(hg6Var.a, hg6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            lbf.q((lbf) l2.b, j);
        }
        int i2 = n4fVar.g;
        l2.c();
        lbf.t((lbf) l2.b, i2);
        boolean z = n4fVar.a.c == 2;
        l2.c();
        lbf.u((lbf) l2.b, z);
        boolean z2 = n4fVar.i;
        l2.c();
        lbf.x((lbf) l2.b, z2);
        m.c();
        ybf.p((ybf) m.b, (lbf) l2.a());
        return m;
    }
}
