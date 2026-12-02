// default package

import android.text.TextUtils;
import android.util.Log;
import j$.util.Objects;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class re3 {
    public String a;

    public re3(String str) {
        str.getClass();
        this.a = str;
    }

    public static void b(no3 no3Var, oha ohaVar) {
        String str = ohaVar.a;
        if (str != null) {
            no3Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        no3Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        no3Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        no3Var.A("Accept", "application/json");
        no3Var.A("X-CRASHLYTICS-DEVICE-MODEL", ohaVar.b);
        String str2 = ohaVar.c;
        if (str2 != null) {
            no3Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = ohaVar.d;
        if (str3 != null) {
            no3Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = ohaVar.e.c().a;
        if (str4 != null) {
            no3Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap c(oha ohaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", ohaVar.h);
        hashMap.put("display_version", ohaVar.g);
        hashMap.put("source", Integer.toString(ohaVar.i));
        String str = ohaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public static CharSequence f(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public final void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(f(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.a);
                    sb.append(f(it.next()));
                }
            }
        } catch (IOException e) {
            b37.c(e);
        }
    }

    public final JSONObject d(km5 km5Var) {
        String str = this.a;
        int i = km5Var.b;
        lhe lheVar = lhe.b;
        lheVar.k("Settings response code was: " + i);
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str2 = km5Var.c;
            try {
                return new JSONObject(str2);
            } catch (Exception e) {
                lheVar.l("Failed to parse settings JSON from ".concat(str), e);
                lheVar.l("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i + ") from " + str;
        if (lheVar.g(6)) {
            Log.e("FirebaseCrashlytics", str3, null);
        }
        return null;
    }

    public final String e(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        a(sb, it);
        return sb.toString();
    }
}
