// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dm4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public dm4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = ukb.a;
        r4f.j("ApplicationId must be set.", !(str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static dm4 a(Context context) {
        cxa cxaVar = new cxa(context);
        String c = cxaVar.c("google_app_id");
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        return new dm4(c, cxaVar.c("google_api_key"), cxaVar.c("firebase_database_url"), cxaVar.c("ga_trackingId"), cxaVar.c("gcm_defaultSenderId"), cxaVar.c("google_storage_bucket"), cxaVar.c("recaptcha_site_key"), cxaVar.c("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dm4)) {
            return false;
        }
        dm4 dm4Var = (dm4) obj;
        return Objects.equals(this.b, dm4Var.b) && Objects.equals(this.a, dm4Var.a) && Objects.equals(this.c, dm4Var.c) && Objects.equals(this.d, dm4Var.d) && Objects.equals(this.e, dm4Var.e) && Objects.equals(this.f, dm4Var.f) && Objects.equals(this.g, dm4Var.g) && Objects.equals(this.h, dm4Var.h);
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        et4 et4Var = new et4(this);
        et4Var.d(this.b, "applicationId");
        et4Var.d(this.a, "apiKey");
        et4Var.d(this.c, "databaseUrl");
        et4Var.d(this.e, "gcmSenderId");
        et4Var.d(this.f, "storageBucket");
        et4Var.d(this.g, "recaptchaSiteKey");
        et4Var.d(this.h, "projectId");
        return et4Var.toString();
    }
}
