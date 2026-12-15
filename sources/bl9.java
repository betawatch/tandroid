// default package

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bl9 implements dod {
    public final /* synthetic */ byte a;
    public final String b;

    public /* synthetic */ bl9(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }

    @Override // dod
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.b;
        ContentResolver contentResolver = dmd.g.getContentResolver();
        Uri uri = kxf.a;
        synchronized (kxf.class) {
            kxf.c(contentResolver);
            obj = kxf.k;
        }
        HashMap hashMap = kxf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) kxf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = kxf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (kxf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!kxf.d.matcher(b).matches()) {
                    Log.w("Gservices", o40.k("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                kxf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            kxf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
