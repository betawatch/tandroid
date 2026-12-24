// default package

import android.os.Parcel;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class e8e {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ e8e(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(uzf uzfVar) {
        cbe cbeVar = (cbe) this.b;
        byte b = this.a;
        try {
            if (cbeVar.E == null) {
                throw null;
            }
            t2e t2eVar = cbeVar.E;
            String packageName = cbeVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            mae maeVar = new mae(uzfVar);
            x1e x1eVar = (x1e) t2eVar;
            Parcel X = x1eVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = v1e.a;
            X.writeStrongBinder(maeVar);
            try {
                x1eVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            cbeVar.E(95, 28, hce.p);
            o9e.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            uzfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
