// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nq9 {
    public final rt a;
    public final b23 b;

    public nq9(rt rtVar, b23 b23Var) {
        rtVar.getClass();
        b23Var.getClass();
        this.a = rtVar;
        this.b = b23Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        rt rtVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(rtVar.a).appendPath("settings");
        rl rlVar = rtVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", rlVar.c).appendQueryParameter("display_version", rlVar.b).build().toString());
    }
}
