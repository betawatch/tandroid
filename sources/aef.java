// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class aef {
    public static final ek6 d = new ek6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public aef(String str, Bundle bundle) {
        this.a = str;
        this.b = ldf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = ldf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vhf a(jaf jafVar, int i) {
        int i2;
        Map map;
        int i3;
        thf b = b(jafVar);
        hhf m = ihf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                o5f.h(num);
                i2 = num.intValue();
                m.c();
                ihf.r((ihf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        o5f.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        ihf.s((ihf) m.b, i3);
                        b.e((ihf) m.a());
                        return (vhf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                ihf.s((ihf) m.b, i3);
                b.e((ihf) m.a());
                return (vhf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        ihf.r((ihf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        ihf.s((ihf) m.b, i3);
        b.e((ihf) m.a());
        return (vhf) b.a();
    }

    public final thf b(jaf jafVar) {
        long j;
        thf m = vhf.m();
        long j2 = jafVar.d;
        m.c();
        vhf.t((vhf) m.b, j2);
        int i = jafVar.e;
        jafVar.e = i + 1;
        m.c();
        vhf.o((vhf) m.b, i);
        String str = jafVar.c;
        if (str != null) {
            m.c();
            vhf.y((vhf) m.b, str);
        }
        String str2 = jafVar.h;
        if (str2 != null) {
            m.c();
            vhf.u((vhf) m.b, str2);
        }
        chf l = fhf.l();
        l.c();
        fhf.n((fhf) l.b, e);
        l.c();
        fhf.m((fhf) l.b, this.a);
        fhf fhfVar = (fhf) l.a();
        m.c();
        vhf.r((vhf) m.b, fhfVar);
        hhf l2 = ihf.l();
        if (jafVar.b != null) {
            bkf l3 = dkf.l();
            String str3 = jafVar.b;
            l3.c();
            dkf.m((dkf) l3.b, str3);
            dkf dkfVar = (dkf) l3.a();
            l2.c();
            ihf.o((ihf) l2.b, dkfVar);
        }
        l2.c();
        ihf.p((ihf) l2.b, false);
        String str4 = jafVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                ek6 ek6Var = d;
                Log.w(ek6Var.a, ek6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            ihf.q((ihf) l2.b, j);
        }
        int i2 = jafVar.g;
        l2.c();
        ihf.t((ihf) l2.b, i2);
        boolean z = jafVar.a.c == 2;
        l2.c();
        ihf.u((ihf) l2.b, z);
        boolean z2 = jafVar.i;
        l2.c();
        ihf.x((ihf) l2.b, z2);
        m.c();
        vhf.p((vhf) m.b, (ihf) l2.a());
        return m;
    }
}
