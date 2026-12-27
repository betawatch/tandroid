// default package

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ei3 implements nz3, tif {
    public final /* synthetic */ byte a;
    public final String b;

    public ei3(String str, tfh tfhVar) {
        this.a = (byte) 0;
        this.b = str;
    }

    public static void c(s63 s63Var, rta rtaVar) {
        String str = rtaVar.a;
        if (str != null) {
            s63Var.w("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        s63Var.w("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        s63Var.w("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        s63Var.w("Accept", "application/json");
        s63Var.w("X-CRASHLYTICS-DEVICE-MODEL", rtaVar.b);
        String str2 = rtaVar.c;
        if (str2 != null) {
            s63Var.w("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = rtaVar.d;
        if (str3 != null) {
            s63Var.w("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = rtaVar.e.c().a;
        if (str4 != null) {
            s63Var.w("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap d(rta rtaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", rtaVar.h);
        hashMap.put("display_version", rtaVar.g);
        hashMap.put("source", Integer.toString(rtaVar.i));
        String str = rtaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    @Override // nz3
    public final int a(int i) {
        return -1;
    }

    @Override // nz3
    public final boolean b(int i) {
        return false;
    }

    @Override // nz3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    public final JSONObject e(pu5 pu5Var) {
        int i = pu5Var.b;
        m9h m9hVar = m9h.d;
        m9hVar.w4("Settings response code was: " + i);
        String str = this.b;
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str2 = pu5Var.c;
            try {
                return new JSONObject(str2);
            } catch (Exception e) {
                m9hVar.z4("Failed to parse settings JSON from ".concat(str), e);
                m9hVar.z4("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i + ") from " + str;
        if (m9hVar.B1(6)) {
            Log.e("FirebaseCrashlytics", str3, null);
        }
        return null;
    }

    @Override // nz3
    public final int length() {
        return this.b.length();
    }

    @Override // nz3
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return this.b;
            default:
                return super.toString();
        }
    }

    @Override // tif
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.b;
        ContentResolver contentResolver = tgf.g.getContentResolver();
        Uri uri = urh.a;
        synchronized (urh.class) {
            urh.c(contentResolver);
            obj = urh.k;
        }
        HashMap hashMap = urh.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) urh.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = urh.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (urh.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!urh.d.matcher(b).matches()) {
                    Log.w("Gservices", w50.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                urh.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            urh.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ ei3(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
