// default package

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jv2 implements qjd {
    public String a;

    public /* synthetic */ jv2(String str) {
        this.a = str;
    }

    public static jv2 a(d38 d38Var) {
        String str;
        d38Var.O(2);
        int A = d38Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((d38Var.A() >> 3) & 31);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        sb.append(A2 < 10 ? ".0" : ".");
        sb.append(A2);
        return new jv2(sb.toString());
    }

    @Override // qjd
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = qhd.g.getContentResolver();
        Uri uri = xsf.a;
        synchronized (xsf.class) {
            xsf.c(contentResolver);
            obj = xsf.k;
        }
        HashMap hashMap = xsf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) xsf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = xsf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (xsf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!xsf.d.matcher(b).matches()) {
                    Log.w("Gservices", a10.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                xsf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            xsf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
