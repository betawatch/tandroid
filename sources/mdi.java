// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mdi {
    public static final ii6 d = new ii6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public mdi(String str, Bundle bundle) {
        this.a = str;
        this.b = ofi.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = ofi.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ghi a(w9i w9iVar, int i) {
        int i2;
        Map map;
        int i3;
        ehi b = b(w9iVar);
        sgi m = tgi.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                z6i.h(num);
                i2 = num.intValue();
                m.c();
                tgi.r((tgi) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        z6i.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        tgi.s((tgi) m.b, i3);
                        b.e((tgi) m.a());
                        return (ghi) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                tgi.s((tgi) m.b, i3);
                b.e((tgi) m.a());
                return (ghi) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        tgi.r((tgi) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        tgi.s((tgi) m.b, i3);
        b.e((tgi) m.a());
        return (ghi) b.a();
    }

    public final ehi b(w9i w9iVar) {
        long j;
        ehi m = ghi.m();
        long j2 = w9iVar.d;
        m.c();
        ghi.t((ghi) m.b, j2);
        int i = w9iVar.e;
        w9iVar.e = i + 1;
        m.c();
        ghi.o((ghi) m.b, i);
        String str = w9iVar.c;
        if (str != null) {
            m.c();
            ghi.y((ghi) m.b, str);
        }
        String str2 = w9iVar.h;
        if (str2 != null) {
            m.c();
            ghi.u((ghi) m.b, str2);
        }
        ogi l = qgi.l();
        l.c();
        qgi.n((qgi) l.b, e);
        l.c();
        qgi.m((qgi) l.b, this.a);
        qgi qgiVar = (qgi) l.a();
        m.c();
        ghi.r((ghi) m.b, qgiVar);
        sgi l2 = tgi.l();
        if (w9iVar.b != null) {
            nji l3 = pji.l();
            String str3 = w9iVar.b;
            l3.c();
            pji.m((pji) l3.b, str3);
            pji pjiVar = (pji) l3.a();
            l2.c();
            tgi.o((tgi) l2.b, pjiVar);
        }
        l2.c();
        tgi.p((tgi) l2.b, false);
        String str4 = w9iVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                ii6 ii6Var = d;
                Log.w(ii6Var.a, ii6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            tgi.q((tgi) l2.b, j);
        }
        int i2 = w9iVar.g;
        l2.c();
        tgi.t((tgi) l2.b, i2);
        boolean z = w9iVar.a.c == 2;
        l2.c();
        tgi.u((tgi) l2.b, z);
        boolean z2 = w9iVar.i;
        l2.c();
        tgi.x((tgi) l2.b, z2);
        m.c();
        ghi.p((ghi) m.b, (tgi) l2.a());
        return m;
    }
}
