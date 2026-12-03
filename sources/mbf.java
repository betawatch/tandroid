// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class mbf {
    public static final ki6 d = new ki6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public mbf(String str, Bundle bundle) {
        this.a = str;
        this.b = saf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = saf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gff a(u7f u7fVar, int i) {
        int i2;
        Map map;
        int i3;
        eff b = b(u7fVar);
        tef m = uef.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                u2f.h(num);
                i2 = num.intValue();
                m.c();
                uef.r((uef) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        u2f.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        uef.s((uef) m.b, i3);
                        b.e((uef) m.a());
                        return (gff) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                uef.s((uef) m.b, i3);
                b.e((uef) m.a());
                return (gff) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        uef.r((uef) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        uef.s((uef) m.b, i3);
        b.e((uef) m.a());
        return (gff) b.a();
    }

    public final eff b(u7f u7fVar) {
        long j;
        eff m = gff.m();
        long j2 = u7fVar.d;
        m.c();
        gff.t((gff) m.b, j2);
        int i = u7fVar.e;
        u7fVar.e = i + 1;
        m.c();
        gff.o((gff) m.b, i);
        String str = u7fVar.c;
        if (str != null) {
            m.c();
            gff.y((gff) m.b, str);
        }
        String str2 = u7fVar.h;
        if (str2 != null) {
            m.c();
            gff.u((gff) m.b, str2);
        }
        oef l = ref.l();
        l.c();
        ref.n((ref) l.b, e);
        l.c();
        ref.m((ref) l.b, this.a);
        ref refVar = (ref) l.a();
        m.c();
        gff.r((gff) m.b, refVar);
        tef l2 = uef.l();
        if (u7fVar.b != null) {
            nhf l3 = phf.l();
            String str3 = u7fVar.b;
            l3.c();
            phf.m((phf) l3.b, str3);
            phf phfVar = (phf) l3.a();
            l2.c();
            uef.o((uef) l2.b, phfVar);
        }
        l2.c();
        uef.p((uef) l2.b, false);
        String str4 = u7fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                ki6 ki6Var = d;
                Log.w(ki6Var.a, ki6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            uef.q((uef) l2.b, j);
        }
        int i2 = u7fVar.g;
        l2.c();
        uef.t((uef) l2.b, i2);
        boolean z = u7fVar.a.c == 2;
        l2.c();
        uef.u((uef) l2.b, z);
        boolean z2 = u7fVar.i;
        l2.c();
        uef.x((uef) l2.b, z2);
        m.c();
        gff.p((gff) m.b, (uef) l2.a());
        return m;
    }
}
