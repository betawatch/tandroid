// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ok {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ok(b98 b98Var) {
        bt7 bt7Var = new bt7();
        en2 en2Var = new en2((byte) 29);
        this.c = bt7Var;
        this.b = new ArrayList();
        this.a = en2Var;
        b98Var.a(new wg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            z6e.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ ok(Object obj) {
        this.b = obj;
    }
}
