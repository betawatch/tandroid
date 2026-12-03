// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class me9 {
    public final /* synthetic */ ne9 a;

    public me9(ne9 ne9Var) {
        this.a = ne9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        ne9 ne9Var = this.a;
        ne9Var.g = string;
        ne9Var.h = bundle.getString("transferableTitle");
    }
}
