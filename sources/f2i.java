// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f2i {
    public static final el6 d = new el6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public f2i(String str, Bundle bundle) {
        this.a = str;
        this.b = j3i.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = j3i.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b6i a(oyh oyhVar, int i) {
        int i2;
        Map map;
        int i3;
        z5i b = b(oyhVar);
        n5i m = o5i.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                dvh.h(num);
                i2 = num.intValue();
                m.c();
                o5i.r((o5i) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        dvh.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        o5i.s((o5i) m.b, i3);
                        b.e((o5i) m.a());
                        return (b6i) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                o5i.s((o5i) m.b, i3);
                b.e((o5i) m.a());
                return (b6i) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        o5i.r((o5i) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        o5i.s((o5i) m.b, i3);
        b.e((o5i) m.a());
        return (b6i) b.a();
    }

    public final z5i b(oyh oyhVar) {
        long j;
        z5i m = b6i.m();
        long j2 = oyhVar.d;
        m.c();
        b6i.t((b6i) m.b, j2);
        int i = oyhVar.e;
        oyhVar.e = i + 1;
        m.c();
        b6i.o((b6i) m.b, i);
        String str = oyhVar.c;
        if (str != null) {
            m.c();
            b6i.y((b6i) m.b, str);
        }
        String str2 = oyhVar.h;
        if (str2 != null) {
            m.c();
            b6i.u((b6i) m.b, str2);
        }
        i5i l = l5i.l();
        l.c();
        l5i.n((l5i) l.b, e);
        l.c();
        l5i.m((l5i) l.b, this.a);
        l5i l5iVar = (l5i) l.a();
        m.c();
        b6i.r((b6i) m.b, l5iVar);
        n5i l2 = o5i.l();
        if (oyhVar.b != null) {
            h8i l3 = j8i.l();
            String str3 = oyhVar.b;
            l3.c();
            j8i.m((j8i) l3.b, str3);
            j8i j8iVar = (j8i) l3.a();
            l2.c();
            o5i.o((o5i) l2.b, j8iVar);
        }
        l2.c();
        o5i.p((o5i) l2.b, false);
        String str4 = oyhVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                el6 el6Var = d;
                Log.w(el6Var.a, el6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            o5i.q((o5i) l2.b, j);
        }
        int i2 = oyhVar.g;
        l2.c();
        o5i.t((o5i) l2.b, i2);
        boolean z = oyhVar.a.c == 2;
        l2.c();
        o5i.u((o5i) l2.b, z);
        boolean z2 = oyhVar.i;
        l2.c();
        o5i.x((o5i) l2.b, z2);
        m.c();
        b6i.p((b6i) m.b, (o5i) l2.a());
        return m;
    }
}
