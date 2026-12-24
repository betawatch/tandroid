// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sq9 {
    public final /* synthetic */ tq9 a;

    public sq9(tq9 tq9Var) {
        this.a = tq9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        tq9 tq9Var = this.a;
        tq9Var.g = string;
        tq9Var.h = bundle.getString("transferableTitle");
    }
}
