// default package

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rd9 {
    public final sr a;
    public final xx2 b;

    public rd9(sr srVar, xx2 xx2Var) {
        srVar.getClass();
        xx2Var.getClass();
        this.a = srVar;
        this.b = xx2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        sr srVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(srVar.a).appendPath("settings");
        yj yjVar = srVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", yjVar.c).appendQueryParameter("display_version", yjVar.b).build().toString());
    }
}
