// default package

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class iv2 implements rjd {
    public String a;

    public /* synthetic */ iv2(String str) {
        this.a = str;
    }

    public static iv2 a(d38 d38Var) {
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
        return new iv2(sb.toString());
    }

    @Override // rjd
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = rhd.g.getContentResolver();
        Uri uri = ysf.a;
        synchronized (ysf.class) {
            ysf.c(contentResolver);
            obj = ysf.k;
        }
        HashMap hashMap = ysf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) ysf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = ysf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (ysf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!ysf.d.matcher(b).matches()) {
                    Log.w("Gservices", z00.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                ysf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            ysf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
