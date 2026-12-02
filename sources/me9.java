// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
