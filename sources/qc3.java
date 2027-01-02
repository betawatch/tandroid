// default package

import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qc3 {
    public String a;

    public static void a(qg2 qg2Var, fba fbaVar) {
        String str = fbaVar.a;
        if (str != null) {
            qg2Var.z("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        qg2Var.z("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        qg2Var.z("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        qg2Var.z("Accept", "application/json");
        qg2Var.z("X-CRASHLYTICS-DEVICE-MODEL", fbaVar.b);
        String str2 = fbaVar.c;
        if (str2 != null) {
            qg2Var.z("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = fbaVar.d;
        if (str3 != null) {
            qg2Var.z("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = fbaVar.e.c().a;
        if (str4 != null) {
            qg2Var.z("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(fba fbaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", fbaVar.h);
        hashMap.put("display_version", fbaVar.g);
        hashMap.put("source", Integer.toString(fbaVar.i));
        String str = fbaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject c(ck5 ck5Var) {
        String str = this.a;
        int i = ck5Var.b;
        kci kciVar = kci.d;
        kciVar.h("Settings response code was: " + i);
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str2 = ck5Var.c;
            try {
                return new JSONObject(str2);
            } catch (Exception e) {
                kciVar.i("Failed to parse settings JSON from ".concat(str), e);
                kciVar.i("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i + ") from " + str;
        if (kciVar.e(6)) {
            Log.e("FirebaseCrashlytics", str3, null);
        }
        return null;
    }
}
