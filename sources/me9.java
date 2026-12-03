// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
