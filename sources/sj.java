// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sj {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public sj(hy7 hy7Var) {
        q9f q9fVar = new q9f((byte) 18);
        qi5 qi5Var = new qi5((byte) 28);
        this.c = q9fVar;
        this.b = new ArrayList();
        this.a = qi5Var;
        hy7Var.a(new ag(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            grd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ sj(Object obj) {
        this.b = obj;
    }
}
