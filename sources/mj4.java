// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mj4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public mj4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = pab.a;
        c7i.j("ApplicationId must be set.", !(str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static mj4 a(Context context) {
        u38 u38Var = new u38(context, (byte) 21);
        String G = u38Var.G("google_app_id");
        if (TextUtils.isEmpty(G)) {
            return null;
        }
        return new mj4(G, u38Var.G("google_api_key"), u38Var.G("firebase_database_url"), u38Var.G("ga_trackingId"), u38Var.G("gcm_defaultSenderId"), u38Var.G("google_storage_bucket"), u38Var.G("recaptcha_site_key"), u38Var.G("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mj4)) {
            return false;
        }
        mj4 mj4Var = (mj4) obj;
        return Objects.equals(this.b, mj4Var.b) && Objects.equals(this.a, mj4Var.a) && Objects.equals(this.c, mj4Var.c) && Objects.equals(this.d, mj4Var.d) && Objects.equals(this.e, mj4Var.e) && Objects.equals(this.f, mj4Var.f) && Objects.equals(this.g, mj4Var.g) && Objects.equals(this.h, mj4Var.h);
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        nf3 nf3Var = new nf3(this);
        nf3Var.b(this.b, "applicationId");
        nf3Var.b(this.a, "apiKey");
        nf3Var.b(this.c, "databaseUrl");
        nf3Var.b(this.e, "gcmSenderId");
        nf3Var.b(this.f, "storageBucket");
        nf3Var.b(this.g, "recaptchaSiteKey");
        nf3Var.b(this.h, "projectId");
        return nf3Var.toString();
    }
}
