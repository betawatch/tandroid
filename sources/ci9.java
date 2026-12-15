// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ci9 {
    public final /* synthetic */ di9 a;

    public ci9(di9 di9Var) {
        this.a = di9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        di9 di9Var = this.a;
        di9Var.g = string;
        di9Var.h = bundle.getString("transferableTitle");
    }
}
