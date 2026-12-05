// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public bk(g08 g08Var) {
        fcf fcfVar = new fcf((byte) 18);
        tj5 tj5Var = new tj5((byte) 28);
        this.c = fcfVar;
        this.b = new ArrayList();
        this.a = tj5Var;
        g08Var.a(new jg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            wtd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ bk(Object obj) {
        this.b = obj;
    }
}
