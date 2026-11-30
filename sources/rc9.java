// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rc9 {
    public final /* synthetic */ sc9 a;

    public rc9(sc9 sc9Var) {
        this.a = sc9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        sc9 sc9Var = this.a;
        sc9Var.g = string;
        sc9Var.h = bundle.getString("transferableTitle");
    }
}
