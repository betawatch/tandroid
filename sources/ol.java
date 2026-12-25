// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ol {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ol(t98 t98Var) {
        zt7 zt7Var = new zt7();
        fo2 fo2Var = new fo2((byte) 29);
        this.c = zt7Var;
        this.b = new ArrayList();
        this.a = fo2Var;
        t98Var.a(new wh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            f8e.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ ol(Object obj) {
        this.b = obj;
    }
}
