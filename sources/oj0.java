// default package

import android.os.Parcel;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class oj0 {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(nmf nmfVar) {
        txd txdVar = (txd) this.b;
        byte b = this.a;
        try {
            if (txdVar.E == null) {
                throw null;
            }
            jpd jpdVar = txdVar.E;
            String packageName = txdVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            cxd cxdVar = new cxd(nmfVar);
            nod nodVar = (nod) jpdVar;
            Parcel X = nodVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = lod.a;
            X.writeStrongBinder(cxdVar);
            try {
                nodVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            txdVar.F(95, 28, yyd.p);
            ewd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            nmfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
