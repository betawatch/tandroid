// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class kff {
    public static final zk6 d = new zk6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public kff(String str, Bundle bundle) {
        this.a = str;
        this.b = xef.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = xef.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fjf a(tbf tbfVar, int i) {
        int i2;
        Map map;
        int i3;
        djf b = b(tbfVar);
        rif m = sif.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                z6f.h(num);
                i2 = num.intValue();
                m.c();
                sif.r((sif) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        z6f.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        sif.s((sif) m.b, i3);
                        b.e((sif) m.a());
                        return (fjf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                sif.s((sif) m.b, i3);
                b.e((sif) m.a());
                return (fjf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        sif.r((sif) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        sif.s((sif) m.b, i3);
        b.e((sif) m.a());
        return (fjf) b.a();
    }

    public final djf b(tbf tbfVar) {
        long j;
        djf m = fjf.m();
        long j2 = tbfVar.d;
        m.c();
        fjf.t((fjf) m.b, j2);
        int i = tbfVar.e;
        tbfVar.e = i + 1;
        m.c();
        fjf.o((fjf) m.b, i);
        String str = tbfVar.c;
        if (str != null) {
            m.c();
            fjf.y((fjf) m.b, str);
        }
        String str2 = tbfVar.h;
        if (str2 != null) {
            m.c();
            fjf.u((fjf) m.b, str2);
        }
        mif l = pif.l();
        l.c();
        pif.n((pif) l.b, e);
        l.c();
        pif.m((pif) l.b, this.a);
        pif pifVar = (pif) l.a();
        m.c();
        fjf.r((fjf) m.b, pifVar);
        rif l2 = sif.l();
        if (tbfVar.b != null) {
            llf l3 = nlf.l();
            String str3 = tbfVar.b;
            l3.c();
            nlf.m((nlf) l3.b, str3);
            nlf nlfVar = (nlf) l3.a();
            l2.c();
            sif.o((sif) l2.b, nlfVar);
        }
        l2.c();
        sif.p((sif) l2.b, false);
        String str4 = tbfVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                zk6 zk6Var = d;
                Log.w(zk6Var.a, zk6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            sif.q((sif) l2.b, j);
        }
        int i2 = tbfVar.g;
        l2.c();
        sif.t((sif) l2.b, i2);
        boolean z = tbfVar.a.c == 2;
        l2.c();
        sif.u((sif) l2.b, z);
        boolean z2 = tbfVar.i;
        l2.c();
        sif.x((sif) l2.b, z2);
        m.c();
        fjf.p((fjf) m.b, (sif) l2.a());
        return m;
    }
}
