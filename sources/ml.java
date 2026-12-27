// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ml {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ml(ma8 ma8Var) {
        ju7 ju7Var = new ju7();
        zn2 zn2Var = new zn2((byte) 29);
        this.c = ju7Var;
        this.b = new ArrayList();
        this.a = zn2Var;
        ma8Var.a(new vh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            vsf.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ ml(Object obj) {
        this.b = obj;
    }
}
