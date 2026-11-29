// default package

import android.os.Parcel;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class nnd {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nnd(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(hff hffVar) {
        lqd lqdVar = (lqd) this.b;
        byte b = this.a;
        try {
            if (lqdVar.E == null) {
                throw null;
            }
            bid bidVar = lqdVar.E;
            String packageName = lqdVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            vpd vpdVar = new vpd(hffVar);
            fhd fhdVar = (fhd) bidVar;
            Parcel X = fhdVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = dhd.a;
            X.writeStrongBinder(vpdVar);
            try {
                fhdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            lqdVar.E(95, 28, qrd.p);
            xod.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            hffVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
