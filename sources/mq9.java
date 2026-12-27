// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mq9 {
    public final /* synthetic */ nq9 a;

    public mq9(nq9 nq9Var) {
        this.a = nq9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        nq9 nq9Var = this.a;
        nq9Var.g = string;
        nq9Var.h = bundle.getString("transferableTitle");
    }
}
