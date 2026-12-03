// default package

import android.os.Parcel;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cj0 {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(pif pifVar) {
        utd utdVar = (utd) this.b;
        byte b = this.a;
        try {
            if (utdVar.E == null) {
                throw null;
            }
            kld kldVar = utdVar.E;
            String packageName = utdVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            etd etdVar = new etd(pifVar);
            okd okdVar = (okd) kldVar;
            Parcel X = okdVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = mkd.a;
            X.writeStrongBinder(etdVar);
            try {
                okdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            utdVar.F(95, 28, zud.p);
            gsd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            pifVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
