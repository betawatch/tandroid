// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class iah {
    public static final jr6 d = new jr6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public iah(String str, Bundle bundle) {
        this.a = str;
        this.b = zah.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = zah.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final deh a(s6h s6hVar, int i) {
        int i2;
        Map map;
        int i3;
        beh b = b(s6hVar);
        pdh m = qdh.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                t2h.h(num);
                i2 = num.intValue();
                m.c();
                qdh.r((qdh) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        t2h.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        qdh.s((qdh) m.b, i3);
                        b.e((qdh) m.a());
                        return (deh) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                qdh.s((qdh) m.b, i3);
                b.e((qdh) m.a());
                return (deh) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        qdh.r((qdh) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        qdh.s((qdh) m.b, i3);
        b.e((qdh) m.a());
        return (deh) b.a();
    }

    public final beh b(s6h s6hVar) {
        long j;
        beh m = deh.m();
        long j2 = s6hVar.d;
        m.c();
        deh.t((deh) m.b, j2);
        int i = s6hVar.e;
        s6hVar.e = i + 1;
        m.c();
        deh.o((deh) m.b, i);
        String str = s6hVar.c;
        if (str != null) {
            m.c();
            deh.y((deh) m.b, str);
        }
        String str2 = s6hVar.h;
        if (str2 != null) {
            m.c();
            deh.u((deh) m.b, str2);
        }
        kdh l = ndh.l();
        l.c();
        ndh.n((ndh) l.b, e);
        l.c();
        ndh.m((ndh) l.b, this.a);
        ndh ndhVar = (ndh) l.a();
        m.c();
        deh.r((deh) m.b, ndhVar);
        pdh l2 = qdh.l();
        if (s6hVar.b != null) {
            kgh l3 = mgh.l();
            String str3 = s6hVar.b;
            l3.c();
            mgh.m((mgh) l3.b, str3);
            mgh mghVar = (mgh) l3.a();
            l2.c();
            qdh.o((qdh) l2.b, mghVar);
        }
        l2.c();
        qdh.p((qdh) l2.b, false);
        String str4 = s6hVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                jr6 jr6Var = d;
                Log.w(jr6Var.a, jr6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            qdh.q((qdh) l2.b, j);
        }
        int i2 = s6hVar.g;
        l2.c();
        qdh.t((qdh) l2.b, i2);
        boolean z = s6hVar.a.c == 2;
        l2.c();
        qdh.u((qdh) l2.b, z);
        boolean z2 = s6hVar.i;
        l2.c();
        qdh.x((qdh) l2.b, z2);
        m.c();
        deh.p((deh) m.b, (qdh) l2.a());
        return m;
    }
}
