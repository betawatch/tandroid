// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lf9 {
    public final es a;
    public final jz2 b;

    public lf9(es esVar, jz2 jz2Var) {
        esVar.getClass();
        jz2Var.getClass();
        this.a = esVar;
        this.b = jz2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        es esVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(esVar.a).appendPath("settings");
        fk fkVar = esVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", fkVar.c).appendQueryParameter("display_version", fkVar.b).build().toString());
    }
}
