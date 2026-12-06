// default package

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mv2 implements lld {
    public String a;

    public /* synthetic */ mv2(String str) {
        this.a = str;
    }

    public static mv2 a(r48 r48Var) {
        String str;
        r48Var.O(2);
        int A = r48Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((r48Var.A() >> 3) & 31);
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
        return new mv2(sb.toString());
    }

    @Override // lld
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = ljd.g.getContentResolver();
        Uri uri = tuf.a;
        synchronized (tuf.class) {
            tuf.c(contentResolver);
            obj = tuf.k;
        }
        HashMap hashMap = tuf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) tuf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = tuf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (tuf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!tuf.d.matcher(b).matches()) {
                    Log.w("Gservices", f10.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                tuf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            tuf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
