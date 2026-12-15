// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bi9 {
    public final /* synthetic */ ci9 a;

    public bi9(ci9 ci9Var) {
        this.a = ci9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        ci9 ci9Var = this.a;
        ci9Var.g = string;
        ci9Var.h = bundle.getString("transferableTitle");
    }
}
