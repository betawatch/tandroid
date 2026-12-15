// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ei9 {
    public final /* synthetic */ fi9 a;

    public ei9(fi9 fi9Var) {
        this.a = fi9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        fi9 fi9Var = this.a;
        fi9Var.g = string;
        fi9Var.h = bundle.getString("transferableTitle");
    }
}
