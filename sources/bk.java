// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class bk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public bk(yy7 yy7Var) {
        qaf qafVar = new qaf((byte) 18);
        lj5 lj5Var = new lj5((byte) 28);
        this.c = qafVar;
        this.b = new ArrayList();
        this.a = lj5Var;
        yy7Var.a(new jg(this));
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

    public /* synthetic */ bk(Object obj) {
        this.b = obj;
    }
}
