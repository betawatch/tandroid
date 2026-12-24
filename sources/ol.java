// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ol {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ol(qa8 qa8Var) {
        nu7 nu7Var = new nu7();
        ho2 ho2Var = new ho2((byte) 29);
        this.c = nu7Var;
        this.b = new ArrayList();
        this.a = ho2Var;
        qa8Var.a(new wh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            o9e.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ ol(Object obj) {
        this.b = obj;
    }
}
