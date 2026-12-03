// default package

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class iv2 implements qjd {
    public String a;

    public /* synthetic */ iv2(String str) {
        this.a = str;
    }

    public static iv2 a(c38 c38Var) {
        String str;
        c38Var.O(2);
        int A = c38Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((c38Var.A() >> 3) & 31);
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
        return new iv2(sb.toString());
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
                    Log.w("Gservices", z00.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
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
