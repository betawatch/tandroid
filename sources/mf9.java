// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class mf9 {
    public final fs a;
    public final kz2 b;

    public mf9(fs fsVar, kz2 kz2Var) {
        fsVar.getClass();
        kz2Var.getClass();
        this.a = fsVar;
        this.b = kz2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        fs fsVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(fsVar.a).appendPath("settings");
        gk gkVar = fsVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", gkVar.c).appendQueryParameter("display_version", gkVar.b).build().toString());
    }
}
