// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class mf9 {
    public final es a;
    public final jz2 b;

    public mf9(es esVar, jz2 jz2Var) {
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
