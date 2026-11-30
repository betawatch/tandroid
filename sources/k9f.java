// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class k9f {
    public static final rg6 d = new rg6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public k9f(String str, Bundle bundle) {
        this.a = str;
        this.b = m8f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = m8f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final edf a(t5f t5fVar, int i) {
        int i2;
        Map map;
        int i3;
        cdf b = b(t5fVar);
        rcf m = scf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                r0f.h(num);
                i2 = num.intValue();
                m.c();
                scf.r((scf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        r0f.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        scf.s((scf) m.b, i3);
                        b.e((scf) m.a());
                        return (edf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                scf.s((scf) m.b, i3);
                b.e((scf) m.a());
                return (edf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        scf.r((scf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        scf.s((scf) m.b, i3);
        b.e((scf) m.a());
        return (edf) b.a();
    }

    public final cdf b(t5f t5fVar) {
        long j;
        cdf m = edf.m();
        long j2 = t5fVar.d;
        m.c();
        edf.t((edf) m.b, j2);
        int i = t5fVar.e;
        t5fVar.e = i + 1;
        m.c();
        edf.o((edf) m.b, i);
        String str = t5fVar.c;
        if (str != null) {
            m.c();
            edf.y((edf) m.b, str);
        }
        String str2 = t5fVar.h;
        if (str2 != null) {
            m.c();
            edf.u((edf) m.b, str2);
        }
        mcf l = pcf.l();
        l.c();
        pcf.n((pcf) l.b, e);
        l.c();
        pcf.m((pcf) l.b, this.a);
        pcf pcfVar = (pcf) l.a();
        m.c();
        edf.r((edf) m.b, pcfVar);
        rcf l2 = scf.l();
        if (t5fVar.b != null) {
            lff l3 = nff.l();
            String str3 = t5fVar.b;
            l3.c();
            nff.m((nff) l3.b, str3);
            nff nffVar = (nff) l3.a();
            l2.c();
            scf.o((scf) l2.b, nffVar);
        }
        l2.c();
        scf.p((scf) l2.b, false);
        String str4 = t5fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                rg6 rg6Var = d;
                Log.w(rg6Var.a, rg6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            scf.q((scf) l2.b, j);
        }
        int i2 = t5fVar.g;
        l2.c();
        scf.t((scf) l2.b, i2);
        boolean z = t5fVar.a.c == 2;
        l2.c();
        scf.u((scf) l2.b, z);
        boolean z2 = t5fVar.i;
        l2.c();
        scf.x((scf) l2.b, z2);
        m.c();
        edf.p((edf) m.b, (scf) l2.a());
        return m;
    }
}
