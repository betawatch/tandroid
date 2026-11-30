// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class s7f {
    public static final mf6 d = new mf6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public s7f(String str, Bundle bundle) {
        this.a = str;
        this.b = t6f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = t6f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mbf a(b4f b4fVar, int i) {
        int i2;
        Map map;
        int i3;
        kbf b = b(b4fVar);
        yaf m = zaf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                vye.h(num);
                i2 = num.intValue();
                m.c();
                zaf.r((zaf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        vye.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        zaf.s((zaf) m.b, i3);
                        b.e((zaf) m.a());
                        return (mbf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                zaf.s((zaf) m.b, i3);
                b.e((zaf) m.a());
                return (mbf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        zaf.r((zaf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        zaf.s((zaf) m.b, i3);
        b.e((zaf) m.a());
        return (mbf) b.a();
    }

    public final kbf b(b4f b4fVar) {
        long j;
        kbf m = mbf.m();
        long j2 = b4fVar.d;
        m.c();
        mbf.t((mbf) m.b, j2);
        int i = b4fVar.e;
        b4fVar.e = i + 1;
        m.c();
        mbf.o((mbf) m.b, i);
        String str = b4fVar.c;
        if (str != null) {
            m.c();
            mbf.y((mbf) m.b, str);
        }
        String str2 = b4fVar.h;
        if (str2 != null) {
            m.c();
            mbf.u((mbf) m.b, str2);
        }
        uaf l = xaf.l();
        l.c();
        xaf.n((xaf) l.b, e);
        l.c();
        xaf.m((xaf) l.b, this.a);
        xaf xafVar = (xaf) l.a();
        m.c();
        mbf.r((mbf) m.b, xafVar);
        yaf l2 = zaf.l();
        if (b4fVar.b != null) {
            tdf l3 = vdf.l();
            String str3 = b4fVar.b;
            l3.c();
            vdf.m((vdf) l3.b, str3);
            vdf vdfVar = (vdf) l3.a();
            l2.c();
            zaf.o((zaf) l2.b, vdfVar);
        }
        l2.c();
        zaf.p((zaf) l2.b, false);
        String str4 = b4fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                mf6 mf6Var = d;
                Log.w(mf6Var.a, mf6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            zaf.q((zaf) l2.b, j);
        }
        int i2 = b4fVar.g;
        l2.c();
        zaf.t((zaf) l2.b, i2);
        boolean z = b4fVar.a.c == 2;
        l2.c();
        zaf.u((zaf) l2.b, z);
        boolean z2 = b4fVar.i;
        l2.c();
        zaf.x((zaf) l2.b, z2);
        m.c();
        mbf.p((mbf) m.b, (zaf) l2.a());
        return m;
    }
}
