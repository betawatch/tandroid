// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sj {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public sj(wv7 wv7Var) {
        w6f w6fVar = new w6f((byte) 18);
        og5 og5Var = new og5((byte) 28);
        this.c = w6fVar;
        this.b = new ArrayList();
        this.a = og5Var;
        wv7Var.a(new ag(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            lod.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ sj(Object obj) {
        this.b = obj;
    }
}
