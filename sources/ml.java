// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ml {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ml(o98 o98Var) {
        vt7 vt7Var = new vt7();
        yn2 yn2Var = new yn2((byte) 29);
        this.c = vt7Var;
        this.b = new ArrayList();
        this.a = yn2Var;
        o98Var.a(new vh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            grf.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ ml(Object obj) {
        this.b = obj;
    }
}
