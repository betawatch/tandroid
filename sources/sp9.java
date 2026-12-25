// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sp9 {
    public final /* synthetic */ tp9 a;

    public sp9(tp9 tp9Var) {
        this.a = tp9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        tp9 tp9Var = this.a;
        tp9Var.g = string;
        tp9Var.h = bundle.getString("transferableTitle");
    }
}
