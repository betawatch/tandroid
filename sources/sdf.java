// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sdf {
    public static final dk6 d = new dk6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public sdf(String str, Bundle bundle) {
        this.a = str;
        this.b = ddf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = ddf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nhf a(aaf aafVar, int i) {
        int i2;
        Map map;
        int i3;
        lhf b = b(aafVar);
        zgf m = ahf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                f5f.h(num);
                i2 = num.intValue();
                m.c();
                ahf.r((ahf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        f5f.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        ahf.s((ahf) m.b, i3);
                        b.e((ahf) m.a());
                        return (nhf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                ahf.s((ahf) m.b, i3);
                b.e((ahf) m.a());
                return (nhf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        ahf.r((ahf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        ahf.s((ahf) m.b, i3);
        b.e((ahf) m.a());
        return (nhf) b.a();
    }

    public final lhf b(aaf aafVar) {
        long j;
        lhf m = nhf.m();
        long j2 = aafVar.d;
        m.c();
        nhf.t((nhf) m.b, j2);
        int i = aafVar.e;
        aafVar.e = i + 1;
        m.c();
        nhf.o((nhf) m.b, i);
        String str = aafVar.c;
        if (str != null) {
            m.c();
            nhf.y((nhf) m.b, str);
        }
        String str2 = aafVar.h;
        if (str2 != null) {
            m.c();
            nhf.u((nhf) m.b, str2);
        }
        ugf l = xgf.l();
        l.c();
        xgf.n((xgf) l.b, e);
        l.c();
        xgf.m((xgf) l.b, this.a);
        xgf xgfVar = (xgf) l.a();
        m.c();
        nhf.r((nhf) m.b, xgfVar);
        zgf l2 = ahf.l();
        if (aafVar.b != null) {
            tjf l3 = vjf.l();
            String str3 = aafVar.b;
            l3.c();
            vjf.m((vjf) l3.b, str3);
            vjf vjfVar = (vjf) l3.a();
            l2.c();
            ahf.o((ahf) l2.b, vjfVar);
        }
        l2.c();
        ahf.p((ahf) l2.b, false);
        String str4 = aafVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                dk6 dk6Var = d;
                Log.w(dk6Var.a, dk6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            ahf.q((ahf) l2.b, j);
        }
        int i2 = aafVar.g;
        l2.c();
        ahf.t((ahf) l2.b, i2);
        boolean z = aafVar.a.c == 2;
        l2.c();
        ahf.u((ahf) l2.b, z);
        boolean z2 = aafVar.i;
        l2.c();
        ahf.x((ahf) l2.b, z2);
        m.c();
        nhf.p((nhf) m.b, (ahf) l2.a());
        return m;
    }
}
