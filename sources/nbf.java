// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class nbf {
    public static final ji6 d = new ji6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public nbf(String str, Bundle bundle) {
        this.a = str;
        this.b = taf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = taf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hff a(v7f v7fVar, int i) {
        int i2;
        Map map;
        int i3;
        fff b = b(v7fVar);
        uef m = vef.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                v2f.h(num);
                i2 = num.intValue();
                m.c();
                vef.r((vef) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        v2f.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        vef.s((vef) m.b, i3);
                        b.e((vef) m.a());
                        return (hff) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                vef.s((vef) m.b, i3);
                b.e((vef) m.a());
                return (hff) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        vef.r((vef) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        vef.s((vef) m.b, i3);
        b.e((vef) m.a());
        return (hff) b.a();
    }

    public final fff b(v7f v7fVar) {
        long j;
        fff m = hff.m();
        long j2 = v7fVar.d;
        m.c();
        hff.t((hff) m.b, j2);
        int i = v7fVar.e;
        v7fVar.e = i + 1;
        m.c();
        hff.o((hff) m.b, i);
        String str = v7fVar.c;
        if (str != null) {
            m.c();
            hff.y((hff) m.b, str);
        }
        String str2 = v7fVar.h;
        if (str2 != null) {
            m.c();
            hff.u((hff) m.b, str2);
        }
        pef l = sef.l();
        l.c();
        sef.n((sef) l.b, e);
        l.c();
        sef.m((sef) l.b, this.a);
        sef sefVar = (sef) l.a();
        m.c();
        hff.r((hff) m.b, sefVar);
        uef l2 = vef.l();
        if (v7fVar.b != null) {
            ohf l3 = qhf.l();
            String str3 = v7fVar.b;
            l3.c();
            qhf.m((qhf) l3.b, str3);
            qhf qhfVar = (qhf) l3.a();
            l2.c();
            vef.o((vef) l2.b, qhfVar);
        }
        l2.c();
        vef.p((vef) l2.b, false);
        String str4 = v7fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                ji6 ji6Var = d;
                Log.w(ji6Var.a, ji6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            vef.q((vef) l2.b, j);
        }
        int i2 = v7fVar.g;
        l2.c();
        vef.t((vef) l2.b, i2);
        boolean z = v7fVar.a.c == 2;
        l2.c();
        vef.u((vef) l2.b, z);
        boolean z2 = v7fVar.i;
        l2.c();
        vef.x((vef) l2.b, z2);
        m.c();
        hff.p((hff) m.b, (vef) l2.a());
        return m;
    }
}
