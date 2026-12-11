// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public mk(h18 h18Var) {
        wcf wcfVar = new wcf((byte) 18);
        cl5 cl5Var = new cl5((byte) 28);
        this.c = wcfVar;
        this.b = new ArrayList();
        this.a = cl5Var;
        h18Var.a(new ug(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            nud.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ mk(Object obj) {
        this.b = obj;
    }
}
