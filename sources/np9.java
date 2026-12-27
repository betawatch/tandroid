// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class np9 {
    public final /* synthetic */ op9 a;

    public np9(op9 op9Var) {
        this.a = op9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        op9 op9Var = this.a;
        op9Var.g = string;
        op9Var.h = bundle.getString("transferableTitle");
    }
}
