// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ch9 {
    public final ks a;
    public final oz2 b;

    public ch9(ks ksVar, oz2 oz2Var) {
        ksVar.getClass();
        oz2Var.getClass();
        this.a = ksVar;
        this.b = oz2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        ks ksVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(ksVar.a).appendPath("settings");
        mk mkVar = ksVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", mkVar.c).appendQueryParameter("display_version", mkVar.b).build().toString());
    }
}
