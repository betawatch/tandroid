// default package

import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ae3 {
    public final String a;

    public ae3(String str) {
        this.a = str;
    }

    public static void a(wn3 wn3Var, uea ueaVar) {
        String str = ueaVar.a;
        if (str != null) {
            wn3Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        wn3Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        wn3Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        wn3Var.A("Accept", "application/json");
        wn3Var.A("X-CRASHLYTICS-DEVICE-MODEL", ueaVar.b);
        String str2 = ueaVar.c;
        if (str2 != null) {
            wn3Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = ueaVar.d;
        if (str3 != null) {
            wn3Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = ueaVar.e.c().a;
        if (str4 != null) {
            wn3Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(uea ueaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", ueaVar.h);
        hashMap.put("display_version", ueaVar.g);
        hashMap.put("source", Integer.toString(ueaVar.i));
        String str = ueaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject c(jk5 jk5Var) {
        int i = jk5Var.b;
        dee deeVar = dee.b;
        deeVar.k("Settings response code was: " + i);
        String str = this.a;
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str2 = jk5Var.c;
            try {
                return new JSONObject(str2);
            } catch (Exception e) {
                deeVar.l("Failed to parse settings JSON from ".concat(str), e);
                deeVar.l("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i + ") from " + str;
        if (deeVar.d(6)) {
            Log.e("FirebaseCrashlytics", str3, null);
        }
        return null;
    }

    public ae3(String str, dmf dmfVar) {
        this.a = str;
    }
}
