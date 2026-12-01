// default package

import android.os.Parcel;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pi0 {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pi0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(phf phfVar) {
        vsd vsdVar = (vsd) this.b;
        byte b = this.a;
        try {
            if (vsdVar.E == null) {
                throw null;
            }
            kkd kkdVar = vsdVar.E;
            String packageName = vsdVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            esd esdVar = new esd(phfVar);
            ojd ojdVar = (ojd) kkdVar;
            Parcel X = ojdVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = mjd.a;
            X.writeStrongBinder(esdVar);
            try {
                ojdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            vsdVar.F(95, 28, aud.p);
            grd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            phfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
