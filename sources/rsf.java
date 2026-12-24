// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rsf {
    public static final sr6 d = new sr6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public rsf(String str, Bundle bundle) {
        this.a = str;
        this.b = btf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = btf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mwf a(apf apfVar, int i) {
        int i2;
        Map map;
        int i3;
        kwf b = b(apfVar);
        yvf m = zvf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                zkf.h(num);
                i2 = num.intValue();
                m.c();
                zvf.r((zvf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        zkf.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        zvf.s((zvf) m.b, i3);
                        b.e((zvf) m.a());
                        return (mwf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                zvf.s((zvf) m.b, i3);
                b.e((zvf) m.a());
                return (mwf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        zvf.r((zvf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        zvf.s((zvf) m.b, i3);
        b.e((zvf) m.a());
        return (mwf) b.a();
    }

    public final kwf b(apf apfVar) {
        long j;
        kwf m = mwf.m();
        long j2 = apfVar.d;
        m.c();
        mwf.t((mwf) m.b, j2);
        int i = apfVar.e;
        apfVar.e = i + 1;
        m.c();
        mwf.o((mwf) m.b, i);
        String str = apfVar.c;
        if (str != null) {
            m.c();
            mwf.y((mwf) m.b, str);
        }
        String str2 = apfVar.h;
        if (str2 != null) {
            m.c();
            mwf.u((mwf) m.b, str2);
        }
        tvf l = wvf.l();
        l.c();
        wvf.n((wvf) l.b, e);
        l.c();
        wvf.m((wvf) l.b, this.a);
        wvf wvfVar = (wvf) l.a();
        m.c();
        mwf.r((mwf) m.b, wvfVar);
        yvf l2 = zvf.l();
        if (apfVar.b != null) {
            syf l3 = uyf.l();
            String str3 = apfVar.b;
            l3.c();
            uyf.m((uyf) l3.b, str3);
            uyf uyfVar = (uyf) l3.a();
            l2.c();
            zvf.o((zvf) l2.b, uyfVar);
        }
        l2.c();
        zvf.p((zvf) l2.b, false);
        String str4 = apfVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                sr6 sr6Var = d;
                Log.w(sr6Var.a, sr6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            zvf.q((zvf) l2.b, j);
        }
        int i2 = apfVar.g;
        l2.c();
        zvf.t((zvf) l2.b, i2);
        boolean z = apfVar.a.c == 2;
        l2.c();
        zvf.u((zvf) l2.b, z);
        boolean z2 = apfVar.i;
        l2.c();
        zvf.x((zvf) l2.b, z2);
        m.c();
        mwf.p((mwf) m.b, (zvf) l2.a());
        return m;
    }
}
