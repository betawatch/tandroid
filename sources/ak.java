// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ak {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ak(xy7 xy7Var) {
        qaf qafVar = new qaf((byte) 18);
        jj5 jj5Var = new jj5((byte) 28);
        this.c = qafVar;
        this.b = new ArrayList();
        this.a = jj5Var;
        xy7Var.a(new ig(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            gsd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ ak(Object obj) {
        this.b = obj;
    }
}
