// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class gjf {
    public static final ql6 d = new ql6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public gjf(String str, Bundle bundle) {
        this.a = str;
        this.b = qif.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = qif.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bnf a(pff pffVar, int i) {
        int i2;
        Map map;
        int i3;
        zmf b = b(pffVar);
        nmf m = omf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                raf.h(num);
                i2 = num.intValue();
                m.c();
                omf.r((omf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        raf.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        omf.s((omf) m.b, i3);
                        b.e((omf) m.a());
                        return (bnf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                omf.s((omf) m.b, i3);
                b.e((omf) m.a());
                return (bnf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        omf.r((omf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        omf.s((omf) m.b, i3);
        b.e((omf) m.a());
        return (bnf) b.a();
    }

    public final zmf b(pff pffVar) {
        long j;
        zmf m = bnf.m();
        long j2 = pffVar.d;
        m.c();
        bnf.t((bnf) m.b, j2);
        int i = pffVar.e;
        pffVar.e = i + 1;
        m.c();
        bnf.o((bnf) m.b, i);
        String str = pffVar.c;
        if (str != null) {
            m.c();
            bnf.y((bnf) m.b, str);
        }
        String str2 = pffVar.h;
        if (str2 != null) {
            m.c();
            bnf.u((bnf) m.b, str2);
        }
        imf l = lmf.l();
        l.c();
        lmf.n((lmf) l.b, e);
        l.c();
        lmf.m((lmf) l.b, this.a);
        lmf lmfVar = (lmf) l.a();
        m.c();
        bnf.r((bnf) m.b, lmfVar);
        nmf l2 = omf.l();
        if (pffVar.b != null) {
            hpf l3 = jpf.l();
            String str3 = pffVar.b;
            l3.c();
            jpf.m((jpf) l3.b, str3);
            jpf jpfVar = (jpf) l3.a();
            l2.c();
            omf.o((omf) l2.b, jpfVar);
        }
        l2.c();
        omf.p((omf) l2.b, false);
        String str4 = pffVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                ql6 ql6Var = d;
                Log.w(ql6Var.a, ql6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            omf.q((omf) l2.b, j);
        }
        int i2 = pffVar.g;
        l2.c();
        omf.t((omf) l2.b, i2);
        boolean z = pffVar.a.c == 2;
        l2.c();
        omf.u((omf) l2.b, z);
        boolean z2 = pffVar.i;
        l2.c();
        omf.x((omf) l2.b, z2);
        m.c();
        bnf.p((bnf) m.b, (omf) l2.a());
        return m;
    }
}
