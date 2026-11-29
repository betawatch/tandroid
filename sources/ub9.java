// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ub9 {
    public final /* synthetic */ vb9 a;

    public ub9(vb9 vb9Var) {
        this.a = vb9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        vb9 vb9Var = this.a;
        vb9Var.g = string;
        vb9Var.h = bundle.getString("transferableTitle");
    }
}
