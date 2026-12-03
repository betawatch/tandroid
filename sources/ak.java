// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ak {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ak(yy7 yy7Var) {
        raf rafVar = new raf((byte) 18);
        kj5 kj5Var = new kj5((byte) 28);
        this.c = rafVar;
        this.b = new ArrayList();
        this.a = kj5Var;
        yy7Var.a(new ig(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            hsd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ ak(Object obj) {
        this.b = obj;
    }
}
