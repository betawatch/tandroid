// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cj9 {
    public final rs a;
    public final d03 b;

    public cj9(rs rsVar, d03 d03Var) {
        rsVar.getClass();
        d03Var.getClass();
        this.a = rsVar;
        this.b = d03Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        rs rsVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(rsVar.a).appendPath("settings");
        sk skVar = rsVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", skVar.c).appendQueryParameter("display_version", skVar.b).build().toString());
    }
}
