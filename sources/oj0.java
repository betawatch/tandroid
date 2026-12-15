// default package

import android.os.Parcel;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class oj0 {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(xmf xmfVar) {
        dyd dydVar = (dyd) this.b;
        byte b = this.a;
        try {
            if (dydVar.E == null) {
                throw null;
            }
            tpd tpdVar = dydVar.E;
            String packageName = dydVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            mxd mxdVar = new mxd(xmfVar);
            xod xodVar = (xod) tpdVar;
            Parcel X = xodVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = vod.a;
            X.writeStrongBinder(mxdVar);
            try {
                xodVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            dydVar.F(95, 28, izd.p);
            owd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            xmfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
