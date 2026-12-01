// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class maf {
    public static final ph6 d = new ph6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public maf(String str, Bundle bundle) {
        this.a = str;
        this.b = s9f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = s9f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gef a(v6f v6fVar, int i) {
        int i2;
        Map map;
        int i3;
        eef b = b(v6fVar);
        tdf m = udf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                w1f.h(num);
                i2 = num.intValue();
                m.c();
                udf.r((udf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        w1f.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        udf.s((udf) m.b, i3);
                        b.e((udf) m.a());
                        return (gef) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                udf.s((udf) m.b, i3);
                b.e((udf) m.a());
                return (gef) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        udf.r((udf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        udf.s((udf) m.b, i3);
        b.e((udf) m.a());
        return (gef) b.a();
    }

    public final eef b(v6f v6fVar) {
        long j;
        eef m = gef.m();
        long j2 = v6fVar.d;
        m.c();
        gef.t((gef) m.b, j2);
        int i = v6fVar.e;
        v6fVar.e = i + 1;
        m.c();
        gef.o((gef) m.b, i);
        String str = v6fVar.c;
        if (str != null) {
            m.c();
            gef.y((gef) m.b, str);
        }
        String str2 = v6fVar.h;
        if (str2 != null) {
            m.c();
            gef.u((gef) m.b, str2);
        }
        odf l = rdf.l();
        l.c();
        rdf.n((rdf) l.b, e);
        l.c();
        rdf.m((rdf) l.b, this.a);
        rdf rdfVar = (rdf) l.a();
        m.c();
        gef.r((gef) m.b, rdfVar);
        tdf l2 = udf.l();
        if (v6fVar.b != null) {
            ngf l3 = pgf.l();
            String str3 = v6fVar.b;
            l3.c();
            pgf.m((pgf) l3.b, str3);
            pgf pgfVar = (pgf) l3.a();
            l2.c();
            udf.o((udf) l2.b, pgfVar);
        }
        l2.c();
        udf.p((udf) l2.b, false);
        String str4 = v6fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                ph6 ph6Var = d;
                Log.w(ph6Var.a, ph6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            udf.q((udf) l2.b, j);
        }
        int i2 = v6fVar.g;
        l2.c();
        udf.t((udf) l2.b, i2);
        boolean z = v6fVar.a.c == 2;
        l2.c();
        udf.u((udf) l2.b, z);
        boolean z2 = v6fVar.i;
        l2.c();
        udf.x((udf) l2.b, z2);
        m.c();
        gef.p((gef) m.b, (udf) l2.a());
        return m;
    }
}
