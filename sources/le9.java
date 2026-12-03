// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class le9 {
    public final /* synthetic */ me9 a;

    public le9(me9 me9Var) {
        this.a = me9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        me9 me9Var = this.a;
        me9Var.g = string;
        me9Var.h = bundle.getString("transferableTitle");
    }
}
