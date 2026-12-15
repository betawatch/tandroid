// default package

import android.os.Parcel;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class oj0 {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(zmf zmfVar) {
        fyd fydVar = (fyd) this.b;
        byte b = this.a;
        try {
            if (fydVar.E == null) {
                throw null;
            }
            vpd vpdVar = fydVar.E;
            String packageName = fydVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            oxd oxdVar = new oxd(zmfVar);
            zod zodVar = (zod) vpdVar;
            Parcel X = zodVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = xod.a;
            X.writeStrongBinder(oxdVar);
            try {
                zodVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            fydVar.F(95, 28, kzd.p);
            qwd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            zmfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
