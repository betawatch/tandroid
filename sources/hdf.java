// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hdf {
    public static final zi6 d = new zi6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public hdf(String str, Bundle bundle) {
        this.a = str;
        this.b = rcf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = rcf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final chf a(p9f p9fVar, int i) {
        int i2;
        Map map;
        int i3;
        ahf b = b(p9fVar);
        ogf m = pgf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                r4f.h(num);
                i2 = num.intValue();
                m.c();
                pgf.r((pgf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        r4f.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        pgf.s((pgf) m.b, i3);
                        b.e((pgf) m.a());
                        return (chf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                pgf.s((pgf) m.b, i3);
                b.e((pgf) m.a());
                return (chf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        pgf.r((pgf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        pgf.s((pgf) m.b, i3);
        b.e((pgf) m.a());
        return (chf) b.a();
    }

    public final ahf b(p9f p9fVar) {
        long j;
        ahf m = chf.m();
        long j2 = p9fVar.d;
        m.c();
        chf.t((chf) m.b, j2);
        int i = p9fVar.e;
        p9fVar.e = i + 1;
        m.c();
        chf.o((chf) m.b, i);
        String str = p9fVar.c;
        if (str != null) {
            m.c();
            chf.y((chf) m.b, str);
        }
        String str2 = p9fVar.h;
        if (str2 != null) {
            m.c();
            chf.u((chf) m.b, str2);
        }
        jgf l = mgf.l();
        l.c();
        mgf.n((mgf) l.b, e);
        l.c();
        mgf.m((mgf) l.b, this.a);
        mgf mgfVar = (mgf) l.a();
        m.c();
        chf.r((chf) m.b, mgfVar);
        ogf l2 = pgf.l();
        if (p9fVar.b != null) {
            ijf l3 = kjf.l();
            String str3 = p9fVar.b;
            l3.c();
            kjf.m((kjf) l3.b, str3);
            kjf kjfVar = (kjf) l3.a();
            l2.c();
            pgf.o((pgf) l2.b, kjfVar);
        }
        l2.c();
        pgf.p((pgf) l2.b, false);
        String str4 = p9fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                zi6 zi6Var = d;
                Log.w(zi6Var.a, zi6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            pgf.q((pgf) l2.b, j);
        }
        int i2 = p9fVar.g;
        l2.c();
        pgf.t((pgf) l2.b, i2);
        boolean z = p9fVar.a.c == 2;
        l2.c();
        pgf.u((pgf) l2.b, z);
        boolean z2 = p9fVar.i;
        l2.c();
        pgf.x((pgf) l2.b, z2);
        m.c();
        chf.p((chf) m.b, (pgf) l2.a());
        return m;
    }
}
