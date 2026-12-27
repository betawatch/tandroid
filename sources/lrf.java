// default package

import android.os.Parcel;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class lrf {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lrf(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(ajh ajhVar) {
        juf jufVar = (juf) this.b;
        byte b = this.a;
        try {
            if (jufVar.E == null) {
                throw null;
            }
            amf amfVar = jufVar.E;
            String packageName = jufVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            ttf ttfVar = new ttf(ajhVar);
            elf elfVar = (elf) amfVar;
            Parcel X = elfVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = clf.a;
            X.writeStrongBinder(ttfVar);
            try {
                elfVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            jufVar.E(95, 28, pvf.p);
            vsf.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            ajhVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
