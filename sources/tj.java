// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tj {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public tj(dx7 dx7Var) {
        o8f o8fVar = new o8f((byte) 18);
        sh5 sh5Var = new sh5((byte) 28);
        this.c = o8fVar;
        this.b = new ArrayList();
        this.a = sh5Var;
        dx7Var.a(new bg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            dqd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ tj(Object obj) {
        this.b = obj;
    }
}
