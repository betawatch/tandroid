// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rg9 {
    public final fs a;
    public final jz2 b;

    public rg9(fs fsVar, jz2 jz2Var) {
        fsVar.getClass();
        jz2Var.getClass();
        this.a = fsVar;
        this.b = jz2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        fs fsVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(fsVar.a).appendPath("settings");
        gk gkVar = fsVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", gkVar.c).appendQueryParameter("display_version", gkVar.b).build().toString());
    }
}
