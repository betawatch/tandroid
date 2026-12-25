// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sq9 {
    public final tt a;
    public final i23 b;

    public sq9(tt ttVar, i23 i23Var) {
        ttVar.getClass();
        i23Var.getClass();
        this.a = ttVar;
        this.b = i23Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        tt ttVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(ttVar.a).appendPath("settings");
        tl tlVar = ttVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", tlVar.c).appendQueryParameter("display_version", tlVar.b).build().toString());
    }
}
