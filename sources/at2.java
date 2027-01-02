// default package

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class at2 implements tlg {
    public String a;

    public /* synthetic */ at2(String str) {
        this.a = str;
    }

    public static at2 a(r18 r18Var) {
        String str;
        r18Var.O(2);
        int A = r18Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((r18Var.A() >> 3) & 31);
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
        return new at2(sb.toString());
    }

    @Override // tlg
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = sjg.g.getContentResolver();
        Uri uri = oui.a;
        synchronized (oui.class) {
            oui.c(contentResolver);
            obj = oui.k;
        }
        HashMap hashMap = oui.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) oui.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = oui.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (oui.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!oui.d.matcher(b).matches()) {
                    Log.w("Gservices", b50.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                oui.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            oui.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
