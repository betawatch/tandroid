// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public hk(n08 n08Var) {
        lcf lcfVar = new lcf((byte) 18);
        zj5 zj5Var = new zj5((byte) 28);
        this.c = lcfVar;
        this.b = new ArrayList();
        this.a = zj5Var;
        n08Var.a(new pg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            bud.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ hk(Object obj) {
        this.b = obj;
    }
}
