// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gdi {
    public static final dg6 d = new dg6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public gdi(String str, Bundle bundle) {
        this.a = str;
        this.b = ihi.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = ihi.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ahi a(q9i q9iVar, int i) {
        int i2;
        Map map;
        int i3;
        ygi b = b(q9iVar);
        mgi m = ngi.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                c7i.h(num);
                i2 = num.intValue();
                m.c();
                ngi.r((ngi) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        c7i.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        ngi.s((ngi) m.b, i3);
                        b.e((ngi) m.a());
                        return (ahi) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                ngi.s((ngi) m.b, i3);
                b.e((ngi) m.a());
                return (ahi) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        ngi.r((ngi) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        ngi.s((ngi) m.b, i3);
        b.e((ngi) m.a());
        return (ahi) b.a();
    }

    public final ygi b(q9i q9iVar) {
        long j;
        ygi m = ahi.m();
        long j2 = q9iVar.d;
        m.c();
        ahi.t((ahi) m.b, j2);
        int i = q9iVar.e;
        q9iVar.e = i + 1;
        m.c();
        ahi.o((ahi) m.b, i);
        String str = q9iVar.c;
        if (str != null) {
            m.c();
            ahi.y((ahi) m.b, str);
        }
        String str2 = q9iVar.h;
        if (str2 != null) {
            m.c();
            ahi.u((ahi) m.b, str2);
        }
        hgi l = kgi.l();
        l.c();
        kgi.n((kgi) l.b, e);
        l.c();
        kgi.m((kgi) l.b, this.a);
        kgi kgiVar = (kgi) l.a();
        m.c();
        ahi.r((ahi) m.b, kgiVar);
        mgi l2 = ngi.l();
        if (q9iVar.b != null) {
            hji l3 = iji.l();
            String str3 = q9iVar.b;
            l3.c();
            iji.m((iji) l3.b, str3);
            iji ijiVar = (iji) l3.a();
            l2.c();
            ngi.o((ngi) l2.b, ijiVar);
        }
        l2.c();
        ngi.p((ngi) l2.b, false);
        String str4 = q9iVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                dg6 dg6Var = d;
                Log.w(dg6Var.a, dg6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            ngi.q((ngi) l2.b, j);
        }
        int i2 = q9iVar.g;
        l2.c();
        ngi.t((ngi) l2.b, i2);
        boolean z = q9iVar.a.c == 2;
        l2.c();
        ngi.u((ngi) l2.b, z);
        boolean z2 = q9iVar.i;
        l2.c();
        ngi.x((ngi) l2.b, z2);
        m.c();
        ahi.p((ahi) m.b, (ngi) l2.a());
        return m;
    }
}
