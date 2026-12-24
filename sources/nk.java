// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class nk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public nk(d48 d48Var) {
        lif lifVar = new lif((byte) 18);
        nm5 nm5Var = new nm5((byte) 28);
        this.c = lifVar;
        this.b = new ArrayList();
        this.a = nm5Var;
        d48Var.a(new vg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            d0e.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ nk(Object obj) {
        this.b = obj;
    }
}
