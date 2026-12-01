// default package

import android.os.Parcel;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class pi0 {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pi0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(qhf qhfVar) {
        wsd wsdVar = (wsd) this.b;
        byte b = this.a;
        try {
            if (wsdVar.E == null) {
                throw null;
            }
            lkd lkdVar = wsdVar.E;
            String packageName = wsdVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            fsd fsdVar = new fsd(qhfVar);
            pjd pjdVar = (pjd) lkdVar;
            Parcel X = pjdVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = njd.a;
            X.writeStrongBinder(fsdVar);
            try {
                pjdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            wsdVar.F(95, 28, bud.p);
            hrd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            qhfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
