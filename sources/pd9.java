// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pd9 {
    public final /* synthetic */ qd9 a;

    public pd9(qd9 qd9Var) {
        this.a = qd9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        qd9 qd9Var = this.a;
        qd9Var.g = string;
        qd9Var.h = bundle.getString("transferableTitle");
    }
}
