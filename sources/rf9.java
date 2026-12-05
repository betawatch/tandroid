// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rf9 {
    public final /* synthetic */ sf9 a;

    public rf9(sf9 sf9Var) {
        this.a = sf9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        sf9 sf9Var = this.a;
        sf9Var.g = string;
        sf9Var.h = bundle.getString("transferableTitle");
    }
}
