// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hh9 {
    public final /* synthetic */ ih9 a;

    public hh9(ih9 ih9Var) {
        this.a = ih9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        ih9 ih9Var = this.a;
        ih9Var.g = string;
        ih9Var.h = bundle.getString("transferableTitle");
    }
}
