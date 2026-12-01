// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class naf {
    public static final oh6 d = new oh6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public naf(String str, Bundle bundle) {
        this.a = str;
        this.b = t9f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = t9f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hef a(w6f w6fVar, int i) {
        int i2;
        Map map;
        int i3;
        fef b = b(w6fVar);
        udf m = vdf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                x1f.h(num);
                i2 = num.intValue();
                m.c();
                vdf.r((vdf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        x1f.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        vdf.s((vdf) m.b, i3);
                        b.e((vdf) m.a());
                        return (hef) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                vdf.s((vdf) m.b, i3);
                b.e((vdf) m.a());
                return (hef) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        vdf.r((vdf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        vdf.s((vdf) m.b, i3);
        b.e((vdf) m.a());
        return (hef) b.a();
    }

    public final fef b(w6f w6fVar) {
        long j;
        fef m = hef.m();
        long j2 = w6fVar.d;
        m.c();
        hef.t((hef) m.b, j2);
        int i = w6fVar.e;
        w6fVar.e = i + 1;
        m.c();
        hef.o((hef) m.b, i);
        String str = w6fVar.c;
        if (str != null) {
            m.c();
            hef.y((hef) m.b, str);
        }
        String str2 = w6fVar.h;
        if (str2 != null) {
            m.c();
            hef.u((hef) m.b, str2);
        }
        pdf l = sdf.l();
        l.c();
        sdf.n((sdf) l.b, e);
        l.c();
        sdf.m((sdf) l.b, this.a);
        sdf sdfVar = (sdf) l.a();
        m.c();
        hef.r((hef) m.b, sdfVar);
        udf l2 = vdf.l();
        if (w6fVar.b != null) {
            ogf l3 = qgf.l();
            String str3 = w6fVar.b;
            l3.c();
            qgf.m((qgf) l3.b, str3);
            qgf qgfVar = (qgf) l3.a();
            l2.c();
            vdf.o((vdf) l2.b, qgfVar);
        }
        l2.c();
        vdf.p((vdf) l2.b, false);
        String str4 = w6fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                oh6 oh6Var = d;
                Log.w(oh6Var.a, oh6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            vdf.q((vdf) l2.b, j);
        }
        int i2 = w6fVar.g;
        l2.c();
        vdf.t((vdf) l2.b, i2);
        boolean z = w6fVar.a.c == 2;
        l2.c();
        vdf.u((vdf) l2.b, z);
        boolean z2 = w6fVar.i;
        l2.c();
        vdf.x((vdf) l2.b, z2);
        m.c();
        hef.p((hef) m.b, (vdf) l2.a());
        return m;
    }
}
