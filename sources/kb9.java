// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kb9 {
    public final /* synthetic */ lb9 a;

    public kb9(lb9 lb9Var) {
        this.a = lb9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        lb9 lb9Var = this.a;
        lb9Var.g = string;
        lb9Var.h = bundle.getString("transferableTitle");
    }
}
