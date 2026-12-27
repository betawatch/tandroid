// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nr4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public nr4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = vwb.a;
        g4h.j("ApplicationId must be set.", !(str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static nr4 a(Context context) {
        x5b x5bVar = new x5b(context);
        String c = x5bVar.c("google_app_id");
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        return new nr4(c, x5bVar.c("google_api_key"), x5bVar.c("firebase_database_url"), x5bVar.c("ga_trackingId"), x5bVar.c("gcm_defaultSenderId"), x5bVar.c("google_storage_bucket"), x5bVar.c("recaptcha_site_key"), x5bVar.c("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nr4)) {
            return false;
        }
        nr4 nr4Var = (nr4) obj;
        return Objects.equals(this.b, nr4Var.b) && Objects.equals(this.a, nr4Var.a) && Objects.equals(this.c, nr4Var.c) && Objects.equals(this.d, nr4Var.d) && Objects.equals(this.e, nr4Var.e) && Objects.equals(this.f, nr4Var.f) && Objects.equals(this.g, nr4Var.g) && Objects.equals(this.h, nr4Var.h);
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        us4 us4Var = new us4(this);
        us4Var.d(this.b, "applicationId");
        us4Var.d(this.a, "apiKey");
        us4Var.d(this.c, "databaseUrl");
        us4Var.d(this.e, "gcmSenderId");
        us4Var.d(this.f, "storageBucket");
        us4Var.d(this.g, "recaptchaSiteKey");
        us4Var.d(this.h, "projectId");
        return us4Var.toString();
    }
}
