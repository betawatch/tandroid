// default package

import android.os.Parcel;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nj0 {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(dlf dlfVar) {
        iwd iwdVar = (iwd) this.b;
        byte b = this.a;
        try {
            if (iwdVar.E == null) {
                throw null;
            }
            ynd yndVar = iwdVar.E;
            String packageName = iwdVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            rvd rvdVar = new rvd(dlfVar);
            cnd cndVar = (cnd) yndVar;
            Parcel X = cndVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = and.a;
            X.writeStrongBinder(rvdVar);
            try {
                cndVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            iwdVar.F(95, 28, nxd.p);
            tud.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            dlfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
