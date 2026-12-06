// default package

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bg9 {
    public final /* synthetic */ cg9 a;

    public bg9(cg9 cg9Var) {
        this.a = cg9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        cg9 cg9Var = this.a;
        cg9Var.g = string;
        cg9Var.h = bundle.getString("transferableTitle");
    }
}
