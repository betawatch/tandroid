// default package

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import j$.util.Objects;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ix2 implements nyd {
    public String a;

    public ix2(String str, byte b) {
        switch (b) {
            case 2:
                this.a = str;
                break;
            default:
                str.getClass();
                this.a = str;
                break;
        }
    }

    public static CharSequence b(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public final void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(b(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.a);
                    sb.append(b(it.next()));
                }
            }
        } catch (IOException e) {
            tr7.i(e);
        }
    }

    @Override // nyd
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = nwd.g.getContentResolver();
        Uri uri = q7g.a;
        synchronized (q7g.class) {
            q7g.c(contentResolver);
            obj = q7g.k;
        }
        HashMap hashMap = q7g.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) q7g.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = q7g.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (q7g.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!q7g.d.matcher(b).matches()) {
                    Log.w("Gservices", y40.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                q7g.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            q7g.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
