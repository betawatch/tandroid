// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mr4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public mr4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = xvb.a;
        t2h.j("ApplicationId must be set.", !(str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static mr4 a(Context context) {
        y4b y4bVar = new y4b(context);
        String c = y4bVar.c("google_app_id");
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        return new mr4(c, y4bVar.c("google_api_key"), y4bVar.c("firebase_database_url"), y4bVar.c("ga_trackingId"), y4bVar.c("gcm_defaultSenderId"), y4bVar.c("google_storage_bucket"), y4bVar.c("recaptcha_site_key"), y4bVar.c("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mr4)) {
            return false;
        }
        mr4 mr4Var = (mr4) obj;
        return Objects.equals(this.b, mr4Var.b) && Objects.equals(this.a, mr4Var.a) && Objects.equals(this.c, mr4Var.c) && Objects.equals(this.d, mr4Var.d) && Objects.equals(this.e, mr4Var.e) && Objects.equals(this.f, mr4Var.f) && Objects.equals(this.g, mr4Var.g) && Objects.equals(this.h, mr4Var.h);
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        ts4 ts4Var = new ts4(this);
        ts4Var.d(this.b, "applicationId");
        ts4Var.d(this.a, "apiKey");
        ts4Var.d(this.c, "databaseUrl");
        ts4Var.d(this.e, "gcmSenderId");
        ts4Var.d(this.f, "storageBucket");
        ts4Var.d(this.g, "recaptchaSiteKey");
        ts4Var.d(this.h, "projectId");
        return ts4Var.toString();
    }
}
