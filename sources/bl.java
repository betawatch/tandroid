// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bl {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public bl(mx7 mx7Var) {
        kci kciVar = new kci((byte) 19);
        qii qiiVar = new qii((byte) 29);
        this.c = kciVar;
        this.b = new ArrayList();
        this.a = qiiVar;
        mx7Var.a(new wh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            fug.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ bl(Object obj) {
        this.b = obj;
    }
}
