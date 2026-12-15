// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public nk(n28 n28Var) {
        yef yefVar = new yef((byte) 18);
        zl5 zl5Var = new zl5((byte) 28);
        this.c = yefVar;
        this.b = new ArrayList();
        this.a = zl5Var;
        n28Var.a(new vg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            owd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ nk(Object obj) {
        this.b = obj;
    }
}
