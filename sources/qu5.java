// default package

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qu5 implements gld {
    public String a;

    public qu5(String str) {
        this.a = str;
    }

    @Override // gld
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = fjd.g.getContentResolver();
        Uri uri = nuf.a;
        synchronized (nuf.class) {
            nuf.c(contentResolver);
            obj = nuf.k;
        }
        HashMap hashMap = nuf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) nuf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = nuf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (nuf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!nuf.d.matcher(b).matches()) {
                    Log.w("Gservices", a10.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                nuf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            nuf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
