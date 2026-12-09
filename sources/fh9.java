// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fh9 {
    public final /* synthetic */ gh9 a;

    public fh9(gh9 gh9Var) {
        this.a = gh9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        gh9 gh9Var = this.a;
        gh9Var.g = string;
        gh9Var.h = bundle.getString("transferableTitle");
    }
}
