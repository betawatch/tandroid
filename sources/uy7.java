// default package

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class uy7 implements hu3, rid {
    public final /* synthetic */ byte a = 0;
    public String b;

    public uy7(String str) {
        this.b = str;
    }

    @Override // hu3
    public final int a(int i) {
        return -1;
    }

    @Override // hu3
    public final boolean b(int i) {
        return false;
    }

    @Override // hu3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // hu3
    public final int length() {
        return this.b.length();
    }

    @Override // hu3
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return super.toString();
        }
    }

    @Override // rid
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.b;
        ContentResolver contentResolver = rgd.g.getContentResolver();
        Uri uri = xrf.a;
        synchronized (xrf.class) {
            xrf.c(contentResolver);
            obj = xrf.k;
        }
        HashMap hashMap = xrf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) xrf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = xrf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (xrf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!xrf.d.matcher(b).matches()) {
                    Log.w("Gservices", m00.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                xrf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            xrf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ uy7() {
    }
}
